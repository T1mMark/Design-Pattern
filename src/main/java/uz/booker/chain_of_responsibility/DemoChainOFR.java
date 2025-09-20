package uz.booker.chain_of_responsibility;

public class DemoChainOFR {
    private static Logger getChainOfLoggers() {
        Logger errorLogger = new ErrorLogger(Logger.ERROR);
        Logger debugLogger = new DebugLogger(Logger.DEBUG);
        Logger infoLogger = new InfoLogger(Logger.INFO);

        // Устанавливаем цепочку: INFO -> DEBUG -> ERROR
        infoLogger.setNextLogger(debugLogger);
        debugLogger.setNextLogger(errorLogger);

        return infoLogger;
    }

    public static void main(String[] args) {
        Logger loggerChain = getChainOfLoggers();

        // Логирование сообщений разного уровня
        loggerChain.logMessage(Logger.INFO, "Это информационное сообщение.");
        System.out.println();
        loggerChain.logMessage(Logger.DEBUG, "Это сообщение для отладки.");
        System.out.println();
        loggerChain.logMessage(Logger.ERROR, "Это сообщение об ошибке.");
    }
}
