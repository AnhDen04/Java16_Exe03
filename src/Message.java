import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Message {
    //1. Fields
    private String sender;
    private String content;
    private LocalDateTime timestamp;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    //2. Constructors
    public Message(String sender, String content) {
        this.sender = sender;
        this.content = content;
        this.timestamp = LocalDateTime.now(); //Tự động gán timestamp hiện tại
    }

    //3. Methods
    //3.1. Getter
    public String getSender() {
        return sender;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    //3.2. toString
    @Override
    public String toString() {
        return String.format("[%s] %s: %s",
                timestamp.format(FORMATTER), sender, content);
    }
}