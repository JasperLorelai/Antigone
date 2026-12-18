package eu.jasperlorelai.antigone.nms.shared.parameters.config;

import org.jspecify.annotations.NullMarked;

import com.nisovin.magicspells.util.config.ConfigDataUtil;

import eu.jasperlorelai.antigone.nms.shared.util.Default;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigKey;
import eu.jasperlorelai.antigone.nms.shared.parameters.PrimitiveConfigParameter;

@NullMarked
public class FloatParameter extends PrimitiveConfigParameter<Float> {

	public FloatParameter(@ConfigKey String name) {
		this(name, 0);
	}

	public FloatParameter(@ConfigKey String name, float def) {
		this(name, new Default<>(def, String.valueOf(def)));
	}

	private FloatParameter(@ConfigKey String name, Default<Float> def) {
		super(name, float.class, ConfigDataUtil::getFloat, def);
	}

}

