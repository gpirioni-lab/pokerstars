package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public enum e {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);
    
    @NotNull
    public static final Set<e> ALL = null;
    @NotNull
    public static final Set<e> ALL_EXCEPT_ANNOTATIONS = null;
    @NotNull
    public static final a Companion = null;
    private final boolean includeByDefault;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i10;
        Companion = new a((DefaultConstructorMarker) null);
        e[] values = values();
        ArrayList arrayList = new ArrayList();
        for (e eVar : values) {
            if (eVar.includeByDefault) {
                arrayList.add(eVar);
            }
        }
        ALL_EXCEPT_ANNOTATIONS = z.X0(arrayList);
        ALL = m.E0(values());
    }

    private e(boolean z10) {
        this.includeByDefault = z10;
    }
}
