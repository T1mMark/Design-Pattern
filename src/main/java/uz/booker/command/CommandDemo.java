package uz.booker.command;

public class CommandDemo {
    public static void main(String[] args) {
        Light light = new Light();

        Command turnOn = new TurnOnLightCommand(light);
        Command turnOff = new TurnOffLightCommand(light);

        RemoteControl remote = new RemoteControl();

        // Включение лампы
        remote.setCommand(turnOn);
        remote.pressButton();

        // Выключение лампы
        remote.setCommand(turnOff);
        remote.pressButton();
    }
}
