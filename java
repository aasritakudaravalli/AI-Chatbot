import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class AIChatBot extends JFrame implements ActionListener {

    // GUI Components
    JTextArea chatArea;
    JTextField inputField;
    JButton sendButton;

    // FAQ Knowledge Base
    HashMap<String, String> faqDatabase = new HashMap<>();

    // Constructor
    public AIChatBot() {

        // Frame Settings
        setTitle("AI ChatBot");
        setSize(500, 600);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Chat Area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Input Panel
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 16));

        sendButton = new JButton("Send");
        sendButton.addActionListener(this);

        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        // Add Components
        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        // Train Bot with FAQs
        trainBot();

        // Welcome Message
        chatArea.append("Bot: Hello! I am your AI ChatBot.\n");
        chatArea.append("Bot: Ask me anything.\n\n");

        setVisible(true);
    }

    // Train Bot with Frequently Asked Questions
    public void trainBot() {

        faqDatabase.put("hello", "Hello! How can I help you?");
        faqDatabase.put("hi", "Hi! Nice to meet you.");
        faqDatabase.put("how are you", "I am functioning perfectly!");
        faqDatabase.put("your name", "I am an AI ChatBot created in Java.");
        faqDatabase.put("what is java", "Java is a popular object-oriented programming language.");
        faqDatabase.put("what is ai", "Artificial Intelligence enables machines to simulate human intelligence.");
        faqDatabase.put("book hotel", "You can book a hotel room using the reservation system.");
        faqDatabase.put("room price", "Room prices depend on room category.");
        faqDatabase.put("bye", "Goodbye! Have a great day.");
    }

    // NLP Processing
    public String processInput(String input) {

        // Convert to lowercase
        input = input.toLowerCase();

        // Remove punctuation
        input = input.replaceAll("[^a-zA-Z0-9 ]", "");

        return input;
    }

    // Machine Learning / Rule-Based Logic
    public String getResponse(String userInput) {

        String processedInput = processInput(userInput);

        // FAQ Matching
        for (String question : faqDatabase.keySet()) {

            if (processedInput.contains(question)) {
                return faqDatabase.get(question);
            }
        }

        // Rule-Based NLP Responses
        if (processedInput.contains("time")) {
            return "Sorry, I cannot display time currently.";
        }

        if (processedInput.contains("help")) {
            return "I can answer questions about Java, AI, hotels, and bookings.";
        }

        if (processedInput.contains("thank")) {
            return "You're welcome!";
        }

        // Default Response
        return "Sorry, I didn't understand that.";
    }

    // Button Click Event
    @Override
    public void actionPerformed(ActionEvent e) {

        String userText = inputField.getText();

        if (!userText.isEmpty()) {

            // Display User Message
            chatArea.append("You: " + userText + "\n");

            // Generate Bot Response
            String botResponse = getResponse(userText);

            // Display Bot Response
            chatArea.append("Bot: " + botResponse + "\n\n");

            // Clear Input Field
            inputField.setText("");
        }
    }

    // Main Method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {
                new AIChatBot();
            }
        });
    }
}
