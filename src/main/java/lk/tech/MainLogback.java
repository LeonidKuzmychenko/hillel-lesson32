package lk.tech;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainLogback {

    private static final Logger log = LoggerFactory.getLogger(MainLogback.class);

    public static void main(String[] args) {
        log.error("ERROR: критична помилка", new RuntimeException("our error"));
        log.warn("WARN: попередження");
        log.info("INFO: інформаційне повідомлення");
        log.debug("DEBUG: детальне debug-повідомлення");
        log.trace("TRACE: максимально детальне trace-повідомлення");
    }
}