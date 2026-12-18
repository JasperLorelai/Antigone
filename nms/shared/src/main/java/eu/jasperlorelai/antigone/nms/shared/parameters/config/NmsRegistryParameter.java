package eu.jasperlorelai.antigone.nms.shared.parameters.config;

import net.kyori.adventure.key.Key;

import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import eu.jasperlorelai.antigone.nms.shared.util.ConfigKey;
import eu.jasperlorelai.antigone.nms.shared.parameters.ConfigParameter;

@NullMarked
public abstract class NmsRegistryParameter<C, T, V> extends ConfigParameter<C, T> {

	public NmsRegistryParameter(@ConfigKey String name, C type) {
		super(name, type, null);
		// If a constructor with a default value is needed, remember to check "Util#isNotBootstrapped"
	}

	public abstract BukkitResolver getBukkitResolver();

	public abstract VanillaResolver<V> getVanillaResolver();

	@FunctionalInterface
	public interface BukkitResolver {

		@Nullable
		Key apply(String string);

	}

	@FunctionalInterface
	public interface VanillaResolver<T> {

		@Nullable
		T apply(Key key);

	}

}
