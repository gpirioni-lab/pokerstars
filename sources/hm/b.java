package hm;

import com.pokerstars.mpsrv.mpsrvConstants;
import com.urbanairship.json.matchers.VersionMatcher;
import gm.s;
import hm.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import rm.f;
import xl.b0;

public class b implements s.c {

    /* renamed from: j  reason: collision with root package name */
    private static final boolean f41809j = mpsrvConstants.PYRC2LTrue.equals(System.getProperty("kotlin.ignore.old.metadata"));

    /* renamed from: k  reason: collision with root package name */
    private static final Map<nm.b, a.C0757a> f41810k;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public int[] f41811a = null;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f41812b = null;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f41813c = 0;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f41814d = null;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String[] f41815e = null;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public String[] f41816f = null;

    /* renamed from: g  reason: collision with root package name */
    private String[] f41817g = null;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public a.C0757a f41818h = null;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public String[] f41819i = null;

    /* renamed from: hm.b$b  reason: collision with other inner class name */
    private static abstract class C0759b implements s.b {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f41820a = new ArrayList();

        private static /* synthetic */ void f(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumEntryName";
            } else if (i10 == 2) {
                objArr[0] = "classLiteralValue";
            } else if (i10 != 3) {
                objArr[0] = "enumClassId";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            if (i10 == 2) {
                objArr[2] = "visitClassLiteral";
            } else if (i10 != 3) {
                objArr[2] = "visitEnum";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public void a() {
            g((String[]) this.f41820a.toArray(new String[0]));
        }

        public s.a b(@NotNull nm.b bVar) {
            if (bVar != null) {
                return null;
            }
            f(3);
            return null;
        }

        public void c(@NotNull f fVar) {
            if (fVar == null) {
                f(2);
            }
        }

        public void d(Object obj) {
            if (obj instanceof String) {
                this.f41820a.add((String) obj);
            }
        }

        public void e(@NotNull nm.b bVar, @NotNull nm.f fVar) {
            if (bVar == null) {
                f(0);
            }
            if (fVar == null) {
                f(1);
            }
        }

        /* access modifiers changed from: protected */
        public abstract void g(@NotNull String[] strArr);
    }

    private class c implements s.a {

        class a extends C0759b {
            a() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"}));
            }

            /* access modifiers changed from: protected */
            public void g(@NotNull String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                String[] unused = b.this.f41815e = strArr;
            }
        }

        /* renamed from: hm.b$c$b  reason: collision with other inner class name */
        class C0760b extends C0759b {
            C0760b() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"}));
            }

            /* access modifiers changed from: protected */
            public void g(@NotNull String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                String[] unused = b.this.f41816f = strArr;
            }
        }

        private c() {
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @NotNull
        private s.b h() {
            return new a();
        }

        @NotNull
        private s.b i() {
            return new C0760b();
        }

        public void a() {
        }

        public void b(nm.f fVar, @NotNull f fVar2) {
            if (fVar2 == null) {
                g(0);
            }
        }

        public void c(nm.f fVar, @NotNull nm.b bVar, @NotNull nm.f fVar2) {
            if (bVar == null) {
                g(1);
            }
            if (fVar2 == null) {
                g(2);
            }
        }

        public s.b d(nm.f fVar) {
            String str;
            if (fVar != null) {
                str = fVar.c();
            } else {
                str = null;
            }
            if ("d1".equals(str)) {
                return h();
            }
            if ("d2".equals(str)) {
                return i();
            }
            return null;
        }

        public s.a e(nm.f fVar, @NotNull nm.b bVar) {
            if (bVar != null) {
                return null;
            }
            g(3);
            return null;
        }

        public void f(nm.f fVar, Object obj) {
            if (fVar != null) {
                String c10 = fVar.c();
                if ("k".equals(c10)) {
                    if (obj instanceof Integer) {
                        a.C0757a unused = b.this.f41818h = a.C0757a.getById(((Integer) obj).intValue());
                    }
                } else if ("mv".equals(c10)) {
                    if (obj instanceof int[]) {
                        int[] unused2 = b.this.f41811a = (int[]) obj;
                    }
                } else if ("xs".equals(c10)) {
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (!str.isEmpty()) {
                            String unused3 = b.this.f41812b = str;
                        }
                    }
                } else if ("xi".equals(c10)) {
                    if (obj instanceof Integer) {
                        int unused4 = b.this.f41813c = ((Integer) obj).intValue();
                    }
                } else if ("pn".equals(c10) && (obj instanceof String)) {
                    String str2 = (String) obj;
                    if (!str2.isEmpty()) {
                        String unused5 = b.this.f41814d = str2;
                    }
                }
            }
        }
    }

    private class d implements s.a {

        class a extends C0759b {
            a() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1", "visitEnd"}));
            }

            /* access modifiers changed from: protected */
            public void g(@NotNull String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                String[] unused = b.this.f41819i = strArr;
            }
        }

        private d() {
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @NotNull
        private s.b h() {
            return new a();
        }

        public void a() {
        }

        public void b(nm.f fVar, @NotNull f fVar2) {
            if (fVar2 == null) {
                g(0);
            }
        }

        public void c(nm.f fVar, @NotNull nm.b bVar, @NotNull nm.f fVar2) {
            if (bVar == null) {
                g(1);
            }
            if (fVar2 == null) {
                g(2);
            }
        }

        public s.b d(nm.f fVar) {
            String str;
            if (fVar != null) {
                str = fVar.c();
            } else {
                str = null;
            }
            if ("b".equals(str)) {
                return h();
            }
            return null;
        }

        public s.a e(nm.f fVar, @NotNull nm.b bVar) {
            if (bVar != null) {
                return null;
            }
            g(3);
            return null;
        }

        public void f(nm.f fVar, Object obj) {
        }
    }

    private class e implements s.a {

        class a extends C0759b {
            a() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"}));
            }

            /* access modifiers changed from: protected */
            public void g(@NotNull String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                String[] unused = b.this.f41815e = strArr;
            }
        }

        /* renamed from: hm.b$e$b  reason: collision with other inner class name */
        class C0761b extends C0759b {
            C0761b() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"}));
            }

            /* access modifiers changed from: protected */
            public void g(@NotNull String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                String[] unused = b.this.f41816f = strArr;
            }
        }

        private e() {
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @NotNull
        private s.b h() {
            return new a();
        }

        @NotNull
        private s.b i() {
            return new C0761b();
        }

        public void a() {
        }

        public void b(nm.f fVar, @NotNull f fVar2) {
            if (fVar2 == null) {
                g(0);
            }
        }

        public void c(nm.f fVar, @NotNull nm.b bVar, @NotNull nm.f fVar2) {
            if (bVar == null) {
                g(1);
            }
            if (fVar2 == null) {
                g(2);
            }
        }

        public s.b d(nm.f fVar) {
            String str;
            if (fVar != null) {
                str = fVar.c();
            } else {
                str = null;
            }
            if ("data".equals(str) || "filePartClassNames".equals(str)) {
                return h();
            }
            if ("strings".equals(str)) {
                return i();
            }
            return null;
        }

        public s.a e(nm.f fVar, @NotNull nm.b bVar) {
            if (bVar != null) {
                return null;
            }
            g(3);
            return null;
        }

        public void f(nm.f fVar, Object obj) {
            String str;
            if (fVar != null) {
                String c10 = fVar.c();
                if (VersionMatcher.ALTERNATE_VERSION_KEY.equals(c10)) {
                    if (obj instanceof int[]) {
                        int[] unused = b.this.f41811a = (int[]) obj;
                    }
                } else if ("multifileClassName".equals(c10)) {
                    b bVar = b.this;
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    String unused2 = bVar.f41812b = str;
                }
            }
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f41810k = hashMap;
        hashMap.put(nm.b.m(new nm.c("kotlin.jvm.internal.KotlinClass")), a.C0757a.CLASS);
        hashMap.put(nm.b.m(new nm.c("kotlin.jvm.internal.KotlinFileFacade")), a.C0757a.FILE_FACADE);
        hashMap.put(nm.b.m(new nm.c("kotlin.jvm.internal.KotlinMultifileClass")), a.C0757a.MULTIFILE_CLASS);
        hashMap.put(nm.b.m(new nm.c("kotlin.jvm.internal.KotlinMultifileClassPart")), a.C0757a.MULTIFILE_CLASS_PART);
        hashMap.put(nm.b.m(new nm.c("kotlin.jvm.internal.KotlinSyntheticClass")), a.C0757a.SYNTHETIC_CLASS);
    }

    private static /* synthetic */ void d(int i10) {
        Object[] objArr = new Object[3];
        if (i10 != 1) {
            objArr[0] = "classId";
        } else {
            objArr[0] = "source";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        objArr[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    private boolean o() {
        a.C0757a aVar = this.f41818h;
        return aVar == a.C0757a.CLASS || aVar == a.C0757a.FILE_FACADE || aVar == a.C0757a.MULTIFILE_CLASS_PART;
    }

    public void a() {
    }

    public s.a c(@NotNull nm.b bVar, @NotNull a1 a1Var) {
        a.C0757a aVar;
        if (bVar == null) {
            d(0);
        }
        if (a1Var == null) {
            d(1);
        }
        nm.c b10 = bVar.b();
        if (b10.equals(b0.f46757a)) {
            return new c();
        }
        if (b10.equals(b0.f46775s)) {
            return new d();
        }
        if (f41809j || this.f41818h != null || (aVar = f41810k.get(bVar)) == null) {
            return null;
        }
        this.f41818h = aVar;
        return new e();
    }

    public a m(mm.e eVar) {
        boolean z10;
        byte[] bArr = null;
        if (this.f41818h == null || this.f41811a == null) {
            return null;
        }
        int[] iArr = this.f41811a;
        if ((this.f41813c & 8) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        mm.e eVar2 = new mm.e(iArr, z10);
        if (!eVar2.h(eVar)) {
            this.f41817g = this.f41815e;
            this.f41815e = null;
        } else if (o() && this.f41815e == null) {
            return null;
        }
        String[] strArr = this.f41819i;
        if (strArr != null) {
            bArr = mm.a.e(strArr);
        }
        return new a(this.f41818h, eVar2, this.f41815e, this.f41817g, this.f41816f, this.f41812b, this.f41813c, this.f41814d, bArr);
    }

    public a n() {
        return m(mm.e.f43998i);
    }
}
