
// Example scenario: customer asks a hotel keeper for different menus.
public class Client {
    public static void main(String[] args) {
        HotelKeeper keeper = new HotelKeeperImplementation();

        VegMenu vegMenu = keeper.getVegMenu();
        NonVegMenu nonVegMenu = keeper.getNonVegMenu();
        Both bothMenu = keeper.getVegNonMenu();

        System.out.println("Customer receives: " + vegMenu);
        System.out.println("Customer receives: " + nonVegMenu);
        System.out.println("Customer receives: " + bothMenu);
    }
}
