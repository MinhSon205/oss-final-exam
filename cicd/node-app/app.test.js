const test = require("node:test");
const assert = require("node:assert");
const app = require("./app");

test("trang chủ trả về 200 và lời chào", async () => {
  const server = app.listen(0);
  const port = server.address().port;
  try {
    const res = await fetch(`http://localhost:${port}/`);
    assert.strictEqual(res.status, 200);
    assert.match(await res.text(), /Xin chào từ Node.js Express!/);
  } finally {
    server.close();
  }
});

test("/health trả về ok", async () => {
  const server = app.listen(0);
  const port = server.address().port;
  try {
    const res = await fetch(`http://localhost:${port}/health`);
    const body = await res.json();
    assert.strictEqual(body.status, "ok");
  } finally {
    server.close();
  }
});
