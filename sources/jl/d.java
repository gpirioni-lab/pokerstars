package jl;

import im.i;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.o;
import kotlin.reflect.f;
import kotlin.reflect.g;
import kotlin.reflect.jvm.internal.g0;
import kotlin.reflect.jvm.internal.h;
import kotlin.reflect.jvm.internal.p;
import mm.e;
import org.jetbrains.annotations.NotNull;
import pl.z0;
import ym.v;

public final class d {

    /* synthetic */ class a extends o implements Function2<v, i, z0> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f11822a = new a();

        a() {
            super(2);
        }

        @NotNull
        public final String getName() {
            return "loadFunction";
        }

        @NotNull
        public final f getOwner() {
            return n0.b(v.class);
        }

        @NotNull
        public final String getSignature() {
            return "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;";
        }

        @NotNull
        /* renamed from: j */
        public final z0 invoke(@NotNull v vVar, @NotNull i iVar) {
            return vVar.j(iVar);
        }
    }

    public static final <R> g<R> a(@NotNull sk.g<? extends R> gVar) {
        boolean z10;
        Metadata metadata = (Metadata) gVar.getClass().getAnnotation(Metadata.class);
        if (metadata == null) {
            return null;
        }
        String[] d12 = metadata.d1();
        boolean z11 = true;
        if (d12.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            d12 = null;
        }
        if (d12 == null) {
            return null;
        }
        Pair<mm.f, i> j10 = mm.i.j(d12, metadata.d2());
        mm.f a10 = j10.a();
        i b10 = j10.b();
        int[] mv = metadata.mv();
        if ((metadata.xi() & 8) == 0) {
            z11 = false;
        }
        return new p(h.f42622d, (z0) g0.h(gVar.getClass(), b10, a10, new km.g(b10.h0()), new e(mv, z11), a.f11822a));
    }
}
