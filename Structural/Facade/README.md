# Facade Pattern Example

This folder demonstrates a hotel menu ordering scenario using the Facade design pattern.

- `Hotel` is the common interface for restaurant subsystems.
- `VegRestaurant`, `NonVegRestaurant`, and `VegNonBothRestaurant` are subsystem classes.
- `HotelKeeper` is the facade interface.
- `HotelKeeperImplementation` hides subsystem complexity from the client.
- `Client` is the example scenario where a customer requests menus through the facade.

## Run

Compile and run from the project root:

```bash
javac Structural/Facade/*.java
java Structural.Facade.Client
```
