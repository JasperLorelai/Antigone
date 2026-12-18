package eu.jasperlorelai.antigone.nms.v26_3.goals;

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
import eu.jasperlorelai.antigone.nms.v26_3.parameters.MobParameters_v26_3;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.DoubleParameter;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.BooleanParameter;

@Name("antigone_bee_attack")
@WrapVanillaGoal.Inner(
		outer = Bee.class,
		className = "BeeAttackGoal"
)
@ExtendsGoal("antigone_melee_attack")
public class BeeAttackGoal extends AntigoneGoal {

	private static final List<AntigoneParameter<?, ?>> parameters = List.of(
			MobParameters_v26_3.Bee,
			// PathfinderMob mob
			MobParameters_v26_3.PathfinderMob,
			// double speed
			new DoubleParameter("speed", 1.399999976158142),
			// boolean pauseWhenMobIdle
			new BooleanParameter("pause-when-mob-idle", true)
	);

	public BeeAttackGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NonNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
