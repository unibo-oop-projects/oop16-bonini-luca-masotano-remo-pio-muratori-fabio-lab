package util;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

/**
 * 
 */
public final class Log {

    private Log() {

    }

    private static class LogHandler {
        private static final Log SINGLETON = new Log();
    }

    /**
     * @return the instance of Log
     */
    public static Log getLog() {
        return LogHandler.SINGLETON;
    }

    /**
     * @param text
     *            is what will be written into log file.
     */
    public void write(final String text) {
        final File log = new File("log.txt");

        try {

            if (!log.exists()) {
                log.createNewFile();
            }

            PrintWriter write = new PrintWriter(new FileWriter(log, true));
            write.println(text);
            write.close();

        } catch (IOException e) {
            System.err.println(e);
        }
    }

}
