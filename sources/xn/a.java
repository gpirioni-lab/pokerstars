package xn;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kn.a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.q0;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.reflect.d;
import kotlinx.serialization.internal.a1;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.c1;
import kotlinx.serialization.internal.c2;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.f;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.h0;
import kotlinx.serialization.internal.h2;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.i1;
import kotlinx.serialization.internal.k;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.k2;
import kotlinx.serialization.internal.l2;
import kotlinx.serialization.internal.n2;
import kotlinx.serialization.internal.o2;
import kotlinx.serialization.internal.q;
import kotlinx.serialization.internal.q2;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.r2;
import kotlinx.serialization.internal.t2;
import kotlinx.serialization.internal.u2;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.v2;
import kotlinx.serialization.internal.x0;
import kotlinx.serialization.internal.x1;
import kotlinx.serialization.internal.z;
import org.jetbrains.annotations.NotNull;
import sk.a0;
import sk.b0;
import sk.c0;
import sk.d0;
import sk.e0;
import sk.f0;
import sk.h0;
import sk.i0;
import sk.x;
import wn.c;

@Metadata(bv = {}, d1 = {"\u0000 \u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010&\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a@\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u001a@\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u001aZ\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000f0\u0002\"\u0004\b\u0000\u0010\t\"\u0004\b\u0001\u0010\n\"\u0004\b\u0002\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00020\u0002\u001a\u0010\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0002*\u00020\u0011\u001a\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002\u001a\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0002*\u00020\u0016\u001a\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0002\u001a\u0011\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0002H\u0007ø\u0001\u0000\u001a\u0010\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0002*\u00020\u001d\u001a\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0002\u001a\u0011\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0002H\u0007ø\u0001\u0000\u001a\u0010\u0010\n\u001a\b\u0012\u0004\u0012\u00020%0\u0002*\u00020$\u001a\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0002\u001a\u0011\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0002H\u0007ø\u0001\u0000\u001a\u0010\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020+0\u0002*\u00020*\u001a\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0002\u001a\u0011\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u0002H\u0007ø\u0001\u0000\u001a\u0010\u0010\t\u001a\b\u0012\u0004\u0012\u0002010\u0002*\u000200\u001a\f\u00103\u001a\b\u0012\u0004\u0012\u0002020\u0002\u001a\u0010\u00106\u001a\b\u0012\u0004\u0012\u0002050\u0002*\u000204\u001a\f\u00108\u001a\b\u0012\u0004\u0012\u0002070\u0002\u001a\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\u0002*\u000209¢\u0006\u0004\b;\u0010<\u001a\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u0002\u001a\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u0002*\u00020?¢\u0006\u0004\b@\u0010A\u001a\u0010\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\u0002*\u00020B\u001aF\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010J0\u0002\"\b\b\u0000\u0010F*\u00020E\"\n\b\u0001\u0010D*\u0004\u0018\u00018\u00002\f\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00000G2\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0007\u001a&\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000L0\u0002\"\u0004\b\u0000\u0010F2\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u001a&\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000N0\u0002\"\u0004\b\u0000\u0010F2\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u001a@\u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010P0\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u001a\u0013\u0010T\u001a\b\u0012\u0004\u0012\u00020S0\u0002*\u00020Rø\u0001\u0000\u001a\u0013\u0010W\u001a\b\u0012\u0004\u0012\u00020V0\u0002*\u00020Uø\u0001\u0000\u001a\u0013\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0\u0002*\u00020Xø\u0001\u0000\u001a\u0013\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0\u0002*\u00020[ø\u0001\u0000\u001a\u0013\u0010`\u001a\b\u0012\u0004\u0012\u00020_0\u0002*\u00020^ø\u0001\u0000\"3\u0010e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002\"\b\b\u0000\u0010F*\u00020E*\b\u0012\u0004\u0012\u00028\u00000\u00028F¢\u0006\f\u0012\u0004\bc\u0010d\u001a\u0004\ba\u0010b\u0002\u0004\n\u0002\b\u0019¨\u0006f"}, d2 = {"K", "V", "Lwn/c;", "keySerializer", "valueSerializer", "Lkotlin/Pair;", "l", "", "j", "A", "B", "C", "aSerializer", "bSerializer", "cSerializer", "Lsk/x;", "o", "Lkotlin/Char$Companion;", "", "y", "", "d", "Lkotlin/Byte$Companion;", "", "x", "", "c", "Lsk/b0;", "p", "Lkotlin/Short$Companion;", "", "D", "", "n", "Lsk/i0;", "s", "Lkotlin/Int$Companion;", "", "", "g", "Lsk/d0;", "q", "Lkotlin/Long$Companion;", "", "", "i", "Lsk/f0;", "r", "Lkotlin/Float$Companion;", "", "", "f", "Lkotlin/Double$Companion;", "", "z", "", "e", "Lkotlin/Boolean$Companion;", "", "w", "(Lkotlin/jvm/internal/d;)Lwn/c;", "", "b", "", "v", "(Lkotlin/Unit;)Lwn/c;", "Lkotlin/String$Companion;", "", "E", "", "T", "Lkotlin/reflect/d;", "kClass", "elementSerializer", "", "a", "", "h", "", "m", "", "k", "Lsk/c0$a;", "Lsk/c0;", "G", "Lsk/e0$a;", "Lsk/e0;", "H", "Lsk/a0$a;", "Lsk/a0;", "F", "Lsk/h0$a;", "Lsk/h0;", "I", "Lkn/a$a;", "Lkn/a;", "u", "t", "(Lwn/c;)Lwn/c;", "getNullable$annotations", "(Lwn/c;)V", "nullable", "kotlinx-serialization-core"}, k = 2, mv = {1, 7, 1})
public final class a {
    @NotNull
    public static final c<Float> A(@NotNull l lVar) {
        return h0.f43520a;
    }

    @NotNull
    public static final c<Integer> B(@NotNull r rVar) {
        return r0.f43577a;
    }

    @NotNull
    public static final c<Long> C(@NotNull u uVar) {
        return b1.f43468a;
    }

    @NotNull
    public static final c<Short> D(@NotNull q0 q0Var) {
        return d2.f43493a;
    }

    @NotNull
    public static final c<String> E(@NotNull s0 s0Var) {
        return e2.f43502a;
    }

    @NotNull
    public static final c<a0> F(@NotNull a0.a aVar) {
        return l2.f43553a;
    }

    @NotNull
    public static final c<c0> G(@NotNull c0.a aVar) {
        return o2.f43564a;
    }

    @NotNull
    public static final c<e0> H(@NotNull e0.a aVar) {
        return r2.f43580a;
    }

    @NotNull
    public static final c<sk.h0> I(@NotNull h0.a aVar) {
        return u2.f43595a;
    }

    @NotNull
    public static final <T, E extends T> c<E[]> a(@NotNull d<T> dVar, @NotNull c<E> cVar) {
        return new x1(dVar, cVar);
    }

    @NotNull
    public static final c<boolean[]> b() {
        return h.f43519c;
    }

    @NotNull
    public static final c<byte[]> c() {
        return k.f43544c;
    }

    @NotNull
    public static final c<char[]> d() {
        return q.f43572c;
    }

    @NotNull
    public static final c<double[]> e() {
        return z.f43617c;
    }

    @NotNull
    public static final c<float[]> f() {
        return g0.f43517c;
    }

    @NotNull
    public static final c<int[]> g() {
        return kotlinx.serialization.internal.q0.f43573c;
    }

    @NotNull
    public static final <T> c<List<T>> h(@NotNull c<T> cVar) {
        return new f(cVar);
    }

    @NotNull
    public static final c<long[]> i() {
        return a1.f43465c;
    }

    @NotNull
    public static final <K, V> c<Map.Entry<K, V>> j(@NotNull c<K> cVar, @NotNull c<V> cVar2) {
        return new c1(cVar, cVar2);
    }

    @NotNull
    public static final <K, V> c<Map<K, V>> k(@NotNull c<K> cVar, @NotNull c<V> cVar2) {
        return new v0(cVar, cVar2);
    }

    @NotNull
    public static final <K, V> c<Pair<K, V>> l(@NotNull c<K> cVar, @NotNull c<V> cVar2) {
        return new k1(cVar, cVar2);
    }

    @NotNull
    public static final <T> c<Set<T>> m(@NotNull c<T> cVar) {
        return new x0(cVar);
    }

    @NotNull
    public static final c<short[]> n() {
        return c2.f43483c;
    }

    @NotNull
    public static final <A, B, C> c<x<A, B, C>> o(@NotNull c<A> cVar, @NotNull c<B> cVar2, @NotNull c<C> cVar3) {
        return new h2(cVar, cVar2, cVar3);
    }

    @NotNull
    public static final c<b0> p() {
        return k2.f43549c;
    }

    @NotNull
    public static final c<d0> q() {
        return n2.f43560c;
    }

    @NotNull
    public static final c<f0> r() {
        return q2.f43574c;
    }

    @NotNull
    public static final c<i0> s() {
        return t2.f43592c;
    }

    @NotNull
    public static final <T> c<T> t(@NotNull c<T> cVar) {
        return cVar.getDescriptor().b() ? cVar : new i1(cVar);
    }

    @NotNull
    public static final c<kn.a> u(@NotNull a.C0778a aVar) {
        return kotlinx.serialization.internal.b0.f43466a;
    }

    @NotNull
    public static final c<Unit> v(@NotNull Unit unit) {
        return v2.f43600b;
    }

    @NotNull
    public static final c<Boolean> w(@NotNull kotlin.jvm.internal.d dVar) {
        return i.f43529a;
    }

    @NotNull
    public static final c<Byte> x(@NotNull e eVar) {
        return kotlinx.serialization.internal.l.f43550a;
    }

    @NotNull
    public static final c<Character> y(@NotNull g gVar) {
        return kotlinx.serialization.internal.r.f43575a;
    }

    @NotNull
    public static final c<Double> z(@NotNull kotlin.jvm.internal.k kVar) {
        return kotlinx.serialization.internal.a0.f43463a;
    }
}
