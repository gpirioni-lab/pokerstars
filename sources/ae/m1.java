package ae;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import j3.a;

public final class m1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19845a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextInputEditText f19846b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextInputEditText f19847c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextInputEditText f19848d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextInputEditText f19849e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final LinearLayoutCompat f19850f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f19851g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextInputLayout f19852h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextInputLayout f19853i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextInputLayout f19854j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextInputLayout f19855k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final AppCompatTextView f19856l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final View f19857m;

    private m1(@NonNull ConstraintLayout constraintLayout, @NonNull TextInputEditText textInputEditText, @NonNull TextInputEditText textInputEditText2, @NonNull TextInputEditText textInputEditText3, @NonNull TextInputEditText textInputEditText4, @NonNull LinearLayoutCompat linearLayoutCompat, @NonNull ConstraintLayout constraintLayout2, @NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2, @NonNull TextInputLayout textInputLayout3, @NonNull TextInputLayout textInputLayout4, @NonNull AppCompatTextView appCompatTextView, @NonNull View view) {
        this.f19845a = constraintLayout;
        this.f19846b = textInputEditText;
        this.f19847c = textInputEditText2;
        this.f19848d = textInputEditText3;
        this.f19849e = textInputEditText4;
        this.f19850f = linearLayoutCompat;
        this.f19851g = constraintLayout2;
        this.f19852h = textInputLayout;
        this.f19853i = textInputLayout2;
        this.f19854j = textInputLayout3;
        this.f19855k = textInputLayout4;
        this.f19856l = appCompatTextView;
        this.f19857m = view;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0073, code lost:
        r1 = ld.m1.vAdditionalInputDivider;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.m1 a(@androidx.annotation.NonNull android.view.View r17) {
        /*
            r0 = r17
            int r1 = ld.m1.etPassword
            android.view.View r2 = j3.b.a(r0, r1)
            r5 = r2
            com.google.android.material.textfield.TextInputEditText r5 = (com.google.android.material.textfield.TextInputEditText) r5
            if (r5 == 0) goto L_0x0083
            int r1 = ld.m1.etPin
            android.view.View r2 = j3.b.a(r0, r1)
            r6 = r2
            com.google.android.material.textfield.TextInputEditText r6 = (com.google.android.material.textfield.TextInputEditText) r6
            if (r6 == 0) goto L_0x0083
            int r1 = ld.m1.etToken
            android.view.View r2 = j3.b.a(r0, r1)
            r7 = r2
            com.google.android.material.textfield.TextInputEditText r7 = (com.google.android.material.textfield.TextInputEditText) r7
            if (r7 == 0) goto L_0x0083
            int r1 = ld.m1.etTokenSerialNum
            android.view.View r2 = j3.b.a(r0, r1)
            r8 = r2
            com.google.android.material.textfield.TextInputEditText r8 = (com.google.android.material.textfield.TextInputEditText) r8
            if (r8 == 0) goto L_0x0083
            int r1 = ld.m1.llAdditionalInputContainer
            android.view.View r2 = j3.b.a(r0, r1)
            r9 = r2
            androidx.appcompat.widget.LinearLayoutCompat r9 = (androidx.appcompat.widget.LinearLayoutCompat) r9
            if (r9 == 0) goto L_0x0083
            r10 = r0
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            int r1 = ld.m1.tilPassword
            android.view.View r2 = j3.b.a(r0, r1)
            r11 = r2
            com.google.android.material.textfield.TextInputLayout r11 = (com.google.android.material.textfield.TextInputLayout) r11
            if (r11 == 0) goto L_0x0083
            int r1 = ld.m1.tilPin
            android.view.View r2 = j3.b.a(r0, r1)
            r12 = r2
            com.google.android.material.textfield.TextInputLayout r12 = (com.google.android.material.textfield.TextInputLayout) r12
            if (r12 == 0) goto L_0x0083
            int r1 = ld.m1.tilToken
            android.view.View r2 = j3.b.a(r0, r1)
            r13 = r2
            com.google.android.material.textfield.TextInputLayout r13 = (com.google.android.material.textfield.TextInputLayout) r13
            if (r13 == 0) goto L_0x0083
            int r1 = ld.m1.tilTokenSerialNum
            android.view.View r2 = j3.b.a(r0, r1)
            r14 = r2
            com.google.android.material.textfield.TextInputLayout r14 = (com.google.android.material.textfield.TextInputLayout) r14
            if (r14 == 0) goto L_0x0083
            int r1 = ld.m1.tvDetails
            android.view.View r2 = j3.b.a(r0, r1)
            r15 = r2
            androidx.appcompat.widget.AppCompatTextView r15 = (androidx.appcompat.widget.AppCompatTextView) r15
            if (r15 == 0) goto L_0x0083
            int r1 = ld.m1.vAdditionalInputDivider
            android.view.View r16 = j3.b.a(r0, r1)
            if (r16 == 0) goto L_0x0083
            ae.m1 r0 = new ae.m1
            r3 = r0
            r4 = r10
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r0
        L_0x0083:
            android.content.res.Resources r0 = r17.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.m1.a(android.view.View):ae.m1");
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19845a;
    }
}
