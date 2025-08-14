package yl;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.b;
import pl.d;
import pl.e;
import pl.j1;
import pm.i;
import pm.k;
import ym.q;

public final class a {

    /* renamed from: yl.a$a  reason: collision with other inner class name */
    static class C0877a extends i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q f46903a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Set f46904b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f46905c;

        /* renamed from: yl.a$a$a  reason: collision with other inner class name */
        class C0878a implements Function1<b, Unit> {
            C0878a() {
            }

            private static /* synthetic */ void a(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"}));
            }

            /* renamed from: b */
            public Unit invoke(@NotNull b bVar) {
                if (bVar == null) {
                    a(0);
                }
                C0877a.this.f46903a.a(bVar);
                return Unit.f39065a;
            }
        }

        C0877a(q qVar, Set set, boolean z10) {
            this.f46903a = qVar;
            this.f46904b = set;
            this.f46905c = z10;
        }

        private static /* synthetic */ void f(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "fromSuper";
            } else if (i10 == 2) {
                objArr[0] = "fromCurrent";
            } else if (i10 == 3) {
                objArr[0] = "member";
            } else if (i10 != 4) {
                objArr[0] = "fakeOverride";
            } else {
                objArr[0] = "overridden";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "conflict";
            } else if (i10 == 3 || i10 == 4) {
                objArr[2] = "setOverriddenDescriptors";
            } else {
                objArr[2] = "addFakeOverride";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public void a(@NotNull b bVar) {
            if (bVar == null) {
                f(0);
            }
            k.K(bVar, new C0878a());
            this.f46904b.add(bVar);
        }

        public void d(@NotNull b bVar, @NotNull Collection<? extends b> collection) {
            if (bVar == null) {
                f(3);
            }
            if (collection == null) {
                f(4);
            }
            if (!this.f46905c || bVar.getKind() == b.a.FAKE_OVERRIDE) {
                super.d(bVar, collection);
            }
        }

        public void e(@NotNull b bVar, @NotNull b bVar2) {
            if (bVar == null) {
                f(1);
            }
            if (bVar2 == null) {
                f(2);
            }
        }
    }

    private static /* synthetic */ void a(int i10) {
        String str = i10 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i10 != 18 ? 3 : 2)];
        switch (i10) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
            default:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
        }
        if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i10) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String format = String.format(str, objArr);
        throw (i10 != 18 ? new IllegalArgumentException(format) : new IllegalStateException(format));
    }

    public static j1 b(@NotNull f fVar, @NotNull e eVar) {
        if (fVar == null) {
            a(19);
        }
        if (eVar == null) {
            a(20);
        }
        Collection<d> j10 = eVar.j();
        if (j10.size() != 1) {
            return null;
        }
        for (j1 next : j10.iterator().next().h()) {
            if (next.getName().equals(fVar)) {
                return next;
            }
        }
        return null;
    }

    @NotNull
    private static <D extends b> Collection<D> c(@NotNull f fVar, @NotNull Collection<D> collection, @NotNull Collection<D> collection2, @NotNull e eVar, @NotNull q qVar, @NotNull k kVar, boolean z10) {
        if (fVar == null) {
            a(12);
        }
        if (collection == null) {
            a(13);
        }
        if (collection2 == null) {
            a(14);
        }
        if (eVar == null) {
            a(15);
        }
        if (qVar == null) {
            a(16);
        }
        if (kVar == null) {
            a(17);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        kVar.v(fVar, collection, collection2, eVar, new C0877a(qVar, linkedHashSet, z10));
        return linkedHashSet;
    }

    @NotNull
    public static <D extends b> Collection<D> d(@NotNull f fVar, @NotNull Collection<D> collection, @NotNull Collection<D> collection2, @NotNull e eVar, @NotNull q qVar, @NotNull k kVar) {
        if (fVar == null) {
            a(0);
        }
        if (collection == null) {
            a(1);
        }
        if (collection2 == null) {
            a(2);
        }
        if (eVar == null) {
            a(3);
        }
        if (qVar == null) {
            a(4);
        }
        if (kVar == null) {
            a(5);
        }
        return c(fVar, collection, collection2, eVar, qVar, kVar, false);
    }

    @NotNull
    public static <D extends b> Collection<D> e(@NotNull f fVar, @NotNull Collection<D> collection, @NotNull Collection<D> collection2, @NotNull e eVar, @NotNull q qVar, @NotNull k kVar) {
        if (fVar == null) {
            a(6);
        }
        if (collection == null) {
            a(7);
        }
        if (collection2 == null) {
            a(8);
        }
        if (eVar == null) {
            a(9);
        }
        if (qVar == null) {
            a(10);
        }
        if (kVar == null) {
            a(11);
        }
        return c(fVar, collection, collection2, eVar, qVar, kVar, true);
    }
}
