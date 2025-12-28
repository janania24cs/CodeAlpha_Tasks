import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AIChatbot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Chatbot: Hello! I am your Java Assistant. How can I help you today?");
        System.out.println("(Type 'exit' or 'bye' to end the conversation)");

        while (running) {
            System.out.print("You: ");
            String input = scanner.nextLine().toLowerCase().trim();

            if (input.isEmpty()) {
                continue;
            }

            // Decision Logic using keyword matching
            if (input.contains("exit") || input.contains("bye")) {
                System.out.println("Chatbot: Goodbye! It was nice talking to you.");
                running = false;
            } 
            else if (input.contains("hello") || input.contains("hi") || input.contains("hey")) {
                System.out.println("Chatbot: Hi there! How is your day going?");
            } 
            else if (input.contains("your name")) {
                System.out.println("Chatbot: I am the CodeAlpha AI Bot, running on Java.");
            } 
            else if (input.contains("time")) {
                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                System.out.println("Chatbot: The current time is " + now.format(formatter));
            } 
            else if (input.contains("weather")) {
                System.out.println("Chatbot: I'm not connected to a satellite, but it's a great day to write some code!");
            } 
            else if (input.contains("help")) {
                System.out.println("Chatbot: I can tell you the time, my name, or just chat. Try asking 'What time is it?'");
            } 
            else {
                // Fallback response
                System.out.println("Chatbot: That's interesting! I'm still learning, so tell me more about that.");
            }
        }
        scanner.close();
    }
}