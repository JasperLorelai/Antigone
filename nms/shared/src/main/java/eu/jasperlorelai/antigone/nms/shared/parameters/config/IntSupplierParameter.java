package eu.jasperlorelai.antigone.nms.shared.parameters.config;

import java.util.function.IntSupplier;

import org.jetbrains.annotations.NotNull;

import com.nisovin.magicspells.util.config.ConfigDataUtil;

import eu.jasperlorelai.antigone.nms.shared.util.Default;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigKey;
import eu.jasperlorelai.antigone.nms.shared.parameters.PrimitiveConfigParameter;

public class IntSupplierParameter extends PrimitiveConfigParameter<IntSupplier> {

	public IntSupplierParameter(@NotNull @ConfigKey String name, int def) {
		this(name, new Default<>(() -> def, String.valueOf(def)));
	}

	private IntSupplierParameter(@ConfigKey String name, Default<IntSupplier> def) {
		super(
			name,
			IntSupplier.class,
			(config, path) -> data ->
				() -> ConfigDataUtil.getInteger(config, path).get(data),
			def
		);
	}

}
