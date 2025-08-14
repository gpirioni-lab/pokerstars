package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.r;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import androidx.constraintlayout.widget.h;
import androidx.constraintlayout.widget.i;
import java.util.ArrayList;
import java.util.Iterator;
import n1.c;
import org.xmlpull.v1.XmlPullParser;

public class u {

    /* renamed from: w  reason: collision with root package name */
    private static String f3589w = "ViewTransition";

    /* renamed from: a  reason: collision with root package name */
    private int f3590a;

    /* renamed from: b  reason: collision with root package name */
    private int f3591b = -1;

    /* renamed from: c  reason: collision with root package name */
    private boolean f3592c = false;

    /* renamed from: d  reason: collision with root package name */
    private int f3593d = 0;

    /* renamed from: e  reason: collision with root package name */
    int f3594e;

    /* renamed from: f  reason: collision with root package name */
    g f3595f;

    /* renamed from: g  reason: collision with root package name */
    d.a f3596g;

    /* renamed from: h  reason: collision with root package name */
    private int f3597h = -1;

    /* renamed from: i  reason: collision with root package name */
    private int f3598i = -1;

    /* renamed from: j  reason: collision with root package name */
    private int f3599j;

    /* renamed from: k  reason: collision with root package name */
    private String f3600k;

    /* renamed from: l  reason: collision with root package name */
    private int f3601l = 0;

    /* renamed from: m  reason: collision with root package name */
    private String f3602m = null;

    /* renamed from: n  reason: collision with root package name */
    private int f3603n = -1;

    /* renamed from: o  reason: collision with root package name */
    Context f3604o;

    /* renamed from: p  reason: collision with root package name */
    private int f3605p = -1;

    /* renamed from: q  reason: collision with root package name */
    private int f3606q = -1;

    /* renamed from: r  reason: collision with root package name */
    private int f3607r = -1;

    /* renamed from: s  reason: collision with root package name */
    private int f3608s = -1;

    /* renamed from: t  reason: collision with root package name */
    private int f3609t = -1;

    /* renamed from: u  reason: collision with root package name */
    private int f3610u = -1;

    /* renamed from: v  reason: collision with root package name */
    private int f3611v = -1;

    class a implements Interpolator {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f3612a;

        a(u uVar, c cVar) {
            this.f3612a = cVar;
        }

        public float getInterpolation(float f10) {
            return (float) this.f3612a.a((double) f10);
        }
    }

    static class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f3613a;

        /* renamed from: b  reason: collision with root package name */
        private final int f3614b;

        /* renamed from: c  reason: collision with root package name */
        long f3615c;

        /* renamed from: d  reason: collision with root package name */
        m f3616d;

        /* renamed from: e  reason: collision with root package name */
        int f3617e;

        /* renamed from: f  reason: collision with root package name */
        int f3618f;

        /* renamed from: g  reason: collision with root package name */
        n1.d f3619g = new n1.d();

        /* renamed from: h  reason: collision with root package name */
        v f3620h;

        /* renamed from: i  reason: collision with root package name */
        Interpolator f3621i;

        /* renamed from: j  reason: collision with root package name */
        boolean f3622j = false;

        /* renamed from: k  reason: collision with root package name */
        float f3623k;

        /* renamed from: l  reason: collision with root package name */
        float f3624l;

        /* renamed from: m  reason: collision with root package name */
        long f3625m;

        /* renamed from: n  reason: collision with root package name */
        Rect f3626n = new Rect();

        /* renamed from: o  reason: collision with root package name */
        boolean f3627o = false;

        b(v vVar, m mVar, int i10, int i11, int i12, Interpolator interpolator, int i13, int i14) {
            float f10;
            this.f3620h = vVar;
            this.f3616d = mVar;
            this.f3617e = i10;
            this.f3618f = i11;
            long nanoTime = System.nanoTime();
            this.f3615c = nanoTime;
            this.f3625m = nanoTime;
            this.f3620h.b(this);
            this.f3621i = interpolator;
            this.f3613a = i13;
            this.f3614b = i14;
            if (i12 == 3) {
                this.f3627o = true;
            }
            if (i10 == 0) {
                f10 = Float.MAX_VALUE;
            } else {
                f10 = 1.0f / ((float) i10);
            }
            this.f3624l = f10;
            a();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (this.f3622j) {
                c();
            } else {
                b();
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            float f10;
            long nanoTime = System.nanoTime();
            this.f3625m = nanoTime;
            float f11 = this.f3623k + (((float) (((double) (nanoTime - this.f3625m)) * 1.0E-6d)) * this.f3624l);
            this.f3623k = f11;
            if (f11 >= 1.0f) {
                this.f3623k = 1.0f;
            }
            Interpolator interpolator = this.f3621i;
            if (interpolator == null) {
                f10 = this.f3623k;
            } else {
                f10 = interpolator.getInterpolation(this.f3623k);
            }
            float f12 = f10;
            m mVar = this.f3616d;
            boolean q10 = mVar.q(mVar.f3397b, f12, nanoTime, this.f3619g);
            if (this.f3623k >= 1.0f) {
                if (this.f3613a != -1) {
                    this.f3616d.o().setTag(this.f3613a, Long.valueOf(System.nanoTime()));
                }
                if (this.f3614b != -1) {
                    this.f3616d.o().setTag(this.f3614b, (Object) null);
                }
                if (!this.f3627o) {
                    this.f3620h.f(this);
                }
            }
            if (this.f3623k < 1.0f || q10) {
                this.f3620h.d();
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            float f10;
            long nanoTime = System.nanoTime();
            this.f3625m = nanoTime;
            float f11 = this.f3623k - (((float) (((double) (nanoTime - this.f3625m)) * 1.0E-6d)) * this.f3624l);
            this.f3623k = f11;
            if (f11 < 0.0f) {
                this.f3623k = 0.0f;
            }
            Interpolator interpolator = this.f3621i;
            if (interpolator == null) {
                f10 = this.f3623k;
            } else {
                f10 = interpolator.getInterpolation(this.f3623k);
            }
            float f12 = f10;
            m mVar = this.f3616d;
            boolean q10 = mVar.q(mVar.f3397b, f12, nanoTime, this.f3619g);
            if (this.f3623k <= 0.0f) {
                if (this.f3613a != -1) {
                    this.f3616d.o().setTag(this.f3613a, Long.valueOf(System.nanoTime()));
                }
                if (this.f3614b != -1) {
                    this.f3616d.o().setTag(this.f3614b, (Object) null);
                }
                this.f3620h.f(this);
            }
            if (this.f3623k > 0.0f || q10) {
                this.f3620h.d();
            }
        }

        public void d(int i10, float f10, float f11) {
            if (i10 != 1) {
                if (i10 == 2) {
                    this.f3616d.o().getHitRect(this.f3626n);
                    if (!this.f3626n.contains((int) f10, (int) f11) && !this.f3622j) {
                        e(true);
                    }
                }
            } else if (!this.f3622j) {
                e(true);
            }
        }

        /* access modifiers changed from: package-private */
        public void e(boolean z10) {
            int i10;
            float f10;
            this.f3622j = z10;
            if (z10 && (i10 = this.f3618f) != -1) {
                if (i10 == 0) {
                    f10 = Float.MAX_VALUE;
                } else {
                    f10 = 1.0f / ((float) i10);
                }
                this.f3624l = f10;
            }
            this.f3620h.d();
            this.f3625m = System.nanoTime();
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    u(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            r9 = this;
            r9.<init>()
            r0 = -1
            r9.f3591b = r0
            r1 = 0
            r9.f3592c = r1
            r9.f3593d = r1
            r9.f3597h = r0
            r9.f3598i = r0
            r9.f3601l = r1
            r2 = 0
            r9.f3602m = r2
            r9.f3603n = r0
            r9.f3605p = r0
            r9.f3606q = r0
            r9.f3607r = r0
            r9.f3608s = r0
            r9.f3609t = r0
            r9.f3610u = r0
            r9.f3611v = r0
            r9.f3604o = r10
            int r2 = r11.getEventType()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
        L_0x002a:
            r3 = 1
            if (r2 == r3) goto L_0x00eb
            java.lang.String r4 = "ViewTransition"
            r5 = 3
            r6 = 2
            if (r2 == r6) goto L_0x0042
            if (r2 == r5) goto L_0x0037
            goto L_0x00dc
        L_0x0037:
            java.lang.String r2 = r11.getName()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            boolean r2 = r4.equals(r2)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            if (r2 == 0) goto L_0x00dc
            return
        L_0x0042:
            java.lang.String r2 = r11.getName()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            int r7 = r2.hashCode()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r8 = 4
            switch(r7) {
                case -1962203927: goto L_0x0075;
                case -1239391468: goto L_0x006b;
                case 61998586: goto L_0x0063;
                case 366511058: goto L_0x0059;
                case 1791837707: goto L_0x004f;
                default: goto L_0x004e;
            }     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
        L_0x004e:
            goto L_0x007f
        L_0x004f:
            java.lang.String r4 = "CustomAttribute"
            boolean r4 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            if (r4 == 0) goto L_0x007f
            r4 = 3
            goto L_0x0080
        L_0x0059:
            java.lang.String r4 = "CustomMethod"
            boolean r4 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            if (r4 == 0) goto L_0x007f
            r4 = 4
            goto L_0x0080
        L_0x0063:
            boolean r4 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            if (r4 == 0) goto L_0x007f
            r4 = 0
            goto L_0x0080
        L_0x006b:
            java.lang.String r4 = "KeyFrameSet"
            boolean r4 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            if (r4 == 0) goto L_0x007f
            r4 = 1
            goto L_0x0080
        L_0x0075:
            java.lang.String r4 = "ConstraintOverride"
            boolean r4 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            if (r4 == 0) goto L_0x007f
            r4 = 2
            goto L_0x0080
        L_0x007f:
            r4 = -1
        L_0x0080:
            if (r4 == 0) goto L_0x00d9
            if (r4 == r3) goto L_0x00d1
            if (r4 == r6) goto L_0x00ca
            if (r4 == r5) goto L_0x00c2
            if (r4 == r8) goto L_0x00c2
            java.lang.String r3 = f3589w     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r4.<init>()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.String r5 = androidx.constraintlayout.motion.widget.a.a()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r4.append(r5)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.String r5 = " unknown tag "
            r4.append(r5)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r4.append(r2)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.String r2 = r4.toString()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            android.util.Log.e(r3, r2)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.String r2 = f3589w     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r3.<init>()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.String r4 = ".xml:"
            r3.append(r4)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            int r4 = r11.getLineNumber()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r3.append(r4)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.String r3 = r3.toString()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            android.util.Log.e(r2, r3)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            goto L_0x00dc
        L_0x00c2:
            androidx.constraintlayout.widget.d$a r2 = r9.f3596g     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r2 = r2.f3752g     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            androidx.constraintlayout.widget.a.h(r10, r11, r2)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            goto L_0x00dc
        L_0x00ca:
            androidx.constraintlayout.widget.d$a r2 = androidx.constraintlayout.widget.d.k(r10, r11)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r9.f3596g = r2     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            goto L_0x00dc
        L_0x00d1:
            androidx.constraintlayout.motion.widget.g r2 = new androidx.constraintlayout.motion.widget.g     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r2.<init>(r10, r11)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r9.f3595f = r2     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            goto L_0x00dc
        L_0x00d9:
            r9.l(r10, r11)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
        L_0x00dc:
            int r2 = r11.next()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            goto L_0x002a
        L_0x00e2:
            r10 = move-exception
            r10.printStackTrace()
            goto L_0x00eb
        L_0x00e7:
            r10 = move-exception
            r10.printStackTrace()
        L_0x00eb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.u.<init>(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View[] viewArr) {
        if (this.f3605p != -1) {
            for (View tag : viewArr) {
                tag.setTag(this.f3605p, Long.valueOf(System.nanoTime()));
            }
        }
        if (this.f3606q != -1) {
            for (View tag2 : viewArr) {
                tag2.setTag(this.f3606q, (Object) null);
            }
        }
    }

    private void l(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.f4033oa);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = obtainStyledAttributes.getIndex(i10);
            if (index == i.f4045pa) {
                this.f3590a = obtainStyledAttributes.getResourceId(index, this.f3590a);
            } else if (index == i.f4141xa) {
                if (p.O0) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, this.f3599j);
                    this.f3599j = resourceId;
                    if (resourceId == -1) {
                        this.f3600k = obtainStyledAttributes.getString(index);
                    }
                } else if (obtainStyledAttributes.peekValue(index).type == 3) {
                    this.f3600k = obtainStyledAttributes.getString(index);
                } else {
                    this.f3599j = obtainStyledAttributes.getResourceId(index, this.f3599j);
                }
            } else if (index == i.f4153ya) {
                this.f3591b = obtainStyledAttributes.getInt(index, this.f3591b);
            } else if (index == i.Ba) {
                this.f3592c = obtainStyledAttributes.getBoolean(index, this.f3592c);
            } else if (index == i.f4165za) {
                this.f3593d = obtainStyledAttributes.getInt(index, this.f3593d);
            } else if (index == i.f4093ta) {
                this.f3597h = obtainStyledAttributes.getInt(index, this.f3597h);
            } else if (index == i.Ca) {
                this.f3598i = obtainStyledAttributes.getInt(index, this.f3598i);
            } else if (index == i.Da) {
                this.f3594e = obtainStyledAttributes.getInt(index, this.f3594e);
            } else if (index == i.f4129wa) {
                int i11 = obtainStyledAttributes.peekValue(index).type;
                if (i11 == 1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, -1);
                    this.f3603n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f3601l = -2;
                    }
                } else if (i11 == 3) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f3602m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.f3601l = -1;
                    } else {
                        this.f3603n = obtainStyledAttributes.getResourceId(index, -1);
                        this.f3601l = -2;
                    }
                } else {
                    this.f3601l = obtainStyledAttributes.getInteger(index, this.f3601l);
                }
            } else if (index == i.Aa) {
                this.f3605p = obtainStyledAttributes.getResourceId(index, this.f3605p);
            } else if (index == i.f4081sa) {
                this.f3606q = obtainStyledAttributes.getResourceId(index, this.f3606q);
            } else if (index == i.f4117va) {
                this.f3607r = obtainStyledAttributes.getResourceId(index, this.f3607r);
            } else if (index == i.f4105ua) {
                this.f3608s = obtainStyledAttributes.getResourceId(index, this.f3608s);
            } else if (index == i.f4069ra) {
                this.f3610u = obtainStyledAttributes.getResourceId(index, this.f3610u);
            } else if (index == i.f4057qa) {
                this.f3609t = obtainStyledAttributes.getInteger(index, this.f3609t);
            }
        }
        obtainStyledAttributes.recycle();
    }

    private void n(r.b bVar, View view) {
        int i10 = this.f3597h;
        if (i10 != -1) {
            bVar.C(i10);
        }
        bVar.E(this.f3593d);
        bVar.D(this.f3601l, this.f3602m, this.f3603n);
        int id2 = view.getId();
        g gVar = this.f3595f;
        if (gVar != null) {
            ArrayList<d> c10 = gVar.c(-1);
            g gVar2 = new g();
            Iterator<d> it = c10.iterator();
            while (it.hasNext()) {
                gVar2.b(it.next().clone().g(id2));
            }
            bVar.r(gVar2);
        }
    }

    /* access modifiers changed from: package-private */
    public void b(v vVar, p pVar, View view) {
        m mVar = new m(view);
        mVar.s(view);
        this.f3595f.a(mVar);
        mVar.u(pVar.getWidth(), pVar.getHeight(), (float) this.f3597h, System.nanoTime());
        v vVar2 = vVar;
        m mVar2 = mVar;
        new b(vVar2, mVar2, this.f3597h, this.f3598i, this.f3591b, f(pVar.getContext()), this.f3605p, this.f3606q);
    }

    /* access modifiers changed from: package-private */
    public void c(v vVar, p pVar, int i10, d dVar, View... viewArr) {
        if (!this.f3592c) {
            int i11 = this.f3594e;
            if (i11 == 2) {
                b(vVar, pVar, viewArr[0]);
                return;
            }
            if (i11 == 1) {
                int[] constraintSetIds = pVar.getConstraintSetIds();
                for (int i12 : constraintSetIds) {
                    if (i12 != i10) {
                        d p10 = pVar.p(i12);
                        for (View id2 : viewArr) {
                            d.a w10 = p10.w(id2.getId());
                            d.a aVar = this.f3596g;
                            if (aVar != null) {
                                aVar.d(w10);
                                w10.f3752g.putAll(this.f3596g.f3752g);
                            }
                        }
                    }
                }
            }
            d dVar2 = new d();
            dVar2.o(dVar);
            for (View id3 : viewArr) {
                d.a w11 = dVar2.w(id3.getId());
                d.a aVar2 = this.f3596g;
                if (aVar2 != null) {
                    aVar2.d(w11);
                    w11.f3752g.putAll(this.f3596g.f3752g);
                }
            }
            pVar.I(i10, dVar2);
            int i13 = h.f3853b;
            pVar.I(i13, dVar);
            pVar.setState(i13, -1, -1);
            r.b bVar = new r.b(-1, pVar.f3433l, i13, i10);
            for (View n10 : viewArr) {
                n(bVar, n10);
            }
            pVar.setTransition(bVar);
            pVar.C(new t(this, viewArr));
        }
    }

    /* access modifiers changed from: package-private */
    public boolean d(View view) {
        boolean z10;
        boolean z11;
        int i10 = this.f3607r;
        if (i10 != -1 && view.getTag(i10) == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        int i11 = this.f3608s;
        if (i11 == -1 || view.getTag(i11) == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z10 || !z11) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f3590a;
    }

    /* access modifiers changed from: package-private */
    public Interpolator f(Context context) {
        int i10 = this.f3601l;
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(context, this.f3603n);
        }
        if (i10 == -1) {
            return new a(this, c.c(this.f3602m));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new BounceInterpolator();
        }
        if (i10 == 5) {
            return new OvershootInterpolator();
        }
        if (i10 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public int g() {
        return this.f3609t;
    }

    public int h() {
        return this.f3610u;
    }

    public int i() {
        return this.f3591b;
    }

    /* access modifiers changed from: package-private */
    public boolean k(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f3599j == -1 && this.f3600k == null) || !d(view)) {
            return false;
        }
        if (view.getId() == this.f3599j) {
            return true;
        }
        if (this.f3600k != null && (view.getLayoutParams() instanceof ConstraintLayout.b) && (str = ((ConstraintLayout.b) view.getLayoutParams()).f3648c0) != null && str.matches(this.f3600k)) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean m(int i10) {
        int i11 = this.f3591b;
        return i11 == 1 ? i10 == 0 : i11 == 2 ? i10 == 1 : i11 == 3 && i10 == 0;
    }

    public String toString() {
        return "ViewTransition(" + a.b(this.f3604o, this.f3590a) + ")";
    }
}
