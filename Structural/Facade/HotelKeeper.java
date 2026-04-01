
// Facade interface used by client code.
public interface HotelKeeper {
    // Provides only vegetarian menu.
    VegMenu getVegMenu();

    // Provides only non-vegetarian menu.
    NonVegMenu getNonVegMenu();

    // Provides combined menu.
    Both getVegNonMenu();
}
