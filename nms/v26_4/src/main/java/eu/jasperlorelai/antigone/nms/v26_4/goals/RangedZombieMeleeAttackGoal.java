package eu.jasperlorelai.antigone.nms.v26_4.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jetbrains.annotations.NotNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import net.minecraft.world.entity.monster.zombie.RangedZombie;

import eu.jasperlorelai.antigone.nms.shared.util.ExtendsGoal;
import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.v26_4.parameters.MobParameters_v26_4;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.DoubleParameter;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.BooleanParameter;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.IntegerParameter;

@Name("antigone_ranged_zombie_melee_attack")
@WrapVanillaGoal.Inner(
		outer = RangedZombie.class,
		className = "RangedZombieMeleeAttackGoal"
)
@ExtendsGoal("antigone_zombie_attack")
public class RangedZombieMeleeAttackGoal extends AntigoneGoal {

	private static final List<AntigoneParameter<?, ?>> parameters = List.of(
		// Zombie mob
		MobParameters_v26_4.Zombie,
		// double speedModifier
		new DoubleParameter("speed", 1),
		// boolean trackTarget
		new BooleanParameter("track-target", false),
		// int attackInterval
		new IntegerParameter("attack-interval", 30),
		// boolean chargeWeapon
		new BooleanParameter("charge-weapon", false)
	);

	public RangedZombieMeleeAttackGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NotNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
