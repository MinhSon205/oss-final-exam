from flask import Flask

app = Flask(__name__)
VERSION = "v1.0"


@app.route("/")
def home():
    return (
        "<h1>Xin chào từ Python Flask!</h1>"
        f"<p>Phiên bản: <b>{VERSION}</b></p>"
        "<p>Deploy tự động bằng GitHub Actions</p>"
    )


@app.route("/health")
def health():
    return {"status": "ok", "version": VERSION}


if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000, debug=True)
