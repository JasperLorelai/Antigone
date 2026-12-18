package eu.jasperlorelai.antigone.nms.shared.parameters.config;

import org.jspecify.annotations.NullMarked;

import com.nisovin.magicspells.util.config.ConfigDataUtil;

import eu.jasperlorelai.antigone.nms.shared.util.Default;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigKey;
import eu.jasperlorelai.antigone.nms.shared.parameters.PrimitiveConfigParameter;

@NullMarked
public class BooleanParameter extends PrimitiveConfigParameter<Boolean> {

	public BooleanParameter(@ConfigKey String name) {
		this(name, false);
	}

	public BooleanParameter(@ConfigKey String name, boolean def) {
		this(name, new Default<>(def, String.valueOf(def)));
	}

	private BooleanParameter(@ConfigKey String name, Default<Boolean> def) {
		super(name, boolean.class, ConfigDataUtil::getBoolean, def);
	}

}
