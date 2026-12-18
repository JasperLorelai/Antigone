package eu.jasperlorelai.antigone.nms.v26_1_1.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jetbrains.annotations.NotNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import net.minecraft.world.entity.LivingEntity;

import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.*;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.v26_1_1.entities.LivingEntityMap;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.shared.parameters.mob.MobParameters;
import eu.jasperlorelai.antigone.nms.shared.parameters.modifiers.PredicateParameter;

@Name("antigone_avoid_entity")
@WrapVanillaGoal.Exact(net.minecraft.world.entity.ai.goal.AvoidEntityGoal.class)
public class AvoidEntityGoal extends AntigoneGoal {

	private static final List<AntigoneParameter<?, ?>> parameters = List.of(
			// PathfinderMob mob
			MobParameters.PathfinderMob,
			// Class<T extends LivingEntity> fleeFromType
			new EntityTypeParameter<>(LivingEntity.class, LivingEntityMap::fromString, "flee-from"),
			// Predicate<LivingEntity> extraInclusionSelector
			new PredicateParameter<>("extra-inclusion-selector", PredicateParameter.always()),
			// float distance
			new FloatParameter("distance"),
			// double slowSpeed
			new DoubleParameter("slow-speed"),
			// double fastSpeed
			new DoubleParameter("fast-speed"),
			// Predicate<LivingEntity> inclusionSelector
			new PredicateParameter<>("inclusion-selector", PredicateParameter.noCreativeOrSpectator())
	);

	public AvoidEntityGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NotNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
