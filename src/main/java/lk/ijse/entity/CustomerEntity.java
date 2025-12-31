package lk.ijse.entity;

public class CustomerEntity {
    private String customerId;
    private String name;
    private String nicPassport;
    private String contactNo;
    private String email;
    private String address;
    private int membershipLevelId;
    private String status;

    public CustomerEntity() {
    }

    public CustomerEntity(String customerId, String name, String nicPassport, String contactNo,
            String email, String address, int membershipLevelId, String status) {
        this.customerId = customerId;
        this.name = name;
        this.nicPassport = nicPassport;
        this.contactNo = contactNo;
        this.email = email;
        this.address = address;
        this.membershipLevelId = membershipLevelId;
        this.status = status;
    }

    // Getters and Setters
    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNicPassport() {
        return nicPassport;
    }

    public void setNicPassport(String nicPassport) {
        this.nicPassport = nicPassport;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getMembershipLevelId() {
        return membershipLevelId;
    }

    public void setMembershipLevelId(int membershipLevelId) {
        this.membershipLevelId = membershipLevelId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return name + " (" + customerId + ")";
    }
}