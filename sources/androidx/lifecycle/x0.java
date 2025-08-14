package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o2.a;
import org.jetbrains.annotations.NotNull;

public class x0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a1 f6015a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final b f6016b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final o2.a f6017c;

    public interface b {
        @NotNull
        <T extends u0> T create(@NotNull Class<T> cls);

        @NotNull
        <T extends u0> T create(@NotNull Class<T> cls, @NotNull o2.a aVar);
    }

    public static class c implements b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f6023a = new a((DefaultConstructorMarker) null);
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public static c f6024b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final a.b<String> f6025c = a.C0083a.f6026a;

        public static final class a {

            /* renamed from: androidx.lifecycle.x0$c$a$a  reason: collision with other inner class name */
            private static final class C0083a implements a.b<String> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final C0083a f6026a = new C0083a();

                private C0083a() {
                }
            }

            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final c a() {
                if (c.f6024b == null) {
                    c.f6024b = new c();
                }
                return c.f6024b;
            }
        }

        @NotNull
        public <T extends u0> T create(@NotNull Class<T> cls) {
            try {
                return (u0) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (NoSuchMethodException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (IllegalAccessException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            }
        }

        public /* synthetic */ u0 create(Class cls, o2.a aVar) {
            return y0.b(this, cls, aVar);
        }
    }

    public static class d {
        public void onRequery(@NotNull u0 u0Var) {
        }
    }

    public x0(@NotNull a1 a1Var, @NotNull b bVar) {
        this(a1Var, bVar, (o2.a) null, 4, (DefaultConstructorMarker) null);
    }

    public x0(@NotNull a1 a1Var, @NotNull b bVar, @NotNull o2.a aVar) {
        this.f6015a = a1Var;
        this.f6016b = bVar;
        this.f6017c = aVar;
    }

    @NotNull
    public <T extends u0> T a(@NotNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @NotNull
    public <T extends u0> T b(@NotNull String str, @NotNull Class<T> cls) {
        T t10;
        d dVar;
        T b10 = this.f6015a.b(str);
        if (cls.isInstance(b10)) {
            b bVar = this.f6016b;
            if (bVar instanceof d) {
                dVar = (d) bVar;
            } else {
                dVar = null;
            }
            if (dVar != null) {
                dVar.onRequery(b10);
            }
            return b10;
        }
        o2.d dVar2 = new o2.d(this.f6017c);
        dVar2.c(c.f6025c, str);
        try {
            t10 = this.f6016b.create(cls, dVar2);
        } catch (AbstractMethodError unused) {
            t10 = this.f6016b.create(cls);
        }
        this.f6015a.d(str, t10);
        return t10;
    }

    public static class a extends c {
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final C0081a f6018e = new C0081a((DefaultConstructorMarker) null);
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public static a f6019f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        public static final a.b<Application> f6020g = C0081a.C0082a.f6022a;

        /* renamed from: d  reason: collision with root package name */
        private final Application f6021d;

        /* renamed from: androidx.lifecycle.x0$a$a  reason: collision with other inner class name */
        public static final class C0081a {

            /* renamed from: androidx.lifecycle.x0$a$a$a  reason: collision with other inner class name */
            private static final class C0082a implements a.b<Application> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final C0082a f6022a = new C0082a();

                private C0082a() {
                }
            }

            private C0081a() {
            }

            public /* synthetic */ C0081a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final b a(@NotNull b1 b1Var) {
                if (b1Var instanceof l) {
                    return ((l) b1Var).getDefaultViewModelProviderFactory();
                }
                return c.f6023a.a();
            }

            @NotNull
            public final a b(@NotNull Application application) {
                if (a.f6019f == null) {
                    a.f6019f = new a(application);
                }
                return a.f6019f;
            }
        }

        private a(Application application, int i10) {
            this.f6021d = application;
        }

        private final <T extends u0> T e(Class<T> cls, Application application) {
            if (!b.class.isAssignableFrom(cls)) {
                return super.create(cls);
            }
            try {
                return (u0) cls.getConstructor(new Class[]{Application.class}).newInstance(new Object[]{application});
            } catch (NoSuchMethodException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            }
        }

        @NotNull
        public <T extends u0> T create(@NotNull Class<T> cls, @NotNull o2.a aVar) {
            if (this.f6021d != null) {
                return create(cls);
            }
            Application application = (Application) aVar.a(f6020g);
            if (application != null) {
                return e(cls, application);
            }
            if (!b.class.isAssignableFrom(cls)) {
                return super.create(cls);
            }
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }

        public a() {
            this((Application) null, 0);
        }

        public a(@NotNull Application application) {
            this(application, 0);
        }

        @NotNull
        public <T extends u0> T create(@NotNull Class<T> cls) {
            Application application = this.f6021d;
            if (application != null) {
                return e(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x0(a1 a1Var, b bVar, o2.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(a1Var, bVar, (i10 & 4) != 0 ? a.C0185a.f13160b : aVar);
    }

    public x0(@NotNull b1 b1Var) {
        this(b1Var.getViewModelStore(), a.f6018e.a(b1Var), z0.a(b1Var));
    }

    public x0(@NotNull b1 b1Var, @NotNull b bVar) {
        this(b1Var.getViewModelStore(), bVar, z0.a(b1Var));
    }
}
