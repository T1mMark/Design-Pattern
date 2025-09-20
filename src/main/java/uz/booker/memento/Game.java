package uz.booker.memento;

public class Game {
    private int level;
    private int health;

    public void play(int level, int health) {
        this.level = level;
        this.health = health;
        System.out.println("Играем на уровне " + level + ", здоровье: " + health);
    }

    public GameMemento save() {
        System.out.println("Сохранение состояния: уровень " + level + ", здоровье: " + health);
        return new GameMemento(level, health);
    }

    public void load(GameMemento memento) {
        this.level = memento.getLevel();
        this.health = memento.getHealth();
        System.out.println("Загружено состояние: уровень " + level + ", здоровье: " + health);
    }
}
