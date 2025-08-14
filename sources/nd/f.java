package nd;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z0;
import com.pokerstars.casinog.fragments.g;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import le.d;
import org.jetbrains.annotations.NotNull;

public final class f extends z0 {

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<d> f27259j;

    /* renamed from: k  reason: collision with root package name */
    private ArrayList<String> f27260k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public g.b f27261l;

    /* renamed from: m  reason: collision with root package name */
    private FragmentManager f27262m;

    public static final class a implements g.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f27263a;

        a(f fVar) {
            this.f27263a = fVar;
        }

        public void a() {
            g.b v10 = this.f27263a.f27261l;
            if (v10 == null) {
                v10 = null;
            }
            v10.a();
        }

        public void b(@NotNull UUID uuid) {
        }
    }

    public f(@NotNull FragmentManager fragmentManager) {
        super(fragmentManager, 1);
    }

    public int e() {
        ArrayList<String> arrayList = this.f27260k;
        if (arrayList == null) {
            arrayList = null;
        }
        return arrayList.size();
    }

    public int f(@NotNull Object obj) {
        return -2;
    }

    @NotNull
    public CharSequence g(int i10) {
        ArrayList<String> arrayList = this.f27260k;
        if (arrayList == null) {
            arrayList = null;
        }
        return arrayList.get(i10);
    }

    @NotNull
    /* renamed from: w */
    public g u(int i10) {
        ArrayList<d> arrayList = this.f27259j;
        ArrayList<String> arrayList2 = null;
        if (arrayList == null) {
            arrayList = null;
        }
        ArrayList<d> arrayList3 = new ArrayList<>();
        for (T next : arrayList) {
            String d10 = ((d) next).d();
            ArrayList<String> arrayList4 = this.f27260k;
            if (arrayList4 == null) {
                arrayList4 = null;
            }
            if (Intrinsics.a(d10, arrayList4.get(i10))) {
                arrayList3.add(next);
            }
        }
        if ((!arrayList3.isEmpty()) && (!arrayList3.get(0).c().isEmpty())) {
            arrayList3 = arrayList3.get(0).c();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("avatars_data", arrayList3);
        ArrayList<String> arrayList5 = this.f27260k;
        if (arrayList5 != null) {
            arrayList2 = arrayList5;
        }
        bundle.putString("category", arrayList2.get(i10));
        g a10 = g.T.a(bundle);
        a10.I0(new a(this));
        return a10;
    }

    public final void x(@NotNull g.b bVar) {
        this.f27261l = bVar;
    }

    public f(@NotNull FragmentManager fragmentManager, @NotNull ArrayList<d> arrayList) {
        this(fragmentManager);
        this.f27259j = arrayList;
        ArrayList<d> arrayList2 = new ArrayList<>();
        for (T next : arrayList) {
            if (!r.E(((d) next).d())) {
                arrayList2.add(next);
            }
        }
        ArrayList<String> arrayList3 = new ArrayList<>(s.u(arrayList2, 10));
        for (d d10 : arrayList2) {
            arrayList3.add(d10.d());
        }
        this.f27260k = arrayList3;
        this.f27262m = fragmentManager;
    }
}
