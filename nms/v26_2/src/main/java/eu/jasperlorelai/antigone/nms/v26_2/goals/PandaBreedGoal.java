package eu.jasperlorelai.antigone.nms.v26_2.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jetbrains.annotations.NotNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import net.minecraft.world.entity.animal.panda.Panda;

import eu.jasperlorelai.antigone.nms.shared.util.ExtendsGoal;
import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.v26_2.parameters.MobParameters_v26_2;
import eu.jasperlorelai.antigone.nms.shared.parameters.config.DoubleParameter;

@Name("antigone_panda_breed")
@WrapVanillaGoal.Inner(
		outer = Panda.class,
		className = "PandaBreedGoal"
)
@ExtendsGoal("antigone_breed")
public class PandaBreedGoal extends AntigoneGoal {

	private static final List<AntigoneParameter<?, ?>> parameters = List.of(
			// Panda panda
			MobParameters_v26_2.Panda,
			// double chance
			new DoubleParameter("chance", 1)
	);

	public PandaBreedGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NotNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
