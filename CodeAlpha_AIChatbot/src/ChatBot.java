import java.util.*;

public class ChatBot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, String> responses = new HashMap<>();
        responses.put("hi", "Hello! How can I help you?");
        responses.put("how are you", "I'm doing great! Thanks for asking.");
        responses.put("bye", "Goodbye! Have a nice day.");
        responses.put("your name", "I'm CodeAlpha Assistant.");

        System.out.println("🤖 ChatBot: Hello! Type 'bye' to exit.");
        while (true) {
            System.out.print("You: ");
            String input = sc.nextLine().toLowerCase();
            if (responses.containsKey(input)) {
                System.out.println("Bot: " + responses.get(input));
                if (input.equals("bye")) break;
            } else {
                System.out.println("Bot: Sorry, I don't understand that.");
            }
        }
    }
}
