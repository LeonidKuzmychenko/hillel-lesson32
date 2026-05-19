package lk.tech;


import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MainJUL {

    private static final Logger logger = Logger.getLogger(MainJUL.class.getName());

    public static void main(String[] args) throws IOException {
        logger.setLevel(Level.ALL);

        FileHandler handler = new FileHandler("file.log");
        handler.setLevel(Level.ALL);

        logger.setUseParentHandlers(false);
        logger.addHandler(handler);

        logger.severe("SEVERE: критична помилка");
        logger.warning("WARNING: попередження");
        logger.info("INFO: інформаційне повідомлення");
        logger.config("CONFIG: конфігураційне повідомлення");
        logger.fine("FINE: детальне debug-повідомлення");
        logger.finer("FINER: ще детальніше debug-повідомлення");
        logger.finest("FINEST: максимально детальне trace-повідомлення");

    }
}