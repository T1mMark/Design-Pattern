package uz.booker.abstract_factory;

public class WindowsCheckBox implements CheckBox{
    @Override
    public void paint() {
        System.out.println("Drawing flag for Windows");
    }
}
