package uz.booker.proxy;

public class RealSecretDataAccess implements SecretDataAccess{
    @Override
    public void provideAccess() {
        System.out.println("Доступ к секретным данным предоставлен.");
    }
}
