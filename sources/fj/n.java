package fj;

import androidx.annotation.NonNull;

abstract class n {

    static class a extends n {
        a() {
        }

        /* access modifiers changed from: package-private */
        public <T extends Appendable & CharSequence> void a(@NonNull T t10, @NonNull String str) {
            int length;
            CharSequence charSequence = (CharSequence) t10;
            int length2 = charSequence.length();
            int length3 = str.length();
            boolean z10 = false;
            for (int i10 = 0; i10 < length3; i10++) {
                char charAt = str.charAt(i10);
                if (Character.isWhitespace(charAt)) {
                    z10 = true;
                } else {
                    if (z10 && (length = charSequence.length()) > 0 && !Character.isWhitespace(charSequence.charAt(length - 1))) {
                        a.a(t10, ' ');
                    }
                    a.a(t10, charAt);
                    z10 = false;
                }
            }
            if (z10 && length2 < charSequence.length()) {
                a.a(t10, ' ');
            }
        }
    }

    n() {
    }

    @NonNull
    static n b() {
        return new a();
    }

    /* access modifiers changed from: package-private */
    public abstract <T extends Appendable & CharSequence> void a(@NonNull T t10, @NonNull String str);
}
