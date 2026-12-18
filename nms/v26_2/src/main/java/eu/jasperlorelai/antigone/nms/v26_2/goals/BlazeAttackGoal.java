package eu.jasperlorelai.antigone.nms.v26_2.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jspecify.annotations.NonNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import net.minecraft.world.entity.monster.Blaze;

import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.v26_2.parameters.MobParameters_v26_2;

@Name("antigone_blaze_attack")
@WrapVanillaGoal.Inner(
		outer = Blaze.class,
		className = "BlazeAttackGoal"
)
public class BlazeAttackGoal extends AntigoneGoal {

	// Blaze blaze
	private static final List<AntigoneParameter<?, ?>> parameters = List.of(MobParameters_v26_2.Blaze);

	public BlazeAttackGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NonNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
