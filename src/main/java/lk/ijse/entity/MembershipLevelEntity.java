package lk.ijse.entity;

public class MembershipLevelEntity {
    private String levelId;
    private String levelName;
    private double discountRate;

    public MembershipLevelEntity() {
    }

    public MembershipLevelEntity(String levelId, String levelName, double discountRate) {
        this.levelId = levelId;
        this.levelName = levelName;
        this.discountRate = discountRate;
    }

    public String getLevelId() {
        return levelId;
    }

    public void setLevelId(String levelId) {
        this.levelId = levelId;
    }

    public String getLevelName() {
        return levelName;
    }

    public void setLevelName(String levelName) {
        this.levelName = levelName;
    }

    public double getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(double discountRate) {
        this.discountRate = discountRate;
    }

    @Override
    public String toString() {
        return "MembershipLevelEntity{" +
                "levelId='" + levelId + '\'' +
                ", levelName='" + levelName + '\'' +
                ", discountRate=" + discountRate +
                '}';
    }
}
