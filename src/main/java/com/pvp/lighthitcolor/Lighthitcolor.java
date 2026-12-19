package com.pvp.lighthitcolor;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.pvp.lighthitcolor.mixin.OverlayTextureAccessor;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Lighthitcolor implements ModInitializer {
	public static final String MOD_ID = "lighthitcolor";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static int hitboxColor = 0xCCFFFFFF;
	public static float hitboxWidth = 1.2F;

	public static int hitTintColor = 0x6BFF4D79;
	public static float totemScale = 0.45F;

	private static final Map<String, Integer> HITBOX_COLORS = new LinkedHashMap<>();
	static {
		HITBOX_COLORS.put("white", 0xCCFFFFFF);
		HITBOX_COLORS.put("pink", 0xCCFF4D79);
		HITBOX_COLORS.put("green", 0xCC22FF66);
		HITBOX_COLORS.put("purple", 0xCCB86BFF);
		HITBOX_COLORS.put("cyan", 0xCC00E5FF);
		HITBOX_COLORS.put("red", 0xCCFF3333);
		HITBOX_COLORS.put("yellow", 0xCCFFEE33);
		HITBOX_COLORS.put("black", 0xCC111111);
	}

	private static final Map<String, Integer> HIT_COLORS = new LinkedHashMap<>();
	static {
		HIT_COLORS.put("pink", 0x6BFF4D79);
		HIT_COLORS.put("purple", 0x6BB86BFF);
		HIT_COLORS.put("cyan", 0x6B00E5FF);
		HIT_COLORS.put("green", 0x6B22FF66);
		HIT_COLORS.put("red", 0x6BFF2222);
		HIT_COLORS.put("yellow", 0x6BFFEE33);
		HIT_COLORS.put("white", 0x6BFFFFFF);
		HIT_COLORS.put("default", -1291911168);
	}

	private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("lighthitcolor_settings.txt");

	@Override
	public void onInitialize() {
		loadConfig();

		ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
			dispatcher.register(ClientCommands.literal("hitbox")
				.then(ClientCommands.literal("color")
					.then(ClientCommands.argument("name", StringArgumentType.word())
						.suggests((context, builder) -> {
							for (String key : HITBOX_COLORS.keySet()) {
								builder.suggest(key);
							}
							return builder.buildFuture();
						})
						.executes(context -> {
							String input = StringArgumentType.getString(context, "name").toLowerCase();
							if (HITBOX_COLORS.containsKey(input)) {
								hitboxColor = HITBOX_COLORS.get(input);
								saveConfig();
								context.getSource().sendFeedback(Component.literal("§aКолір хітбоксів: §f" + input));
							} else {
								context.getSource().sendFeedback(Component.literal("§cКольори: white, pink, green, purple, cyan, red, yellow, black"));
							}
							return 1;
						})
					)
				)
			);

			dispatcher.register(ClientCommands.literal("hitcolor")
				.then(ClientCommands.argument("name", StringArgumentType.word())
					.suggests((context, builder) -> {
						for (String key : HIT_COLORS.keySet()) {
							builder.suggest(key);
						}
						return builder.buildFuture();
					})
					.executes(context -> {
						String input = StringArgumentType.getString(context, "name").toLowerCase();
						if (HIT_COLORS.containsKey(input)) {
							hitTintColor = HIT_COLORS.get(input);
							reloadOverlayTexture();
							saveConfig();
							context.getSource().sendFeedback(Component.literal("§aКолір підсвічування удару: §f" + input));
						} else {
							context.getSource().sendFeedback(Component.literal("§cКольори: pink, purple, cyan, green, red, yellow, white, default"));
						}
						return 1;
					})
				)
			);

			dispatcher.register(ClientCommands.literal("totem")
				.then(ClientCommands.literal("scale")
					.then(ClientCommands.argument("size", StringArgumentType.word())
						.suggests((context, builder) -> {
							builder.suggest("off");
							builder.suggest("0.25");
							builder.suggest("0.45");
							builder.suggest("0.7");
							builder.suggest("1.0");
							return builder.buildFuture();
						})
						.executes(context -> {
							String input = StringArgumentType.getString(context, "size").toLowerCase();
							if (input.equals("off") || input.equals("0")) {
								totemScale = 0.0F;
								saveConfig();
								context.getSource().sendFeedback(Component.literal("§aАнімацію тотема: §cвимкнено (0.0)"));
								return 1;
							}
							try {
								float val = Float.parseFloat(input);
								if (val < 0.0F || val > 2.0F) {
									context.getSource().sendFeedback(Component.literal("§cВкажи число від 0.0 до 2.0 (або off)"));
									return 0;
								}
								totemScale = val;
								saveConfig();
								context.getSource().sendFeedback(Component.literal("§aРозмір анімації тотема: §f" + val));
							} catch (NumberFormatException e) {
								context.getSource().sendFeedback(Component.literal("§cПриклад: /totem scale 0.45 або /totem scale off"));
							}
							return 1;
						})
					)
				)
			);
		});
	}

	public static void reloadOverlayTexture() {
		try {
			OverlayTexture overlay = Minecraft.getInstance().gameRenderer.overlayTexture();
			DynamicTexture dynTex = ((OverlayTextureAccessor) (Object) overlay).getTexture();
			NativeImage nativeImage = dynTex.getPixels();
			if (nativeImage == null) return;
			for (int i = 0; i < 16; ++i) {
				for (int j = 0; j < 16; ++j) {
					if (i < 8) {
						nativeImage.setPixel(j, i, hitTintColor);
					}
				}
			}
			dynTex.upload();
		} catch (Exception ignored) {
		}
	}

	private static void loadConfig() {
		try {
			if (Files.exists(CONFIG_PATH)) {
				List<String> lines = Files.readAllLines(CONFIG_PATH);
				for (String line : lines) {
					String[] parts = line.split("=", 2);
					if (parts.length != 2) continue;
					String key = parts[0].trim();
					String val = parts[1].trim();
					if (key.equals("hitbox")) {
						hitboxColor = Integer.parseInt(val);
					} else if (key.equals("hitcolor")) {
						hitTintColor = Integer.parseInt(val);
					} else if (key.equals("totem")) {
						totemScale = Float.parseFloat(val);
					}
				}
			}
		} catch (Exception ignored) {
		}
	}

	private static void saveConfig() {
		try {
			String data = "hitbox=" + hitboxColor + "\n" +
						  "hitcolor=" + hitTintColor + "\n" +
						  "totem=" + totemScale + "\n";
			Files.writeString(CONFIG_PATH, data);
		} catch (Exception ignored) {
		}
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
