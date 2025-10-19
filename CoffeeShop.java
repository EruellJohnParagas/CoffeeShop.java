// CoffeeShop.java
public class CoffeeShop {
    public static void main(String[] args) {


        Customer c1 = new Customer("Joseph", 200);
        Customer c2 = new Customer("Peter", 0);
        Customer c3 = new Customer(); 


        c2.addPoints(150);
        c2.addPoints(20);

        c1.redeemReward();
        c2.redeemReward();
        c3.redeemReward();

        c1.displayCustomerInfo();
        c2.displayCustomerInfo();
        c3.displayCustomerInfo();
        Customer.displayTotalCustomers();

        Customer c4 = new Customer("Diane", 50);
        c4.displayCustomerInfo();
        Customer.displayTotalCustomers();


        Customer.getAllowedRewardsRedemption(c1);
        Customer.getAllowedRewardsRedemption(c2);
        Customer.getAllowedRewardsRedemption(c3);
        Customer.getAllowedRewardsRedemption(c4);
    }
}