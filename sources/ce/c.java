package ce;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import androidx.activity.l;
import androidx.appcompat.app.m;
import androidx.appcompat.app.n;
import androidx.lifecycle.v;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import ld.s1;
import org.jetbrains.annotations.NotNull;
import we.g0;

public abstract class c extends n {
    private boolean I;

    public static final class a extends BottomSheetDialog {
        a(Context context, int i10) {
            super(context, i10);
        }
    }

    static final class b extends t implements Function1<l, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ c f20733l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(c cVar) {
            super(1);
            this.f20733l = cVar;
        }

        public final void a(@NotNull l lVar) {
            this.f20733l.dismissAllowingStateLoss();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((l) obj);
            return Unit.f39065a;
        }
    }

    /* renamed from: ce.c$c  reason: collision with other inner class name */
    public static final class C0285c extends m {
        C0285c(Context context, int i10) {
            super(context, i10);
        }
    }

    static final class d extends t implements Function1<l, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ c f20734l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(c cVar) {
            super(1);
            this.f20734l = cVar;
        }

        public final void a(@NotNull l lVar) {
            this.f20734l.dismissAllowingStateLoss();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((l) obj);
            return Unit.f39065a;
        }
    }

    public void dismiss() {
        y0();
    }

    public void dismissAllowingStateLoss() {
        y0();
    }

    @NotNull
    public Dialog onCreateDialog(Bundle bundle) {
        Context context;
        if (!g0.z() || !g0.D() || (context = getContext()) == null) {
            C0285c cVar = new C0285c(requireContext(), getTheme());
            cVar.setCancelable(false);
            cVar.setCanceledOnTouchOutside(false);
            androidx.activity.n.b(cVar.getOnBackPressedDispatcher(), (v) null, false, new d(this), 3, (Object) null);
            Window window = cVar.getWindow();
            if (window != null) {
                window.clearFlags(2);
            }
            return cVar;
        }
        a aVar = new a(context, s1.BottomSheetTheme);
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
        aVar.getBehavior().setDraggable(false);
        androidx.activity.n.b(aVar.getOnBackPressedDispatcher(), (v) null, false, new b(this), 3, (Object) null);
        Window window2 = aVar.getWindow();
        if (window2 != null) {
            window2.clearFlags(2);
        }
        return aVar;
    }

    public void onResume() {
        super.onResume();
        if (this.I) {
            dismissAllowingStateLoss();
        }
    }

    public void y0() {
        if (isResumed()) {
            super.dismissAllowingStateLoss();
            g3.h(this, Navigator.AnimationType.DELAY, (Navigator.OnCompletedListener) null, 4, (Object) null);
            return;
        }
        this.I = true;
    }
}
