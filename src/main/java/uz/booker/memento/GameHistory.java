package uz.booker.memento;

import java.util.ArrayList;
import java.util.List;

public class GameHistory {
    private List<GameMemento> savedStates = new ArrayList<>();

    public void saveState(GameMemento memento) {
        savedStates.add(memento);
    }

    public GameMemento restoreState(int index) {
        if (index >= 0 && index < savedStates.size()) {
            return savedStates.get(index);
        }
        return null;
    }
}
