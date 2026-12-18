package eu.jasperlorelai.antigone.nms.shared.parameters.modifiers;

import org.bukkit.entity.Mob;

import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import java.util.function.BooleanSupplier;

import com.nisovin.magicspells.castmodifiers.ModifierSet;

import eu.jasperlorelai.antigone.nms.shared.util.Default;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigKey;

@NullMarked
public class BooleanSupplierParameter extends ModifierParameter<BooleanSupplier, BooleanSupplier> {

	public BooleanSupplierParameter(@ConfigKey String name) {
		this(name, null);
	}

	public BooleanSupplierParameter(@ConfigKey String name, @Nullable Default<BooleanSupplier> def) {
		super(name, BooleanSupplier.class, def);
	}

	@Override
	protected BooleanSupplier check(ModifierSet modifiers, Mob mob) {
		return () -> modifiers.check(mob);
	}

}
