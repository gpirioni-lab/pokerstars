package androidx.camera.camera2.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.s2;
import androidx.camera.core.impl.t2;
import java.util.ArrayList;
import java.util.List;

@RequiresApi
public final class g2 {
    @NonNull
    public static List<s2> a(int i10, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(d());
        if (i10 == 0 || i10 == 1 || i10 == 3) {
            arrayList.addAll(f());
        }
        if (i10 == 1 || i10 == 3) {
            arrayList.addAll(c());
        }
        if (z10) {
            arrayList.addAll(g());
        }
        if (z11 && i10 == 0) {
            arrayList.addAll(b());
        }
        if (i10 == 3) {
            arrayList.addAll(e());
        }
        return arrayList;
    }

    @NonNull
    public static List<s2> b() {
        ArrayList arrayList = new ArrayList();
        s2 s2Var = new s2();
        t2.b bVar = t2.b.PRIV;
        t2.a aVar = t2.a.PREVIEW;
        s2Var.a(t2.a(bVar, aVar));
        t2.a aVar2 = t2.a.MAXIMUM;
        s2Var.a(t2.a(bVar, aVar2));
        arrayList.add(s2Var);
        s2 s2Var2 = new s2();
        s2Var2.a(t2.a(bVar, aVar));
        t2.b bVar2 = t2.b.YUV;
        s2Var2.a(t2.a(bVar2, aVar2));
        arrayList.add(s2Var2);
        s2 s2Var3 = new s2();
        s2Var3.a(t2.a(bVar2, aVar));
        s2Var3.a(t2.a(bVar2, aVar2));
        arrayList.add(s2Var3);
        return arrayList;
    }

    @NonNull
    public static List<s2> c() {
        ArrayList arrayList = new ArrayList();
        s2 s2Var = new s2();
        t2.b bVar = t2.b.PRIV;
        t2.a aVar = t2.a.PREVIEW;
        s2Var.a(t2.a(bVar, aVar));
        t2.a aVar2 = t2.a.MAXIMUM;
        s2Var.a(t2.a(bVar, aVar2));
        arrayList.add(s2Var);
        s2 s2Var2 = new s2();
        s2Var2.a(t2.a(bVar, aVar));
        t2.b bVar2 = t2.b.YUV;
        s2Var2.a(t2.a(bVar2, aVar2));
        arrayList.add(s2Var2);
        s2 s2Var3 = new s2();
        s2Var3.a(t2.a(bVar2, aVar));
        s2Var3.a(t2.a(bVar2, aVar2));
        arrayList.add(s2Var3);
        s2 s2Var4 = new s2();
        s2Var4.a(t2.a(bVar, aVar));
        s2Var4.a(t2.a(bVar, aVar));
        s2Var4.a(t2.a(t2.b.JPEG, aVar2));
        arrayList.add(s2Var4);
        s2 s2Var5 = new s2();
        t2.a aVar3 = t2.a.VGA;
        s2Var5.a(t2.a(bVar2, aVar3));
        s2Var5.a(t2.a(bVar, aVar));
        s2Var5.a(t2.a(bVar2, aVar2));
        arrayList.add(s2Var5);
        s2 s2Var6 = new s2();
        s2Var6.a(t2.a(bVar2, aVar3));
        s2Var6.a(t2.a(bVar2, aVar));
        s2Var6.a(t2.a(bVar2, aVar2));
        arrayList.add(s2Var6);
        return arrayList;
    }

    @NonNull
    public static List<s2> d() {
        ArrayList arrayList = new ArrayList();
        s2 s2Var = new s2();
        t2.b bVar = t2.b.PRIV;
        t2.a aVar = t2.a.MAXIMUM;
        s2Var.a(t2.a(bVar, aVar));
        arrayList.add(s2Var);
        s2 s2Var2 = new s2();
        t2.b bVar2 = t2.b.JPEG;
        s2Var2.a(t2.a(bVar2, aVar));
        arrayList.add(s2Var2);
        s2 s2Var3 = new s2();
        t2.b bVar3 = t2.b.YUV;
        s2Var3.a(t2.a(bVar3, aVar));
        arrayList.add(s2Var3);
        s2 s2Var4 = new s2();
        t2.a aVar2 = t2.a.PREVIEW;
        s2Var4.a(t2.a(bVar, aVar2));
        s2Var4.a(t2.a(bVar2, aVar));
        arrayList.add(s2Var4);
        s2 s2Var5 = new s2();
        s2Var5.a(t2.a(bVar3, aVar2));
        s2Var5.a(t2.a(bVar2, aVar));
        arrayList.add(s2Var5);
        s2 s2Var6 = new s2();
        s2Var6.a(t2.a(bVar, aVar2));
        s2Var6.a(t2.a(bVar, aVar2));
        arrayList.add(s2Var6);
        s2 s2Var7 = new s2();
        s2Var7.a(t2.a(bVar, aVar2));
        s2Var7.a(t2.a(bVar3, aVar2));
        arrayList.add(s2Var7);
        s2 s2Var8 = new s2();
        s2Var8.a(t2.a(bVar, aVar2));
        s2Var8.a(t2.a(bVar3, aVar2));
        s2Var8.a(t2.a(bVar2, aVar));
        arrayList.add(s2Var8);
        return arrayList;
    }

    @NonNull
    public static List<s2> e() {
        ArrayList arrayList = new ArrayList();
        s2 s2Var = new s2();
        t2.b bVar = t2.b.PRIV;
        t2.a aVar = t2.a.PREVIEW;
        s2Var.a(t2.a(bVar, aVar));
        t2.a aVar2 = t2.a.VGA;
        s2Var.a(t2.a(bVar, aVar2));
        t2.b bVar2 = t2.b.YUV;
        t2.a aVar3 = t2.a.MAXIMUM;
        s2Var.a(t2.a(bVar2, aVar3));
        t2.b bVar3 = t2.b.RAW;
        s2Var.a(t2.a(bVar3, aVar3));
        arrayList.add(s2Var);
        s2 s2Var2 = new s2();
        s2Var2.a(t2.a(bVar, aVar));
        s2Var2.a(t2.a(bVar, aVar2));
        s2Var2.a(t2.a(t2.b.JPEG, aVar3));
        s2Var2.a(t2.a(bVar3, aVar3));
        arrayList.add(s2Var2);
        return arrayList;
    }

    @NonNull
    public static List<s2> f() {
        ArrayList arrayList = new ArrayList();
        s2 s2Var = new s2();
        t2.b bVar = t2.b.PRIV;
        t2.a aVar = t2.a.PREVIEW;
        s2Var.a(t2.a(bVar, aVar));
        t2.a aVar2 = t2.a.RECORD;
        s2Var.a(t2.a(bVar, aVar2));
        arrayList.add(s2Var);
        s2 s2Var2 = new s2();
        s2Var2.a(t2.a(bVar, aVar));
        t2.b bVar2 = t2.b.YUV;
        s2Var2.a(t2.a(bVar2, aVar2));
        arrayList.add(s2Var2);
        s2 s2Var3 = new s2();
        s2Var3.a(t2.a(bVar2, aVar));
        s2Var3.a(t2.a(bVar2, aVar2));
        arrayList.add(s2Var3);
        s2 s2Var4 = new s2();
        s2Var4.a(t2.a(bVar, aVar));
        s2Var4.a(t2.a(bVar, aVar2));
        t2.b bVar3 = t2.b.JPEG;
        s2Var4.a(t2.a(bVar3, aVar2));
        arrayList.add(s2Var4);
        s2 s2Var5 = new s2();
        s2Var5.a(t2.a(bVar, aVar));
        s2Var5.a(t2.a(bVar2, aVar2));
        s2Var5.a(t2.a(bVar3, aVar2));
        arrayList.add(s2Var5);
        s2 s2Var6 = new s2();
        s2Var6.a(t2.a(bVar2, aVar));
        s2Var6.a(t2.a(bVar2, aVar));
        s2Var6.a(t2.a(bVar3, t2.a.MAXIMUM));
        arrayList.add(s2Var6);
        return arrayList;
    }

    @NonNull
    public static List<s2> g() {
        ArrayList arrayList = new ArrayList();
        s2 s2Var = new s2();
        t2.b bVar = t2.b.RAW;
        t2.a aVar = t2.a.MAXIMUM;
        s2Var.a(t2.a(bVar, aVar));
        arrayList.add(s2Var);
        s2 s2Var2 = new s2();
        t2.b bVar2 = t2.b.PRIV;
        t2.a aVar2 = t2.a.PREVIEW;
        s2Var2.a(t2.a(bVar2, aVar2));
        s2Var2.a(t2.a(bVar, aVar));
        arrayList.add(s2Var2);
        s2 s2Var3 = new s2();
        t2.b bVar3 = t2.b.YUV;
        s2Var3.a(t2.a(bVar3, aVar2));
        s2Var3.a(t2.a(bVar, aVar));
        arrayList.add(s2Var3);
        s2 s2Var4 = new s2();
        s2Var4.a(t2.a(bVar2, aVar2));
        s2Var4.a(t2.a(bVar2, aVar2));
        s2Var4.a(t2.a(bVar, aVar));
        arrayList.add(s2Var4);
        s2 s2Var5 = new s2();
        s2Var5.a(t2.a(bVar2, aVar2));
        s2Var5.a(t2.a(bVar3, aVar2));
        s2Var5.a(t2.a(bVar, aVar));
        arrayList.add(s2Var5);
        s2 s2Var6 = new s2();
        s2Var6.a(t2.a(bVar3, aVar2));
        s2Var6.a(t2.a(bVar3, aVar2));
        s2Var6.a(t2.a(bVar, aVar));
        arrayList.add(s2Var6);
        s2 s2Var7 = new s2();
        s2Var7.a(t2.a(bVar2, aVar2));
        t2.b bVar4 = t2.b.JPEG;
        s2Var7.a(t2.a(bVar4, aVar));
        s2Var7.a(t2.a(bVar, aVar));
        arrayList.add(s2Var7);
        s2 s2Var8 = new s2();
        s2Var8.a(t2.a(bVar3, aVar2));
        s2Var8.a(t2.a(bVar4, aVar));
        s2Var8.a(t2.a(bVar, aVar));
        arrayList.add(s2Var8);
        return arrayList;
    }
}
