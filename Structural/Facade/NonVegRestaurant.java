
// Subsystem class responsible for non-vegetarian menu preparation.
public class NonVegRestaurant implements Hotel {
    @Override
    public Menus getMenus() {
        return new NonVegMenu();
    }
}
