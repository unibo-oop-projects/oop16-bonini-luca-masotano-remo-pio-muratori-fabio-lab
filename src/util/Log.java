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
    private final File log = new File("log.txt");

    private Log() {

    }

    /**
     * @return the instance of Log
     */
    public static Log getLog() {
        return SINGLETON;

    }

    private void createFile() {
        try {
            if (!log.exists()) {
                log.createNewFile();
            }
        } catch (IOException e) {
            System.err.println(e);
        }
    }

    /**
     * @param text
     *            is what will be written into log file.
     */
    public void write(final String text) {

        createFile();

        try {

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

        createFile();

        try {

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
