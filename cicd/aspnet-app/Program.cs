var builder = WebApplication.CreateBuilder(args);
var app = builder.Build();

const string Version = "v1.0";

app.MapGet("/", () => Results.Content(
    "<h1>Xin chào từ ASP.NET Core!</h1>" +
    $"<p>Phiên bản: <b>{Version}</b></p>" +
    $"<p>.NET {Environment.Version} – deploy tự động bằng GitHub Actions</p>",
    "text/html; charset=utf-8"));

app.MapGet("/health", () => new { status = "ok", version = Version });

app.Run();
