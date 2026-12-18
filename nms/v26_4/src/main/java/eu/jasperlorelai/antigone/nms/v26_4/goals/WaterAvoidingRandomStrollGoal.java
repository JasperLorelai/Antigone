package eu.jasperlorelai.antigone.nms.v26_4.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jetbrains.annotations.NotNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.v26_4.parameters.MobParameters_v26_4;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.FloatParameter;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.DoubleParameter;

@Name("antigone_water_avoiding_random_stroll")
@WrapVanillaGoal.Exact(net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal.class)
public class WaterAvoidingRandomStrollGoal extends AntigoneGoal {

	private static final List<AntigoneParameter<?, ?>> parameters = List.of(
			// PathfinderMob mob
			MobParameters_v26_4.PathfinderMob,
			// double speed
			new DoubleParameter("speed"),
			// float probability
			new FloatParameter("probability")
	);

	public WaterAvoidingRandomStrollGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NotNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
