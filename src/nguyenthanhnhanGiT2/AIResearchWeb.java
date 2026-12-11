package nguyenthanhnhanGiT2;

import com.sun.net.httpserver.HttpServer;
import java.awt.Desktop;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;

public class AIResearchWeb {
    public static void main(String[] args) throws Exception {
        int port = 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        String html = """
            <!DOCTYPE html>
            <html lang="vi">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>AI Research Lab</title>
                <style>
                    * { box-sizing: border-box; margin: 0; padding: 0; font-family: 'Segoe UI', sans-serif; }
                    body { background: #030712; color: #f1f5f9; overflow-x: hidden; }
                    canvas { position: fixed; inset: 0; z-index: -1; background: radial-gradient(circle at top, #0f172a, #030712 80%); }
                    nav { position: sticky; top: 0; z-index: 10; display: flex; justify-content: space-between; align-items: center; padding: 15px 8%; background: rgba(3,7,18,0.75); backdrop-filter: blur(12px); border-bottom: 1px solid rgba(56,189,248,0.2); }
                    .logo { font-size: 1.4rem; font-weight: 800; background: linear-gradient(90deg, #38bdf8, #a855f7); -webkit-background-clip: text; -webkit-text-fill-color: transparent; }
                    .pill { font-size: 0.8rem; padding: 4px 12px; border-radius: 20px; background: rgba(56,189,248,0.12); border: 1px solid rgba(56,189,248,0.4); color: #38bdf8; animation: pulse 2s infinite; }
                    header { text-align: center; padding: 60px 20px 30px; max-width: 850px; margin: auto; }
                    h1 { font-size: 2.7rem; background: linear-gradient(135deg, #fff 20%, #38bdf8 60%, #c084fc); -webkit-background-clip: text; -webkit-text-fill-color: transparent; margin-bottom: 14px; }
                    header p { color: #94a3b8; margin-bottom: 25px; }
                    .search { width: 100%; max-width: 500px; padding: 13px 22px; border-radius: 30px; background: rgba(15,23,42,0.8); border: 1px solid rgba(56,189,248,0.4); color: #fff; outline: none; transition: 0.3s; }
                    .search:focus { box-shadow: 0 0 25px rgba(56,189,248,0.4); border-color: #38bdf8; }
                    .container { max-width: 1100px; margin: 20px auto 60px; padding: 0 20px; }
                    .filters { display: flex; justify-content: center; gap: 10px; flex-wrap: wrap; margin-bottom: 30px; }
                    .btn { padding: 9px 18px; border-radius: 25px; cursor: pointer; font-weight: 600; background: rgba(15,23,42,0.7); border: 1px solid rgba(148,163,184,0.3); color: #cbd5e1; transition: 0.3s; }
                    .btn:hover, .btn.active { background: linear-gradient(135deg, #0284c7, #7c3aed); border-color: transparent; color: #fff; box-shadow: 0 4px 18px rgba(124,58,237,0.4); }
                    .grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(310px, 1fr)); gap: 22px; }
                    .card { position: relative; background: rgba(15,23,42,0.65); backdrop-filter: blur(12px); border: 1px solid rgba(255,255,255,0.08); border-radius: 16px; padding: 24px; overflow: hidden; transition: 0.35s; animation: fadeUp 0.5s ease; }
                    .card::before { content: ""; position: absolute; top: 0; left: -100%; width: 100%; height: 100%; background: linear-gradient(90deg, transparent, rgba(56,189,248,0.15), transparent); transition: 0.6s; }
                    .card:hover::before { left: 100%; }
                    .card:hover { transform: translateY(-7px); border-color: rgba(56,189,248,0.5); box-shadow: 0 12px 30px rgba(2,132,199,0.25); }
                    .tag { display: inline-block; padding: 3px 11px; border-radius: 15px; font-size: 0.78rem; font-weight: 700; background: rgba(56,189,248,0.15); color: #38bdf8; margin-bottom: 12px; }
                    .card h3 { font-size: 1.15rem; margin-bottom: 8px; }
                    .meta { font-size: 0.85rem; color: #94a3b8; margin-bottom: 10px; }
                    .form-box { margin-top: 50px; padding: 30px; border-radius: 18px; background: rgba(15,23,42,0.75); border: 1px solid rgba(168,85,247,0.35); display: grid; gap: 12px; }
                    .form-box input, .form-box select, .form-box textarea { padding: 12px; border-radius: 10px; background: rgba(3,7,18,0.8); border: 1px solid rgba(148,163,184,0.3); color: #fff; outline: none; }
                    .submit { padding: 13px; border: none; border-radius: 10px; font-weight: 700; color: #fff; cursor: pointer; background: linear-gradient(135deg, #0284c7, #7c3aed); }
                    @keyframes pulse { 0%, 100% { opacity: 1; } 50% { opacity: 0.4; } }
                    @keyframes fadeUp { from { opacity: 0; transform: translateY(15px); } to { opacity: 1; transform: translateY(0); } }
                </style>
            </head>
            <body>
                <canvas id="c"></canvas>
                <nav><div class="logo">⚡ AI RESEARCH LAB</div><div class="pill">● Neural Engine Active (<span id="cnt">3</span>)</div></nav>
                <header>
                    <h1>Khám Phá Biên Giới Trí Tuệ Nhân Tạo</h1>
                    <p>Cổng thông tin công bố nghiên cứu khoa học về LLM, Thị giác Máy tính và AI Y tế.</p>
                    <input class="search" id="q" placeholder="🔍 Tìm tên đề tài, tác giả..." onkeyup="render()">
                </header>
                <div class="container">
                    <div class="filters">
                        <button class="btn active" onclick="setTab('ALL', this)">Tất cả</button>
                        <button class="btn" onclick="setTab('LLM', this)">Mô hình Ngôn ngữ (LLM)</button>
                        <button class="btn" onclick="setTab('CV', this)">Thị giác Máy tính</button>
                        <button class="btn" onclick="setTab('MedAI', this)">AI trong Y tế</button>
                    </div>
                    <div class="grid" id="list"></div>
                    <div class="form-box">
                        <h2 style="color:#c084fc">🚀 Đăng Tải Công Trình Nghiên Cứu Mới</h2>
                        <input id="t" placeholder="Tiêu đề bài báo khoa học">
                        <input id="a" placeholder="Nhóm tác giả">
                        <select id="tp"><option value="LLM">Mô hình Ngôn ngữ (LLM)</option><option value="CV">Thị giác Máy tính</option><option value="MedAI">AI trong Y tế</option></select>
                        <textarea id="s" rows="3" placeholder="Tóm tắt nghiên cứu..."></textarea>
                        <button class="submit" onclick="add()">✨ Xuất Bản Lên Hệ Thống</button>
                    </div>
                </div>
                <script>
                    const c = document.getElementById('c'), ctx = c.getContext('2d');
                    let pts = [], m = {x: null, y: null}, tab = 'ALL';
                    const resize = () => { c.width = innerWidth; c.height = innerHeight; };
                    onresize = resize; onmousemove = e => { m.x = e.x; m.y = e.y; }; resize();
                    for(let i=0; i<70; i++) pts.push({x:Math.random()*c.width, y:Math.random()*c.height, vx:(Math.random()-.5)*.7, vy:(Math.random()-.5)*.7});
                    (function loop(){
                        ctx.clearRect(0,0,c.width,c.height);
                        pts.forEach((p,i)=>{
                            p.x+=p.vx; p.y+=p.vy;
                            if(p.x<0||p.x>c.width) p.vx*=-1; if(p.y<0||p.y>c.height) p.vy*=-1;
                            ctx.beginPath(); ctx.arc(p.x,p.y,2,0,7); ctx.fillStyle='#38bdf8'; ctx.fill();
                            for(let j=i+1; j<pts.length; j++){
                                let d = Math.hypot(p.x-pts[j].x, p.y-pts[j].y);
                                if(d<125){ ctx.beginPath(); ctx.strokeStyle=`rgba(56,189,248,${1-d/125})`; ctx.lineWidth=.6; ctx.moveTo(p.x,p.y); ctx.lineTo(pts[j].x,pts[j].y); ctx.stroke(); }
                            }
                            if(m.x){ let md=Math.hypot(p.x-m.x, p.y-m.y); if(md<150){ ctx.beginPath(); ctx.strokeStyle=`rgba(192,132,252,${1-md/150})`; ctx.moveTo(p.x,p.y); ctx.lineTo(m.x,m.y); ctx.stroke(); } }
                        });
                        requestAnimationFrame(loop);
                    })();

                    const db = [
                        {t:"Tối ưu hóa LLM tiếng Việt trên thiết bị biên", a:"TS. Trần Minh Quân, Nguyễn Thành Nhân", tp:"LLM", y:"2026", s:"Lượng tử hóa 4-bit giảm 65% bộ nhớ, giữ 97% độ chính xác."},
                        {t:"Nhận diện sớm tổn thương võng mạc bằng Vision Transformer", a:"Lê Thu Hà, Phạm Hoàng Nam", tp:"MedAI", y:"2026", s:"Huấn luyện trên 50.000 ảnh đáy mắt đạt độ nhạy 96.4%."},
                        {t:"Giám sát giao thông thông minh thời gian thực", a:"Đặng Quốc Bảo, Vũ Thị Lan", tp:"CV", y:"2025", s:"Cải tiến YOLOv11 dự đoán ùn tắc tại các nút giao đô thị."}
                    ];
                    function setTab(v, el){ tab=v; document.querySelectorAll('.btn').forEach(b=>b.classList.remove('active')); el.classList.add('active'); render(); }
                    function render(){
                        const k = document.getElementById('q').value.toLowerCase();
                        document.getElementById('cnt').innerText = db.length;
                        document.getElementById('list').innerHTML = db.filter(x=>(tab==='ALL'||x.tp===tab)&&(x.t.toLowerCase().includes(k)||x.a.toLowerCase().includes(k)))
                            .map(x=>`<div class="card"><span class="tag">${x.tp} • ${x.y}</span><h3>${x.t}</h3><div class="meta">👤 ${x.a}</div><p>${x.s}</p></div>`).join('');
                    }
                    function add(){
        		const t=document.getElementById('t').value.trim(), a=document.getElementById('a').value.trim(), tp=document.getElementById('tp').value, s=document.getElementById('s').value.trim();
        		if(!t||!a||!s) return alert('Nhập đủ thông tin!');
        		db.unshift({t,a,tp,y:"2026",s});
        		['t','a','s'].forEach(id=>document.getElementById(id).value=''); render();
        		}
        		render();



        		""";
        		server.createContext("/", ex -> {
        		byte[] b = html.getBytes(StandardCharsets.UTF_8);
        		ex.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        		ex.sendResponseHeaders(200, b.length);
        		try (OutputStream os = ex.getResponseBody()) { os.write(b); }
        		});
        		server.start();
        		String url = "http://localhost:" + port;
        		System.out.println("Web AI đang chạy tại: " + url);
        		if (Desktop.isDesktopSupported()) Desktop.getDesktop().browse(new URI(url));
        		}
        		}