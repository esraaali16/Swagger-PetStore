package Utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Logs {

    private Logs()
    {
        super();
    }

    public static Logger logger()
    {
        return LogManager.getLogger(Thread.currentThread().getStackTrace()[3].getClassName());
    }

    public static void info(String...message)
    {
        logger().info(String.join("",message));
    }

}
