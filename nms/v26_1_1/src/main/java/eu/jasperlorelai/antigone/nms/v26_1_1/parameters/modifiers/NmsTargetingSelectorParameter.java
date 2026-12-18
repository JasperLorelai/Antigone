package eu.jasperlorelai.antigone.nms.v26_1_1.parameters.modifiers;

import org.bukkit.Bukkit;
import org.bukkit.entity.Mob;

import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import com.nisovin.magicspells.castmodifiers.ModifierSet;

import net.minecraft.world.entity.ai.targeting.TargetingConditions;

import eu.jasperlorelai.antigone.nms.shared.util.Default;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigKey;
import eu.jasperlorelai.antigone.nms.shared.parameters.modifiers.ModifierParameter;

@NullMarked
public class NmsTargetingSelectorParameter extends ModifierParameter<TargetingConditions.Selector, TargetingConditions.Selector> {

	public NmsTargetingSelectorParameter(@ConfigKey String name) {
		this(name, null);
	}

	public NmsTargetingSelectorParameter(@ConfigKey String name, @Nullable Default<TargetingConditions.Selector> def) {
		super(name, TargetingConditions.Selector.class, def);
	}

	@Override
	protected TargetingConditions.Selector check(ModifierSet modifiers, Mob mob) {
		return (nmsEntity, _) -> {
			if (Bukkit.getEntity(nmsEntity.getUUID()) instanceof org.bukkit.entity.LivingEntity entity)
				return modifiers.check(mob, entity);
			return false;
		};
	}

}
