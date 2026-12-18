package eu.jasperlorelai.antigone.nms.v26_4.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jetbrains.annotations.NotNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.v26_4.parameters.MobParameters_v26_4;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.FloatParameter;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.DoubleParameter;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.IntSupplierParameter;

@Name("antigone_ranged_attack")
@WrapVanillaGoal.Exact(net.minecraft.world.entity.ai.goal.RangedAttackGoal.class)
public class RangedAttackGoal extends AntigoneGoal {

	private static final List<AntigoneParameter<?, ?>> parameters = List.of(
			// RangedAttackMob mob
			MobParameters_v26_4.RangedAttackMob,
			// double mobSpeed
			new DoubleParameter("mob-speed"),
			// int minIntervalTicks
			new IntSupplierParameter("min-interval-ticks", 20),
			// int maxIntervalTicks
			new IntSupplierParameter("max-interval-ticks", 20),
			// float maxShootRange
			new FloatParameter("max-shoot-range")
	);

	public RangedAttackGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NotNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
