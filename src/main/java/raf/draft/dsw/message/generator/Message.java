package raf.draft.dsw.message.generator;


import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.message.ErrorType;

@Getter
@Setter

public class Message {
    private String message;
    private ErrorType type;

    public Message(String message, ErrorType type) {
        this.message = message;
        this.type = type;
    }
}
