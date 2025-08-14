package yl;

import em.l;
import em.n;
import em.q;
import nm.c;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.u0;
import pl.z0;

public interface g {

    /* renamed from: a  reason: collision with root package name */
    public static final g f46928a = new a();

    static class a implements g {
        a() {
        }

        private static /* synthetic */ void f(int i10) {
            Object[] objArr = new Object[3];
            switch (i10) {
                case 1:
                    objArr[0] = "member";
                    break;
                case 2:
                case 4:
                case 6:
                case 8:
                    objArr[0] = "descriptor";
                    break;
                case 3:
                    objArr[0] = "element";
                    break;
                case 5:
                    objArr[0] = "field";
                    break;
                case 7:
                    objArr[0] = "javaClass";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
            switch (i10) {
                case 1:
                case 2:
                    objArr[2] = "recordMethod";
                    break;
                case 3:
                case 4:
                    objArr[2] = "recordConstructor";
                    break;
                case 5:
                case 6:
                    objArr[2] = "recordField";
                    break;
                case 7:
                case 8:
                    objArr[2] = "recordClass";
                    break;
                default:
                    objArr[2] = "getClassResolvedFromSource";
                    break;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public void a(@NotNull n nVar, @NotNull u0 u0Var) {
            if (nVar == null) {
                f(5);
            }
            if (u0Var == null) {
                f(6);
            }
        }

        public void b(@NotNull em.g gVar, @NotNull e eVar) {
            if (gVar == null) {
                f(7);
            }
            if (eVar == null) {
                f(8);
            }
        }

        public e c(@NotNull c cVar) {
            if (cVar != null) {
                return null;
            }
            f(0);
            return null;
        }

        public void d(@NotNull q qVar, @NotNull z0 z0Var) {
            if (qVar == null) {
                f(1);
            }
            if (z0Var == null) {
                f(2);
            }
        }

        public void e(@NotNull l lVar, @NotNull pl.l lVar2) {
            if (lVar == null) {
                f(3);
            }
            if (lVar2 == null) {
                f(4);
            }
        }
    }

    void a(@NotNull n nVar, @NotNull u0 u0Var);

    void b(@NotNull em.g gVar, @NotNull e eVar);

    e c(@NotNull c cVar);

    void d(@NotNull q qVar, @NotNull z0 z0Var);

    void e(@NotNull l lVar, @NotNull pl.l lVar2);
}
