package eu.jasperlorelai.antigone.nms.shared.parameters.config;

import org.jspecify.annotations.NullMarked;

import com.nisovin.magicspells.util.config.ConfigDataUtil;

import eu.jasperlorelai.antigone.nms.shared.util.Default;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigKey;
import eu.jasperlorelai.antigone.nms.shared.parameters.PrimitiveConfigParameter;

@NullMarked
public class DoubleParameter extends PrimitiveConfigParameter<Double> {

	public DoubleParameter(@ConfigKey String name) {
		this(name, 0);
	}

	public DoubleParameter(@ConfigKey String name, double def) {
		this(name, new Default<>(def, String.valueOf(def)));
	}

	private DoubleParameter(@ConfigKey String name, Default<Double> def) {
		super(name, double.class, ConfigDataUtil::getDouble, def);
	}

}
