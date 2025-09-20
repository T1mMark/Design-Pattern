package uz.booker.mediator;

public class LoginDialog implements Mediator{
    private TextBox usernameField;
    private TextBox passwordField;
    private Button loginButton;

    public LoginDialog() {
        usernameField = new TextBox(this);
        passwordField = new TextBox(this);
        loginButton = new Button(this);
    }

    public void setUsername(String username) {
        usernameField.setText(username);
    }

    public void setPassword(String password) {
        passwordField.setText(password);
    }

    public void attemptLogin() {
        if (!usernameField.getText().isEmpty() && !passwordField.getText().isEmpty()) {
            System.out.println("Попытка входа...");
        } else {
            System.out.println("Заполните все поля.");
        }
    }

    @Override
    public void notify(Component sender, String event) {
        if (event.equals("click")) {
            if (sender == loginButton) {
                attemptLogin();
            }
        } else if (event.equals("keyPress")) {
            if (!usernameField.getText().isEmpty() && !passwordField.getText().isEmpty()) {
                loginButton.setEnabled(true);
            } else {
                loginButton.setEnabled(false);
            }
        }
    }

    public void simulateUserInteraction() {
        System.out.println("Пользователь вводит имя пользователя.");
        usernameField.setText("user123");
        usernameField.keyPress();

        System.out.println("Пользователь вводит пароль.");
        passwordField.setText("password");
        passwordField.keyPress();

        System.out.println("Пользователь нажимает кнопку Войти.");
        loginButton.click();
    }

}
