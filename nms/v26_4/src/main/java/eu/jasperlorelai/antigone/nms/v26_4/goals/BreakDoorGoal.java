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
import eu.jasperlorelai.antigone.nms.shared.parameters.config.IntegerParameter;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.DifficultyPredicateParameter;

@Name("antigone_break_door")
@WrapVanillaGoal.Exact(net.minecraft.world.entity.ai.goal.BreakDoorGoal.class)
public class BreakDoorGoal extends AntigoneGoal {

	private static final List<AntigoneParameter<?, ?>> parameters = List.of(
			// Mob mob
			MobParameters_v26_4.Mob,
			// int maxProgress
			new IntegerParameter("max-progress", 240),
			// Predicate<Difficulty> difficultySufficientPredicate
			new DifficultyPredicateParameter("difficulty-sufficient-predicate", DifficultyPredicateParameter.DEFAULT_ALL)
	);

	public BreakDoorGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NonNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
