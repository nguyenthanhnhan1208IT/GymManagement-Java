

package nguyenthanhnhanGiT2;


import jakarta.persistence.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// ============================================================================
// 1. APPLICATION ENTRY POINT
// ============================================================================
@SpringBootApplication
public class WebsiteApplication {
    public static void main(String[] args) {
        SpringApplication.run(WebsiteApplication.class, args);
    }
}

// ============================================================================
// 2. ENTITIES (DATABASE MODELS)
// ============================================================================
@Entity
@Table(name = "services")
class ServiceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    public ServiceEntity() {}
    public ServiceEntity(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

@Entity
@Table(name = "contacts")
class ContactEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, length = 150)
    private String email;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public ContactEntity() {}
    public ContactEntity(String fullName, String email, String message) {
        this.fullName = fullName;
        this.email = email;
        this.message = message;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}

// ============================================================================
// 3. REPOSITORIES (DATABASE ACCESS)
// ============================================================================
@Repository
interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {}

@Repository
interface ContactRepository extends JpaRepository<ContactEntity, Long> {}

// ============================================================================
// 4. CONTROLLERS (ROUTING & BUSINESS LOGIC)
// ============================================================================
@Controller
class HomeController {

    @Autowired
    private ServiceRepository serviceRepository;

    @GetMapping("/")
    public String home(Model model) {
        Map<String, Object> company = new HashMap<>();
        company.put("name", "Công Ty Công Nghệ VKU Tech");
        company.put("slogan", "Tiên phong Công nghệ - Kiến tạo Tương lai");
        company.put("description", "Chúng tôi cung cấp các giải pháp phần mềm tối ưu, tích hợp AI và chuyển đổi số cho doanh nghiệp toàn cầu.");

        Map<String, String> contact = new HashMap<>();
        contact.put("address", "Đường Trần Đại Nghĩa, Ngũ Hành Sơn, Đà Nẵng");
        contact.put("email", "contact@vkutech.vn");
        contact.put("phone", "0236.xxx.xxxx");
        company.put("contact", contact);

        model.addAttribute("company", company);

        List<ServiceEntity> servicesFromDb = serviceRepository.findAll();
        if (servicesFromDb.isEmpty()) {
            serviceRepository.save(new ServiceEntity("Phát triển Phần mềm chuyên nghiệp", "Xây dựng hệ thống Web, Mobile App theo yêu cầu riêng biệt của doanh nghiệp."));
            serviceRepository.save(new ServiceEntity("Tích hợp AI & Big Data", "Ứng dụng các mô hình học máy thông minh giúp tối ưu quy trình và phân tích dữ liệu chuyên sâu."));
            serviceRepository.save(new ServiceEntity("Giải pháp Điện toán đám mây", "Tư vấn, triển khai và vận hành hạ tầng trên nền tảng AWS, Google Cloud."));
            servicesFromDb = serviceRepository.findAll();
        }

        model.addAttribute("dbServices", servicesFromDb);
        return "index";
    }
}

@Controller
class ContactController {

    @Autowired
    private ContactRepository contactRepository;

    @PostMapping("/submit-contact")
    public String submitContact(
            @RequestParam("fullName") String fullName,
            @RequestParam("email") String email,
            @RequestParam("message") String message,
            RedirectAttributes redirectAttributes) {

        ContactEntity contact = new ContactEntity(fullName, email, message);
        contactRepository.save(contact);

        redirectAttributes.addFlashAttribute("successMessage", "Gửi yêu cầu tư vấn thành công! Chúng tôi sẽ liên hệ lại sớm.");
        return "redirect:/";
    }
}
