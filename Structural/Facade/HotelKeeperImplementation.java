
// Facade implementation that coordinates subsystem restaurants.
public class HotelKeeperImplementation implements HotelKeeper {

    @Override
    public VegMenu getVegMenu() {
        VegRestaurant vegRestaurant = new VegRestaurant();
        return (VegMenu) vegRestaurant.getMenus();
    }

    @Override
    public NonVegMenu getNonVegMenu() {
        NonVegRestaurant nonVegRestaurant = new NonVegRestaurant();
        return (NonVegMenu) nonVegRestaurant.getMenus();
    }

    @Override
    public Both getVegNonMenu() {
        VegNonBothRestaurant bothRestaurant = new VegNonBothRestaurant();
        return (Both) bothRestaurant.getMenus();
    }
}
