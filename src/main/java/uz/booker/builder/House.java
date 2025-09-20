package uz.booker.builder;

public class House {
    private String foundation;
    private String structure;
    private String roof;
    private int rooms;

    private House(String foundation, String structure, String roof, int rooms) {
        this.foundation = foundation;
        this.structure = structure;
        this.roof = roof;
        this.rooms = rooms;
    }

    public void showHouseDetails() {
        System.out.println("Фундамент: " + foundation);
        System.out.println("Конструкция: " + structure);
        System.out.println("Крыша: " + roof);
        System.out.println("Количество комнат: " + rooms);
    }

    public static class HouseBuilder implements IHouseBuilder{

        private String foundation;
        private String structure;
        private String roof;
        private int rooms;

        @Override
        public IHouseBuilder buildFoundation(String foundation) {
            this.foundation = foundation;
            return this;
        }

        @Override
        public IHouseBuilder buildStructure(String structure) {
            this.structure = structure;
            return this;
        }

        @Override
        public IHouseBuilder buildRoof(String roof) {
            this.roof = roof;
            return this;
        }

        @Override
        public IHouseBuilder buildRooms(int rooms) {
            this.rooms = rooms;
            return this;
        }

        @Override
        public House build() {
            return new House(foundation, structure, roof, rooms);
        }
    }

}
