package eu.jasperlorelai.antigone.nms.shared.parameters.config;

import org.jspecify.annotations.NullMarked;

import com.nisovin.magicspells.util.config.ConfigDataUtil;

import eu.jasperlorelai.antigone.nms.shared.util.Default;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigKey;
import eu.jasperlorelai.antigone.nms.shared.parameters.PrimitiveConfigParameter;

@NullMarked
public class IntegerParameter extends PrimitiveConfigParameter<Integer> {

	public IntegerParameter(@ConfigKey String name) {
		this(name, 0);
	}

	public IntegerParameter(@ConfigKey String name, int def) {
		this(name, new Default<>(def, String.valueOf(def)));
	}

	private IntegerParameter(@ConfigKey String name, Default<Integer> def) {
		super(name, int.class, ConfigDataUtil::getInteger, def);
	}

}
