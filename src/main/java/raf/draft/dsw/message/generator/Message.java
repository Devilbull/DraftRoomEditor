package raf.draft.dsw.message.generator;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class Message {
    private String message;
    private String type;

    public Message(String message, String type) {
        this.message = message;
        this.type = type;
    }
}
