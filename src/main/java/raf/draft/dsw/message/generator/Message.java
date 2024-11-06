package raf.draft.dsw.message.generator;


import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.message.ErrorType;

@Getter
@Setter

public class Message {
    private String message;
    private Enum type;

    public Message(String message, Enum type) {
        this.message = message;
        this.type = type;
    }
}
