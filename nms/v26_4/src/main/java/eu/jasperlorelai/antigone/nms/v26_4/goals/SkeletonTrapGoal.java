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

@Name("antigone_skeleton_trap")
@WrapVanillaGoal.Exact(net.minecraft.world.entity.animal.equine.SkeletonTrapGoal.class)
public class SkeletonTrapGoal extends AntigoneGoal {

	// SkeletonHorse skeletonHorse
	private static final List<AntigoneParameter<?, ?>> parameters = List.of(MobParameters_v26_4.SkeletonHorse);

	public SkeletonTrapGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NotNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
