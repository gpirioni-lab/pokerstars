package kotlin.text;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.v0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

class u extends t {

    static final class a extends t implements Function1<CharSequence, String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f43400l = new a();

        a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final String invoke(@NotNull CharSequence charSequence) {
            return charSequence.toString();
        }
    }

    @NotNull
    public static final CharSequence A1(@NotNull CharSequence charSequence, int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return charSequence.subSequence(0, m.g(i10, charSequence.length()));
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    @NotNull
    public static String B1(@NotNull String str, int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return str.substring(0, m.g(i10, str.length()));
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    @NotNull
    public static String C1(@NotNull String str, int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int length = str.length();
            return str.substring(length - m.g(i10, length));
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    @NotNull
    public static final <C extends Collection<? super Character>> C D1(@NotNull CharSequence charSequence, @NotNull C c10) {
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            c10.add(Character.valueOf(charSequence.charAt(i10)));
        }
        return c10;
    }

    @NotNull
    public static List<Character> E1(@NotNull CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return r.j();
        }
        if (length != 1) {
            return F1(charSequence);
        }
        return q.e(Character.valueOf(charSequence.charAt(0)));
    }

    @NotNull
    public static List<Character> F1(@NotNull CharSequence charSequence) {
        return (List) D1(charSequence, new ArrayList(charSequence.length()));
    }

    @NotNull
    public static final List<String> G1(@NotNull CharSequence charSequence, int i10, int i11, boolean z10) {
        return H1(charSequence, i10, i11, z10, a.f43400l);
    }

    @NotNull
    public static final <R> List<R> H1(@NotNull CharSequence charSequence, int i10, int i11, boolean z10, @NotNull Function1<? super CharSequence, ? extends R> function1) {
        int i12;
        boolean z11;
        v0.a(i10, i11);
        int length = charSequence.length();
        int i13 = length / i11;
        if (length % i11 == 0) {
            i12 = 0;
        } else {
            i12 = 1;
        }
        ArrayList arrayList = new ArrayList(i13 + i12);
        int i14 = 0;
        while (true) {
            if (i14 < 0 || i14 >= length) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (!z11) {
                break;
            }
            int i15 = i14 + i10;
            if (i15 < 0 || i15 > length) {
                if (!z10) {
                    break;
                }
                i15 = length;
            }
            arrayList.add(function1.invoke(charSequence.subSequence(i14, i15)));
            i14 += i11;
        }
        return arrayList;
    }

    @NotNull
    public static List<String> r1(@NotNull CharSequence charSequence, int i10) {
        return G1(charSequence, i10, i10, true);
    }

    @NotNull
    public static String s1(@NotNull String str, int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return str.substring(m.g(i10, str.length()));
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    @NotNull
    public static CharSequence t1(@NotNull CharSequence charSequence, int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return A1(charSequence, m.d(charSequence.length() - i10, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    @NotNull
    public static String u1(@NotNull String str, int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return B1(str, m.d(str.length() - i10, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    public static Character v1(@NotNull CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(0));
    }

    public static Character w1(@NotNull CharSequence charSequence, int i10) {
        if (i10 < 0 || i10 > s.f0(charSequence)) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(i10));
    }

    public static char x1(@NotNull CharSequence charSequence) {
        boolean z10;
        if (charSequence.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return charSequence.charAt(s.f0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static Character y1(@NotNull CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(charSequence.length() - 1));
    }

    public static char z1(@NotNull CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        } else if (length == 1) {
            return charSequence.charAt(0);
        } else {
            throw new IllegalArgumentException("Char sequence has more than one element.");
        }
    }
}
