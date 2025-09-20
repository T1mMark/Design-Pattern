package uz.booker.abstract_factory;

public class MacOSButton implements Button{
    @Override
    public void paint() {
        System.out.println("Drawing button for MacOS");
    }
}
