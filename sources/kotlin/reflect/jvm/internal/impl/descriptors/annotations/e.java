package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import com.urbanairship.channel.AttributeMutation;
import hn.a;
import org.jetbrains.annotations.NotNull;

public enum e {
    FIELD((String) null, 1, (String) null),
    FILE((String) null, 1, (String) null),
    PROPERTY((String) null, 1, (String) null),
    PROPERTY_GETTER("get"),
    PROPERTY_SETTER(AttributeMutation.ATTRIBUTE_ACTION_SET),
    RECEIVER((String) null, 1, (String) null),
    CONSTRUCTOR_PARAMETER("param"),
    SETTER_PARAMETER("setparam"),
    PROPERTY_DELEGATE_FIELD("delegate");
    
    @NotNull
    private final String renderName;

    private e(String str) {
        this.renderName = str == null ? a.f(name()) : str;
    }

    @NotNull
    public final String getRenderName() {
        return this.renderName;
    }
}
