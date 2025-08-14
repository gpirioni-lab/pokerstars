package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f3720a;

    /* renamed from: b  reason: collision with root package name */
    d f3721b;

    /* renamed from: c  reason: collision with root package name */
    int f3722c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f3723d = -1;

    /* renamed from: e  reason: collision with root package name */
    private SparseArray<a> f3724e = new SparseArray<>();

    /* renamed from: f  reason: collision with root package name */
    private SparseArray<d> f3725f = new SparseArray<>();

    static class a {

        /* renamed from: a  reason: collision with root package name */
        int f3726a;

        /* renamed from: b  reason: collision with root package name */
        ArrayList<b> f3727b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        int f3728c = -1;

        /* renamed from: d  reason: collision with root package name */
        d f3729d;

        public a(Context context, XmlPullParser xmlPullParser) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.f4116v9);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == i.f4128w9) {
                    this.f3726a = obtainStyledAttributes.getResourceId(index, this.f3726a);
                } else if (index == i.f4140x9) {
                    this.f3728c = obtainStyledAttributes.getResourceId(index, this.f3728c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3728c);
                    context.getResources().getResourceName(this.f3728c);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f3729d = dVar;
                        dVar.m(context, this.f3728c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* access modifiers changed from: package-private */
        public void a(b bVar) {
            this.f3727b.add(bVar);
        }

        public int b(float f10, float f11) {
            for (int i10 = 0; i10 < this.f3727b.size(); i10++) {
                if (this.f3727b.get(i10).a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    static class b {

        /* renamed from: a  reason: collision with root package name */
        float f3730a = Float.NaN;

        /* renamed from: b  reason: collision with root package name */
        float f3731b = Float.NaN;

        /* renamed from: c  reason: collision with root package name */
        float f3732c = Float.NaN;

        /* renamed from: d  reason: collision with root package name */
        float f3733d = Float.NaN;

        /* renamed from: e  reason: collision with root package name */
        int f3734e = -1;

        /* renamed from: f  reason: collision with root package name */
        d f3735f;

        public b(Context context, XmlPullParser xmlPullParser) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.f3925fa);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == i.f3937ga) {
                    this.f3734e = obtainStyledAttributes.getResourceId(index, this.f3734e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3734e);
                    context.getResources().getResourceName(this.f3734e);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f3735f = dVar;
                        dVar.m(context, this.f3734e);
                    }
                } else if (index == i.f3949ha) {
                    this.f3733d = obtainStyledAttributes.getDimension(index, this.f3733d);
                } else if (index == i.f3961ia) {
                    this.f3731b = obtainStyledAttributes.getDimension(index, this.f3731b);
                } else if (index == i.f3973ja) {
                    this.f3732c = obtainStyledAttributes.getDimension(index, this.f3732c);
                } else if (index == i.f3985ka) {
                    this.f3730a = obtainStyledAttributes.getDimension(index, this.f3730a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* access modifiers changed from: package-private */
        public boolean a(float f10, float f11) {
            if (!Float.isNaN(this.f3730a) && f10 < this.f3730a) {
                return false;
            }
            if (!Float.isNaN(this.f3731b) && f11 < this.f3731b) {
                return false;
            }
            if (!Float.isNaN(this.f3732c) && f10 > this.f3732c) {
                return false;
            }
            if (Float.isNaN(this.f3733d) || f11 <= this.f3733d) {
                return true;
            }
            return false;
        }
    }

    c(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f3720a = constraintLayout;
        a(context, i10);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(android.content.Context r9, int r10) {
        /*
            r8 = this;
            android.content.res.Resources r0 = r9.getResources()
            android.content.res.XmlResourceParser r10 = r0.getXml(r10)
            r0 = 0
            int r1 = r10.getEventType()     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
        L_0x000d:
            r2 = 1
            if (r1 == r2) goto L_0x008c
            if (r1 == 0) goto L_0x007b
            r3 = 2
            if (r1 == r3) goto L_0x0017
            goto L_0x007e
        L_0x0017:
            java.lang.String r1 = r10.getName()     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            r4 = -1
            int r5 = r1.hashCode()     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            r6 = 4
            r7 = 3
            switch(r5) {
                case -1349929691: goto L_0x004d;
                case 80204913: goto L_0x0043;
                case 1382829617: goto L_0x003a;
                case 1657696882: goto L_0x0030;
                case 1901439077: goto L_0x0026;
                default: goto L_0x0025;
            }     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
        L_0x0025:
            goto L_0x0057
        L_0x0026:
            java.lang.String r2 = "Variant"
            boolean r1 = r1.equals(r2)     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            if (r1 == 0) goto L_0x0057
            r2 = 3
            goto L_0x0058
        L_0x0030:
            java.lang.String r2 = "layoutDescription"
            boolean r1 = r1.equals(r2)     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            if (r1 == 0) goto L_0x0057
            r2 = 0
            goto L_0x0058
        L_0x003a:
            java.lang.String r5 = "StateSet"
            boolean r1 = r1.equals(r5)     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            if (r1 == 0) goto L_0x0057
            goto L_0x0058
        L_0x0043:
            java.lang.String r2 = "State"
            boolean r1 = r1.equals(r2)     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            if (r1 == 0) goto L_0x0057
            r2 = 2
            goto L_0x0058
        L_0x004d:
            java.lang.String r2 = "ConstraintSet"
            boolean r1 = r1.equals(r2)     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            if (r1 == 0) goto L_0x0057
            r2 = 4
            goto L_0x0058
        L_0x0057:
            r2 = -1
        L_0x0058:
            if (r2 == r3) goto L_0x006e
            if (r2 == r7) goto L_0x0063
            if (r2 == r6) goto L_0x005f
            goto L_0x007e
        L_0x005f:
            r8.b(r9, r10)     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            goto L_0x007e
        L_0x0063:
            androidx.constraintlayout.widget.c$b r1 = new androidx.constraintlayout.widget.c$b     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            r1.<init>(r9, r10)     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            if (r0 == 0) goto L_0x007e
            r0.a(r1)     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            goto L_0x007e
        L_0x006e:
            androidx.constraintlayout.widget.c$a r0 = new androidx.constraintlayout.widget.c$a     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            r0.<init>(r9, r10)     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            android.util.SparseArray<androidx.constraintlayout.widget.c$a> r1 = r8.f3724e     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            int r2 = r0.f3726a     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            r1.put(r2, r0)     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            goto L_0x007e
        L_0x007b:
            r10.getName()     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
        L_0x007e:
            int r1 = r10.next()     // Catch:{ XmlPullParserException -> 0x0088, IOException -> 0x0083 }
            goto L_0x000d
        L_0x0083:
            r9 = move-exception
            r9.printStackTrace()
            goto L_0x008c
        L_0x0088:
            r9 = move-exception
            r9.printStackTrace()
        L_0x008c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.c.a(android.content.Context, int):void");
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        int i10;
        d dVar = new d();
        int attributeCount = xmlPullParser.getAttributeCount();
        int i11 = 0;
        while (i11 < attributeCount) {
            String attributeName = xmlPullParser.getAttributeName(i11);
            String attributeValue = xmlPullParser.getAttributeValue(i11);
            if (attributeName == null || attributeValue == null || !TtmlNode.ATTR_ID.equals(attributeName)) {
                i11++;
            } else {
                if (attributeValue.contains("/")) {
                    i10 = context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), TtmlNode.ATTR_ID, context.getPackageName());
                } else {
                    i10 = -1;
                }
                if (i10 == -1) {
                    if (attributeValue.length() > 1) {
                        i10 = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                dVar.y(context, xmlPullParser);
                this.f3725f.put(i10, dVar);
                return;
            }
        }
    }

    public void c(f fVar) {
    }

    public void d(int i10, float f10, float f11) {
        d dVar;
        a aVar;
        int b10;
        d dVar2;
        int i11 = this.f3722c;
        if (i11 == i10) {
            if (i10 == -1) {
                aVar = this.f3724e.valueAt(0);
            } else {
                aVar = this.f3724e.get(i11);
            }
            int i12 = this.f3723d;
            if ((i12 == -1 || !aVar.f3727b.get(i12).a(f10, f11)) && this.f3723d != (b10 = aVar.b(f10, f11))) {
                if (b10 == -1) {
                    dVar2 = this.f3721b;
                } else {
                    dVar2 = aVar.f3727b.get(b10).f3735f;
                }
                if (b10 != -1) {
                    int i13 = aVar.f3727b.get(b10).f3734e;
                }
                if (dVar2 != null) {
                    this.f3723d = b10;
                    dVar2.i(this.f3720a);
                    return;
                }
                return;
            }
            return;
        }
        this.f3722c = i10;
        a aVar2 = this.f3724e.get(i10);
        int b11 = aVar2.b(f10, f11);
        if (b11 == -1) {
            dVar = aVar2.f3729d;
        } else {
            dVar = aVar2.f3727b.get(b11).f3735f;
        }
        if (b11 != -1) {
            int i14 = aVar2.f3727b.get(b11).f3734e;
        }
        if (dVar == null) {
            Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i10 + ", dim =" + f10 + ", " + f11);
            return;
        }
        this.f3723d = b11;
        dVar.i(this.f3720a);
    }
}
