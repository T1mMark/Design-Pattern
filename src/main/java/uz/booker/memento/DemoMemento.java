package uz.booker.memento;

public class DemoMemento {
    public static void main(String[] args) {
        Game game = new Game();
        GameHistory history = new GameHistory();

        // Играем и сохраняем состояния
        game.play(1, 100);  // уровень 1, здоровье 100
        history.saveState(game.save());

        game.play(2, 80);   // уровень 2, здоровье 80
        history.saveState(game.save());

        game.play(3, 50);   // уровень 3, здоровье 50
        history.saveState(game.save());

        // Откат к предыдущему сохранённому состоянию
        game.load(history.restoreState(1));  // Вернуться на уровень 2, здоровье 80

        // Откат к начальному состоянию
        game.load(history.restoreState(0));  // Вернуться на уровень 1, здоровье 100
    }
}
