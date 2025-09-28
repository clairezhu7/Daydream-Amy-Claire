public class Player {
    private int money;
    
    public Player() {
        money = 1000;
    }
    
    public void updateMoney(int update) {
        money += update;
    }
    
    public int getAmount() {
        return money;
    }
}