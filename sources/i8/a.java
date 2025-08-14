package i8;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import u7.c;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002J&\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\bJ\u000e\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u000f"}, d2 = {"Li8/a;", "", "", "message", "", "Li8/c;", "b", "hyperlinkList", "", "hyperLinkColor", "Landroid/text/SpannableStringBuilder;", "a", "c", "<init>", "()V", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f18524a = new a();

    private a() {
    }

    @NotNull
    public final SpannableStringBuilder a(@NotNull String str, @NotNull List<c> list, int i10) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 < str.length()) {
                if (i12 >= list.size()) {
                    spannableStringBuilder.append(str.substring(i11));
                    break;
                }
                c cVar = list.get(i12);
                spannableStringBuilder.append(str.substring(i11, cVar.e()));
                String f10 = cVar.f();
                spannableStringBuilder.append(f10);
                spannableStringBuilder.setSpan(new b(cVar.d(), i10), spannableStringBuilder.length() - f10.length(), spannableStringBuilder.length(), 33);
                i12++;
                i11 = cVar.c();
            } else {
                break;
            }
        }
        return spannableStringBuilder;
    }

    @NotNull
    public final List<c> b(@NotNull String str) {
        int i10;
        ArrayList<c> arrayList = new ArrayList<>();
        int i11 = 0;
        loop0:
        while (true) {
            boolean z10 = false;
            while (i10 <= str.length() - 5) {
                if (!z10) {
                    int i12 = i10 + 4;
                    if (Intrinsics.a(str.substring(i10, i12), "#md#")) {
                        c cVar = new c();
                        cVar.i(i10);
                        arrayList.add(cVar);
                        z10 = true;
                        i10 = i12;
                    }
                }
                if (z10) {
                    int i13 = i10 + 5;
                    if (Intrinsics.a(str.substring(i10, i13), "#/md#")) {
                        c cVar2 = (c) z.t0(arrayList);
                        cVar2.h(i13);
                        cVar2.a(str);
                        i11 = i13;
                    }
                }
                i10++;
            }
            break loop0;
        }
        ArrayList arrayList2 = new ArrayList();
        for (c cVar3 : arrayList) {
            if (cVar3.g()) {
                arrayList2.add(cVar3);
            } else {
                c.f17176a.d("HyperLinkUtils", r7.a.ERR_00000149, "Invalid markdown hyperlink format.");
            }
        }
        return arrayList2;
    }

    @NotNull
    public final String c(@NotNull String str) {
        List<c> b10 = b(str);
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 < str.length()) {
                if (i11 >= b10.size()) {
                    sb2.append(str.substring(i10));
                    break;
                }
                c cVar = b10.get(i11);
                sb2.append(str.substring(i10, cVar.e()));
                sb2.append(cVar.f());
                i11++;
                i10 = cVar.c();
            } else {
                break;
            }
        }
        return sb2.toString();
    }
}
