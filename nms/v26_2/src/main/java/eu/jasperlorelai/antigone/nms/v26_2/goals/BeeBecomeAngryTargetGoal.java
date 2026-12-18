package eu.jasperlorelai.antigone.nms.v26_2.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jspecify.annotations.NonNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import net.minecraft.world.entity.animal.bee.Bee;

import eu.jasperlorelai.antigone.nms.shared.util.ExtendsGoal;
import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.v26_2.parameters.MobParameters_v26_2;

@Name("antigone_bee_become_angry_target")
@WrapVanillaGoal.Inner(
		outer = Bee.class,
		className = "BeeBecomeAngryTargetGoal"
)
@ExtendsGoal("antigone_nearest_attackable_target")
public class BeeBecomeAngryTargetGoal extends AntigoneGoal {

	// Bee bee
	private static final List<AntigoneParameter<?, ?>> parameters = List.of(MobParameters_v26_2.Bee);

	public BeeBecomeAngryTargetGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NonNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
