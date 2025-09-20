package uz.booker.mediator;

public class TextBox extends Component{
    private String text = "";

    public TextBox(Mediator mediator) {
        super(mediator);
    }

    public void setText(String text) {
        this.text = text;
        System.out.println("Текст установлен: " + text);
    }

    public String getText() {
        return text;
    }

    public void clear() {
        text = "";
        System.out.println("Текст очищен.");
    }
}
