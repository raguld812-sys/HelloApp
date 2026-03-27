public class HelloAppuc5 {
    public static void main(String[] args) {

        // StringBuilder to build the message
        StringBuilder nameBuilder = new StringBuilder();

        boolean first = true;

        // Loop through command-line arguments
        for (String name : args) {
            if (!first) {
                nameBuilder.append(", ");
            }
            nameBuilder.append(name);
            first = false;
        }

        // If no arguments are provided
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            System.out.println("Hello, " + nameBuilder.toString());
        }
    }
}public class HelloAppuc5 {
}
