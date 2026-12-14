import os
import socket

from flask import Flask, redirect, render_template, request
from pymongo import MongoClient

app = Flask(__name__)
client = MongoClient(os.getenv("MONGO_URL", "mongodb://mongo:27017"), serverSelectionTimeoutMS=3000)
db = client[os.getenv("MONGO_DB", "todo_db")]


@app.route("/")
def index():
    try:
        todos = list(db.todos.find().sort("_id", 1))
        error = None
    except Exception as e:  # MongoDB chưa sẵn sàng
        todos, error = [], str(e)
    return render_template("index.html", todos=todos, error=error, host=socket.gethostname())


@app.route("/add", methods=["POST"])
def add():
    title = request.form.get("title", "").strip()
    if title:
        db.todos.insert_one({"title": title})
    return redirect("./")  # tương đối: chạy được cả sau gateway /python/


@app.route("/health")
def health():
    return {"status": "ok", "host": socket.gethostname()}


if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000)
