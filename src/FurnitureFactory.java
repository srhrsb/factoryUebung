public class FurnitureFactory {

    public Furniture getFurniture( FurnitureType type){
        switch (type) {
            case Table -> {
                return new Table();
            }
            case Chair -> {
                return new Chair();
            }
            case Cabinet -> {
                return new Cabinet();
            }
            default -> {
                return null;
            }
        }
    }
}
