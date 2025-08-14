package okio;

import com.google.common.primitives.UnsignedBytes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class s extends c<h> implements RandomAccess {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f44253d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final h[] f44254b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final int[] f44255c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(long j10, e eVar, int i10, List<? extends h> list, int i11, int i12, List<Integer> list2) {
            boolean z10;
            int i13;
            int i14;
            boolean z11;
            int i15;
            int i16;
            e eVar2;
            boolean z12;
            e eVar3 = eVar;
            int i17 = i10;
            List<? extends h> list3 = list;
            int i18 = i11;
            int i19 = i12;
            List<Integer> list4 = list2;
            if (i18 < i19) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int i20 = i18;
                while (i20 < i19) {
                    if (((h) list3.get(i20)).size() >= i17) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        i20++;
                    } else {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                h hVar = (h) list.get(i11);
                h hVar2 = (h) list3.get(i19 - 1);
                if (i17 == hVar.size()) {
                    int intValue = list4.get(i18).intValue();
                    int i21 = i18 + 1;
                    i13 = i21;
                    i14 = intValue;
                    hVar = (h) list3.get(i21);
                } else {
                    i13 = i18;
                    i14 = -1;
                }
                if (hVar.l(i17) != hVar2.l(i17)) {
                    int i22 = 1;
                    for (int i23 = i13 + 1; i23 < i19; i23++) {
                        if (((h) list3.get(i23 - 1)).l(i17) != ((h) list3.get(i23)).l(i17)) {
                            i22++;
                        }
                    }
                    long c10 = j10 + c(eVar3) + ((long) 2) + ((long) (i22 * 2));
                    eVar3.writeInt(i22);
                    eVar3.writeInt(i14);
                    for (int i24 = i13; i24 < i19; i24++) {
                        byte l10 = ((h) list3.get(i24)).l(i17);
                        if (i24 == i13 || l10 != ((h) list3.get(i24 - 1)).l(i17)) {
                            eVar3.writeInt(l10 & UnsignedBytes.MAX_VALUE);
                        }
                    }
                    e eVar4 = new e();
                    while (i13 < i19) {
                        byte l11 = ((h) list3.get(i13)).l(i17);
                        int i25 = i13 + 1;
                        int i26 = i25;
                        while (true) {
                            if (i26 >= i19) {
                                i15 = i19;
                                break;
                            } else if (l11 != ((h) list3.get(i26)).l(i17)) {
                                i15 = i26;
                                break;
                            } else {
                                i26++;
                            }
                        }
                        if (i25 == i15 && i17 + 1 == ((h) list3.get(i13)).size()) {
                            eVar3.writeInt(list4.get(i13).intValue());
                            i16 = i15;
                            eVar2 = eVar4;
                        } else {
                            eVar3.writeInt(((int) (c10 + c(eVar4))) * -1);
                            i16 = i15;
                            eVar2 = eVar4;
                            a(c10, eVar4, i17 + 1, list, i13, i15, list2);
                        }
                        eVar4 = eVar2;
                        i13 = i16;
                    }
                    eVar3.T(eVar4);
                    return;
                }
                int min = Math.min(hVar.size(), hVar2.size());
                int i27 = i17;
                int i28 = 0;
                while (i27 < min && hVar.l(i27) == hVar2.l(i27)) {
                    i28++;
                    i27++;
                }
                long c11 = j10 + c(eVar3) + ((long) 2) + ((long) i28) + 1;
                eVar3.writeInt(-i28);
                eVar3.writeInt(i14);
                int i29 = i17 + i28;
                while (i17 < i29) {
                    eVar3.writeInt(hVar.l(i17) & UnsignedBytes.MAX_VALUE);
                    i17++;
                }
                if (i13 + 1 == i19) {
                    if (i29 == ((h) list3.get(i13)).size()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        eVar3.writeInt(list4.get(i13).intValue());
                        return;
                    }
                    throw new IllegalStateException("Check failed.".toString());
                }
                e eVar5 = new e();
                eVar3.writeInt(((int) (c(eVar5) + c11)) * -1);
                a(c11, eVar5, i29, list, i13, i12, list2);
                eVar3.T(eVar5);
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        static /* synthetic */ void b(a aVar, long j10, e eVar, int i10, List list, int i11, int i12, List list2, int i13, Object obj) {
            long j11;
            int i14;
            int i15;
            int i16;
            if ((i13 & 1) != 0) {
                j11 = 0;
            } else {
                j11 = j10;
            }
            if ((i13 & 4) != 0) {
                i14 = 0;
            } else {
                i14 = i10;
            }
            if ((i13 & 16) != 0) {
                i15 = 0;
            } else {
                i15 = i11;
            }
            if ((i13 & 32) != 0) {
                i16 = list.size();
            } else {
                i16 = i12;
            }
            aVar.a(j11, eVar, i14, list, i15, i16, list2);
        }

        private final long c(e eVar) {
            return eVar.size() / ((long) 4);
        }

        @NotNull
        public final s d(@NotNull h... hVarArr) {
            boolean z10;
            boolean z11;
            boolean z12;
            h[] hVarArr2 = hVarArr;
            int i10 = 0;
            if (hVarArr2.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return new s(new h[0], new int[]{0, -1}, (DefaultConstructorMarker) null);
            }
            List A0 = m.A0(hVarArr);
            v.x(A0);
            ArrayList arrayList = new ArrayList(hVarArr2.length);
            for (h hVar : hVarArr2) {
                arrayList.add(-1);
            }
            Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
            List p10 = r.p(Arrays.copyOf(numArr, numArr.length));
            int length = hVarArr2.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                p10.set(r.i(A0, hVarArr2[i11], 0, 0, 6, (Object) null), Integer.valueOf(i12));
                i11++;
                i12++;
            }
            if (((h) A0.get(0)).size() > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                int i13 = 0;
                while (i13 < A0.size()) {
                    h hVar2 = (h) A0.get(i13);
                    int i14 = i13 + 1;
                    int i15 = i14;
                    while (i15 < A0.size()) {
                        h hVar3 = (h) A0.get(i15);
                        if (!hVar3.A(hVar2)) {
                            continue;
                            break;
                        }
                        if (hVar3.size() != hVar2.size()) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (!z12) {
                            throw new IllegalArgumentException(("duplicate option: " + hVar3).toString());
                        } else if (((Number) p10.get(i15)).intValue() > ((Number) p10.get(i13)).intValue()) {
                            A0.remove(i15);
                            p10.remove(i15);
                        } else {
                            i15++;
                        }
                    }
                    i13 = i14;
                }
                e eVar = new e();
                b(this, 0, eVar, 0, A0, 0, 0, p10, 53, (Object) null);
                int[] iArr = new int[((int) c(eVar))];
                while (!eVar.u0()) {
                    iArr[i10] = eVar.readInt();
                    i10++;
                }
                return new s((h[]) Arrays.copyOf(hVarArr2, hVarArr2.length), iArr, (DefaultConstructorMarker) null);
            }
            throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
        }
    }

    private s(h[] hVarArr, int[] iArr) {
        this.f44254b = hVarArr;
        this.f44255c = iArr;
    }

    public /* synthetic */ s(h[] hVarArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVarArr, iArr);
    }

    @NotNull
    public static final s i(@NotNull h... hVarArr) {
        return f44253d.d(hVarArr);
    }

    public int b() {
        return this.f44254b.length;
    }

    public /* bridge */ boolean c(h hVar) {
        return super.contains(hVar);
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        return c((h) obj);
    }

    @NotNull
    /* renamed from: d */
    public h get(int i10) {
        return this.f44254b[i10];
    }

    @NotNull
    public final h[] e() {
        return this.f44254b;
    }

    @NotNull
    public final int[] f() {
        return this.f44255c;
    }

    public /* bridge */ int g(h hVar) {
        return super.indexOf(hVar);
    }

    public /* bridge */ int h(h hVar) {
        return super.lastIndexOf(hVar);
    }

    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof h)) {
            return -1;
        }
        return g((h) obj);
    }

    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof h)) {
            return -1;
        }
        return h((h) obj);
    }
}
