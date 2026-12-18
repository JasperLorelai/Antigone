package eu.jasperlorelai.antigone.nms.shared.util;

import java.util.List;
import java.util.ArrayList;

import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import org.bukkit.configuration.ConfigurationSection;

import com.nisovin.magicspells.util.SpellData;
import com.nisovin.magicspells.util.config.ConfigData;
import com.nisovin.magicspells.util.config.ConfigDataUtil;

@NullMarked
@FunctionalInterface
public interface ConfigSupplier<T extends @Nullable Object> {

	ConfigData<T> apply(ConfigurationSection config, String name);

	static <R extends @Nullable Object> ConfigSupplier<R> fromString(FromString<@Nullable R> fromFunction) {
		return (config, path) -> {
			String value = config.getString(path);
			if (value == null) return _ -> null;

			R ret = fromFunction.apply(value);
			if (ret != null) return _ -> ret;

			ConfigData<@Nullable String> supplier = ConfigDataUtil.getString(value);
			if (supplier.isConstant()) return _ -> null;

			return new ConfigData<>() {

				@Override
				public R get(SpellData data) {
					String val = supplier.get(data);
					if (val == null) return null;
					return fromFunction.apply(value);
				}

				@Override
				public boolean isConstant() {
					return false;
				}

			};
		};
	}

	static <R extends @Nullable Object> ConfigSupplier<R> fromList(FromList<R> fromFunction) {
		return (config, path) -> {
			if (config.isString(path)) return fromString(string -> fromFunction.apply(List.of(string))).apply(config, path);

			List<String> list = config.getStringList(path);
			if (list.isEmpty()) return _ -> null;

			return data -> {
				List<String> newList = new ArrayList<>();
				for (String string : list) {
					newList.add(ConfigDataUtil.getString(string).get(data));
				}
				return fromFunction.apply(newList);
			};
		};
	}

	@FunctionalInterface
	interface FromString<R extends @Nullable Object> {

		@Nullable
		R apply(String string);

	}

	@FunctionalInterface
	interface FromList<R extends @Nullable Object> {

		R apply(List<String> string);

	}

}
