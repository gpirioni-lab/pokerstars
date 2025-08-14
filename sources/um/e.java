package um;

import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import ml.i;
import nm.c;
import org.jetbrains.annotations.NotNull;

public enum e {
    BOOLEAN(i.BOOLEAN, "boolean", "Z", "java.lang.Boolean"),
    CHAR(i.CHAR, "char", "C", "java.lang.Character"),
    BYTE(i.BYTE, "byte", "B", "java.lang.Byte"),
    SHORT(i.SHORT, "short", "S", "java.lang.Short"),
    INT(i.INT, "int", "I", "java.lang.Integer"),
    FLOAT(i.FLOAT, "float", mpsrvConstants.PYRGenderFemale, "java.lang.Float"),
    LONG(i.LONG, "long", "J", "java.lang.Long"),
    DOUBLE(i.DOUBLE, "double", "D", "java.lang.Double");
    
    private static final Map<String, e> TYPE_BY_DESC = null;
    private static final Map<String, e> TYPE_BY_NAME = null;
    private static final Map<i, e> TYPE_BY_PRIMITIVE_TYPE = null;
    private static final Set<c> WRAPPERS_CLASS_NAMES = null;
    private final String desc;
    private final String name;
    private final i primitiveType;
    private final c wrapperFqName;

    static {
        int i10;
        WRAPPERS_CLASS_NAMES = new HashSet();
        TYPE_BY_NAME = new HashMap();
        TYPE_BY_PRIMITIVE_TYPE = new EnumMap(i.class);
        TYPE_BY_DESC = new HashMap();
        for (e eVar : values()) {
            WRAPPERS_CLASS_NAMES.add(eVar.getWrapperFqName());
            TYPE_BY_NAME.put(eVar.getJavaKeywordName(), eVar);
            TYPE_BY_PRIMITIVE_TYPE.put(eVar.getPrimitiveType(), eVar);
            TYPE_BY_DESC.put(eVar.getDesc(), eVar);
        }
    }

    private e(@NotNull i iVar, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        if (iVar == null) {
            $$$reportNull$$$0(6);
        }
        if (str == null) {
            $$$reportNull$$$0(7);
        }
        if (str2 == null) {
            $$$reportNull$$$0(8);
        }
        if (str3 == null) {
            $$$reportNull$$$0(9);
        }
        this.primitiveType = iVar;
        this.name = str;
        this.desc = str2;
        this.wrapperFqName = new c(str3);
    }

    @NotNull
    public static e get(@NotNull String str) {
        if (str == null) {
            $$$reportNull$$$0(1);
        }
        e eVar = TYPE_BY_NAME.get(str);
        if (eVar != null) {
            return eVar;
        }
        throw new AssertionError("Non-primitive type name passed: " + str);
    }

    @NotNull
    public String getDesc() {
        String str = this.desc;
        if (str == null) {
            $$$reportNull$$$0(12);
        }
        return str;
    }

    @NotNull
    public String getJavaKeywordName() {
        String str = this.name;
        if (str == null) {
            $$$reportNull$$$0(11);
        }
        return str;
    }

    @NotNull
    public i getPrimitiveType() {
        i iVar = this.primitiveType;
        if (iVar == null) {
            $$$reportNull$$$0(10);
        }
        return iVar;
    }

    @NotNull
    public c getWrapperFqName() {
        c cVar = this.wrapperFqName;
        if (cVar == null) {
            $$$reportNull$$$0(13);
        }
        return cVar;
    }

    @NotNull
    public static e get(@NotNull i iVar) {
        if (iVar == null) {
            $$$reportNull$$$0(3);
        }
        e eVar = TYPE_BY_PRIMITIVE_TYPE.get(iVar);
        if (eVar == null) {
            $$$reportNull$$$0(4);
        }
        return eVar;
    }
}
