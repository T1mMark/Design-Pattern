package uz.booker.proxy;

public class SecretDataProxy implements SecretDataAccess{
    private RealSecretDataAccess realSecretDataAccess;
    private String userRole;

    public SecretDataProxy(String userRole) {
        this.userRole = userRole;
        this.realSecretDataAccess = new RealSecretDataAccess();
    }

    @Override
    public void provideAccess() {
        if ("ADMIN".equals(userRole)) {
            realSecretDataAccess.provideAccess();
        } else {
            System.out.println("Доступ запрещен. Недостаточно прав.");
        }
    }
}
