const express = require("express");
const os = require("os");

const VERSION = "v2.0";
const app = express();

app.get("/", (req, res) => {
  res.send(
    "<h1>Xin chào từ Node.js Express!</h1>" +
      `<p>Phiên bản: <b>${VERSION}</b></p>` +
      `<p>Node ${process.version} – container/host: ${os.hostname()}</p>`
  );
});

app.get("/health", (req, res) => res.json({ status: "ok", version: VERSION }));

module.exports = app;
