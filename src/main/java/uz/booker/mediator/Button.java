package uz.booker.mediator;

public class Button extends Component{
    private boolean isEnabled = true;

    public Button(Mediator mediator) {
        super(mediator);
    }

    public void setEnabled(boolean enabled) {
        isEnabled = enabled;
        System.out.println("Кнопка " + (enabled ? "включена" : "выключена"));
    }

    public boolean isEnabled() {
        return isEnabled;
    }
}
