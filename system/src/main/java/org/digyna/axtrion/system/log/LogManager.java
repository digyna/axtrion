package org.digyna.axtrion.system.log;

import org.digyna.axtrion.system.config.environment.AppEnvironment;
import org.digyna.axtrion.system.config.properties.AppProperties;
import org.digyna.axtrion.system.config.properties.LoggerProperties;

public class LogManager {
    private static volatile Log instance;

    private LogManager(){}

    public static Log getLogger() {
        if(instance == null ) {
            synchronized (LogManager.class) {
                if(instance == null) {
                    instance = new Log(AppEnvironment.config(LoggerProperties.class), AppEnvironment.config(AppProperties.class).isDebug());
                }
            }
        }

        return instance;
    }

    public static void reset() {
        instance = null;
    }
}
