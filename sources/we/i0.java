package we;

import android.text.InputFilter;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import qe.f;
import wf.j;

public final class i0 implements InputFilter {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f f28683a;

    /* renamed from: b  reason: collision with root package name */
    private final j f28684b;

    public i0(@NotNull f fVar, j jVar) {
        this.f28683a = fVar;
        this.f28684b = jVar;
    }

    public CharSequence filter(@NotNull CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        boolean z10;
        StringBuilder sb2 = new StringBuilder();
        int length = charSequence.length();
        for (int i14 = 0; i14 < length; i14++) {
            char charAt = charSequence.charAt(i14);
            if (!i1.f28685a.h(this.f28683a.c(), this.f28683a.a(), charAt) || s.V(this.f28683a.b(), charAt, false, 2, (Object) null)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                sb2.append(charAt);
            }
        }
        j jVar = this.f28684b;
        if (jVar != null) {
            jVar.a(charSequence.toString(), sb2.toString());
        }
        if (sb2.length() == charSequence.length()) {
            return null;
        }
        if (!(charSequence instanceof Spanned)) {
            return sb2;
        }
        SpannableString spannableString = new SpannableString(sb2);
        TextUtils.copySpansFrom((Spanned) charSequence, i10, spannableString.length(), (Class) null, spannableString, 0);
        return spannableString;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i0(f fVar, j jVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, (i10 & 2) != 0 ? null : jVar);
    }
}
