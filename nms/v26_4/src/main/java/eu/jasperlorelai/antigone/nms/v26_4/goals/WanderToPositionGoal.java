package eu.jasperlorelai.antigone.nms.v26_4.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jetbrains.annotations.NotNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import net.minecraft.world.entity.npc.wanderingtrader.WanderingTrader;

import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.v26_4.parameters.MobParameters_v26_4;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.DoubleParameter;

@Name("antigone_wander_to_position")
@WrapVanillaGoal.Inner(
		outer = WanderingTrader.class,
		className = "WanderToPositionGoal"
)
public class WanderToPositionGoal extends AntigoneGoal {

	private static final List<AntigoneParameter<?, ?>> parameters = List.of(
			MobParameters_v26_4.WanderingTrader,
			// WanderingTrader entityvillagertrader
			MobParameters_v26_4.WanderingTrader,
			// double stopDistance
			new DoubleParameter("stop-distance", 2),
			// double speedModifier
			new DoubleParameter("speed-modifier", 0.35)
	);

	public WanderToPositionGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NotNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
