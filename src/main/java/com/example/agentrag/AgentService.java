package com.example.agentrag;

import dev.langchain4j.model.ollama.OllamaChatModel;
import org.springframework.stereotype.Service;

@Service
public class AgentService {

  private final OllamaChatModel chatModel;

  public AgentService(OllamaChatModel chatModel) {
    this.chatModel = chatModel;
  }

  public String askAgent(String question) {
    return chatModel.chat(question);
  }
}
