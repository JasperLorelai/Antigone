package eu.jasperlorelai.antigone.nms.v26_4.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jetbrains.annotations.NotNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import net.minecraft.world.entity.animal.fish.Pufferfish;

import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.v26_4.parameters.MobParameters_v26_4;

@Name("antigone_pufferfish_puff")
@WrapVanillaGoal.Inner(
		outer = Pufferfish.class,
		className = "PufferfishPuffGoal"
)
public class PufferfishPuffGoal extends AntigoneGoal {

	// Pufferfish pufferfish
	private static final List<AntigoneParameter<?, ?>> parameters = List.of(MobParameters_v26_4.Pufferfish);

	public PufferfishPuffGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NotNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
