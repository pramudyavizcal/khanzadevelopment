const {test} = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const vm = require('node:vm');
const displayDir = process.env.DISPLAYLOKET_DIR || 'C:/xampp/htdocs/displayloket';
const {playlist} = require(path.join(displayDir, 'assets/js/queue-audio.js'));

test('Indonesian number pronunciation and counter', () => {
    assert.deepEqual(playlist('001', 1), ['nomor-urut','satu','loket','satu']);
    assert.deepEqual(playlist('11', 2), ['nomor-urut','sebelas','loket','dua']);
    assert.deepEqual(playlist('115', 3), ['nomor-urut','seratus','lima','belas','loket','tiga']);
    assert.deepEqual(playlist('999', 3), ['nomor-urut','sembilan','ratus','sembilan','puluh','sembilan','loket','tiga']);
    for (let number = 1; number <= 999; number++) {
        for (const clip of playlist(number, 1)) {
            assert.ok(fs.existsSync(path.join(displayDir, 'assets/audio', clip + '.mp3')), clip);
        }
    }
    for (const value of ['0', '1000', '', 'A1']) assert.throws(() => playlist(value, 1));
    assert.deepEqual(playlist('001', 4), ['nomor-urut','satu','loket','empat']);
    assert.throws(() => playlist(1, 5));
});

const flush = () => new Promise(resolve => setImmediate(resolve));
function harness(blockAutoplay = false) {
    const nodes = new Map();
    const scheduled = [];
    const replies = [];
    const calls = [];
    const urls = [];
    let fail = false;
    const document = {getElementById(id) {
        if (!nodes.has(id)) nodes.set(id, {textContent:'', innerHTML:'', disabled:false,
            classList:{add(){},remove(){}}, addEventListener(name, fn){this[name]=fn;}});
        return nodes.get(id);
    }};
    const window = {DISPLAY_CONFIG:{endpoint:'api/antrian.php',refreshInterval:1000},
        location:{href:'http://localhost/displayloket/'},
        setInterval(){},setTimeout(fn){scheduled.push(fn);},
        QueueAudio:{Player:class {async enable(manual){if(blockAutoplay && !manual) throw Error('autoplay blocked');} async call(event){if(fail) throw Error('audio failed'); calls.push(event.id);}}}};
    const data = (ids, cursor) => ({cursor, events:ids.map(id => ({id,number:'001',counter:'1',time:'2026-12-03 10:00:00'})),
        current:{id:cursor,number:'001',counter:'1',time:'2026-12-03 10:00:00'},recent:[]});
    replies.push(data([], 10));
    vm.runInNewContext(fs.readFileSync(path.join(displayDir,'assets/js/display.js'),'utf8'), {
        document,window,URL,AbortController,setTimeout,clearTimeout,Intl,Date,
        fetch:async url => {urls.push(String(url));return {ok:true,json:async()=>replies.shift()};}
    });
    return {nodes,scheduled,replies,calls,urls,data,setFail(value){fail=value;}};
}
test('same-second recalls and concurrent calls are played once in ID order', async () => {
    const h = harness(); await flush();
    assert.deepEqual(h.calls, []); // no historical audio on page load
    assert.equal(h.nodes.get('enable-queue-audio').hidden, true); // autoplay, no click
    h.replies.push(h.data([11,12,13],13));
    await h.scheduled.shift()();
    assert.deepEqual(h.calls,[11,12,13]);
    assert.ok(h.urls[1].endsWith('?after=10'));
    h.replies.push(h.data([13,14],14));
    await h.scheduled.shift()();
    assert.deepEqual(h.calls,[11,12,13,14]);
});

test('refresh automatically activates audio without replaying historical calls', async () => {
    for (let refresh = 0; refresh < 2; refresh++) {
        const h = harness(); await flush();
        assert.equal(h.nodes.get('enable-queue-audio').hidden, true);
        assert.deepEqual(h.calls, []);
        h.replies.push(h.data([11], 11));
        await h.scheduled.shift()();
        assert.deepEqual(h.calls, [11]);
    }
});

test('blocked autoplay keeps display updating and allows manual activation', async () => {
    const h = harness(true); await flush();
    assert.equal(h.nodes.get('enable-queue-audio').hidden, false);
    h.replies.push(h.data([], 11));
    await h.scheduled.shift()();
    assert.equal(h.nodes.get('current-number').textContent, '001');
    await h.nodes.get('enable-queue-audio').click();
    h.replies.push(h.data([12], 12));
    await h.scheduled.shift()();
    assert.deepEqual(h.calls, [12]);
});
test('audio failure retains cursor and retries the failed event after activation', async () => {
    const h = harness(); await flush();
    await h.nodes.get('enable-queue-audio').click();
    h.setFail(true); h.replies.push(h.data([11],11));
    await h.scheduled.shift()();
    assert.deepEqual(h.calls,[]);
    assert.equal(h.nodes.get('enable-queue-audio').disabled,false);
    h.setFail(false); await h.nodes.get('enable-queue-audio').click();
    h.replies.push(h.data([11,12],12));
    await h.scheduled.shift()();
    assert.deepEqual(h.calls,[11,12]);
    assert.ok(h.urls[2].endsWith('?after=10'));
});
