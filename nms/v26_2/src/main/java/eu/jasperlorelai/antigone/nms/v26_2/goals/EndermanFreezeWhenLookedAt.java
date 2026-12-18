package eu.jasperlorelai.antigone.nms.v26_2.goals;

import java.util.List;

import org.bukkit.entity.Mob;

import org.jetbrains.annotations.NotNull;

import com.nisovin.magicspells.util.Name;
import com.nisovin.magicspells.util.SpellData;

import net.minecraft.world.entity.monster.EnderMan;

import eu.jasperlorelai.antigone.nms.shared.util.AntigoneGoal;
import eu.jasperlorelai.antigone.nms.shared.util.WrapVanillaGoal;
import eu.jasperlorelai.antigone.nms.shared.parameters.AntigoneParameter;
import eu.jasperlorelai.antigone.nms.v26_2.parameters.MobParameters_v26_2;

@Name("antigone_enderman_freeze_when_looked_at")
@WrapVanillaGoal.Inner(
		outer = EnderMan.class,
		className = "EndermanFreezeWhenLookedAt"
)
public class EndermanFreezeWhenLookedAt extends AntigoneGoal {

	// EnderMan enderman
	private static final List<AntigoneParameter<?, ?>> parameters = List.of(MobParameters_v26_2.EnderMan);

	public EndermanFreezeWhenLookedAt(Mob mob, SpellData data) {
		super(mob, data);
	}

	@Override
	public @NotNull List<AntigoneParameter<?, ?>> getParameters() {
		return parameters;
	}

}
