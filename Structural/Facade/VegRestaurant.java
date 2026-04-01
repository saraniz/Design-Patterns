
// Subsystem class responsible for vegetarian menu preparation.
public class VegRestaurant implements Hotel {
    @Override
    public Menus getMenus() {
        return new VegMenu();
    }
}
