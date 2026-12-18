package eu.jasperlorelai.antigone.nms.shared.parameters;

import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import eu.jasperlorelai.antigone.nms.shared.util.Default;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigKey;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigSupplier;

@NullMarked
public abstract class ExactConfigParameter<T> extends ConfigParameter<Class<T>, T> {

	public ExactConfigParameter(@ConfigKey String name, Class<T> type, @Nullable ConfigSupplier<T> supplier, @Nullable Default<T> def) {
		super(name, type, supplier, def);
	}

	public ExactConfigParameter(@ConfigKey String name, Class<T> type, @Nullable ConfigSupplier<T> supplier) {
		super(name, type, supplier, null);
	}

}
