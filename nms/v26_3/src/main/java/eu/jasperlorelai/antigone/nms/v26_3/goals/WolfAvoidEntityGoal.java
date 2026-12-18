package eu.jasperlorelai.antigone.nms.v26_3.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jetbrains.annotations.NotNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.animal.equine.Llama;

import eu.jasperlorelai.antigone.nms.shared.util.ExtendsGoal;
import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.v26_3.entities.LivingEntityMap;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.v26_3.parameters.MobParameters_v26_3;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.FloatParameter;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.DoubleParameter;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.EntityTypeParameter;

@Name("antigone_wolf_avoid_entity")
@ExtendsGoal("antigone_avoid_entity")
@WrapVanillaGoal.Inner(
		outer = Wolf.class,
		className = "WolfAvoidEntityGoal"
)
public class WolfAvoidEntityGoal extends AntigoneGoal {

	private static final List<AntigoneParameter<?, ?>> parameters = List.of(
			MobParameters_v26_3.Wolf,
			// Wolf entitywolf
			MobParameters_v26_3.Wolf,
			// Class fleeFromType
			new EntityTypeParameter<>(LivingEntity.class, LivingEntityMap::fromString, "flee-from-type", Llama.class),
			// float distance
			new FloatParameter("distance", 24),
			// double slowSpeed
			new DoubleParameter("fast-speed", 1.5),
			// double fastSpeed
			new DoubleParameter("fast-speed", 1.5)
	);

	public WolfAvoidEntityGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NotNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
