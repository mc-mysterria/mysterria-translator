package net.mysterria.translator.domain.chat.service;

import com.google.gson.Gson;
import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.slf4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** One JSON line per nearby message in {@code chat-log/<yyyy-mm-dd>.jsonl} (UTC). */
@RequiredArgsConstructor
public class ChatLog {

    private static final Gson GSON = new Gson();

    private final Path folder;
    private final Logger logger;
    private final ExecutorService writer = Executors.newSingleThreadExecutor(task -> new Thread(task, "MysterriaTranslator chat log"));

    /** @param identity the name the others saw, when it was not the player's own */
    public void nearby(Player sender, String identity, String text) {
        long now = System.currentTimeMillis();
        Location at = sender.getLocation();
        Map<String, Object> line = new LinkedHashMap<>();
        line.put("t", now);
        line.put("p", sender.getUniqueId());
        line.put("name", sender.getName());
        line.put("as", identity);
        line.put("text", text);
        line.put("world", at.getWorld().getName());
        line.put("x", at.getBlockX());
        line.put("y", at.getBlockY());
        line.put("z", at.getBlockZ());
        LocalDate day = Instant.ofEpochMilli(now).atZone(ZoneOffset.UTC).toLocalDate();
        writer.execute(() -> {
            try {
                Files.createDirectories(folder);
                Files.writeString(folder.resolve(day + ".jsonl"), GSON.toJson(line) + "\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            } catch (IOException e) {
                logger.error("Could not write the chat log", e);
            }
        });
    }

    public void close() {
        writer.close();
    }
}
