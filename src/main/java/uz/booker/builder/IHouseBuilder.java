package uz.booker.builder;

public interface IHouseBuilder {

    IHouseBuilder buildFoundation(String foundation);
    IHouseBuilder buildStructure(String structure);
    IHouseBuilder buildRoof(String roof);
    IHouseBuilder buildRooms(int rooms);
    House build();

}
