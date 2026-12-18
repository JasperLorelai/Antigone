package eu.jasperlorelai.antigone.nms.v26_4.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jspecify.annotations.NonNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.v26_4.parameters.MobParameters_v26_4;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.FloatParameter;

@Name("antigone_beg")
@WrapVanillaGoal.Exact(net.minecraft.world.entity.ai.goal.BegGoal.class)
public class BegGoal extends AntigoneGoal {

	private static final List<AntigoneParameter<?, ?>> parameters = List.of(
			// Wolf wolf
			MobParameters_v26_4.Wolf,
			// float begDistance
			new FloatParameter("beg-distance", 8)
	);

	public BegGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NonNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
