package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.e2;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.s2;
import androidx.camera.core.impl.t2;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.utils.a;
import androidx.camera.core.impl.utils.c;
import androidx.camera.core.x;
import androidx.core.util.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n0.f0;
import n0.j;
import n0.x0;
import q0.d;
import q0.e;
import q0.n;
import q0.q;

@RequiresApi
final class q2 {

    /* renamed from: a  reason: collision with root package name */
    private final List<s2> f1955a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, Size> f1956b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final String f1957c;

    /* renamed from: d  reason: collision with root package name */
    private final c f1958d;

    /* renamed from: e  reason: collision with root package name */
    private final f0 f1959e;

    /* renamed from: f  reason: collision with root package name */
    private final d f1960f;

    /* renamed from: g  reason: collision with root package name */
    private final e f1961g;

    /* renamed from: h  reason: collision with root package name */
    private final int f1962h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f1963i;

    /* renamed from: j  reason: collision with root package name */
    private final Map<Integer, List<Size>> f1964j = new HashMap();

    /* renamed from: k  reason: collision with root package name */
    private boolean f1965k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f1966l;
    @VisibleForTesting

    /* renamed from: m  reason: collision with root package name */
    u2 f1967m;

    /* renamed from: n  reason: collision with root package name */
    private Map<Integer, Size[]> f1968n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    private final y1 f1969o;

    /* renamed from: p  reason: collision with root package name */
    private final n f1970p;

    q2(@NonNull Context context, @NonNull String str, @NonNull x0 x0Var, @NonNull c cVar) throws x {
        int i10;
        this.f1965k = false;
        this.f1966l = false;
        this.f1968n = new HashMap();
        this.f1970p = new n();
        String str2 = (String) i.g(str);
        this.f1957c = str2;
        this.f1958d = (c) i.g(cVar);
        this.f1960f = new d(str);
        this.f1961g = new e();
        this.f1969o = y1.b(context);
        try {
            f0 c10 = x0Var.c(str2);
            this.f1959e = c10;
            Integer num = (Integer) c10.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 2;
            }
            this.f1962h = i10;
            this.f1963i = x();
            int[] iArr = (int[]) c10.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i11 : iArr) {
                    if (i11 == 3) {
                        this.f1965k = true;
                    } else if (i11 == 6) {
                        this.f1966l = true;
                    }
                }
            }
            h();
            i();
            a();
        } catch (j e10) {
            throw m1.a(e10);
        }
    }

    private void a() {
    }

    @NonNull
    private Size[] c(int i10) {
        Size[] sizeArr;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.f1959e.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap != null) {
            if (Build.VERSION.SDK_INT >= 23 || i10 != 34) {
                sizeArr = streamConfigurationMap.getOutputSizes(i10);
            } else {
                sizeArr = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
            }
            if (sizeArr != null) {
                Size[] d10 = d(sizeArr, i10);
                Arrays.sort(d10, new androidx.camera.core.impl.utils.e(true));
                return d10;
            }
            throw new IllegalArgumentException("Can not get supported output size for the format: " + i10);
        }
        throw new IllegalArgumentException("Can not retrieve SCALER_STREAM_CONFIGURATION_MAP");
    }

    @NonNull
    private Size[] d(@NonNull Size[] sizeArr, int i10) {
        List<Size> e10 = e(i10);
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        arrayList.removeAll(e10);
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    @NonNull
    private List<Size> e(int i10) {
        List<Size> list = this.f1964j.get(Integer.valueOf(i10));
        if (list != null) {
            return list;
        }
        List<Size> a10 = this.f1960f.a(i10);
        this.f1964j.put(Integer.valueOf(i10), a10);
        return a10;
    }

    private Size f(int i10) {
        Size size = this.f1956b.get(Integer.valueOf(i10));
        if (size != null) {
            return size;
        }
        Size m10 = m(i10);
        this.f1956b.put(Integer.valueOf(i10), m10);
        return m10;
    }

    @Nullable
    private Size g(@Nullable Size size, int i10) {
        if (size == null || !w(i10)) {
            return size;
        }
        return new Size(size.getHeight(), size.getWidth());
    }

    private void h() {
        this.f1955a.addAll(g2.a(this.f1962h, this.f1965k, this.f1966l));
        this.f1955a.addAll(this.f1961g.a(this.f1957c, this.f1962h));
    }

    private void i() {
        this.f1967m = u2.a(new Size(640, 480), this.f1969o.d(), n());
    }

    @NonNull
    private Size[] j(int i10) {
        Size[] sizeArr = this.f1968n.get(Integer.valueOf(i10));
        if (sizeArr != null) {
            return sizeArr;
        }
        Size[] c10 = c(i10);
        this.f1968n.put(Integer.valueOf(i10), c10);
        return c10;
    }

    private List<List<Size>> k(List<List<Size>> list) {
        int i10 = 1;
        for (List<Size> size : list) {
            i10 *= size.size();
        }
        if (i10 != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(new ArrayList());
            }
            int size2 = i10 / list.get(0).size();
            int i12 = i10;
            for (int i13 = 0; i13 < list.size(); i13++) {
                List list2 = list.get(i13);
                for (int i14 = 0; i14 < i10; i14++) {
                    ((List) arrayList.get(i14)).add((Size) list2.get((i14 % i12) / size2));
                }
                if (i13 < list.size() - 1) {
                    i12 = size2;
                    size2 /= list.get(i13 + 1).size();
                }
            }
            return arrayList;
        }
        throw new IllegalArgumentException("Failed to find supported resolutions.");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: android.util.Size[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.util.Size[] l(int r4, @androidx.annotation.NonNull androidx.camera.core.impl.n1 r5) {
        /*
            r3 = this;
            r0 = 0
            java.util.List r5 = r5.h(r0)
            if (r5 == 0) goto L_0x0026
            java.util.Iterator r5 = r5.iterator()
        L_0x000b:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L_0x0026
            java.lang.Object r1 = r5.next()
            android.util.Pair r1 = (android.util.Pair) r1
            java.lang.Object r2 = r1.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            if (r2 != r4) goto L_0x000b
            java.lang.Object r5 = r1.second
            r0 = r5
            android.util.Size[] r0 = (android.util.Size[]) r0
        L_0x0026:
            if (r0 == 0) goto L_0x0035
            android.util.Size[] r0 = r3.d(r0, r4)
            androidx.camera.core.impl.utils.e r4 = new androidx.camera.core.impl.utils.e
            r5 = 1
            r4.<init>(r5)
            java.util.Arrays.sort(r0, r4)
        L_0x0035:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.q2.l(int, androidx.camera.core.impl.n1):android.util.Size[]");
    }

    @NonNull
    private Size n() {
        try {
            int parseInt = Integer.parseInt(this.f1957c);
            CamcorderProfile camcorderProfile = null;
            if (this.f1958d.b(parseInt, 1)) {
                camcorderProfile = this.f1958d.a(parseInt, 1);
            }
            if (camcorderProfile != null) {
                return new Size(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight);
            }
            return o(parseInt);
        } catch (NumberFormatException unused) {
            return p();
        }
    }

    @NonNull
    private Size o(int i10) {
        CamcorderProfile camcorderProfile;
        Size size = z0.d.f16353c;
        if (this.f1958d.b(i10, 10)) {
            camcorderProfile = this.f1958d.a(i10, 10);
        } else if (this.f1958d.b(i10, 8)) {
            camcorderProfile = this.f1958d.a(i10, 8);
        } else if (this.f1958d.b(i10, 12)) {
            camcorderProfile = this.f1958d.a(i10, 12);
        } else if (this.f1958d.b(i10, 6)) {
            camcorderProfile = this.f1958d.a(i10, 6);
        } else if (this.f1958d.b(i10, 5)) {
            camcorderProfile = this.f1958d.a(i10, 5);
        } else if (this.f1958d.b(i10, 4)) {
            camcorderProfile = this.f1958d.a(i10, 4);
        } else {
            camcorderProfile = null;
        }
        if (camcorderProfile != null) {
            return new Size(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight);
        }
        return size;
    }

    @NonNull
    private Size p() {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.f1959e.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap != null) {
            Size[] outputSizes = streamConfigurationMap.getOutputSizes(MediaRecorder.class);
            if (outputSizes == null) {
                return z0.d.f16353c;
            }
            Arrays.sort(outputSizes, new androidx.camera.core.impl.utils.e(true));
            for (Size size : outputSizes) {
                int width = size.getWidth();
                Size size2 = z0.d.f16354d;
                if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                    return size;
                }
            }
            return z0.d.f16353c;
        }
        throw new IllegalArgumentException("Can not retrieve SCALER_STREAM_CONFIGURATION_MAP");
    }

    private Rational s(@NonNull n1 n1Var) {
        Rational rational;
        int a10 = new q().a(this.f1957c, this.f1959e);
        if (a10 != 0) {
            if (a10 != 1) {
                if (a10 == 2) {
                    Size f10 = f(256);
                    return new Rational(f10.getWidth(), f10.getHeight());
                } else if (a10 != 3) {
                    return null;
                } else {
                    Size t10 = t(n1Var);
                    if (n1Var.u()) {
                        int w10 = n1Var.w();
                        if (w10 != 0) {
                            if (w10 != 1) {
                                e2.c("SupportedSurfaceCombination", "Undefined target aspect ratio: " + w10);
                                return null;
                            } else if (this.f1963i) {
                                rational = a.f2400c;
                            } else {
                                rational = a.f2401d;
                            }
                        } else if (this.f1963i) {
                            rational = a.f2398a;
                        } else {
                            rational = a.f2399b;
                        }
                    } else if (t10 != null) {
                        return new Rational(t10.getWidth(), t10.getHeight());
                    } else {
                        return null;
                    }
                }
            } else if (this.f1963i) {
                rational = a.f2400c;
            } else {
                rational = a.f2401d;
            }
        } else if (this.f1963i) {
            rational = a.f2398a;
        } else {
            rational = a.f2399b;
        }
        return rational;
    }

    @Nullable
    private Size t(@NonNull n1 n1Var) {
        return g(n1Var.A((Size) null), n1Var.x(0));
    }

    private List<Integer> u(List<c3<?>> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        for (c3<?> v10 : list) {
            int v11 = v10.v(0);
            if (!arrayList2.contains(Integer.valueOf(v11))) {
                arrayList2.add(Integer.valueOf(v11));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        for (Integer intValue : arrayList2) {
            int intValue2 = intValue.intValue();
            for (c3 next : list) {
                if (intValue2 == next.v(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(next)));
                }
            }
        }
        return arrayList;
    }

    private Map<Rational, List<Size>> v(List<Size> list) {
        HashMap hashMap = new HashMap();
        hashMap.put(a.f2398a, new ArrayList());
        hashMap.put(a.f2400c, new ArrayList());
        for (Size next : list) {
            Rational rational = null;
            for (Rational rational2 : hashMap.keySet()) {
                if (a.a(next, rational2)) {
                    List list2 = (List) hashMap.get(rational2);
                    if (!list2.contains(next)) {
                        list2.add(next);
                    }
                    rational = rational2;
                }
            }
            if (rational == null) {
                hashMap.put(new Rational(next.getWidth(), next.getHeight()), new ArrayList(Collections.singleton(next)));
            }
        }
        return hashMap;
    }

    private boolean w(int i10) {
        boolean z10;
        Integer num = (Integer) this.f1959e.a(CameraCharacteristics.SENSOR_ORIENTATION);
        i.h(num, "Camera HAL in bad state, unable to retrieve the SENSOR_ORIENTATION");
        int b10 = c.b(i10);
        Integer num2 = (Integer) this.f1959e.a(CameraCharacteristics.LENS_FACING);
        i.h(num2, "Camera HAL in bad state, unable to retrieve the LENS_FACING");
        if (1 == num2.intValue()) {
            z10 = true;
        } else {
            z10 = false;
        }
        int a10 = c.a(b10, num.intValue(), z10);
        if (a10 == 90 || a10 == 270) {
            return true;
        }
        return false;
    }

    private boolean x() {
        Size size = (Size) this.f1959e.a(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
        if (size == null || size.getWidth() >= size.getHeight()) {
            return true;
        }
        return false;
    }

    private void y() {
        this.f1969o.e();
        if (this.f1967m == null) {
            i();
            return;
        }
        this.f1967m = u2.a(this.f1967m.b(), this.f1969o.d(), this.f1967m.d());
    }

    private void z(List<Size> list, Size size) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int i10 = -1;
            for (int i11 = 0; i11 < list.size(); i11++) {
                Size size2 = list.get(i11);
                if (size2.getWidth() < size.getWidth() || size2.getHeight() < size.getHeight()) {
                    break;
                }
                if (i10 >= 0) {
                    arrayList.add(list.get(i10));
                }
                i10 = i11;
            }
            list.removeAll(arrayList);
        }
    }

    /* access modifiers changed from: package-private */
    public t2 A(int i10, Size size) {
        return t2.f(i10, size, this.f1967m);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:1:0x0007 A[LOOP:0: B:1:0x0007->B:4:0x0017, LOOP_START, PHI: r1 
      PHI: (r1v1 boolean) = (r1v0 boolean), (r1v5 boolean) binds: [B:0:0x0000, B:4:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b(java.util.List<androidx.camera.core.impl.t2> r4) {
        /*
            r3 = this;
            java.util.List<androidx.camera.core.impl.s2> r0 = r3.f1955a
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L_0x0007:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0019
            java.lang.Object r1 = r0.next()
            androidx.camera.core.impl.s2 r1 = (androidx.camera.core.impl.s2) r1
            boolean r1 = r1.d(r4)
            if (r1 == 0) goto L_0x0007
        L_0x0019:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.q2.b(java.util.List):boolean");
    }

    /* access modifiers changed from: package-private */
    public Size m(int i10) {
        return (Size) Collections.max(Arrays.asList(j(i10)), new androidx.camera.core.impl.utils.e());
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Map<c3<?>, Size> q(@NonNull List<androidx.camera.core.impl.a> list, @NonNull List<c3<?>> list2) {
        y();
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.a d10 : list) {
            arrayList.add(d10.d());
        }
        for (c3<?> i10 : list2) {
            arrayList.add(t2.f(i10.i(), new Size(640, 480), this.f1967m));
        }
        if (b(arrayList)) {
            List<Integer> u10 = u(list2);
            ArrayList arrayList2 = new ArrayList();
            for (Integer intValue : u10) {
                arrayList2.add(r(list2.get(intValue.intValue())));
            }
            HashMap hashMap = null;
            Iterator<List<Size>> it = k(arrayList2).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                List next = it.next();
                ArrayList arrayList3 = new ArrayList();
                for (androidx.camera.core.impl.a d11 : list) {
                    arrayList3.add(d11.d());
                }
                for (int i11 = 0; i11 < next.size(); i11++) {
                    arrayList3.add(t2.f(list2.get(u10.get(i11).intValue()).i(), (Size) next.get(i11), this.f1967m));
                }
                if (b(arrayList3)) {
                    hashMap = new HashMap();
                    for (c3 next2 : list2) {
                        hashMap.put(next2, (Size) next.get(u10.indexOf(Integer.valueOf(list2.indexOf(next2)))));
                    }
                }
            }
            if (hashMap != null) {
                return hashMap;
            }
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f1957c + " and Hardware level: " + this.f1962h + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + " New configs: " + list2);
        }
        throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f1957c + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + list2);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @NonNull
    public List<Size> r(@NonNull c3<?> c3Var) {
        int i10 = c3Var.i();
        n1 n1Var = (n1) c3Var;
        Size[] l10 = l(i10, n1Var);
        if (l10 == null) {
            l10 = j(i10);
        }
        ArrayList arrayList = new ArrayList();
        Size f10 = n1Var.f((Size) null);
        Size m10 = m(i10);
        if (f10 == null || z0.d.a(m10) < z0.d.a(f10)) {
            f10 = m10;
        }
        Arrays.sort(l10, new androidx.camera.core.impl.utils.e(true));
        Size t10 = t(n1Var);
        Size size = z0.d.f16352b;
        int a10 = z0.d.a(size);
        if (z0.d.a(f10) < a10) {
            size = z0.d.f16351a;
        } else if (t10 != null && z0.d.a(t10) < a10) {
            size = t10;
        }
        for (Size size2 : l10) {
            if (z0.d.a(size2) <= z0.d.a(f10) && z0.d.a(size2) >= z0.d.a(size) && !arrayList.contains(size2)) {
                arrayList.add(size2);
            }
        }
        if (!arrayList.isEmpty()) {
            Rational s10 = s(n1Var);
            if (t10 == null) {
                t10 = n1Var.y((Size) null);
            }
            ArrayList arrayList2 = new ArrayList();
            new HashMap();
            if (s10 == null) {
                arrayList2.addAll(arrayList);
                if (t10 != null) {
                    z(arrayList2, t10);
                }
            } else {
                Map<Rational, List<Size>> v10 = v(arrayList);
                if (t10 != null) {
                    for (Rational rational : v10.keySet()) {
                        z(v10.get(rational), t10);
                    }
                }
                ArrayList<Rational> arrayList3 = new ArrayList<>(v10.keySet());
                Collections.sort(arrayList3, new a.C0024a(s10));
                for (Rational rational2 : arrayList3) {
                    for (Size size3 : v10.get(rational2)) {
                        if (!arrayList2.contains(size3)) {
                            arrayList2.add(size3);
                        }
                    }
                }
            }
            return this.f1970p.a(t2.d(c3Var.i()), arrayList2);
        }
        throw new IllegalArgumentException("Can not get supported output size under supported maximum for the format: " + i10);
    }
}
