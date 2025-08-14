package u6;

import java.util.EnumSet;

public enum a {
    MISSING_VALUES_AS_NULLS,
    REMOVE_NONE_EXISTING_ARRAY_ELEMENT,
    ALLOW_MISSING_TARGET_OBJECT_ON_REPLACE;

    public static EnumSet<a> defaults() {
        return EnumSet.noneOf(a.class);
    }
}
