


package nguyenthanhnhanGiT2.entity;

import java.sql.Date;

public class Member {

    // 1. Attributes - Thuộc tính
    private int memberId;
    private String fullName;
    private String phone;
    private String email;
    private String gender;
    private Date joinDate;

    // 2. Constructor mặc định
    public Member() {
    }

    // 3. Constructor đầy đủ tham số
    public Member(int memberId, String fullName,
            String phone, String email,
            String gender, Date joinDate) {

        this.memberId = memberId;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.joinDate = joinDate;
    }

    // 4. Getter và Setter
    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Date getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(Date joinDate) {
        this.joinDate = joinDate;
    }
}


