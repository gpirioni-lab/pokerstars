package com.liveperson.infra.messaging_ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import b8.h;
import b8.i;
import b8.j;
import b8.k;
import b8.l;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.liveperson.infra.o;
import com.liveperson.infra.ui.view.ui.CustomTextView;
import m7.b;
import u7.c;
import y7.p;
import y7.q;
import y7.y;

public class ConnectionStatusController extends CustomTextView {

    /* renamed from: b  reason: collision with root package name */
    private final int f18092b;

    /* renamed from: c  reason: collision with root package name */
    private final int f18093c;

    /* renamed from: d  reason: collision with root package name */
    private final int f18094d;

    /* renamed from: e  reason: collision with root package name */
    private final int f18095e;

    /* renamed from: f  reason: collision with root package name */
    private final int f18096f;

    /* renamed from: g  reason: collision with root package name */
    private final int f18097g;

    /* renamed from: h  reason: collision with root package name */
    private int f18098h;

    /* renamed from: i  reason: collision with root package name */
    private o f18099i;

    /* renamed from: j  reason: collision with root package name */
    private c f18100j;

    /* renamed from: k  reason: collision with root package name */
    private Runnable f18101k;

    /* renamed from: l  reason: collision with root package name */
    private Runnable f18102l;

    /* renamed from: m  reason: collision with root package name */
    private z7.a f18103m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private a f18104n;

    interface a {
        void onVisibilityChanged(int i10);
    }

    public ConnectionStatusController(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private Runnable getTimerToShowConnecting() {
        if (this.f18101k == null) {
            this.f18101k = new h(this);
        }
        return this.f18101k;
    }

    private Runnable getTimerToShowTryingToConnect() {
        if (this.f18102l == null) {
            this.f18102l = new k(this);
        }
        return this.f18102l;
    }

    private void i() {
        z7.a aVar;
        c cVar = c.f17176a;
        cVar.a("ConnectionStatusController", "apply state = " + this.f18098h + " getHeight() = " + getHeight());
        String str = null;
        setOnClickListener((View.OnClickListener) null);
        if (b.b(p.f18957s)) {
            int i10 = this.f18098h;
            if (i10 == 4 || i10 == 5) {
                q(0);
            } else {
                j();
                q(8);
                return;
            }
        }
        switch (this.f18098h) {
            case 1:
            case 6:
                int height = getHeight();
                if (height == 0) {
                    setVisibility(4);
                } else {
                    animate().translationY((float) (-height));
                    setVisibility(0);
                }
                str = getResources().getString(y.lp_accessibility_connection_status_connected);
                break;
            case 2:
                setText(y.lp_connection_status_connecting);
                str = getResources().getString(y.lp_accessibility_connection_status_connecting);
                w();
                z();
                break;
            case 3:
                setText(y.lp_connection_status_trying_to_connect);
                str = getResources().getString(y.lp_accessibility_connection_status_trying_to_connect);
                w();
                z();
                break;
            case 4:
                setText(y.lp_connection_status_no_connection);
                str = getResources().getString(y.lp_accessibility_connection_status_no_internet_connection);
                v();
                z();
                break;
            case 5:
                setText(y.lp_connection_status_failed_to_connect);
                str = getResources().getString(y.lp_accessibility_connection_status_failed_to_connect);
                setOnClickListener(new i(this));
                v();
                z();
                break;
        }
        if (str != null && (aVar = this.f18103m) != null) {
            aVar.p(str);
        }
    }

    private void j() {
        if (getHeight() == 0) {
            setVisibility(8);
        } else if (getTranslationY() == 0.0f) {
            animate().translationY((float) (-getHeight())).withEndAction(new l(this)).start();
        } else {
            setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        c cVar = this.f18100j;
        if (cVar != null) {
            cVar.connect();
        }
        this.f18098h = 2;
        i();
        y();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m() {
        if (this.f18098h == 1) {
            this.f18098h = 2;
            i();
            y();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n() {
        if (this.f18098h == 2) {
            this.f18098h = 3;
            i();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o() {
        setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(Context context, Intent intent) {
        c cVar = c.f17176a;
        cVar.a("ConnectionStatusController", "onConnectionChanged - action = " + intent.getAction());
        if (intent.getAction().equals("BROADCAST_SOCKET_OPEN_ACTION")) {
            r();
            return;
        }
        if (intent.getAction().equals("BROADCAST_START_CONNECTING")) {
            s(true);
        }
        if (!intent.getAction().equals("BROADCAST_KEY_SOCKET_READY_ACTION")) {
            if (intent.getAction().equals("BROADCAST_CONNECTING_TO_SERVER_ERROR")) {
                t();
            }
            if (intent.getAction().equals("CONNECTION_DISCONNECTED")) {
                s(false);
            }
        } else if (intent.getBooleanExtra("BROADCAST_KEY_SOCKET_READY_EXTRA", false)) {
            r();
        } else {
            s(false);
        }
    }

    private void q(int i10) {
        a aVar = this.f18104n;
        if (aVar != null) {
            aVar.onVisibilityChanged(i10);
        }
    }

    private void r() {
        c cVar = c.f17176a;
        cVar.a("ConnectionStatusController", "onConnected - current state = " + this.f18098h);
        this.f18098h = 6;
        i();
    }

    private void s(boolean z10) {
        c cVar = c.f17176a;
        cVar.a("ConnectionStatusController", "onConnectionChanged - isConnecting = " + z10 + " current state = " + this.f18098h);
        if (!com.liveperson.infra.l.a()) {
            this.f18098h = 4;
        } else if (!z10 || this.f18098h == 2) {
            cVar.a("ConnectionStatusController", "onConnectionChanged - not starting to connect. keeping current state. ");
        } else {
            this.f18098h = 2;
            x();
        }
        i();
    }

    private void t() {
        c cVar = c.f17176a;
        cVar.a("ConnectionStatusController", "onError - current state = " + this.f18098h);
        this.f18098h = 5;
        i();
    }

    private void v() {
        setBackgroundColor(androidx.core.content.a.getColor(getContext(), q.connection_status_not_connected_bg_color));
        setTextColor(androidx.core.content.a.getColor(getContext(), q.connection_status_not_connected_text_color));
    }

    private void w() {
        setBackgroundColor(androidx.core.content.a.getColor(getContext(), q.connection_status_connecting_bg_color));
        setTextColor(androidx.core.content.a.getColor(getContext(), q.connection_status_connecting_text_color));
    }

    private void x() {
        postDelayed(getTimerToShowConnecting(), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    private void y() {
        postDelayed(getTimerToShowTryingToConnect(), RtspMediaSource.DEFAULT_TIMEOUT_MS);
    }

    private void z() {
        if (getVisibility() != 0) {
            setTranslationY((float) (-getHeight()));
        }
        setVisibility(0);
        animate().translationY(0.0f).start();
    }

    public void A() {
        this.f18100j = null;
        o oVar = this.f18099i;
        if (oVar != null) {
            oVar.f();
            this.f18099i = null;
            removeCallbacks(this.f18101k);
            removeCallbacks(this.f18102l);
        }
    }

    public a getOnVisibilityChangedListener() {
        return this.f18104n;
    }

    public void k(boolean z10, boolean z11) {
        if (z10) {
            r();
        } else {
            s(z11);
        }
    }

    public void setAnnouncer(z7.a aVar) {
        this.f18103m = aVar;
    }

    public void setOnVisibilityChangedListener(a aVar) {
        this.f18104n = aVar;
    }

    public void u(c cVar) {
        this.f18100j = cVar;
        o oVar = this.f18099i;
        if (oVar != null) {
            oVar.e();
        } else {
            this.f18099i = new o.b().b("BROADCAST_START_CONNECTING").b("BROADCAST_KEY_SOCKET_READY_ACTION").b("CONNECTION_DISCONNECTED").b("BROADCAST_CONNECTING_TO_SERVER_ERROR").b("BROADCAST_SOCKET_OPEN_ACTION").c(new j(this));
        }
    }

    public ConnectionStatusController(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f18092b = 1;
        this.f18093c = 2;
        this.f18094d = 3;
        this.f18095e = 4;
        this.f18096f = 5;
        this.f18097g = 6;
        this.f18098h = -1;
    }
}
