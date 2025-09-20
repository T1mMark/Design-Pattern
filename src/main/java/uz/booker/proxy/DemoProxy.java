package uz.booker.proxy;

public class DemoProxy {
    public static void main(String[] args) {
        SecretDataAccess accessForAdmin = new SecretDataProxy("ADMIN");
        accessForAdmin.provideAccess(); // Доступ будет предоставлен

        SecretDataAccess accessForUser = new SecretDataProxy("USER");
        accessForUser.provideAccess(); // Доступ будет запрещен
    }
}
