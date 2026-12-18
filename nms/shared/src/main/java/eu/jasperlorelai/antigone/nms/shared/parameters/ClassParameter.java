package eu.jasperlorelai.antigone.nms.shared.parameters;

import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import eu.jasperlorelai.antigone.nms.shared.util.Default;

@NullMarked
public abstract class ClassParameter<T> extends AntigoneParameter<Class<T>, @Nullable T> {

	public ClassParameter(Class<T> type, @Nullable Default<T> def) {
		super(type, def);
	}

	public ClassParameter(Class<T> type) {
		this(type, null);
	}

}
