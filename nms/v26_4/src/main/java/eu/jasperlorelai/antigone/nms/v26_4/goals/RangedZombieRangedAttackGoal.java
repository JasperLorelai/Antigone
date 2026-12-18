package eu.jasperlorelai.antigone.nms.v26_4.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jetbrains.annotations.NotNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import net.minecraft.world.entity.monster.zombie.RangedZombie;

import eu.jasperlorelai.antigone.nms.shared.util.ExtendsGoal;
import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.*;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.v26_4.parameters.MobParameters_v26_4;

@Name("antigone_ranged_zombie_ranged_attack")
@WrapVanillaGoal.Inner(
		outer = RangedZombie.class,
		className = "RangedZombieRangedAttackGoal"
)
@ExtendsGoal("antigone_ranged_attack")
public class RangedZombieRangedAttackGoal extends AntigoneGoal {

	private static final List<AntigoneParameter<?, ?>> parameters = List.of(
		// RangedAttackMob mob
		MobParameters_v26_4.RangedAttackMob,
		// double speedModifier
		new DoubleParameter("speed", 1),
		// IntSupplier attackIntervalMin
		new IntSupplierParameter("attack-interval-min", 20),
		// IntSupplier attackIntervalMax
		new IntSupplierParameter("attack-interval-max", 20),
		// float attackRadius
		new FloatParameter("attack-radius", 16),
		// boolean chargeWeapon
		new BooleanParameter("charge-weapon", false),
		// boolean stopWhenInRange
		new BooleanParameter("stop-when-in-range", false)
	);

	public RangedZombieRangedAttackGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NotNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
