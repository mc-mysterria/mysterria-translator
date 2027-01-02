package it.pino.zelchat.core.render;

import it.pino.zelchat.api.message.ChatMessage;

/** Compile-only signature, see ZelChatPlatform. */
public abstract class RenderFactory {

    public abstract void parseAndRegisterRenders(ChatMessage message);
}
