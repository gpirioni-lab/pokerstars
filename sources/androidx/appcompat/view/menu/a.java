package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import u1.b;

public class a implements b {

    /* renamed from: a  reason: collision with root package name */
    private final int f846a;

    /* renamed from: b  reason: collision with root package name */
    private final int f847b;

    /* renamed from: c  reason: collision with root package name */
    private final int f848c;

    /* renamed from: d  reason: collision with root package name */
    private CharSequence f849d;

    /* renamed from: e  reason: collision with root package name */
    private CharSequence f850e;

    /* renamed from: f  reason: collision with root package name */
    private Intent f851f;

    /* renamed from: g  reason: collision with root package name */
    private char f852g;

    /* renamed from: h  reason: collision with root package name */
    private int f853h = 4096;

    /* renamed from: i  reason: collision with root package name */
    private char f854i;

    /* renamed from: j  reason: collision with root package name */
    private int f855j = 4096;

    /* renamed from: k  reason: collision with root package name */
    private Drawable f856k;

    /* renamed from: l  reason: collision with root package name */
    private Context f857l;

    /* renamed from: m  reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f858m;

    /* renamed from: n  reason: collision with root package name */
    private CharSequence f859n;

    /* renamed from: o  reason: collision with root package name */
    private CharSequence f860o;

    /* renamed from: p  reason: collision with root package name */
    private ColorStateList f861p = null;

    /* renamed from: q  reason: collision with root package name */
    private PorterDuff.Mode f862q = null;

    /* renamed from: r  reason: collision with root package name */
    private boolean f863r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f864s = false;

    /* renamed from: t  reason: collision with root package name */
    private int f865t = 16;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f857l = context;
        this.f846a = i11;
        this.f847b = i10;
        this.f848c = i13;
        this.f849d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f856k;
        if (drawable == null) {
            return;
        }
        if (this.f863r || this.f864s) {
            Drawable r10 = androidx.core.graphics.drawable.a.r(drawable);
            this.f856k = r10;
            Drawable mutate = r10.mutate();
            this.f856k = mutate;
            if (this.f863r) {
                androidx.core.graphics.drawable.a.o(mutate, this.f861p);
            }
            if (this.f864s) {
                androidx.core.graphics.drawable.a.p(this.f856k, this.f862q);
            }
        }
    }

    public androidx.core.view.b a() {
        return null;
    }

    @NonNull
    public b b(androidx.core.view.b bVar) {
        throw new UnsupportedOperationException();
    }

    public boolean collapseActionView() {
        return false;
    }

    @NonNull
    /* renamed from: d */
    public b setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    /* renamed from: e */
    public b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    public boolean expandActionView() {
        return false;
    }

    @NonNull
    /* renamed from: f */
    public b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    public View getActionView() {
        return null;
    }

    public int getAlphabeticModifiers() {
        return this.f855j;
    }

    public char getAlphabeticShortcut() {
        return this.f854i;
    }

    public CharSequence getContentDescription() {
        return this.f859n;
    }

    public int getGroupId() {
        return this.f847b;
    }

    public Drawable getIcon() {
        return this.f856k;
    }

    public ColorStateList getIconTintList() {
        return this.f861p;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f862q;
    }

    public Intent getIntent() {
        return this.f851f;
    }

    public int getItemId() {
        return this.f846a;
    }

    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    public int getNumericModifiers() {
        return this.f853h;
    }

    public char getNumericShortcut() {
        return this.f852g;
    }

    public int getOrder() {
        return this.f848c;
    }

    public SubMenu getSubMenu() {
        return null;
    }

    public CharSequence getTitle() {
        return this.f849d;
    }

    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f850e;
        return charSequence != null ? charSequence : this.f849d;
    }

    public CharSequence getTooltipText() {
        return this.f860o;
    }

    public boolean hasSubMenu() {
        return false;
    }

    public boolean isActionViewExpanded() {
        return false;
    }

    public boolean isCheckable() {
        return (this.f865t & 1) != 0;
    }

    public boolean isChecked() {
        return (this.f865t & 2) != 0;
    }

    public boolean isEnabled() {
        return (this.f865t & 16) != 0;
    }

    public boolean isVisible() {
        return (this.f865t & 8) == 0;
    }

    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    public MenuItem setAlphabeticShortcut(char c10) {
        this.f854i = Character.toLowerCase(c10);
        return this;
    }

    public MenuItem setCheckable(boolean z10) {
        this.f865t = z10 | (this.f865t & true) ? 1 : 0;
        return this;
    }

    public MenuItem setChecked(boolean z10) {
        this.f865t = (z10 ? 2 : 0) | (this.f865t & -3);
        return this;
    }

    public MenuItem setEnabled(boolean z10) {
        this.f865t = (z10 ? 16 : 0) | (this.f865t & -17);
        return this;
    }

    public MenuItem setIcon(Drawable drawable) {
        this.f856k = drawable;
        c();
        return this;
    }

    @NonNull
    public MenuItem setIconTintList(@Nullable ColorStateList colorStateList) {
        this.f861p = colorStateList;
        this.f863r = true;
        c();
        return this;
    }

    @NonNull
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f862q = mode;
        this.f864s = true;
        c();
        return this;
    }

    public MenuItem setIntent(Intent intent) {
        this.f851f = intent;
        return this;
    }

    public MenuItem setNumericShortcut(char c10) {
        this.f852g = c10;
        return this;
    }

    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f858m = onMenuItemClickListener;
        return this;
    }

    public MenuItem setShortcut(char c10, char c11) {
        this.f852g = c10;
        this.f854i = Character.toLowerCase(c11);
        return this;
    }

    public void setShowAsAction(int i10) {
    }

    public MenuItem setTitle(CharSequence charSequence) {
        this.f849d = charSequence;
        return this;
    }

    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f850e = charSequence;
        return this;
    }

    public MenuItem setVisible(boolean z10) {
        int i10 = 8;
        int i11 = this.f865t & 8;
        if (z10) {
            i10 = 0;
        }
        this.f865t = i11 | i10;
        return this;
    }

    @NonNull
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f854i = Character.toLowerCase(c10);
        this.f855j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @NonNull
    public b setContentDescription(CharSequence charSequence) {
        this.f859n = charSequence;
        return this;
    }

    @NonNull
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f852g = c10;
        this.f853h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    public MenuItem setTitle(int i10) {
        this.f849d = this.f857l.getResources().getString(i10);
        return this;
    }

    @NonNull
    public b setTooltipText(CharSequence charSequence) {
        this.f860o = charSequence;
        return this;
    }

    public MenuItem setIcon(int i10) {
        this.f856k = androidx.core.content.a.getDrawable(this.f857l, i10);
        c();
        return this;
    }

    @NonNull
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f852g = c10;
        this.f853h = KeyEvent.normalizeMetaState(i10);
        this.f854i = Character.toLowerCase(c11);
        this.f855j = KeyEvent.normalizeMetaState(i11);
        return this;
    }
}
