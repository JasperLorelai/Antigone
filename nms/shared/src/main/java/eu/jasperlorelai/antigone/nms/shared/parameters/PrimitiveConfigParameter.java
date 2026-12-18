package eu.jasperlorelai.antigone.nms.shared.parameters;

import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import eu.jasperlorelai.antigone.nms.shared.util.Default;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigKey;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigSupplier;

@NullMarked
public abstract class PrimitiveConfigParameter<T> extends ExactConfigParameter<T> {

	public PrimitiveConfigParameter(@ConfigKey String name, Class<T> type, @Nullable ConfigSupplier<T> supplier) {
		this(name, type, supplier, null);
	}

	public PrimitiveConfigParameter(@ConfigKey String name, Class<T> type, @Nullable ConfigSupplier<T> supplier, @Nullable Default<T> def) {
		super(name, type, supplier, def);
	}

	@Override
	public String documentType() {
		return getType().getName();
	}

}
