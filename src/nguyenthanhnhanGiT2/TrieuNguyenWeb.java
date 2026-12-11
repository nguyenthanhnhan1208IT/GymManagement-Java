package nguyenthanhnhanGiT2;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class TrieuNguyenWeb {

    static class Vua {
        int stt;
        String nienHieu, tenHuy, triVi, nhom, tieuSu, dauAn, langTam;

        Vua(int s, String nh, String th, String tv, String n, String ts, String da, String lt) {
            this.stt = s;
            this.nienHieu = nh;
            this.tenHuy = th;
            this.triVi = tv;
            this.nhom = n;
            this.tieuSu = ts;
            this.dauAn = da;
            this.langTam = lt;
        }
    }

    static List<Vua> dsVua() {
        List<Vua> l = new ArrayList<>();
        l.add(new Vua(1, "Gia Long", "Nguyễn Phúc Ánh", "1802–1820", "doclap",
                "Vị vua sáng lập triều Nguyễn, thống nhất đất nước năm 1802, chọn Phú Xuân làm kinh đô.",
                "Đặt quốc hiệu Việt Nam (1804), xây dựng Kinh thành Huế.", "Thiên Thọ Lăng"));
        l.add(new Vua(2, "Minh Mạng", "Nguyễn Phúc Đảm", "1820–1841", "doclap",
                "Nhà cải cách kiệt xuất, chia cả nước thành 30 tỉnh và 1 phủ Thừa Thiên, đổi quốc hiệu Đại Nam.",
                "Cải cách hành chính 30 tỉnh, khẳng định chủ quyền Hoàng Sa – Trường Sa.", "Hiếu Lăng"));
        l.add(new Vua(3, "Thiệu Trị", "Nguyễn Phúc Miên Tông", "1841–1847", "doclap",
                "Vị hoàng đế hiền hòa, yêu thi phú, giữ vững thái bình và phát triển văn hóa cung đình.",
                "Để lại di sản thơ ngự chế vịnh 20 thắng cảnh đất Thần kinh.", "Xương Lăng"));
        l.add(new Vua(4, "Tự Đức", "Nguyễn Phúc Hồng Nhậm", "1847–1883", "doclap",
                "Vị vua trị vì lâu nhất triều Nguyễn (36 năm), uyên bác Nho học giữa thời cuộc Pháp xâm lược.",
                "Chủ biên bộ quốc sử Khâm định Việt sử Thông giám cương mục.", "Khiêm Lăng"));
        l.add(new Vua(5, "Dục Đức", "Nguyễn Phúc Ưng Ái", "1883 (3 ngày)", "biendong",
                "Con nuôi vua Tự Đức, lên ngôi chưa đầy 3 ngày đã bị Tôn Thất Thuyết và Nguyễn Văn Tường phế truất.",
                "Vị vua tại vị ngắn nhất lịch sử Việt Nam (3 ngày).", "An Lăng"));
        l.add(new Vua(6, "Hiệp Hòa", "Nguyễn Phúc Hồng Dật", "1883 (4 tháng)", "biendong",
                "Lên ngôi giữa lúc quân Pháp đánh cửa biển Thuận An, buộc ký Hòa ước Quý Mùi 1883.",
                "Thời kỳ biến động dữ dội Tứ nguyệt tam vương năm 1883.", "Lăng Hiệp Hòa"));
        l.add(new Vua(7, "Kiến Phúc", "Nguyễn Phúc Ưng Đăng", "1883–1884", "biendong",
                "Lên ngôi năm 15 tuổi dưới sự nhiếp chính của triều đình, qua đời sớm sau 8 tháng vì bạo bệnh.",
                "Vị vua thứ ba lên ngôi chỉ trong vòng chưa đầy một năm biến cố.", "Bồi Lăng"));
        l.add(new Vua(8, "Hàm Nghi", "Nguyễn Phúc Ưng Lịch", "1884–1885", "biendong",
                "Vị vua yêu nước trẻ tuổi, rời kinh thành Huế ra Tân Sở, lãnh đạo phong trào kháng Pháp.",
                "Ban Chiếu Cần Vương (1885) hiệu triệu toàn dân đứng lên cứu nước.", "An táng tại Pháp"));
        l.add(new Vua(9, "Đồng Khánh", "Nguyễn Phúc Ưng Kỷ", "1885–1889", "biendong",
                "Được Pháp đưa lên ngôi sau khi vua Hàm Nghi xuất bôn, mở đầu thời kỳ triều đình chịu bảo hộ.",
                "Thiết lập hoàn toàn chế độ bảo hộ của thực dân Pháp.", "Tư Lăng"));
        l.add(new Vua(10, "Thành Thái", "Nguyễn Phúc Bửu Lân", "1889–1907", "biendong",
                "Vị vua giàu tinh thần duy tân, ngầm liên lạc sĩ phu yêu nước, phải giả điên che mắt thực dân.",
                "Khuyến khích học chữ Quốc ngữ, bị Pháp ép thoái vị và đày đi Réunion.", "An Lăng"));
        l.add(new Vua(11, "Duy Tân", "Nguyễn Phúc Vĩnh San", "1907–1916", "biendong",
                "Lên ngôi năm 7 tuổi nhưng sớm mang chí lớn, bí mật cùng Thái Phiên, Trần Cao Vân khởi nghĩa.",
                "Trực tiếp lãnh đạo cuộc khởi nghĩa chống Pháp năm 1916 khi mới 16 tuổi.", "An Lăng"));
        l.add(new Vua(12, "Khải Định", "Nguyễn Phúc Bửu Đảo", "1916–1925", "cuoitrieu",
                "Chú trọng nghi lễ và nghệ thuật kiến trúc giao thoa Á – Âu độc đáo tại Cố đô Huế.",
                "Xây dựng Ứng Lăng và Cung An Định – đỉnh cao nghệ thuật khảm sành sứ.", "Ứng Lăng"));
        l.add(new Vua(13, "Bảo Đại", "Nguyễn Phúc Vĩnh Thụy", "1926–1945", "cuoitrieu",
                "Vị hoàng đế cuối cùng của Việt Nam; đọc chiếu thoái vị chiều 30/8/1945 tại Ngọ Môn.",
                "Trao ấn kiếm cho Chính phủ Lâm thời, chấm dứt chế độ phong kiến Việt Nam.", "An táng tại Pháp"));
        return l;
    }

    static String renderHtml() {
        StringBuilder cards = new StringBuilder();
        for (Vua v : dsVua()) {
            cards.append("<div class='card bg-white rounded-2xl p-6 border border-amber-300/70 shadow-sm hover:shadow-xl hover:-translate-y-1 transition flex flex-col justify-between' data-nhom='").append(v.nhom).append("'>")
                 .append("<div><div class='flex justify-between items-center mb-3'><span class='w-9 h-9 rounded-full bg-[#7a1c1c] text-[#f4e4bc] font-bold flex items-center justify-center border border-[#d4af37]'>").append(v.stt).append("</span>")
                 .append("<span class='text-xs font-semibold px-3 py-1 rounded-full bg-amber-50 text-amber-900 border border-amber-200'>").append(v.triVi).append("</span></div>")
                 .append("<h3 class='text-2xl font-bold text-[#6b1414] font-serif'>Vua ").append(v.nienHieu).append("</h3>")
                 .append("<p class='text-xs text-amber-800 italic mb-3'>Tên húy: ").append(v.tenHuy).append("</p>")
                 .append("<p class='text-sm text-stone-600 mb-5'>").append(v.tieuSu).append("</p></div>")
                 .append("<div><div class='text-xs text-stone-500 border-t border-amber-100 pt-3 mb-3 flex justify-between'><span>An táng:</span><b class='text-[#5c1414]'>").append(v.langTam).append("</b></div>")
                 .append("<button data-s='").append(v.stt).append("' data-nh='").append(v.nienHieu).append("' data-th='").append(v.tenHuy).append("' data-tv='").append(v.triVi).append("' data-ts='").append(v.tieuSu).append("' data-da='").append(v.dauAn).append("' data-lt='").append(v.langTam).append("' onclick='xemChiTiet(this)' ")
                 .append("class='w-full py-2 rounded-xl bg-[#fdf8ee] hover:bg-[#7a1c1c] text-[#7a1c1c] hover:text-[#f4e4bc] border border-[#d4af37] text-xs font-bold uppercase transition cursor-pointer'>Xem chi tiết &rarr;</button></div></div>");
        }

        return "<!DOCTYPE html><html lang='vi' class='scroll-smooth'><head><meta charset='UTF-8'><meta name='viewport' content='width=device-width,initial-scale=1.0'>"
             + "<title>13 Đời Vua Triều Nguyễn (1802 - 1945)</title><script src='https://tailwindcss.com'></script></head>"
             + "<body class='bg-[#fbf8f1] text-stone-800'>"
             + "<nav class='sticky top-0 z-40 bg-[#4a0e0e] text-[#f4e4bc] border-b border-[#d4af37]/50'><div class='max-w-6xl mx-auto px-4 h-14 flex items-center justify-between'>"
             + "<a href='#home' class='font-serif font-bold text-lg text-white'>Đại Nam Sử Ký (1802–1945)</a>"
             + "<div class='flex gap-6 text-sm'><a href='#home' class='hover:text-[#d4af37]'>Trang chủ</a><a href='#gioithieu' class='hover:text-[#d4af37]'>Giới thiệu</a><a href='#dsvua' class='hover:text-[#d4af37]'>13 Đời Vua</a></div></div></nav>"
             + "<header id='home' class='bg-gradient-to-b from-[#4a0e0e] to-[#6b1616] text-[#f4e4bc] py-20 px-4 text-center border-b-4 border-[#d4af37]'><div class='max-w-4xl mx-auto'>"
             + "<p class='text-xs uppercase tracking-[0.25em] text-[#d4af37] mb-3 font-semibold'>Biên Niên Sử Việt Nam • Vương Triều Cuối Cùng</p>"
             + "<h1 class='text-4xl md:text-6xl font-serif font-bold text-white mb-4'>13 Đời Vua Triều Nguyễn</h1>"
             + "<p class='text-base md:text-lg text-amber-100/90 max-w-2xl mx-auto mb-8'>Hành trình 143 năm từ ngày vua Gia Long thống nhất sơn hà, khai sinh quốc hiệu Việt Nam (1802) đến thời khắc thoái vị lịch sử tại Ngọ Môn (1945).</p>"
             + "<div class='grid grid-cols-3 gap-4 max-w-xl mx-auto text-center'>"
             + "<div class='bg-black/25 p-3 rounded-xl border border-[#d4af37]/40'><div class='text-xl font-bold text-[#f3d474]'>143 Năm</div><div class='text-xs'>1802 – 1945</div></div>"
             + "<div class='bg-black/25 p-3 rounded-xl border border-[#d4af37]/40'><div class='text-xl font-bold text-[#f3d474]'>13 Hoàng Đế</div><div class='text-xs'>Gia Long – Bảo Đại</div></div>"
             + "<div class='bg-black/25 p-3 rounded-xl border border-[#d4af37]/40'><div class='text-xl font-bold text-[#f3d474]'>Phú Xuân</div><div class='text-xs'>Cố đô Huế</div></div></div></div></header>"
             + "<section id='gioithieu' class='max-w-6xl mx-auto px-4 py-12'><div class='bg-white rounded-2xl p-8 border border-amber-300/70 shadow-sm'>"
             + "<h2 class='text-2xl md:text-3xl font-serif font-bold text-[#6b1414] mb-3'>Giới thiệu tổng quan Triều Nguyễn</h2>"
             + "<p class='text-sm md:text-base text-stone-600 leading-relaxed'>Triều Nguyễn là triều đại quân chủ cuối cùng của Việt Nam, lần đầu tiên thống nhất lãnh thổ từ ải Nam Quan đến mũi Cà Mau, xác lập hệ thống 30 tỉnh thành và khẳng định chủ quyền Hoàng Sa – Trường Sa. Cố đô Huế ngày nay vẫn lưu giữ trọn vẹn Quần thể Di tích, Nhã nhạc cung đình và Châu bản được UNESCO vinh danh.</p></div></section>"
             + "<section id='dsvua' class='max-w-6xl mx-auto px-4 pb-16'><h2 class='text-3xl font-serif font-bold text-[#6b1414] text-center mb-6'>Danh Sách 13 Vị Hoàng Đế</h2>"
             + "<div class='bg-white p-4 rounded-2xl border border-amber-300/70 mb-8 flex flex-col md:flex-row gap-3 justify-between'>"
             + ""
             + ""
             + "Tất cả (13)"
             + "Độc lập (4)"
             + "Kháng Pháp (7)"
             + "Cuối triều (2)"
             + "" + cards + ""
             + "Web Lịch Sử Việt Nam • Lập trình Java bởi Nguyễn Thành Nhân"
             + ""
             + ""
             + "×"
             + ""
             + ""
             + ""
             + "Dấu ấn nổi bật: "
             + ""
             + "Di tích an táng:"
             + "let nhomHienTai='all';function chonNhom(b){nhomHienTai=b.dataset.n;loc();}function loc(){const kw=document.getElementById('timKiem').value.toLowerCase();document.querySelectorAll('.card').forEach(c=>{const ok=c.innerText.toLowerCase().includes(kw)&&(nhomHienTai==='all'||c.dataset.nhom===nhomHienTai);c.style.display=ok?'flex':'none';});}"
             + "function xemChiTiet(b){document.getElementById('mStt').innerText='Hoàng đế thứ '+b.dataset.s+' • Trị vì: '+b.dataset.tv;document.getElementById('mTen').innerText='Vua '+b.dataset.nh;document.getElementById('mHuy').innerText='Tên húy: '+b.dataset.th;document.getElementById('mDauAn').innerText=b.dataset.da;document.getElementById('mTieuSu').innerText=b.dataset.ts;document.getElementById('mLang').innerText=b.dataset.lt;const m=document.getElementById('modal');m.classList.remove('hidden');m.classList.add('flex');}"
             + "function dongModal(){const m=document.getElementById('modal');m.classList.add('hidden');m.classList.remove('flex');}";
             }
             public static void main(String[] args) throws Exception {
             HttpServer server = HttpServer.create(new InetSocketAddress(8888), 0);
             server.createContext("/", new HttpHandler() {
             @Override
             public void handle(HttpExchange ex) throws IOException {
             byte[] b = renderHtml().getBytes(StandardCharsets.UTF_8);
             ex.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
             ex.sendResponseHeaders(200, b.length);
             try (OutputStream os = ex.getResponseBody()) {
             os.write(b);
             }
             }
             });
             server.start();
             System.out.println("Chay thanh cong! Mo trinh duyet tai: http://localhost:8888");
             }
             }