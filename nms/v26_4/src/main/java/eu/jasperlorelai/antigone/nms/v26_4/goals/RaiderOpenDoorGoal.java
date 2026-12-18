package eu.jasperlorelai.antigone.nms.v26_4.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jetbrains.annotations.NotNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import net.minecraft.world.entity.monster.illager.AbstractIllager;

import eu.jasperlorelai.antigone.nms.shared.util.ExtendsGoal;
import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.v26_4.parameters.MobParameters_v26_4;

@Name("antigone_raider_open_door")
@WrapVanillaGoal.Inner(
		outer = AbstractIllager.class,
		className = "RaiderOpenDoorGoal"
)
@ExtendsGoal("antigone_open_door")
public class RaiderOpenDoorGoal extends AntigoneGoal {

	// Raider raider
	private static final List<AntigoneParameter<?, ?>> parameters = List.of(
			MobParameters_v26_4.AbstractIllager,
			MobParameters_v26_4.Raider
	);

	public RaiderOpenDoorGoal(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NotNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
