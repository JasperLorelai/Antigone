package eu.jasperlorelai.antigone.nms.shared.parameters.config;

import org.bukkit.Sound;
import org.bukkit.Registry;
import org.bukkit.NamespacedKey;

import net.kyori.adventure.key.Key;

import net.minecraft.sounds.SoundEvent;

import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import eu.jasperlorelai.antigone.nms.shared.util.ConfigKey;
import eu.jasperlorelai.antigone.nms.shared.util.Description;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigSupplier;
import eu.jasperlorelai.antigone.nms.shared.versioned.holders.RegistryResolverHolder;

@NullMarked
public class NmsSoundEventParameter extends NmsRegistryParameter<Class<SoundEvent>, SoundEvent, SoundEvent> {

	public NmsSoundEventParameter(@ConfigKey String name) {
		super(name, SoundEvent.class);
	}

	@Override
	public ConfigSupplier<@Nullable SoundEvent> getSupplier() {
		return ConfigSupplier.fromString(string -> {
			Key value = getBukkitResolver().apply(string);
			if (value == null) return null;

			return getVanillaResolver().apply(value);
		});
	}

	@Override
	public BukkitResolver getBukkitResolver() {
		return string -> {
			NamespacedKey key = NamespacedKey.fromString(string.toLowerCase());

			if (key == null) return null;
			if (Registry.SOUNDS.get(key) == null) return null;

			return key;
		};
	}

	@Override
	public VanillaResolver<SoundEvent> getVanillaResolver() {
		return RegistryResolverHolder.getInstance().soundEvent();
	}

	@Override
	public String documentType() {
		return Description.ofFields(Sound.class);
	}

}
