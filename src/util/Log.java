package util;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

/**
 * 
 */
public final class Log {

    private static final Log SINGLETON = new Log();
    private static final boolean CN = true;

    private Log() {

    }

    /**
     * @return the instance of Log
     */
    public static Log getLog() {
        return SINGLETON;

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

            final PrintWriter write = new PrintWriter(new FileWriter(log, true));
            write.println(text);
            write.close();

        } catch (IOException e) {
            System.err.println(e);
        }
    }

    /**
     * @param elem
     *            Exception's stack trace
     */
    public void write(final StackTraceElement[] elem) {
        final File log = new File("log.txt");

        try {

            if (!log.exists()) {
                log.createNewFile();
            }

            final PrintWriter write = new PrintWriter(new FileWriter(log, true));
            for (StackTraceElement elem2 : elem) {
                write.println(elem2.toString());
            }
            write.close();

        } catch (IOException e) {
            System.err.println(e);
        }
    }
}
