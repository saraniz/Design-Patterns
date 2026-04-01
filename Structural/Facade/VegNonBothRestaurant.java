
// Subsystem class responsible for a combined menu.
public class VegNonBothRestaurant implements Hotel {
    @Override
    public Menus getMenus() {
        return new Both();
    }
}
