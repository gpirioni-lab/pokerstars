package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

public enum n {
    CLASS("class", false, 2, (boolean) null),
    ANNOTATION_CLASS("annotation class", false, 2, (boolean) null),
    TYPE_PARAMETER("type parameter", false),
    PROPERTY("property", false, 2, (boolean) null),
    FIELD("field", false, 2, (boolean) null),
    LOCAL_VARIABLE("local variable", false, 2, (boolean) null),
    VALUE_PARAMETER("value parameter", false, 2, (boolean) null),
    CONSTRUCTOR("constructor", false, 2, (boolean) null),
    FUNCTION("function", false, 2, (boolean) null),
    PROPERTY_GETTER("getter", false, 2, (boolean) null),
    PROPERTY_SETTER("setter", false, 2, (boolean) null),
    TYPE("type usage", false),
    EXPRESSION("expression", false),
    FILE("file", false),
    TYPEALIAS("typealias", false),
    TYPE_PROJECTION("type projection", false),
    STAR_PROJECTION("star projection", false),
    PROPERTY_PARAMETER("property constructor parameter", false),
    CLASS_ONLY("class", false),
    OBJECT("object", false),
    STANDALONE_OBJECT("standalone object", false),
    COMPANION_OBJECT("companion object", false),
    INTERFACE("interface", false),
    ENUM_CLASS("enum class", false),
    ENUM_ENTRY("enum entry", false),
    LOCAL_CLASS("local class", false),
    LOCAL_FUNCTION("local function", false),
    MEMBER_FUNCTION("member function", false),
    TOP_LEVEL_FUNCTION("top level function", false),
    MEMBER_PROPERTY("member property", false),
    MEMBER_PROPERTY_WITH_BACKING_FIELD("member property with backing field", false),
    MEMBER_PROPERTY_WITH_DELEGATE("member property with delegate", false),
    MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE("member property without backing field or delegate", false),
    TOP_LEVEL_PROPERTY("top level property", false),
    TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD("top level property with backing field", false),
    TOP_LEVEL_PROPERTY_WITH_DELEGATE("top level property with delegate", false),
    TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE("top level property without backing field or delegate", false),
    BACKING_FIELD("backing field", false, 2, (boolean) null),
    INITIALIZER("initializer", false),
    DESTRUCTURING_DECLARATION("destructuring declaration", false),
    LAMBDA_EXPRESSION("lambda expression", false),
    ANONYMOUS_FUNCTION("anonymous function", false),
    OBJECT_LITERAL("object literal", false);
    
    @NotNull
    private static final Set<n> ALL_TARGET_SET = null;
    @NotNull
    private static final List<n> ANNOTATION_CLASS_LIST = null;
    @NotNull
    private static final List<n> CLASS_LIST = null;
    @NotNull
    private static final List<n> COMPANION_OBJECT_LIST = null;
    @NotNull
    public static final a Companion = null;
    @NotNull
    private static final Set<n> DEFAULT_TARGET_SET = null;
    @NotNull
    private static final List<n> ENUM_ENTRY_LIST = null;
    @NotNull
    private static final List<n> ENUM_LIST = null;
    @NotNull
    private static final List<n> FILE_LIST = null;
    @NotNull
    private static final List<n> FUNCTION_LIST = null;
    @NotNull
    private static final List<n> INTERFACE_LIST = null;
    @NotNull
    private static final List<n> LOCAL_CLASS_LIST = null;
    @NotNull
    private static final List<n> OBJECT_LIST = null;
    @NotNull
    private static final List<n> PROPERTY_GETTER_LIST = null;
    @NotNull
    private static final List<n> PROPERTY_SETTER_LIST = null;
    @NotNull
    private static final Map<e, n> USE_SITE_MAPPING = null;
    @NotNull
    private static final HashMap<String, n> map = null;
    @NotNull
    private final String description;
    private final boolean isDefault;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Companion = new a((DefaultConstructorMarker) null);
        map = new HashMap<>();
        for (n nVar : values()) {
            map.put(nVar.name(), nVar);
        }
        n[] values = values();
        ArrayList arrayList = new ArrayList();
        for (n nVar2 : values) {
            if (nVar2.isDefault) {
                arrayList.add(nVar2);
            }
        }
        DEFAULT_TARGET_SET = z.X0(arrayList);
        ALL_TARGET_SET = m.E0(values());
        n nVar3 = CLASS;
        ANNOTATION_CLASS_LIST = r.m(ANNOTATION_CLASS, nVar3);
        LOCAL_CLASS_LIST = r.m(LOCAL_CLASS, nVar3);
        CLASS_LIST = r.m(CLASS_ONLY, nVar3);
        n nVar4 = OBJECT;
        COMPANION_OBJECT_LIST = r.m(COMPANION_OBJECT, nVar4, nVar3);
        OBJECT_LIST = r.m(STANDALONE_OBJECT, nVar4, nVar3);
        INTERFACE_LIST = r.m(INTERFACE, nVar3);
        ENUM_LIST = r.m(ENUM_CLASS, nVar3);
        n nVar5 = PROPERTY;
        n nVar6 = FIELD;
        ENUM_ENTRY_LIST = r.m(ENUM_ENTRY, nVar5, nVar6);
        n nVar7 = PROPERTY_SETTER;
        PROPERTY_SETTER_LIST = q.e(nVar7);
        n nVar8 = PROPERTY_GETTER;
        PROPERTY_GETTER_LIST = q.e(nVar8);
        FUNCTION_LIST = q.e(FUNCTION);
        n nVar9 = FILE;
        FILE_LIST = q.e(nVar9);
        e eVar = e.CONSTRUCTOR_PARAMETER;
        n nVar10 = VALUE_PARAMETER;
        USE_SITE_MAPPING = n0.l(y.a(eVar, nVar10), y.a(e.FIELD, nVar6), y.a(e.PROPERTY, nVar5), y.a(e.FILE, nVar9), y.a(e.PROPERTY_GETTER, nVar8), y.a(e.PROPERTY_SETTER, nVar7), y.a(e.RECEIVER, nVar10), y.a(e.SETTER_PARAMETER, nVar10), y.a(e.PROPERTY_DELEGATE_FIELD, nVar6));
    }

    private n(String str, boolean z10) {
        this.description = str;
        this.isDefault = z10;
    }
}
