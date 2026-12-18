package eu.jasperlorelai.antigone.nms.shared.parameters.mob;

import org.bukkit.entity.Mob;

import org.jspecify.annotations.Nullable;

@FunctionalInterface
public interface MobConverter<T extends @Nullable Object> {

	T fromBukkit(Mob mob);

}
