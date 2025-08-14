package s6;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.util.ClassUtil;

public class d extends f {
    private static final long serialVersionUID = 1;

    /* renamed from: e  reason: collision with root package name */
    protected final n f14915e;

    protected d(DeserializationContext deserializationContext, String str, n nVar) {
        super(deserializationContext.I(), str);
        this.f14915e = nVar;
    }

    public static d t(DeserializationContext deserializationContext, n nVar, JavaType javaType) {
        d dVar = new d(deserializationContext, String.format("Invalid `null` value encountered for property %s", new Object[]{ClassUtil.V(nVar, "<UNKNOWN>")}), nVar);
        if (javaType != null) {
            dVar.s(javaType);
        }
        return dVar;
    }
}
