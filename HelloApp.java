/**
 * @author hemantsudeep
 * @version 2.0
 */
public class HelloApp {
    public static void main(String[] args) {
        
        
        if (args.length > 0) {
            String name = args[0];
            
            System.out.println("Hello " + name);
        } else {
            String defaultName = "World";
            System.out.println("Hello " + defaultName);
        }
        
    }
}

