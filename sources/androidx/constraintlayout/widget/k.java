package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

public class k {

    /* renamed from: a  reason: collision with root package name */
    int f4168a = -1;

    /* renamed from: b  reason: collision with root package name */
    int f4169b = -1;

    /* renamed from: c  reason: collision with root package name */
    int f4170c = -1;

    /* renamed from: d  reason: collision with root package name */
    private SparseArray<a> f4171d = new SparseArray<>();

    /* renamed from: e  reason: collision with root package name */
    private SparseArray<d> f4172e = new SparseArray<>();

    static class a {

        /* renamed from: a  reason: collision with root package name */
        int f4173a;

        /* renamed from: b  reason: collision with root package name */
        ArrayList<b> f4174b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        int f4175c = -1;

        /* renamed from: d  reason: collision with root package name */
        boolean f4176d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f4176d = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.f4116v9);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == i.f4128w9) {
                    this.f4173a = obtainStyledAttributes.getResourceId(index, this.f4173a);
                } else if (index == i.f4140x9) {
                    this.f4175c = obtainStyledAttributes.getResourceId(index, this.f4175c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f4175c);
                    context.getResources().getResourceName(this.f4175c);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        this.f4176d = true;
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* access modifiers changed from: package-private */
        public void a(b bVar) {
            this.f4174b.add(bVar);
        }

        public int b(float f10, float f11) {
            for (int i10 = 0; i10 < this.f4174b.size(); i10++) {
                if (this.f4174b.get(i10).a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    static class b {

        /* renamed from: a  reason: collision with root package name */
        float f4177a = Float.NaN;

        /* renamed from: b  reason: collision with root package name */
        float f4178b = Float.NaN;

        /* renamed from: c  reason: collision with root package name */
        float f4179c = Float.NaN;

        /* renamed from: d  reason: collision with root package name */
        float f4180d = Float.NaN;

        /* renamed from: e  reason: collision with root package name */
        int f4181e = -1;

        /* renamed from: f  reason: collision with root package name */
        boolean f4182f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f4182f = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.f3925fa);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == i.f3937ga) {
                    this.f4181e = obtainStyledAttributes.getResourceId(index, this.f4181e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f4181e);
                    context.getResources().getResourceName(this.f4181e);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        this.f4182f = true;
                    }
                } else if (index == i.f3949ha) {
                    this.f4180d = obtainStyledAttributes.getDimension(index, this.f4180d);
                } else if (index == i.f3961ia) {
                    this.f4178b = obtainStyledAttributes.getDimension(index, this.f4178b);
                } else if (index == i.f3973ja) {
                    this.f4179c = obtainStyledAttributes.getDimension(index, this.f4179c);
                } else if (index == i.f3985ka) {
                    this.f4177a = obtainStyledAttributes.getDimension(index, this.f4177a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* access modifiers changed from: package-private */
        public boolean a(float f10, float f11) {
            if (!Float.isNaN(this.f4177a) && f10 < this.f4177a) {
                return false;
            }
            if (!Float.isNaN(this.f4178b) && f11 < this.f4178b) {
                return false;
            }
            if (!Float.isNaN(this.f4179c) && f10 > this.f4179c) {
                return false;
            }
            if (Float.isNaN(this.f4180d) || f11 <= this.f4180d) {
                return true;
            }
            return false;
        }
    }

    public k(Context context, XmlPullParser xmlPullParser) {
        b(context, xmlPullParser);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            r9 = this;
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r11)
            int[] r1 = androidx.constraintlayout.widget.i.A9
            android.content.res.TypedArray r0 = r10.obtainStyledAttributes(r0, r1)
            int r1 = r0.getIndexCount()
            r2 = 0
            r3 = 0
        L_0x0010:
            if (r3 >= r1) goto L_0x0025
            int r4 = r0.getIndex(r3)
            int r5 = androidx.constraintlayout.widget.i.B9
            if (r4 != r5) goto L_0x0022
            int r5 = r9.f4168a
            int r4 = r0.getResourceId(r4, r5)
            r9.f4168a = r4
        L_0x0022:
            int r3 = r3 + 1
            goto L_0x0010
        L_0x0025:
            r0.recycle()
            r0 = 0
            int r1 = r11.getEventType()     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
        L_0x002d:
            r3 = 1
            if (r1 == r3) goto L_0x00a7
            if (r1 == 0) goto L_0x0096
            java.lang.String r4 = "StateSet"
            r5 = 3
            r6 = 2
            if (r1 == r6) goto L_0x0046
            if (r1 == r5) goto L_0x003b
            goto L_0x0099
        L_0x003b:
            java.lang.String r1 = r11.getName()     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            boolean r1 = r4.equals(r1)     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            if (r1 == 0) goto L_0x0099
            return
        L_0x0046:
            java.lang.String r1 = r11.getName()     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            r7 = -1
            int r8 = r1.hashCode()     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            switch(r8) {
                case 80204913: goto L_0x006e;
                case 1301459538: goto L_0x0064;
                case 1382829617: goto L_0x005d;
                case 1901439077: goto L_0x0053;
                default: goto L_0x0052;
            }     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
        L_0x0052:
            goto L_0x0078
        L_0x0053:
            java.lang.String r3 = "Variant"
            boolean r1 = r1.equals(r3)     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            if (r1 == 0) goto L_0x0078
            r3 = 3
            goto L_0x0079
        L_0x005d:
            boolean r1 = r1.equals(r4)     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            if (r1 == 0) goto L_0x0078
            goto L_0x0079
        L_0x0064:
            java.lang.String r3 = "LayoutDescription"
            boolean r1 = r1.equals(r3)     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            if (r1 == 0) goto L_0x0078
            r3 = 0
            goto L_0x0079
        L_0x006e:
            java.lang.String r3 = "State"
            boolean r1 = r1.equals(r3)     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            if (r1 == 0) goto L_0x0078
            r3 = 2
            goto L_0x0079
        L_0x0078:
            r3 = -1
        L_0x0079:
            if (r3 == r6) goto L_0x0089
            if (r3 == r5) goto L_0x007e
            goto L_0x0099
        L_0x007e:
            androidx.constraintlayout.widget.k$b r1 = new androidx.constraintlayout.widget.k$b     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            r1.<init>(r10, r11)     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            if (r0 == 0) goto L_0x0099
            r0.a(r1)     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            goto L_0x0099
        L_0x0089:
            androidx.constraintlayout.widget.k$a r0 = new androidx.constraintlayout.widget.k$a     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            r0.<init>(r10, r11)     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            android.util.SparseArray<androidx.constraintlayout.widget.k$a> r1 = r9.f4171d     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            int r3 = r0.f4173a     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            r1.put(r3, r0)     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            goto L_0x0099
        L_0x0096:
            r11.getName()     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
        L_0x0099:
            int r1 = r11.next()     // Catch:{ XmlPullParserException -> 0x00a3, IOException -> 0x009e }
            goto L_0x002d
        L_0x009e:
            r10 = move-exception
            r10.printStackTrace()
            goto L_0x00a7
        L_0x00a3:
            r10 = move-exception
            r10.printStackTrace()
        L_0x00a7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.k.b(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public int a(int i10, int i11, float f10, float f11) {
        a aVar = this.f4171d.get(i11);
        if (aVar == null) {
            return i11;
        }
        if (f10 != -1.0f && f11 != -1.0f) {
            b bVar = null;
            Iterator<b> it = aVar.f4174b.iterator();
            while (it.hasNext()) {
                b next = it.next();
                if (next.a(f10, f11)) {
                    if (i10 == next.f4181e) {
                        return i10;
                    }
                    bVar = next;
                }
            }
            if (bVar != null) {
                return bVar.f4181e;
            }
            return aVar.f4175c;
        } else if (aVar.f4175c == i10) {
            return i10;
        } else {
            Iterator<b> it2 = aVar.f4174b.iterator();
            while (it2.hasNext()) {
                if (i10 == it2.next().f4181e) {
                    return i10;
                }
            }
            return aVar.f4175c;
        }
    }

    public int c(int i10, int i11, int i12) {
        return d(-1, i10, (float) i11, (float) i12);
    }

    public int d(int i10, int i11, float f10, float f11) {
        a aVar;
        int b10;
        if (i10 == i11) {
            if (i11 == -1) {
                aVar = this.f4171d.valueAt(0);
            } else {
                aVar = this.f4171d.get(this.f4169b);
            }
            if (aVar == null) {
                return -1;
            }
            if ((this.f4170c != -1 && aVar.f4174b.get(i10).a(f10, f11)) || i10 == (b10 = aVar.b(f10, f11))) {
                return i10;
            }
            if (b10 == -1) {
                return aVar.f4175c;
            }
            return aVar.f4174b.get(b10).f4181e;
        }
        a aVar2 = this.f4171d.get(i11);
        if (aVar2 == null) {
            return -1;
        }
        int b11 = aVar2.b(f10, f11);
        if (b11 == -1) {
            return aVar2.f4175c;
        }
        return aVar2.f4174b.get(b11).f4181e;
    }
}
