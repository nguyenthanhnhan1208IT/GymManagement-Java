package nguyenthanhnhanGiT2.entity;

import java.sql.Date;

public class Registration {

    private int registrationId;
    private int memberId;
    private int packageId;
    private Date startDate;
    private Date endDate;

    private String memberName;
    private String packageName;

    public Registration() {
    }

    public Registration(int registrationId, int memberId, int packageId,
                        Date startDate, Date endDate,
                        String memberName, String packageName) {
        this.registrationId = registrationId;
        this.memberId = memberId;
        this.packageId = packageId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.memberName = memberName;
        this.packageName = packageName;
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

    public int getPackageId() {
        return packageId;
    }

    public void setPackageId(int packageId) {
        this.packageId = packageId;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }
}