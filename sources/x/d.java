package x;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import j3.a;

public final class d implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final RelativeLayout f16035a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f16036b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final SwitchCompat f16037c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f16038d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final View f16039e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f16040f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RelativeLayout f16041g;

    public d(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull SwitchCompat switchCompat, @NonNull TextView textView, @NonNull View view, @NonNull TextView textView2, @NonNull RelativeLayout relativeLayout2) {
        this.f16035a = relativeLayout;
        this.f16036b = imageView;
        this.f16037c = switchCompat;
        this.f16038d = textView;
        this.f16039e = view;
        this.f16040f = textView2;
        this.f16041g = relativeLayout2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002d, code lost:
        r9 = fd.d.view3;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static x.d b(@androidx.annotation.NonNull android.view.LayoutInflater r8, @androidx.annotation.Nullable android.view.ViewGroup r9, boolean r10) {
        /*
            int r0 = fd.e.ot_google_vendor_list_item
            r1 = 0
            android.view.View r8 = r8.inflate(r0, r9, r1)
            if (r10 == 0) goto L_0x000c
            r9.addView(r8)
        L_0x000c:
            int r9 = fd.d.gv_show_more
            android.view.View r10 = r8.findViewById(r9)
            r2 = r10
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L_0x0055
            int r9 = fd.d.switchButton
            android.view.View r10 = r8.findViewById(r9)
            r3 = r10
            androidx.appcompat.widget.SwitchCompat r3 = (androidx.appcompat.widget.SwitchCompat) r3
            if (r3 == 0) goto L_0x0055
            int r9 = fd.d.vendor_name
            android.view.View r10 = r8.findViewById(r9)
            r4 = r10
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L_0x0055
            int r9 = fd.d.view3
            android.view.View r5 = r8.findViewById(r9)
            if (r5 == 0) goto L_0x0055
            int r9 = fd.d.view_powered_by_logo
            android.view.View r10 = r8.findViewById(r9)
            r6 = r10
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0055
            int r9 = fd.d.vl_items
            android.view.View r10 = r8.findViewById(r9)
            r7 = r10
            android.widget.RelativeLayout r7 = (android.widget.RelativeLayout) r7
            if (r7 == 0) goto L_0x0055
            x.d r9 = new x.d
            r1 = r8
            android.widget.RelativeLayout r1 = (android.widget.RelativeLayout) r1
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r9
        L_0x0055:
            android.content.res.Resources r8 = r8.getResources()
            java.lang.String r8 = r8.getResourceName(r9)
            java.lang.NullPointerException r9 = new java.lang.NullPointerException
            java.lang.String r10 = "Missing required view with ID: "
            java.lang.String r8 = r10.concat(r8)
            r9.<init>(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: x.d.b(android.view.LayoutInflater, android.view.ViewGroup, boolean):x.d");
    }

    @NonNull
    public RelativeLayout a() {
        return this.f16035a;
    }
}
