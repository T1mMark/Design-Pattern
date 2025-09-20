package uz.booker.abstract_factory;

public class WindowsButton implements Button{
    @Override
    public void paint() {
        System.out.println("Drawing button for windows");
    }
}
