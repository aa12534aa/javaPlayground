package introduction;


import org.apache.log4j.Logger;

public class HelloWorld {

    private static final Logger log = Logger.getLogger(HelloWorld.class);

    public static void main(String [ ] args) {
        System.out.println("Hello! Witaj!");
        log.info("message aha");
    }
}