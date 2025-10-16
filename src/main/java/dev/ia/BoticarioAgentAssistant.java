package dev.ia;

import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface BoticarioAgentAssistant {

	String chat(String message);
}
