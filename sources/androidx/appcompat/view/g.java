package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.i2;
import androidx.appcompat.widget.j1;
import androidx.core.view.z;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class g extends MenuInflater {

    /* renamed from: e  reason: collision with root package name */
    static final Class<?>[] f769e;

    /* renamed from: f  reason: collision with root package name */
    static final Class<?>[] f770f;

    /* renamed from: a  reason: collision with root package name */
    final Object[] f771a;

    /* renamed from: b  reason: collision with root package name */
    final Object[] f772b;

    /* renamed from: c  reason: collision with root package name */
    Context f773c;

    /* renamed from: d  reason: collision with root package name */
    private Object f774d;

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c  reason: collision with root package name */
        private static final Class<?>[] f775c = {MenuItem.class};

        /* renamed from: a  reason: collision with root package name */
        private Object f776a;

        /* renamed from: b  reason: collision with root package name */
        private Method f777b;

        public a(Object obj, String str) {
            this.f776a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f777b = cls.getMethod(str, f775c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f777b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f777b.invoke(this.f776a, new Object[]{menuItem})).booleanValue();
                }
                this.f777b.invoke(this.f776a, new Object[]{menuItem});
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    private class b {
        androidx.core.view.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* renamed from: a  reason: collision with root package name */
        private Menu f778a;

        /* renamed from: b  reason: collision with root package name */
        private int f779b;

        /* renamed from: c  reason: collision with root package name */
        private int f780c;

        /* renamed from: d  reason: collision with root package name */
        private int f781d;

        /* renamed from: e  reason: collision with root package name */
        private int f782e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f783f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f784g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f785h;

        /* renamed from: i  reason: collision with root package name */
        private int f786i;

        /* renamed from: j  reason: collision with root package name */
        private int f787j;

        /* renamed from: k  reason: collision with root package name */
        private CharSequence f788k;

        /* renamed from: l  reason: collision with root package name */
        private CharSequence f789l;

        /* renamed from: m  reason: collision with root package name */
        private int f790m;

        /* renamed from: n  reason: collision with root package name */
        private char f791n;

        /* renamed from: o  reason: collision with root package name */
        private int f792o;

        /* renamed from: p  reason: collision with root package name */
        private char f793p;

        /* renamed from: q  reason: collision with root package name */
        private int f794q;

        /* renamed from: r  reason: collision with root package name */
        private int f795r;

        /* renamed from: s  reason: collision with root package name */
        private boolean f796s;

        /* renamed from: t  reason: collision with root package name */
        private boolean f797t;

        /* renamed from: u  reason: collision with root package name */
        private boolean f798u;

        /* renamed from: v  reason: collision with root package name */
        private int f799v;

        /* renamed from: w  reason: collision with root package name */
        private int f800w;

        /* renamed from: x  reason: collision with root package name */
        private String f801x;

        /* renamed from: y  reason: collision with root package name */
        private String f802y;

        /* renamed from: z  reason: collision with root package name */
        private String f803z;

        public b(Menu menu) {
            this.f778a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return 0;
            }
            return str.charAt(0);
        }

        private <T> T e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f773c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z10;
            MenuItem enabled = menuItem.setChecked(this.f796s).setVisible(this.f797t).setEnabled(this.f798u);
            boolean z11 = false;
            if (this.f795r >= 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            enabled.setCheckable(z10).setTitleCondensed(this.f789l).setIcon(this.f790m);
            int i10 = this.f799v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f803z != null) {
                if (!g.this.f773c.isRestricted()) {
                    menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f803z));
                } else {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
            }
            if (this.f795r >= 2) {
                if (menuItem instanceof i) {
                    ((i) menuItem).t(true);
                } else if (menuItem instanceof j) {
                    ((j) menuItem).h(true);
                }
            }
            String str = this.f801x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f769e, g.this.f771a));
                z11 = true;
            }
            int i11 = this.f800w;
            if (i11 > 0) {
                if (!z11) {
                    menuItem.setActionView(i11);
                } else {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                z.a(menuItem, bVar);
            }
            z.c(menuItem, this.B);
            z.g(menuItem, this.C);
            z.b(menuItem, this.f791n, this.f792o);
            z.f(menuItem, this.f793p, this.f794q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                z.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                z.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f785h = true;
            i(this.f778a.add(this.f779b, this.f786i, this.f787j, this.f788k));
        }

        public SubMenu b() {
            this.f785h = true;
            SubMenu addSubMenu = this.f778a.addSubMenu(this.f779b, this.f786i, this.f787j, this.f788k);
            i(addSubMenu.getItem());
            return addSubMenu;
        }

        public boolean d() {
            return this.f785h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = g.this.f773c.obtainStyledAttributes(attributeSet, c0.j.f8465w1);
            this.f779b = obtainStyledAttributes.getResourceId(c0.j.f8475y1, 0);
            this.f780c = obtainStyledAttributes.getInt(c0.j.A1, 0);
            this.f781d = obtainStyledAttributes.getInt(c0.j.B1, 0);
            this.f782e = obtainStyledAttributes.getInt(c0.j.C1, 0);
            this.f783f = obtainStyledAttributes.getBoolean(c0.j.f8480z1, true);
            this.f784g = obtainStyledAttributes.getBoolean(c0.j.f8470x1, true);
            obtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            boolean z10;
            i2 u10 = i2.u(g.this.f773c, attributeSet, c0.j.D1);
            this.f786i = u10.n(c0.j.G1, 0);
            this.f787j = (u10.k(c0.j.J1, this.f780c) & -65536) | (u10.k(c0.j.K1, this.f781d) & 65535);
            this.f788k = u10.p(c0.j.L1);
            this.f789l = u10.p(c0.j.M1);
            this.f790m = u10.n(c0.j.E1, 0);
            this.f791n = c(u10.o(c0.j.N1));
            this.f792o = u10.k(c0.j.U1, 4096);
            this.f793p = c(u10.o(c0.j.O1));
            this.f794q = u10.k(c0.j.Y1, 4096);
            int i10 = c0.j.P1;
            if (u10.s(i10)) {
                this.f795r = u10.a(i10, false) ? 1 : 0;
            } else {
                this.f795r = this.f782e;
            }
            this.f796s = u10.a(c0.j.H1, false);
            this.f797t = u10.a(c0.j.I1, this.f783f);
            this.f798u = u10.a(c0.j.F1, this.f784g);
            this.f799v = u10.k(c0.j.Z1, -1);
            this.f803z = u10.o(c0.j.Q1);
            this.f800w = u10.n(c0.j.R1, 0);
            this.f801x = u10.o(c0.j.T1);
            String o10 = u10.o(c0.j.S1);
            this.f802y = o10;
            if (o10 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && this.f800w == 0 && this.f801x == null) {
                this.A = (androidx.core.view.b) e(o10, g.f770f, g.this.f772b);
            } else {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = u10.p(c0.j.V1);
            this.C = u10.p(c0.j.f8354a2);
            int i11 = c0.j.X1;
            if (u10.s(i11)) {
                this.E = j1.e(u10.k(i11, -1), this.E);
            } else {
                this.E = null;
            }
            int i12 = c0.j.W1;
            if (u10.s(i12)) {
                this.D = u10.c(i12);
            } else {
                this.D = null;
            }
            u10.w();
            this.f785h = false;
        }

        public void h() {
            this.f779b = 0;
            this.f780c = 0;
            this.f781d = 0;
            this.f782e = 0;
            this.f783f = true;
            this.f784g = true;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.Class<?>[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            r0 = 1
            java.lang.Class[] r0 = new java.lang.Class[r0]
            r1 = 0
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            r0[r1] = r2
            f769e = r0
            f770f = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.g.<clinit>():void");
    }

    public g(Context context) {
        super(context);
        this.f773c = context;
        Object[] objArr = {context};
        this.f771a = objArr;
        this.f772b = objArr;
    }

    private Object a(Object obj) {
        if (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) {
            return a(((ContextWrapper) obj).getBaseContext());
        }
        return obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType != 2) {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            } else {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
            }
        }
        String str = null;
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            if (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3) {
                        String name2 = xmlPullParser.getName();
                        if (z11 && name2.equals(str)) {
                            str = null;
                            z11 = false;
                        } else if (name2.equals("group")) {
                            bVar.h();
                        } else if (name2.equals("item")) {
                            if (!bVar.d()) {
                                androidx.core.view.b bVar2 = bVar.A;
                                if (bVar2 == null || !bVar2.a()) {
                                    bVar.a();
                                } else {
                                    bVar.b();
                                }
                            }
                        } else if (name2.equals("menu")) {
                            z10 = true;
                        }
                    }
                } else if (!z11) {
                    String name3 = xmlPullParser.getName();
                    if (name3.equals("group")) {
                        bVar.f(attributeSet);
                    } else if (name3.equals("item")) {
                        bVar.g(attributeSet);
                    } else if (name3.equals("menu")) {
                        c(xmlPullParser, attributeSet, bVar.b());
                    } else {
                        str = name3;
                        z11 = true;
                    }
                }
                eventType = xmlPullParser.next();
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
    }

    /* access modifiers changed from: package-private */
    public Object b() {
        if (this.f774d == null) {
            this.f774d = a(this.f773c);
        }
        return this.f774d;
    }

    public void inflate(int i10, Menu menu) {
        if (!(menu instanceof u1.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            xmlResourceParser = this.f773c.getResources().getLayout(i10);
            c(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        } catch (XmlPullParserException e10) {
            throw new InflateException("Error inflating menu XML", e10);
        } catch (IOException e11) {
            throw new InflateException("Error inflating menu XML", e11);
        } catch (Throwable th2) {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th2;
        }
    }
}
