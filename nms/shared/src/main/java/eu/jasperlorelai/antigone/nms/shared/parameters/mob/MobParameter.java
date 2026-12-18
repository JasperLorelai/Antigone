package eu.jasperlorelai.antigone.nms.shared.parameters.mob;

import com.google.gson.JsonObject;

import org.jspecify.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NullMarked;

import org.bukkit.craftbukkit.entity.CraftMob;

import eu.jasperlorelai.antigone.nms.shared.parameters.ClassParameter;

@NullMarked
public class MobParameter<T extends @Nullable Object> extends ClassParameter<@NotNull T> {

	private final String description;
	private final MobConverter<@Nullable T> converter;

	public MobParameter(Class<@NotNull T> nmsType, String description, MobConverter<@Nullable T> converter) {
		super(nmsType);
		this.description = description;
		this.converter = converter;
	}

	public static <M> MobParameter<@Nullable M> of(Class<M> nmsClass, String description, Class<?> @Nullable...withInterfaces) {
		return new MobParameter<>(nmsClass, description, mob -> {
			try {
				M entity = nmsClass.cast(((CraftMob) mob).getHandle());
				if (withInterfaces == null) return entity;
				for (Class<?> withInterface : withInterfaces) {
					if (!entity.getClass().isAssignableFrom(withInterface)) return null;
				}
				return entity;
			} catch (ClassCastException e) {
				return null;
			}
		});
	}

	public String getDescription() {
		return description;
	}

	@Nullable
	public T fromBukkit(org.bukkit.entity.Mob mob) {
		return converter.fromBukkit(mob);
	}

	@Override
	public void documentExtra(JsonObject doc) {
		// Unused
	}

	@Override
	@Nullable
	public String documentType() {
		return null; // Unused
	}

}
