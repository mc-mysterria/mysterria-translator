package it.pino.zelchat.core;

import it.pino.zelchat.api.ZelChatAPI;
import it.pino.zelchat.core.render.RenderFactory;

/** Compile-only signature: ZelChat publishes its API but not its core. Never shipped in the jar. */
public abstract class ZelChatPlatform implements ZelChatAPI {

    public abstract RenderFactory getRenderFactory();
}
