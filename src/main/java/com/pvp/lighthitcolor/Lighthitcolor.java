package com.pvp.lighthitcolor;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class Lighthitcolor implements ModInitializer {
	public static final String MOD_ID = "lighthitcolor";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static int hitboxColor = 0xCCFFFFFF;
	public static float hitboxWidth = 1.2F;

	private static final Map<String, Integer> COLORS = new LinkedHashMap<>();
	static {
		COLORS.put("white", 0xCCFFFFFF);
		COLORS.put("pink", 0xCCFF4D79);
		COLORS.put("green", 0xCC22FF66);
		COLORS.put("purple", 0xCCB86BFF);
		COLORS.put("cyan", 0xCC00E5FF);
		COLORS.put("red", 0xCCFF3333);
		COLORS.put("yellow", 0xCCFFEE33);
		COLORS.put("black", 0xCC111111);
	}

	private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("lighthitcolor_hitbox.txt");

	@Override
	public void onInitialize() {
		loadConfig();

		ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
			dispatcher.register(ClientCommands.literal("hitbox")
				.then(ClientCommands.literal("color")
					.then(ClientCommands.argument("name", StringArgumentType.word())
						.suggests((context, builder) -> {
							for (String key : COLORS.keySet()) {
								builder.suggest(key);
							}
							return builder.buildFuture();
						})
						.executes(context -> {
							String input = StringArgumentType.getString(context, "name").toLowerCase();
							if (COLORS.containsKey(input)) {
								hitboxColor = COLORS.get(input);
								saveConfig(input);
								context.getSource().sendFeedback(Component.literal("§aКолір хітбоксів змінено на: §f" + input));
							} else {
								context.getSource().sendFeedback(Component.literal("§cДоступні кольори: white, pink, green, purple, cyan, red, yellow, black"));
							}
							return 1;
						})
					)
				)
			);
		});
	}

	private static void loadConfig() {
		try {
			if (Files.exists(CONFIG_PATH)) {
				String saved = Files.readString(CONFIG_PATH).trim().toLowerCase();
				if (COLORS.containsKey(saved)) {
					hitboxColor = COLORS.get(saved);
				}
			}
		} catch (Exception ignored) {
		}
	}

	private static void saveConfig(String colorName) {
		try {
			Files.writeString(CONFIG_PATH, colorName);
		} catch (Exception ignored) {
		}
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
