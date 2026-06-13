public class VIPUser extends  User{
    private int bonusPoints;

    public VIPUser(long id, String fullName, int age, String email, int bonusPoints) {
        super(id, fullName, age, email);
        this.bonusPoints = bonusPoints;
    }


    public int getBonusPoints() {
        return bonusPoints;
    }

    public void setBonusPoints(int bonusPoints) {
        this.bonusPoints = bonusPoints;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Бонусные баллы: " + bonusPoints);

    }

    public void printInfo() {
    }
}
