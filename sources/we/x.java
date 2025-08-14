package we;

import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.widget.EditText;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

public abstract class x implements TextWatcher {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f28804e = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final List<Character> f28805f = r.m('d', 'M', 'y');
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final EditText f28806a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f28807b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f28808c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f28809d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public x(@NotNull EditText editText, @NotNull String str, @NotNull String str2) {
        this.f28806a = editText;
        this.f28807b = str;
        this.f28808c = str2;
    }

    private final String a(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        LinkedList linkedList = (LinkedList) z.Q0(u.E1(new Regex("[^\\d]+").replace(this.f28806a.getText().toString(), "")), new LinkedList());
        String str = this.f28807b;
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (!f28805f.contains(Character.valueOf(charAt))) {
                if (linkedList.isEmpty() && z10) {
                    break;
                }
                sb2.append(charAt);
            } else if (linkedList.isEmpty()) {
                break;
            } else {
                sb2.append(((Character) linkedList.pop()).charValue());
            }
        }
        return sb2.toString();
    }

    private final SpannableString b(String str, int i10, int i11) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(i11), i10, str.length(), 33);
        return spannableString;
    }

    public void afterTextChanged(@NotNull Editable editable) {
    }

    public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
    }

    public abstract void c(@NotNull String str, int i10);

    public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
        boolean z10 = false;
        if (this.f28809d) {
            this.f28809d = false;
            return;
        }
        if (i11 != 0) {
            z10 = true;
        }
        String a10 = a(z10);
        int length = a10.length();
        String str = a10 + this.f28808c.substring(length);
        this.f28809d = true;
        this.f28806a.setText(b(str, length, -7829368));
        this.f28806a.setSelection(length);
        c(str, length);
    }
}
