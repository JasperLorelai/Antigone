package eu.jasperlorelai.antigone.nms.v26_4.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jetbrains.annotations.NotNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import net.minecraft.world.entity.monster.cubemob.AbstractCubeMob;

import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.v26_4.parameters.MobParameters_v26_4;

@Name("antigone_cube_mob_random_direction")
@WrapVanillaGoal.Inner(
		outer = AbstractCubeMob.class,
		className = "CubeMobRandomDirectionGoal"
)
public class CubeMobRandomDirectionGoal extends AntigoneGoal {

	private static final List<AntigoneParameter<?, ?>> parameters = List.of(
		// AbstractCubeMob cubeMob
		MobParameters_v26_4.AbstractCubeMob
	);

	public CubeMobRandomDirectionGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NotNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
