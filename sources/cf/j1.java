package cf;

import ae.b;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.MfRAMService;
import com.squareup.picasso.d0;
import com.squareup.picasso.u;
import ld.f0;
import le.r;
import org.jetbrains.annotations.NotNull;
import we.o0;

public final class j1 extends s {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final b f29759e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public d0 f29760f;

    public static final class a implements d0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f29761a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ j1 f29762b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f29763c;

        a(b bVar, j1 j1Var, String str) {
            this.f29761a = bVar;
            this.f29762b = j1Var;
            this.f29763c = str;
        }

        public void a(@NotNull Bitmap bitmap, @NotNull u.e eVar) {
            this.f29761a.f19230d.setImageBitmap(o0.f28741a.a(bitmap));
            this.f29762b.f29760f = null;
        }

        public void b(@NotNull Exception exc, Drawable drawable) {
            o0.k(exc, this.f29763c);
            this.f29762b.f29760f = null;
        }

        public void c(Drawable drawable) {
        }
    }

    public j1(@NotNull View view) {
        super(view);
        this.f29759e = b.a(view);
    }

    /* access modifiers changed from: private */
    public static final void x(Fragment fragment, View view) {
        if (fragment != null) {
            f0.A0().r0();
        }
    }

    public void u(Fragment fragment) {
        int i10;
        r s10;
        b bVar = this.f29759e;
        String str = null;
        this.itemView.setBackground((Drawable) null);
        this.itemView.getLayoutParams().height = -2;
        boolean B3 = MfRAMService.R1().B3();
        TextView textView = bVar.f19233g;
        if (B3) {
            i10 = 0;
        } else {
            i10 = 4;
        }
        textView.setVisibility(i10);
        bVar.f19233g.setText(p().d());
        bVar.f19230d.setVisibility(0);
        bVar.f19231e.setVisibility(0);
        if (this.f29760f == null && (s10 = p().s()) != null) {
            str = s10.a();
        }
        boolean z10 = true;
        if (str == null || !(!r.E(str))) {
            z10 = false;
        }
        if (z10) {
            a aVar = new a(bVar, this, str);
            o0.h(str).m(aVar);
            this.f29760f = aVar;
        }
        bVar.f19229c.setVisibility(0);
        if (p().q()) {
            bVar.f19228b.setVisibility(0);
            bVar.f19228b.setOnClickListener(new i1(fragment));
        }
    }
}
