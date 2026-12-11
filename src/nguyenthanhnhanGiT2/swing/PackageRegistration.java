package nguyenthanhnhanGiT2.swing;

import java.time.LocalDate;

public class PackageRegistration {
    private int registrationId;
    private int memberId;
    private String memberName;
    private int packageId;
    private String packageName;
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalPrice;
    private String status;

    public PackageRegistration() {
    }

    public PackageRegistration(int registrationId, int memberId, String memberName,
                               int packageId, String packageName,
                               LocalDate startDate, LocalDate endDate,
                               double totalPrice, String status) {
        this.registrationId = registrationId;
        this.memberId = memberId;
        this.memberName = memberName;
        this.packageId = packageId;
        this.packageName = packageName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public int getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(int registrationId) {
        this.registrationId = registrationId;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public int getPackageId() {
        return packageId;
    }

    public void setPackageId(int packageId) {
        this.packageId = packageId;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}