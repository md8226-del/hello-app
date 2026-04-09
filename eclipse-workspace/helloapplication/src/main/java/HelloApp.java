public class BannerApp {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            StringBuilder names = new StringBuilder("Hello, ");
            
            for (String name : args) {
                names.append(name).append(", ");
            }
            
            String finalGreeting = names.substring(0, names.length() - 2);
            
            System.out.println(finalGreeting + "!");
        }
    }
}