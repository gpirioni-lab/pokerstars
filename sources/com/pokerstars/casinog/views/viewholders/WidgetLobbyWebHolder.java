package com.pokerstars.casinog.views.viewholders;

import ae.i3;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import cf.n3;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public class WidgetLobbyWebHolder extends BaseJsonWebViewHolder {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final i3 f30725h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final t6 f30726i = new b(this);

    public final class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        public boolean onFling(MotionEvent motionEvent, @NotNull MotionEvent motionEvent2, float f10, float f11) {
            float f12;
            boolean z10;
            float f13 = 0.0f;
            if (motionEvent != null) {
                f12 = motionEvent.getY();
            } else {
                f12 = 0.0f;
            }
            if (motionEvent != null) {
                f13 = motionEvent.getX();
            }
            float abs = Math.abs(f12 - motionEvent2.getY());
            float abs2 = Math.abs(f13 - motionEvent2.getX());
            MfWebView mfWebView = WidgetLobbyWebHolder.this.f30725h.f19659b;
            if (abs2 > abs) {
                z10 = true;
            } else {
                z10 = false;
            }
            mfWebView.requestDisallowInterceptTouchEvent(z10);
            return false;
        }

        public boolean onScroll(@NotNull MotionEvent motionEvent, @NotNull MotionEvent motionEvent2, float f10, float f11) {
            boolean z10;
            WidgetLobbyWebHolder widgetLobbyWebHolder = WidgetLobbyWebHolder.this;
            float abs = Math.abs(motionEvent.getY() - motionEvent2.getY());
            float abs2 = Math.abs(motionEvent.getX() - motionEvent2.getX());
            MfWebView mfWebView = widgetLobbyWebHolder.f30725h.f19659b;
            if (abs2 > abs) {
                z10 = true;
            } else {
                z10 = false;
            }
            mfWebView.requestDisallowInterceptTouchEvent(z10);
            return false;
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WidgetLobbyWebHolder f30728a;

        b(WidgetLobbyWebHolder widgetLobbyWebHolder) {
            this.f30728a = widgetLobbyWebHolder;
        }

        public void H(@NotNull String str) {
            this.f30728a.Q();
        }

        public void J() {
            this.f30728a.Q();
        }
    }

    public WidgetLobbyWebHolder(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        ViewGroup.LayoutParams layoutParams;
        i3 a10 = i3.a(view);
        this.f30725h = a10;
        a10.f19659b.setOnTouchListener(new n3(new GestureDetector(view.getContext(), new a())));
        if (b2.k("wrap_lobby_web_widget_height", true, false, 4, (Object) null) && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = -2;
        }
    }

    /* access modifiers changed from: private */
    public static final boolean _init_$lambda$0(GestureDetector gestureDetector, View view, MotionEvent motionEvent) {
        return gestureDetector.onTouchEvent(motionEvent);
    }

    public void Q() {
        if (f0.A0().w0() == 0) {
            this.f30725h.f19659b.reload();
        }
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        String N = w1.N(w1.L(jsonObject.get("data")).get("zone"));
        Unit unit = null;
        if (N != null) {
            BaseJsonWebViewHolder.L(this, N, false, 2, (Object) null);
            unit = Unit.f39065a;
        }
        if (unit == null) {
            String O = w1.O(w1.L(jsonObject.get("data")).get("uri"), "about:empty");
            if (!Intrinsics.a(O, this.f30725h.f19659b.getUrl())) {
                this.f30725h.f19659b.loadUrl(O);
            }
        }
    }
}
