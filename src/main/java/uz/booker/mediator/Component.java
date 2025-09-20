package uz.booker.mediator;

public class Component {
    protected Mediator mediator;

    public Component(Mediator mediator) {
        this.mediator = mediator;
    }

    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
    }

    public void click() {
        mediator.notify(this, "click");
    }

    public void keyPress() {
        mediator.notify(this, "keyPress");
    }
}
