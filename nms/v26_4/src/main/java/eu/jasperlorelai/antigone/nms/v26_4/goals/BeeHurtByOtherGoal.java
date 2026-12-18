package eu.jasperlorelai.antigone.nms.v26_4.goals;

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
import eu.jasperlorelai.antigone.nms.v26_4.parameters.MobParameters_v26_4;

@Name("antigone_bee_hurt_by_other")
@WrapVanillaGoal.Inner(
		outer = Bee.class,
		className = "BeeHurtByOtherGoal"
)
@ExtendsGoal("antigone_hurt_by_target")
public class BeeHurtByOtherGoal extends AntigoneGoal {

	// Bee entitybee
	private static final List<AntigoneParameter<?, ?>> parameters = List.of(
			MobParameters_v26_4.Bee,
			MobParameters_v26_4.Bee
	);

	public BeeHurtByOtherGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NonNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
