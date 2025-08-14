package com.pokerstars.mpbba.api.components.starsweb;

import org.jetbrains.annotations.NotNull;

public interface StarsWebProperties {
    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class BooleanProperty extends PropertyValue<Boolean> {
        public BooleanProperty(boolean z10) {
            super(Boolean.valueOf(z10));
        }

        public String getValue() {
            return StarsWebProperties.Companion.formatBooleanValue((Boolean) getValue());
        }
    }

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final String formatBooleanValue(Boolean bool) {
            if (bool != null) {
                return bool.toString();
            }
            return null;
        }

        public final String formatIntValue(Integer num) {
            if (num != null) {
                return num.toString();
            }
            return null;
        }

        @NotNull
        public final String formatJsValue(String str) {
            return str == null ? "null" : str;
        }

        public final String formatLongValue(Long l10) {
            if (l10 != null) {
                return l10.toString();
            }
            return null;
        }

        @NotNull
        public final String formatStringValue(String str) {
            if (str == null) {
                return "null";
            }
            return "\"" + str + "\"";
        }
    }

    public static final class IntProperty extends PropertyValue<Integer> {
        public IntProperty(int i10) {
            super(Integer.valueOf(i10));
        }

        public String getValue() {
            return StarsWebProperties.Companion.formatIntValue((Integer) getValue());
        }
    }

    public static final class JsProperty extends PropertyValue<String> {
        public JsProperty(String str) {
            super(str);
        }

        @NotNull
        public String getValue() {
            return StarsWebProperties.Companion.formatJsValue((String) getValue());
        }
    }

    public static final class LongProperty extends PropertyValue<Long> {
        public LongProperty(long j10) {
            super(Long.valueOf(j10));
        }

        public String getValue() {
            return StarsWebProperties.Companion.formatLongValue((Long) getValue());
        }
    }

    public interface Property {
        String getValue();
    }

    public static abstract class PropertyValue<T> implements Property, StarsWebProperties {
        private T value;

        public PropertyValue(T t10) {
            this.value = t10;
        }

        public final T getValue() {
            return this.value;
        }

        public final void setValue(T t10) {
            this.value = t10;
        }
    }

    public static final class StringProperty extends PropertyValue<String> {
        public StringProperty(String str) {
            super(str);
        }

        @NotNull
        public String getValue() {
            return StarsWebProperties.Companion.formatStringValue((String) getValue());
        }
    }
}
