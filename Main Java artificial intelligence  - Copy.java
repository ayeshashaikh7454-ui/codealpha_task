
import java.util.HashMap;
import java.util.Scanner;

public class Main {

    static HashMap<String, String> responses = new HashMap<>();

    public static void trainBot() {
        responses.put("hi", "Hello!");
        responses.put("hello", "Hi there!");
        responses.put("how are you", "I am fine. How can I help you?");
        responses.put("what is ai", "Artificial Intelligence is the ability of machines to learn and think.");
        responses.put("what is java", "Java is an object oriented programming language.");
        responses.put("bye", "Goodbye. Have a nice day.");
    }

    public static String getResponse(String input) {
        input = input.toLowerCase().trim();

        for (String key : responses.keySet()) {
            if (input.contains(key)) {
                return responses.get(key);
            }
        }
        return "Sorry, I do not understand your question.";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        trainBot();

        System.out.println("AI Chatbot Started (type 'bye' to exit)");

        while (true) {
            System.out.print("You: ");
            String userInput = sc.nextLine();
            String reply = getResponse(userInput);
            System.out.println("Bot: " + reply);

            if (userInput.equalsIgnoreCase("bye")) {
                break;
            }
        }
        sc.close();
    }
}
