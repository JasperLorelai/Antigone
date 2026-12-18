package eu.jasperlorelai.antigone.nms.v26_1_1.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jetbrains.annotations.NotNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.shared.parameters.mob.MobParameters;

@Name("antigone_look_at_trading_player")
@WrapVanillaGoal.Exact(net.minecraft.world.entity.ai.goal.LookAtTradingPlayerGoal.class)
public class LookAtTradingPlayerGoal extends AntigoneGoal {

	// AbstractVillager merchant
	private static final List<AntigoneParameter<?, ?>> parameters = List.of(MobParameters.AbstractVillager);

	public LookAtTradingPlayerGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NotNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
