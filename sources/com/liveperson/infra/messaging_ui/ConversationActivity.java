package com.liveperson.infra.messaging_ui;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.d;
import androidx.fragment.app.Fragment;
import b8.o0;
import com.liveperson.infra.k;
import com.liveperson.infra.messaging_ui.fragment.b;
import com.liveperson.infra.messaging_ui.toolbar.CaptionPreviewToolBar;
import com.liveperson.infra.messaging_ui.toolbar.CobrowseToolBar;
import com.liveperson.infra.messaging_ui.toolbar.ConversationToolBar;
import com.liveperson.infra.messaging_ui.toolbar.SecuredFormToolBar;
import com.liveperson.infra.n;
import d8.z;
import gb.e3;
import java.util.List;
import l7.c;
import o9.m;
import s9.r;
import sa.j0;
import sa.n0;
import y7.e;
import y7.f;
import y7.g;
import y7.h;
import y7.i;
import y7.l;
import y7.p;
import y7.s;
import y7.t;
import y7.v;
import y7.w;
import y7.y;

public class ConversationActivity extends d implements b, m {

    /* renamed from: s  reason: collision with root package name */
    private static final String f18072s = "ConversationActivity";

    /* renamed from: f  reason: collision with root package name */
    private com.liveperson.infra.messaging_ui.fragment.a f18073f;

    /* renamed from: g  reason: collision with root package name */
    private ConversationToolBar f18074g;

    /* renamed from: h  reason: collision with root package name */
    private SecuredFormToolBar f18075h;

    /* renamed from: i  reason: collision with root package name */
    private CaptionPreviewToolBar f18076i;

    /* renamed from: j  reason: collision with root package name */
    private CobrowseToolBar f18077j;

    /* renamed from: k  reason: collision with root package name */
    private z f18078k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public String f18079l;

    /* renamed from: m  reason: collision with root package name */
    private String f18080m;

    /* renamed from: n  reason: collision with root package name */
    private Boolean f18081n = Boolean.TRUE;

    /* renamed from: o  reason: collision with root package name */
    private boolean f18082o = false;

    /* renamed from: p  reason: collision with root package name */
    private boolean f18083p = false;

    /* renamed from: q  reason: collision with root package name */
    private n f18084q;

    /* renamed from: r  reason: collision with root package name */
    private View.OnClickListener f18085r = new e(this);

    class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k7.a f18086a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.liveperson.infra.d f18087b;

        a(k7.a aVar, com.liveperson.infra.d dVar) {
            this.f18086a = aVar;
            this.f18087b = dVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(k7.a aVar, com.liveperson.infra.d dVar) {
            ConversationActivity conversationActivity = ConversationActivity.this;
            conversationActivity.J(conversationActivity.f18079l, aVar, dVar);
        }

        public void a() {
            ConversationActivity.this.runOnUiThread(new a(this, this.f18086a, this.f18087b));
        }

        public void b(Exception exc) {
        }
    }

    private void C() {
        boolean z10;
        com.liveperson.infra.messaging_ui.fragment.a aVar = this.f18073f;
        if (aVar == null || !aVar.isDetached()) {
            u7.c cVar = u7.c.f17176a;
            String str = f18072s;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Is conversation fragment equals to null?: ");
            if (this.f18073f == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            sb2.append(z10);
            cVar.i(str, sb2.toString());
            return;
        }
        u7.c.f17176a.a(f18072s, "initFragment. attaching fragment");
        if (L()) {
            getSupportFragmentManager().q().w(this.f18073f).j();
        }
    }

    private void D() {
        Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), s.conversation_background);
        if (decodeResource != null) {
            getWindow().setBackgroundDrawable(r.h(this, getWindowManager(), decodeResource));
        }
    }

    private void E() {
        ConversationToolBar conversationToolBar = this.f18074g;
        if (conversationToolBar != null) {
            conversationToolBar.setNavigationOnClickListener((View.OnClickListener) null);
        }
        SecuredFormToolBar securedFormToolBar = this.f18075h;
        if (securedFormToolBar != null) {
            securedFormToolBar.setNavigationOnClickListener((View.OnClickListener) null);
        }
        CaptionPreviewToolBar captionPreviewToolBar = this.f18076i;
        if (captionPreviewToolBar != null) {
            captionPreviewToolBar.setNavigationOnClickListener((View.OnClickListener) null);
        }
        CobrowseToolBar cobrowseToolBar = this.f18077j;
        if (cobrowseToolBar != null) {
            cobrowseToolBar.setNavigationOnClickListener((View.OnClickListener) null);
        }
    }

    private void F() {
        if (this.f18074g.getMenu().hasVisibleItems()) {
            this.f18074g.getMenu().findItem(t.lp_menu_item_mark_urgent).setVisible(false);
            this.f18074g.getMenu().findItem(t.lp_menu_item_resolve).setVisible(false);
            this.f18074g.getMenu().findItem(t.lp_menu_item_clear_history).setVisible(false);
            this.f18074g.getMenu().findItem(t.lp_menu_item_dismiss_urgent).setVisible(false);
        }
    }

    @NonNull
    private String G() {
        ApplicationInfo applicationInfo = getApplicationInfo();
        int i10 = applicationInfo.labelRes;
        if (i10 == 0) {
            return applicationInfo.nonLocalizedLabel.toString();
        }
        return getString(i10);
    }

    private boolean H(String str) {
        Fragment n02;
        List<Fragment> A0 = getSupportFragmentManager().A0();
        if (A0.isEmpty() || (n02 = A0.get(0).getChildFragmentManager().n0(str)) == null || !n02.isVisible()) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public void J(String str, k7.a aVar, com.liveperson.infra.d dVar) {
        com.liveperson.infra.messaging_ui.fragment.a aVar2 = (com.liveperson.infra.messaging_ui.fragment.a) getSupportFragmentManager().n0("ConversationFragment");
        this.f18073f = aVar2;
        if (aVar2 == null) {
            this.f18073f = com.liveperson.infra.messaging_ui.fragment.a.R1(str, aVar, dVar, true);
            if (L()) {
                getSupportFragmentManager().q().c(t.lpui_fragment_container, this.f18073f, "ConversationFragment").j();
                return;
            }
            return;
        }
        C();
    }

    private void K(String str) {
        this.f18074g = (ConversationToolBar) findViewById(t.lpui_tool_bar);
        this.f18075h = (SecuredFormToolBar) findViewById(t.lpui_tool_bar_pci);
        this.f18076i = (CaptionPreviewToolBar) findViewById(t.lpui_tool_bar_caption_preview);
        this.f18077j = (CobrowseToolBar) findViewById(t.lpui_tool_bar_cobrowse);
        this.f18075h.setVisibility(8);
        this.f18076i.setVisibility(8);
        this.f18077j.setVisibility(8);
        this.f18074g.setVisibility(0);
        this.f18074g.setBrandId(str);
        this.f18074g.setConversationsHistoryStateToDisplay(this.f18084q);
        setTitle(G());
        this.f18074g.setTitle((CharSequence) "");
        setSupportActionBar(this.f18074g);
        getSupportActionBar().r(true);
        this.f18074g.setNavigationOnClickListener(new y7.b(this));
        this.f18074g.g();
    }

    private boolean L() {
        return !isFinishing() && !isDestroyed();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(View view) {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        onBackPressed();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(View view) {
        String str = this.f18080m;
        if (!TextUtils.isEmpty(str)) {
            i.b().h(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(View view) {
        onBackPressed();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(String str) {
        this.f18074g.setVisibility(8);
        this.f18076i.setVisibility(0);
        this.f18076i.setTitle(str);
        setSupportActionBar(this.f18076i);
        if (getSupportActionBar() != null) {
            getSupportActionBar().r(true);
            getSupportActionBar().s(true);
        }
        this.f18076i.setNavigationOnClickListener(new f(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(View view) {
        onBackPressed();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S() {
        this.f18074g.setVisibility(8);
        this.f18075h.setVisibility(8);
        this.f18077j.setVisibility(0);
        this.f18077j.sendAccessibilityEvent(8);
        this.f18077j.setTitle((CharSequence) "");
        this.f18077j.setNavigationContentDescription(y.lp_accessibility_message_preview_close_description);
        this.f18077j.setNavigationIcon(getResources().getDrawable(s.lpinfra_close_btn));
        this.f18077j.setNavigationOnClickListener(new h(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(View view) {
        onBackPressed();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(String str) {
        this.f18074g.setVisibility(8);
        this.f18075h.setVisibility(0);
        this.f18075h.setAgentName(str);
        this.f18075h.sendAccessibilityEvent(8);
        setTitle(G());
        this.f18075h.setTitle((CharSequence) "");
        this.f18075h.setNavigationContentDescription(y.lp_tool_bar_close_button_description);
        this.f18075h.setNavigationIcon(getResources().getDrawable(s.lpinfra_close_btn));
        this.f18075h.setNavigationOnClickListener(new g(this));
    }

    private void Y(String str) {
        runOnUiThread(new y7.a(this, str));
    }

    private void a0(@NonNull Menu menu, int i10, boolean z10) {
        MenuItem findItem = menu.findItem(i10);
        if (findItem != null) {
            findItem.setEnabled(z10);
        }
    }

    private void b0(@NonNull Menu menu, int i10, int i11) {
        c0(menu, i10, m7.b.b(i11));
    }

    private void c0(@NonNull Menu menu, int i10, boolean z10) {
        MenuItem findItem = menu.findItem(i10);
        if (findItem != null) {
            findItem.setVisible(z10);
            if (z10) {
                androidx.core.view.z.c(findItem, getString(y.lp_menu_item_content_description, new Object[]{findItem.getTitle(), getString(y.f18966y)}));
            }
        }
    }

    private void e0(@NonNull Menu menu) {
        int i10 = t.lp_menu_item_mark_urgent;
        int i11 = p.lp_urgency_menu_item_visible;
        b0(menu, i10, i11);
        b0(menu, t.lp_menu_item_dismiss_urgent, i11);
        b0(menu, t.lp_menu_item_clear_history, p.clear_history_menu_item_visible);
        b0(menu, t.lp_menu_item_resolve, p.lp_resolve_conversation_menu_item_visible);
    }

    private void f0(Menu menu, f7.h hVar, boolean z10, boolean z11) {
        boolean z12 = true;
        if (hVar == f7.h.URGENT) {
            c0(menu, t.lp_menu_item_mark_urgent, false);
            int i10 = t.lp_menu_item_dismiss_urgent;
            b0(menu, i10, p.lp_urgency_menu_item_visible);
            if (!z10 || !z11) {
                z12 = false;
            }
            a0(menu, i10, z12);
            return;
        }
        c0(menu, t.lp_menu_item_dismiss_urgent, false);
        int i11 = t.lp_menu_item_mark_urgent;
        b0(menu, i11, p.lp_urgency_menu_item_visible);
        if (!z10 || !z11) {
            z12 = false;
        }
        a0(menu, i11, z12);
    }

    public z I() {
        if (this.f18078k == null) {
            this.f18078k = new z(n0.b().a());
        }
        return this.f18078k;
    }

    /* access modifiers changed from: protected */
    public void V() {
        if (n0.b().a().f28013d.O0(this.f18079l)) {
            a8.e.b().show(getFragmentManager(), f18072s);
        } else if (m7.b.b(p.clear_history_show_confirm_dialog)) {
            a8.c.c(this.f18079l).show(getFragmentManager(), f18072s);
        } else {
            n0.b().a().r(this.f18079l);
        }
    }

    /* access modifiers changed from: protected */
    public void W(j0 j0Var) {
        e3 B0 = j0Var.f28013d.B0(this.f18079l);
        if (B0.d() == f7.h.URGENT) {
            I().q(this, B0.k(), this.f18079l);
        } else {
            I().r(this, B0.k(), this.f18079l);
        }
    }

    /* access modifiers changed from: protected */
    public void X() {
        I().u(this, this.f18079l);
    }

    /* access modifiers changed from: protected */
    public void Z() {
        runOnUiThread(new y7.c(this));
    }

    public void b(boolean z10) {
        ConversationToolBar conversationToolBar = this.f18074g;
        if (conversationToolBar != null) {
            conversationToolBar.setIsTyping(z10);
        }
    }

    public void c(o0 o0Var) {
        this.f18074g.h(o0Var);
    }

    public void d(boolean z10, String str) {
        if (z10) {
            Y(str);
        } else {
            K(this.f18079l);
        }
    }

    /* access modifiers changed from: protected */
    public void d0(String str) {
        runOnUiThread(new y7.d(this, str));
    }

    public void e(boolean z10) {
        FrameLayout frameLayout = (FrameLayout) findViewById(t.lpui_fragment_container);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (z10) {
            this.f18074g.setVisibility(8);
            layoutParams.setMargins(0, 0, 0, 0);
        } else if (this.f18074g.getVisibility() == 8) {
            K(this.f18079l);
            layoutParams.setMargins(0, this.f18074g.getHeight(), 0, 0);
        }
        frameLayout.setLayoutParams(layoutParams);
    }

    public void f(boolean z10) {
        this.f18082o = z10;
        invalidateOptionsMenu();
    }

    public void g(boolean z10) {
        if (z10) {
            Z();
        } else {
            K(this.f18079l);
        }
    }

    public void h(boolean z10) {
        this.f18074g.setFullImageMode(z10);
        if (z10) {
            this.f18074g.a();
        }
        invalidateOptionsMenu();
    }

    public void i(boolean z10, o0 o0Var) {
        this.f18074g.i(z10, o0Var);
        this.f18081n = Boolean.valueOf(!z10);
        invalidateOptionsMenu();
        if (H(b8.n0.Q) && !z10) {
            h(true);
        }
    }

    public void j(boolean z10, String str) {
        if (z10) {
            d0(str);
        } else {
            K(this.f18079l);
        }
    }

    public void k(String str) {
        this.f18080m = str;
    }

    public void l(String str, String str2) {
        ConversationToolBar conversationToolBar = this.f18074g;
        if (conversationToolBar != null) {
            conversationToolBar.j(str, str2);
        }
    }

    public void onBackPressed() {
        com.liveperson.infra.messaging_ui.fragment.a aVar = this.f18073f;
        if (aVar == null || !aVar.onBackPressed()) {
            super.onBackPressed();
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(v.lpmessaging_ui_activity_conversation);
        Intent intent = getIntent();
        if (intent == null || intent.getIntExtra("conversation action", -1) != 17771) {
            this.f18079l = getIntent().getStringExtra(com.liveperson.infra.i.KEY_BRAND_ID);
            com.liveperson.infra.d dVar = (com.liveperson.infra.d) getIntent().getParcelableExtra(com.liveperson.infra.i.KEY_VIEW_PARAMS);
            this.f18083p = dVar.g();
            this.f18084q = dVar.d();
            K(this.f18079l);
            u7.c cVar = u7.c.f17176a;
            String str = f18072s;
            cVar.p(str, "### DEVICE_FAMILY: DeviceFamily.MOBILE.name");
            cVar.p(str, "### OS_NAME: android");
            cVar.p(str, "### OS_VERSION: " + Build.VERSION.SDK_INT);
            cVar.p(str, "### INTEGRATION: Integration.MOBILE_SDK");
            cVar.p(str, "### OS_VERSION: " + Build.VERSION.CODENAME);
            i.b().d(getApplicationContext(), new l((c) new a((k7.a) getIntent().getParcelableExtra(com.liveperson.infra.i.KEY_AUTH_KEY), dVar), this.f18079l, (k) null));
            n0.b().a().U0(dVar);
            return;
        }
        finish();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        if (i.b().f()) {
            getMenuInflater().inflate(w.lpmessaging_ui_item_conversation_actions_menu, menu);
        }
        e0(menu);
        return true;
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        E();
        super.onDestroy();
    }

    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 == 82) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent.getIntExtra("conversation action", -1) == 17771) {
            this.f18073f.S1();
            finish();
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == t.lp_menu_item_mark_urgent || itemId == t.lp_menu_item_dismiss_urgent) {
            W(n0.b().a());
        } else if (itemId == t.lp_menu_item_resolve) {
            X();
        } else if (itemId == t.lp_menu_item_clear_history) {
            V();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        this.f18074g.setOnAvatarIconClickListener((View.OnClickListener) null);
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public void onPostCreate(@Nullable Bundle bundle) {
        super.onPostCreate(bundle);
        D();
    }

    public boolean onPrepareOptionsMenu(Menu menu) {
        f7.h hVar;
        boolean z10;
        boolean z11 = false;
        if (this.f18083p) {
            F();
            return false;
        } else if (H(b8.n0.Q) || H("CaptionPreviewFragment")) {
            F();
            return false;
        } else {
            if (i.b().f()) {
                e3 B0 = n0.b().a().f28013d.B0(this.f18079l);
                boolean O0 = n0.b().a().f28013d.O0(this.f18079l);
                boolean o10 = n0.b().a().o();
                if (B0 != null) {
                    hVar = B0.d();
                } else {
                    hVar = f7.h.NORMAL;
                }
                boolean z12 = this.f18082o;
                if (!O0 || !o10) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                f0(menu, hVar, z12, z10);
                MenuItem findItem = menu.findItem(t.lp_menu_item_resolve);
                if (this.f18082o && O0) {
                    z11 = true;
                }
                findItem.setEnabled(z11);
                menu.findItem(t.lp_menu_item_clear_history).setEnabled(this.f18081n.booleanValue());
            }
            return super.onPrepareOptionsMenu(menu);
        }
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        if (this.f18073f != null) {
            C();
        }
        this.f18074g.setOnAvatarIconClickListener(this.f18085r);
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        if (h8.c.a()) {
            h8.c.d(false);
            finish();
        }
    }
}
