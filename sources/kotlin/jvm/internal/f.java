package kotlin.jvm.internal;

import bl.b;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.reflect.c;
import kotlin.reflect.k;
import kotlin.reflect.p;
import kotlin.reflect.q;
import kotlin.reflect.s;

public abstract class f implements c, Serializable {
    public static final Object NO_RECEIVER = a.f39132a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient c reflected;
    private final String signature;

    private static class a implements Serializable {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final a f39132a = new a();

        private a() {
        }

        private Object readResolve() throws ObjectStreamException {
            return f39132a;
        }
    }

    public f() {
        this(NO_RECEIVER);
    }

    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public c compute() {
        c cVar = this.reflected;
        if (cVar != null) {
            return cVar;
        }
        c computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    /* access modifiers changed from: protected */
    public abstract c computeReflected();

    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public kotlin.reflect.f getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (this.isTopLevel) {
            return n0.c(cls);
        }
        return n0.b(cls);
    }

    public List<k> getParameters() {
        return getReflected().getParameters();
    }

    /* access modifiers changed from: protected */
    public c getReflected() {
        c compute = compute();
        if (compute != this) {
            return compute;
        }
        throw new b();
    }

    public p getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    public List<q> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    public s getVisibility() {
        return getReflected().getVisibility();
    }

    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    public boolean isFinal() {
        return getReflected().isFinal();
    }

    public boolean isOpen() {
        return getReflected().isOpen();
    }

    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    protected f(Object obj) {
        this(obj, (Class) null, (String) null, (String) null, false);
    }

    protected f(Object obj, Class cls, String str, String str2, boolean z10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z10;
    }
}
