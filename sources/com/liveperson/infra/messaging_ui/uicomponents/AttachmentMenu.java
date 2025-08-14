package com.liveperson.infra.messaging_ui.uicomponents;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import d8.o;
import d8.r;
import o9.l;
import o9.p;
import y7.n;
import y7.q;
import y7.t;
import y7.v;

public class AttachmentMenu extends LinearLayout implements p {

    /* renamed from: a  reason: collision with root package name */
    private Context f18183a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public View f18184b;

    /* renamed from: c  reason: collision with root package name */
    private ImageView f18185c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f18186d;

    /* renamed from: e  reason: collision with root package name */
    private ImageView f18187e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public TextView f18188f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public TextView f18189g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public TextView f18190h;

    /* renamed from: i  reason: collision with root package name */
    private c f18191i;

    /* renamed from: j  reason: collision with root package name */
    private l f18192j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public boolean f18193k = false;

    class a implements Animator.AnimatorListener {
        a() {
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationEnd(Animator animator) {
            AttachmentMenu.this.f18188f.invalidate();
            AttachmentMenu.this.f18189g.invalidate();
            AttachmentMenu.this.f18190h.invalidate();
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    class b implements Animator.AnimatorListener {
        b() {
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationEnd(Animator animator) {
            AttachmentMenu.this.f18184b.setVisibility(8);
            AttachmentMenu.this.s();
            boolean unused = AttachmentMenu.this.f18193k = false;
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    public interface c {
        void a();

        void b();

        void c();
    }

    public AttachmentMenu(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m(context);
    }

    private void m(Context context) {
        this.f18183a = context;
        LayoutInflater.from(context).inflate(v.lpmessaging_ui_atachment_menu_layout, this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        c cVar = this.f18191i;
        if (cVar != null) {
            cVar.c();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(View view) {
        c cVar = this.f18191i;
        if (cVar != null) {
            cVar.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(View view) {
        this.f18191i.b();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(View view, boolean z10) {
        if (!z10 && a()) {
            hide();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean r(View view, int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return false;
        }
        hide();
        return true;
    }

    /* access modifiers changed from: private */
    public void s() {
        this.f18185c.setScaleX(0.0f);
        this.f18185c.setScaleY(0.0f);
        this.f18186d.setScaleX(0.0f);
        this.f18186d.setScaleY(0.0f);
        this.f18187e.setScaleX(0.0f);
        this.f18187e.setScaleY(0.0f);
        this.f18188f.setScaleX(0.0f);
        this.f18188f.setScaleY(0.0f);
        this.f18189g.setScaleX(0.0f);
        this.f18189g.setScaleY(0.0f);
        this.f18190h.setScaleX(0.0f);
        this.f18190h.setScaleY(0.0f);
    }

    public boolean a() {
        return this.f18193k;
    }

    public void hide() {
        this.f18184b.setOnKeyListener((View.OnKeyListener) null);
        Animator loadAnimator = AnimatorInflater.loadAnimator(this.f18183a, n.lpmessaging_ui_hide_attachment_menu);
        loadAnimator.setTarget(this.f18184b);
        Context context = this.f18183a;
        int i10 = n.lpmessaging_ui_hide_item_menu_item;
        Animator loadAnimator2 = AnimatorInflater.loadAnimator(context, i10);
        Animator loadAnimator3 = AnimatorInflater.loadAnimator(this.f18183a, i10);
        Animator loadAnimator4 = AnimatorInflater.loadAnimator(this.f18183a, i10);
        Context context2 = this.f18183a;
        int i11 = n.lpmessaging_ui_hide_item_menu_text;
        Animator loadAnimator5 = AnimatorInflater.loadAnimator(context2, i11);
        Animator loadAnimator6 = AnimatorInflater.loadAnimator(this.f18183a, i11);
        Animator loadAnimator7 = AnimatorInflater.loadAnimator(this.f18183a, i11);
        loadAnimator2.setTarget(this.f18185c);
        loadAnimator3.setTarget(this.f18186d);
        loadAnimator4.setTarget(this.f18187e);
        loadAnimator5.setTarget(this.f18188f);
        loadAnimator6.setTarget(this.f18189g);
        loadAnimator7.setTarget(this.f18190h);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{loadAnimator2, loadAnimator3, loadAnimator4, loadAnimator5, loadAnimator6, loadAnimator7});
        animatorSet.play(loadAnimator).after(loadAnimator2);
        animatorSet.addListener(new b());
        animatorSet.start();
        this.f18192j.a();
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f18184b = findViewById(t.menu_view);
        this.f18185c = (ImageView) findViewById(t.gallery_button);
        this.f18186d = (ImageView) findViewById(t.f18961j);
        this.f18187e = (ImageView) findViewById(t.document_button);
        this.f18188f = (TextView) findViewById(t.gallery_text);
        this.f18189g = (TextView) findViewById(t.camera_text);
        this.f18190h = (TextView) findViewById(t.document_text);
        Drawable drawable = this.f18186d.getDrawable();
        Context context = getContext();
        int i10 = q.lp_attachment_menu_item_icon_color;
        drawable.setColorFilter(androidx.core.content.a.getColor(context, i10), PorterDuff.Mode.SRC_IN);
        this.f18185c.getDrawable().setColorFilter(androidx.core.content.a.getColor(getContext(), i10), PorterDuff.Mode.SRC_IN);
        this.f18187e.getDrawable().setColorFilter(androidx.core.content.a.getColor(getContext(), i10), PorterDuff.Mode.SRC_IN);
        this.f18185c.setOnClickListener(new d8.n(this));
        this.f18186d.setOnClickListener(new o(this));
        this.f18187e.setOnClickListener(new d8.p(this));
        this.f18184b.setOnFocusChangeListener(new d8.q(this));
    }

    public void setListener(c cVar) {
        this.f18191i = cVar;
    }

    public void setOnCloseListener(l lVar) {
        this.f18192j = lVar;
    }

    public void show() {
        this.f18193k = true;
        s();
        this.f18184b.setVisibility(0);
        Animator loadAnimator = AnimatorInflater.loadAnimator(this.f18183a, n.lpmessaging_ui_reveal_attachment_menu);
        loadAnimator.setTarget(this.f18184b);
        Context context = this.f18183a;
        int i10 = n.lpmessaging_ui_reveal_item_menu_item;
        Animator loadAnimator2 = AnimatorInflater.loadAnimator(context, i10);
        Animator loadAnimator3 = AnimatorInflater.loadAnimator(this.f18183a, i10);
        Animator loadAnimator4 = AnimatorInflater.loadAnimator(this.f18183a, i10);
        Context context2 = this.f18183a;
        int i11 = n.lpmessaging_ui_reveal_item_menu_text;
        Animator loadAnimator5 = AnimatorInflater.loadAnimator(context2, i11);
        Animator loadAnimator6 = AnimatorInflater.loadAnimator(this.f18183a, i11);
        Animator loadAnimator7 = AnimatorInflater.loadAnimator(this.f18183a, i11);
        loadAnimator2.setTarget(this.f18185c);
        loadAnimator3.setTarget(this.f18186d);
        loadAnimator4.setTarget(this.f18187e);
        loadAnimator5.setTarget(this.f18188f);
        loadAnimator6.setTarget(this.f18189g);
        loadAnimator7.setTarget(this.f18190h);
        AnimatorSet animatorSet = new AnimatorSet();
        loadAnimator3.setStartDelay(75);
        loadAnimator6.setStartDelay(75);
        animatorSet.play(loadAnimator).before(loadAnimator2);
        animatorSet.playTogether(new Animator[]{loadAnimator2, loadAnimator3, loadAnimator4, loadAnimator5, loadAnimator6, loadAnimator7});
        animatorSet.addListener(new a());
        animatorSet.start();
        this.f18184b.requestFocus();
        this.f18184b.setOnKeyListener(new r(this));
    }
}
