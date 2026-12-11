package nguyenthanhnhanGiT2;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

public class LichSuWeb {

    static class Article {
        String title;
        String author;
        String date;
        String bgStyle;

        public Article(String title, String author, String date, String bgStyle) {
            this.title = title;
            this.author = author;
            this.date = date;
            this.bgStyle = bgStyle;
        }
    }

    public static void main(String[] args) throws IOException {
        int port = 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", new HomeHandler());
        server.setExecutor(null);
        server.start();
        System.out.println("Server da khoi dong! Hay mo trinh duyet va truy cap: http://localhost:" + port);
    }

    static class HomeHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            List<Article> topArticles = Arrays.asList(
                new Article(
                    "Lý Quang Diệu: Trị quốc “kiểu châu Á”",
                    "Diễn đàn Lịch Sử Việt Nam",
                    "18 November, 2026",
                    "linear-gradient(135deg, #6d5563 0%, #3d2c35 100%)"
                ),
                new Article(
                    "“Triều Đại Diệm và Băng Đảng Ăn Cướp Ngô Đình Nhu”",
                    "Diễn đàn Lịch Sử Việt Nam",
                    "17 November, 2026",
                    "linear-gradient(135deg, #5d6e32 0%, #38421d 100%)"
                )
            );

            List<Article> bottomArticles = Arrays.asList(
                new Article(
                    "Ngày 9/11/1946: Bản Hiến pháp đầu tiên của nước Việt Nam Dân chủ...",
                    "Diễn đàn Lịch Sử Việt Nam",
                    "13 November, 2026",
                    "linear-gradient(135deg, #748545 0%, #465226 100%)"
                ),
                new Article(
                    "Những người Việt trong cuộc Chiến tranh Vệ quốc Vĩ đại của Liên...",
                    "Mutsu",
                    "5 November, 2026",
                    "linear-gradient(135deg, #4b6e6d 0%, #2a403f 100%)"
                ),
                new Article(
                    "Trận đánh lớn nhất về tư tưởng trước khi Liên Xô sụp đổ...",
                    "Mutsu",
                    "30 October, 2026",
                    "linear-gradient(135deg, #725d7d 0%, #43354a 100%)"
                )
            );

            String html = buildHtml(topArticles, bottomArticles);
            byte[] responseBytes = html.getBytes(StandardCharsets.UTF_8);

            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, responseBytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(responseBytes);
            }
        }

        private String buildHtml(List<Article> top, List<Article> bottom) {
            StringBuilder topCardsHtml = new StringBuilder();
            for (Article a : top) {
                topCardsHtml.append("<div class='card card-large' style='background: ").append(a.bgStyle).append(";'>")
                            .append("<div class='card-overlay'>")
                            .append("<h2>").append(a.title).append("</h2>")
                            .append("<div class='meta'><strong>").append(a.author).append("</strong> - <span>").append(a.date).append("</span></div>")
                            .append("</div></div>");
            }

            StringBuilder bottomCardsHtml = new StringBuilder();
            for (Article a : bottom) {
                bottomCardsHtml.append("<div class='card card-small' style='background: ").append(a.bgStyle).append(";'>")
                            .append("<div class='card-overlay'>")
                            .append("<h3>").append(a.title).append("</h3>")
                            .append("<div class='meta'><strong>").append(a.author).append("</strong> - <span>").append(a.date).append("</span></div>")
                            .append("</div></div>");
            }

            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html><html lang='vi'><head><meta charset='UTF-8'>");
            html.append("<title>Diễn đàn Lịch Sử Việt Nam</title>");
            html.append("<link href='https://googleapis.com' rel='stylesheet'>");
            html.append("<style>");
            html.append("* { box-sizing: border-box; margin: 0; padding: 0; }");
            html.append("body { background-color: #ffffff; font-family: 'Roboto', sans-serif; color: #222; }");
            html.append(".wrapper { max-width: 1120px; margin: 0 auto; padding: 15px 20px; }");
            html.append(".header { display: flex; justify-content: space-between; align-items: center; gap: 20px; margin-bottom: 15px; }");
            html.append(".logo-box { width: 260px; height: 85px; background: linear-gradient(to right, #d6c39c, #a88d59); border: 1px solid #8c703c; display: flex; align-items: center; justify-content: center; font-family: 'Merriweather', serif; font-weight: bold; font-size: 18px; color: #3b280c; text-shadow: 1px 1px 0px rgba(255,255,255,0.5); box-shadow: inset 0 0 15px rgba(0,0,0,0.2); }");
            html.append(".banner-ad { flex: 1; height: 85px; background: #1e2229; color: #fff; display: flex; align-items: center; justify-content: space-between; padding: 0 25px; border-radius: 2px; overflow: hidden; }");
            html.append(".banner-text { font-size: 20px; font-weight: 700; line-height: 1.2; }");
            html.append(".banner-btn { background: #38d39f; color: #000; padding: 10px 18px; font-weight: bold; font-size: 13px; border-radius: 3px; }");
            html.append(".banner-brand { font-size: 24px; font-weight: 900; letter-spacing: 1px; color: #ff2a5f; }");
            html.append(".navbar { display: flex; justify-content: space-between; align-items: center; border-top: 1px solid #eaeaea; border-bottom: 1px solid #eaeaea; padding: 14px 0; margin-bottom: 16px; }");
            html.append(".nav-links { list-style: none; display: flex; gap: 28px; }");
            html.append(".nav-links a { text-decoration: none; color: #111; font-weight: 700; font-size: 13px; letter-spacing: 0.3px; }");
            html.append(".nav-links a.active, .nav-links a:hover { color: #198754; }");
            html.append(".breaking-bar { display: flex; justify-content: space-between; align-items: center; margin-bottom: 16px; font-size: 13.5px; }");
            html.append(".breaking-left { display: flex; align-items: center; gap: 12px; }");
            html.append(".hot-tag { background-color: #198754; color: #fff; font-weight: 700; font-size: 10.5px; padding: 4px 8px; border-radius: 2px; }");
            html.append(".breaking-nav button { background: #fff; border: 1px solid #ddd; color: #666; width: 24px; height: 24px; cursor: pointer; }");
            html.append(".grid-top { display: grid; grid-template-columns: 1fr 1fr; gap: 6px; margin-bottom: 6px; }");
            html.append(".grid-bottom { display: grid; grid-template-columns: repeat(3, 1fr); gap: 6px; }");
            html.append(".card { position: relative; overflow: hidden; cursor: pointer; }");
            html.append(".card:hover { filter: brightness(1.06); }");
            html.append(".card-large { height: 340px; }");
            html.append(".card-small { height: 215px; }");
            html.append(".card-overlay { position: absolute; inset: 0; background: linear-gradient(to bottom, rgba(0,0,0,0.45) 0%, rgba(0,0,0,0.15) 50%, rgba(0,0,0,0.75) 100%); padding: 22px; display: flex; flex-direction: column; color: #fff; }");
            html.append(".card-large h2 { font-family: 'Merriweather', serif; font-size: 25px; font-weight: 400; line-height: 1.35; text-shadow: 1px 1px 4px rgba(0,0,0,0.7); }");
            html.append(".card-large .meta { margin-top: 10px; font-size: 11.5px; color: #f0f0f0; }");
            html.append(".card-small .card-overlay { justify-content: flex-end; padding: 18px; }");
            html.append(".card-small h3 { font-family: 'Merriweather', serif; font-size: 16.5px; font-weight: 400; line-height: 1.35; margin-bottom: 8px; text-shadow: 1px 1px 3px rgba(0,0,0,0.8); }");
            html.append(".card-small .meta { font-size: 11px; color: #e0e0e0; }");
            html.append("</style></head><body>");
            html.append("<div class='wrapper'>");
            html.append("<header class='header'>");
            html.append("<div class='logo-box'>Diễn Đàn Lịch Sử Việt Nam</div>");
            html.append("<div class='banner-ad'><div class='banner-text'>Cơ hội nâng band với<br>One Skill Retake</div><div class='banner-btn'>Đăng ký ngay</div><div class='banner-brand'>IELTS</div></div>");
            html.append("</header>");
            html.append("<nav class='navbar'><ul class='nav-links'>");
            html.append("<li><a href='#' class='active'>TRANG CHỦ</a></li>");
            html.append("<li><a href='#'>KIẾN THỨC</a></li>");
            html.append("<li><a href='#'>NGÀY NÀY NĂM XƯA</a></li>");
            html.append("<li><a href='#'>QUÂN SỰ</a></li>");
            html.append("<li><a href='#'>VĂN HÓA</a></li>");
            html.append("<li><a href='#'>NHÂN VẬT LỊCH SỬ</a></li>");
            html.append("</ul><div>&#128269;</div></nav>");
            html.append("TIN HOTNhững người Việt trong cuộc Chiến tranh Vệ quốc Vĩ đại của Liên Xô<>");
            html.append("");
            html.append("").append(topCardsHtml.toString()).append("");
            html.append("").append(bottomCardsHtml.toString()).append("");
            html.append("");
            return html.toString();
            }
            }
            }