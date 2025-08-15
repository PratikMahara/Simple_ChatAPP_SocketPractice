package com.ChatApp.Chatting.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ChatMessage {
    public enum MessageType {
        CHAT, LEAVE, JOIN
    }
    @JsonProperty("type")
    private String MessageType;
    private MessageType type;
    private String content;
    private String sender;

    public MessageType getType() {
        return type;
    }
    public void setType(MessageType type) {
        this.type = type;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public String getSender() {
        return sender;
    }
    public void setSender(String sender) {
        this.sender = sender;
    }
}
