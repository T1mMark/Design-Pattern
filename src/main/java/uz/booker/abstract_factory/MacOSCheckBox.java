package uz.booker.abstract_factory;

public class MacOSCheckBox implements CheckBox{
    @Override
    public void paint() {
        System.out.println("Drawing flag for MacOS");
    }
}
