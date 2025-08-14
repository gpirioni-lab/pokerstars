package s9;

import androidx.annotation.VisibleForTesting;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0010\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\"\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0003\u001a\u0012\u0010\b\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0012\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\"\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n\"\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\r"}, d2 = {"", "", "index", "", "", "set", "", "a", "b", "c", "Ljava/util/Set;", "PHONE_INCORRECT_CHARACTERS", "URL_INCORRECT_CHARACTERS", "infra_release"}, k = 2, mv = {1, 6, 0})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final Set<Character> f27864a = t0.i('+', '*', '#');
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Set<Character> f27865b = s0.d('@');

    @VisibleForTesting
    private static final boolean a(CharSequence charSequence, int i10, Set<Character> set) {
        if (i10 < 0 || i10 > s.f0(charSequence) || !set.contains(Character.valueOf(charSequence.charAt(i10)))) {
            return true;
        }
        return false;
    }

    public static final boolean b(@NotNull CharSequence charSequence, int i10) {
        return a(charSequence, i10, f27864a);
    }

    public static final boolean c(@NotNull CharSequence charSequence, int i10) {
        return a(charSequence, i10, f27865b);
    }
}
