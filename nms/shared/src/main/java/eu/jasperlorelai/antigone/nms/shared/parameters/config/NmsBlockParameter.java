package eu.jasperlorelai.antigone.nms.shared.parameters.config;

import org.bukkit.Material;

import net.kyori.adventure.key.Key;

import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import net.minecraft.world.level.block.Block;

import eu.jasperlorelai.antigone.nms.shared.util.ConfigKey;
import eu.jasperlorelai.antigone.nms.shared.util.Description;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigSupplier;
import eu.jasperlorelai.antigone.nms.shared.versioned.holders.RegistryResolverHolder;

@NullMarked
public class NmsBlockParameter extends NmsRegistryParameter<Class<Block>, Block, Block> {

	public NmsBlockParameter(@ConfigKey String name) {
		super(name, Block.class);
	}

	@Override
	public ConfigSupplier<@Nullable Block> getSupplier() {
		return ConfigSupplier.fromString(string -> {
			Key value = getBukkitResolver().apply(string);
			if (value == null) return null;

			return getVanillaResolver().apply(value);
		});
	}

	@Override
	public BukkitResolver getBukkitResolver() {
		return string -> {
			Material material = Material.matchMaterial(string);
			return material == null || !material.isBlock() ? null : material.key();
		};
	}

	@Override
	public VanillaResolver<Block> getVanillaResolver() {
		return RegistryResolverHolder.getInstance().block();
	}

	@Override
	public String documentType() {
		return Description.ofFields(Material.class);
	}

}
