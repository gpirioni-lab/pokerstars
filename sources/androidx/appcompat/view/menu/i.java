package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.n;
import androidx.core.view.b;
import c0.h;
import u1.b;

public final class i implements b {
    private View A;
    private androidx.core.view.b B;
    private MenuItem.OnActionExpandListener C;
    private boolean D = false;
    private ContextMenu.ContextMenuInfo E;

    /* renamed from: a  reason: collision with root package name */
    private final int f936a;

    /* renamed from: b  reason: collision with root package name */
    private final int f937b;

    /* renamed from: c  reason: collision with root package name */
    private final int f938c;

    /* renamed from: d  reason: collision with root package name */
    private final int f939d;

    /* renamed from: e  reason: collision with root package name */
    private CharSequence f940e;

    /* renamed from: f  reason: collision with root package name */
    private CharSequence f941f;

    /* renamed from: g  reason: collision with root package name */
    private Intent f942g;

    /* renamed from: h  reason: collision with root package name */
    private char f943h;

    /* renamed from: i  reason: collision with root package name */
    private int f944i = 4096;

    /* renamed from: j  reason: collision with root package name */
    private char f945j;

    /* renamed from: k  reason: collision with root package name */
    private int f946k = 4096;

    /* renamed from: l  reason: collision with root package name */
    private Drawable f947l;

    /* renamed from: m  reason: collision with root package name */
    private int f948m = 0;

    /* renamed from: n  reason: collision with root package name */
    g f949n;

    /* renamed from: o  reason: collision with root package name */
    private r f950o;

    /* renamed from: p  reason: collision with root package name */
    private Runnable f951p;

    /* renamed from: q  reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f952q;

    /* renamed from: r  reason: collision with root package name */
    private CharSequence f953r;

    /* renamed from: s  reason: collision with root package name */
    private CharSequence f954s;

    /* renamed from: t  reason: collision with root package name */
    private ColorStateList f955t = null;

    /* renamed from: u  reason: collision with root package name */
    private PorterDuff.Mode f956u = null;

    /* renamed from: v  reason: collision with root package name */
    private boolean f957v = false;

    /* renamed from: w  reason: collision with root package name */
    private boolean f958w = false;

    /* renamed from: x  reason: collision with root package name */
    private boolean f959x = false;

    /* renamed from: y  reason: collision with root package name */
    private int f960y = 16;

    /* renamed from: z  reason: collision with root package name */
    private int f961z;

    class a implements b.C0054b {
        a() {
        }

        public void onActionProviderVisibilityChanged(boolean z10) {
            i iVar = i.this;
            iVar.f949n.onItemVisibleChanged(iVar);
        }
    }

    i(g gVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f949n = gVar;
        this.f936a = i11;
        this.f937b = i10;
        this.f938c = i12;
        this.f939d = i13;
        this.f940e = charSequence;
        this.f961z = i14;
    }

    private static void d(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f959x && (this.f957v || this.f958w)) {
            drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
            if (this.f957v) {
                androidx.core.graphics.drawable.a.o(drawable, this.f955t);
            }
            if (this.f958w) {
                androidx.core.graphics.drawable.a.p(drawable, this.f956u);
            }
            this.f959x = false;
        }
        return drawable;
    }

    /* access modifiers changed from: package-private */
    public boolean A() {
        return this.f949n.isShortcutsVisible() && g() != 0;
    }

    public boolean B() {
        return (this.f961z & 4) == 4;
    }

    public androidx.core.view.b a() {
        return this.B;
    }

    @NonNull
    public u1.b b(androidx.core.view.b bVar) {
        androidx.core.view.b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.h();
        }
        this.A = null;
        this.B = bVar;
        this.f949n.onItemsChanged(true);
        androidx.core.view.b bVar3 = this.B;
        if (bVar3 != null) {
            bVar3.j(new a());
        }
        return this;
    }

    public void c() {
        this.f949n.onItemActionRequestChanged(this);
    }

    public boolean collapseActionView() {
        if ((this.f961z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f949n.collapseItemActionView(this);
        }
        return false;
    }

    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f949n.expandItemActionView(this);
        }
        return false;
    }

    public int f() {
        return this.f939d;
    }

    /* access modifiers changed from: package-private */
    public char g() {
        return this.f949n.isQwertyMode() ? this.f945j : this.f943h;
    }

    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    public View getActionView() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        androidx.core.view.b bVar = this.B;
        if (bVar == null) {
            return null;
        }
        View d10 = bVar.d(this);
        this.A = d10;
        return d10;
    }

    public int getAlphabeticModifiers() {
        return this.f946k;
    }

    public char getAlphabeticShortcut() {
        return this.f945j;
    }

    public CharSequence getContentDescription() {
        return this.f953r;
    }

    public int getGroupId() {
        return this.f937b;
    }

    public Drawable getIcon() {
        Drawable drawable = this.f947l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f948m == 0) {
            return null;
        }
        Drawable b10 = d0.a.b(this.f949n.getContext(), this.f948m);
        this.f948m = 0;
        this.f947l = b10;
        return e(b10);
    }

    public ColorStateList getIconTintList() {
        return this.f955t;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f956u;
    }

    public Intent getIntent() {
        return this.f942g;
    }

    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f936a;
    }

    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    public int getNumericModifiers() {
        return this.f944i;
    }

    public char getNumericShortcut() {
        return this.f943h;
    }

    public int getOrder() {
        return this.f938c;
    }

    public SubMenu getSubMenu() {
        return this.f950o;
    }

    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f940e;
    }

    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f941f;
        return charSequence != null ? charSequence : this.f940e;
    }

    public CharSequence getTooltipText() {
        return this.f954s;
    }

    /* access modifiers changed from: package-private */
    public String h() {
        int i10;
        char g10 = g();
        if (g10 == 0) {
            return "";
        }
        Resources resources = this.f949n.getContext().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f949n.getContext()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(h.f8343m));
        }
        if (this.f949n.isQwertyMode()) {
            i10 = this.f946k;
        } else {
            i10 = this.f944i;
        }
        d(sb2, i10, 65536, resources.getString(h.f8339i));
        d(sb2, i10, 4096, resources.getString(h.f8335e));
        d(sb2, i10, 2, resources.getString(h.f8334d));
        d(sb2, i10, 1, resources.getString(h.f8340j));
        d(sb2, i10, 4, resources.getString(h.f8342l));
        d(sb2, i10, 8, resources.getString(h.f8338h));
        if (g10 == 8) {
            sb2.append(resources.getString(h.f8336f));
        } else if (g10 == 10) {
            sb2.append(resources.getString(h.f8337g));
        } else if (g10 != ' ') {
            sb2.append(g10);
        } else {
            sb2.append(resources.getString(h.f8341k));
        }
        return sb2.toString();
    }

    public boolean hasSubMenu() {
        return this.f950o != null;
    }

    /* access modifiers changed from: package-private */
    public CharSequence i(n.a aVar) {
        if (aVar == null || !aVar.prefersCondensedTitle()) {
            return getTitle();
        }
        return getTitleCondensed();
    }

    public boolean isActionViewExpanded() {
        return this.D;
    }

    public boolean isCheckable() {
        return (this.f960y & 1) == 1;
    }

    public boolean isChecked() {
        return (this.f960y & 2) == 2;
    }

    public boolean isEnabled() {
        return (this.f960y & 16) != 0;
    }

    public boolean isVisible() {
        androidx.core.view.b bVar = this.B;
        if (bVar == null || !bVar.g()) {
            if ((this.f960y & 8) == 0) {
                return true;
            }
            return false;
        } else if ((this.f960y & 8) != 0 || !this.B.b()) {
            return false;
        } else {
            return true;
        }
    }

    public boolean j() {
        androidx.core.view.b bVar;
        if ((this.f961z & 8) == 0) {
            return false;
        }
        if (this.A == null && (bVar = this.B) != null) {
            this.A = bVar.d(this);
        }
        if (this.A != null) {
            return true;
        }
        return false;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f952q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        g gVar = this.f949n;
        if (gVar.dispatchMenuItemSelected(gVar, this)) {
            return true;
        }
        Runnable runnable = this.f951p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f942g != null) {
            try {
                this.f949n.getContext().startActivity(this.f942g);
                return true;
            } catch (ActivityNotFoundException e10) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
            }
        }
        androidx.core.view.b bVar = this.B;
        if (bVar == null || !bVar.e()) {
            return false;
        }
        return true;
    }

    public boolean l() {
        return (this.f960y & 32) == 32;
    }

    public boolean m() {
        return (this.f960y & 4) != 0;
    }

    public boolean n() {
        return (this.f961z & 1) == 1;
    }

    public boolean o() {
        return (this.f961z & 2) == 2;
    }

    @NonNull
    /* renamed from: p */
    public u1.b setActionView(int i10) {
        Context context = this.f949n.getContext();
        setActionView(LayoutInflater.from(context).inflate(i10, new LinearLayout(context), false));
        return this;
    }

    @NonNull
    /* renamed from: q */
    public u1.b setActionView(View view) {
        int i10;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i10 = this.f936a) > 0) {
            view.setId(i10);
        }
        this.f949n.onItemActionRequestChanged(this);
        return this;
    }

    public void r(boolean z10) {
        this.D = z10;
        this.f949n.onItemsChanged(false);
    }

    /* access modifiers changed from: package-private */
    public void s(boolean z10) {
        int i10;
        int i11 = this.f960y;
        int i12 = i11 & -3;
        if (z10) {
            i10 = 2;
        } else {
            i10 = 0;
        }
        int i13 = i10 | i12;
        this.f960y = i13;
        if (i11 != i13) {
            this.f949n.onItemsChanged(false);
        }
    }

    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f945j == c10) {
            return this;
        }
        this.f945j = Character.toLowerCase(c10);
        this.f949n.onItemsChanged(false);
        return this;
    }

    public MenuItem setCheckable(boolean z10) {
        int i10 = this.f960y;
        boolean z11 = z10 | (i10 & true);
        this.f960y = z11 ? 1 : 0;
        if (i10 != z11) {
            this.f949n.onItemsChanged(false);
        }
        return this;
    }

    public MenuItem setChecked(boolean z10) {
        if ((this.f960y & 4) != 0) {
            this.f949n.setExclusiveItemChecked(this);
        } else {
            s(z10);
        }
        return this;
    }

    public MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f960y |= 16;
        } else {
            this.f960y &= -17;
        }
        this.f949n.onItemsChanged(false);
        return this;
    }

    public MenuItem setIcon(Drawable drawable) {
        this.f948m = 0;
        this.f947l = drawable;
        this.f959x = true;
        this.f949n.onItemsChanged(false);
        return this;
    }

    @NonNull
    public MenuItem setIconTintList(@Nullable ColorStateList colorStateList) {
        this.f955t = colorStateList;
        this.f957v = true;
        this.f959x = true;
        this.f949n.onItemsChanged(false);
        return this;
    }

    @NonNull
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f956u = mode;
        this.f958w = true;
        this.f959x = true;
        this.f949n.onItemsChanged(false);
        return this;
    }

    public MenuItem setIntent(Intent intent) {
        this.f942g = intent;
        return this;
    }

    public MenuItem setNumericShortcut(char c10) {
        if (this.f943h == c10) {
            return this;
        }
        this.f943h = c10;
        this.f949n.onItemsChanged(false);
        return this;
    }

    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f952q = onMenuItemClickListener;
        return this;
    }

    public MenuItem setShortcut(char c10, char c11) {
        this.f943h = c10;
        this.f945j = Character.toLowerCase(c11);
        this.f949n.onItemsChanged(false);
        return this;
    }

    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 == 0 || i11 == 1 || i11 == 2) {
            this.f961z = i10;
            this.f949n.onItemActionRequestChanged(this);
            return;
        }
        throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
    }

    public MenuItem setTitle(CharSequence charSequence) {
        this.f940e = charSequence;
        this.f949n.onItemsChanged(false);
        r rVar = this.f950o;
        if (rVar != null) {
            rVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f941f = charSequence;
        this.f949n.onItemsChanged(false);
        return this;
    }

    public MenuItem setVisible(boolean z10) {
        if (y(z10)) {
            this.f949n.onItemVisibleChanged(this);
        }
        return this;
    }

    public void t(boolean z10) {
        this.f960y = (z10 ? 4 : 0) | (this.f960y & -5);
    }

    public String toString() {
        CharSequence charSequence = this.f940e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z10) {
        if (z10) {
            this.f960y |= 32;
        } else {
            this.f960y &= -33;
        }
    }

    /* access modifiers changed from: package-private */
    public void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.E = contextMenuInfo;
    }

    @NonNull
    /* renamed from: w */
    public u1.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    public void x(r rVar) {
        this.f950o = rVar;
        rVar.setHeaderTitle(getTitle());
    }

    /* access modifiers changed from: package-private */
    public boolean y(boolean z10) {
        int i10;
        int i11 = this.f960y;
        int i12 = i11 & -9;
        if (z10) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        int i13 = i10 | i12;
        this.f960y = i13;
        if (i11 != i13) {
            return true;
        }
        return false;
    }

    public boolean z() {
        return this.f949n.getOptionalIconsVisible();
    }

    @NonNull
    public u1.b setContentDescription(CharSequence charSequence) {
        this.f953r = charSequence;
        this.f949n.onItemsChanged(false);
        return this;
    }

    @NonNull
    public u1.b setTooltipText(CharSequence charSequence) {
        this.f954s = charSequence;
        this.f949n.onItemsChanged(false);
        return this;
    }

    @NonNull
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f945j == c10 && this.f946k == i10) {
            return this;
        }
        this.f945j = Character.toLowerCase(c10);
        this.f946k = KeyEvent.normalizeMetaState(i10);
        this.f949n.onItemsChanged(false);
        return this;
    }

    @NonNull
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f943h == c10 && this.f944i == i10) {
            return this;
        }
        this.f943h = c10;
        this.f944i = KeyEvent.normalizeMetaState(i10);
        this.f949n.onItemsChanged(false);
        return this;
    }

    @NonNull
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f943h = c10;
        this.f944i = KeyEvent.normalizeMetaState(i10);
        this.f945j = Character.toLowerCase(c11);
        this.f946k = KeyEvent.normalizeMetaState(i11);
        this.f949n.onItemsChanged(false);
        return this;
    }

    public MenuItem setIcon(int i10) {
        this.f947l = null;
        this.f948m = i10;
        this.f959x = true;
        this.f949n.onItemsChanged(false);
        return this;
    }

    public MenuItem setTitle(int i10) {
        return setTitle((CharSequence) this.f949n.getContext().getString(i10));
    }
}
