package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.util.VersionUtil;
import com.fasterxml.jackson.databind.c;
import java.io.IOException;
import q6.b;

public abstract class TypeSerializer {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10134a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.fasterxml.jackson.annotation.x$a[] r0 = com.fasterxml.jackson.annotation.x.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10134a = r0
                com.fasterxml.jackson.annotation.x$a r1 = com.fasterxml.jackson.annotation.x.a.EXISTING_PROPERTY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10134a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.annotation.x$a r1 = com.fasterxml.jackson.annotation.x.a.EXTERNAL_PROPERTY     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10134a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.annotation.x$a r1 = com.fasterxml.jackson.annotation.x.a.PROPERTY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10134a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.fasterxml.jackson.annotation.x$a r1 = com.fasterxml.jackson.annotation.x.a.WRAPPER_ARRAY     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10134a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.fasterxml.jackson.annotation.x$a r1 = com.fasterxml.jackson.annotation.x.a.WRAPPER_OBJECT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.jsontype.TypeSerializer.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: protected */
    public final void _writeLegacySuffix(JsonGenerator jsonGenerator, b bVar) throws IOException {
        bVar.f13974g = !jsonGenerator.g();
        h(jsonGenerator, bVar);
    }

    public abstract TypeSerializer a(c cVar);

    public abstract String b();

    public abstract x.a c();

    public b d(Object obj, h hVar) {
        b bVar = new b(obj, hVar);
        int i10 = a.f10134a[c().ordinal()];
        if (i10 == 1) {
            bVar.f13972e = b.a.PAYLOAD_PROPERTY;
            bVar.f13971d = b();
        } else if (i10 == 2) {
            bVar.f13972e = b.a.PARENT_PROPERTY;
            bVar.f13971d = b();
        } else if (i10 == 3) {
            bVar.f13972e = b.a.METADATA_PROPERTY;
            bVar.f13971d = b();
        } else if (i10 == 4) {
            bVar.f13972e = b.a.WRAPPER_ARRAY;
        } else if (i10 != 5) {
            VersionUtil.c();
        } else {
            bVar.f13972e = b.a.WRAPPER_OBJECT;
        }
        return bVar;
    }

    public b e(Object obj, h hVar, Object obj2) {
        b d10 = d(obj, hVar);
        d10.f13970c = obj2;
        return d10;
    }

    public b f(Object obj, Class<?> cls, h hVar) {
        b d10 = d(obj, hVar);
        d10.f13969b = cls;
        return d10;
    }

    public abstract b g(JsonGenerator jsonGenerator, b bVar) throws IOException;

    public abstract b h(JsonGenerator jsonGenerator, b bVar) throws IOException;
}
