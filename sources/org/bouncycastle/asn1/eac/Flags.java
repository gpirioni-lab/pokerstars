package org.bouncycastle.asn1.eac;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Enumeration;
import java.util.Hashtable;

public class Flags {
    int value;

    private static class StringJoiner {
        boolean First = true;

        /* renamed from: b  reason: collision with root package name */
        StringBuffer f44693b = new StringBuffer();
        String mSeparator;

        public StringJoiner(String str) {
            this.mSeparator = str;
        }

        public void add(String str) {
            if (this.First) {
                this.First = false;
            } else {
                this.f44693b.append(this.mSeparator);
            }
            this.f44693b.append(str);
        }

        public String toString() {
            return this.f44693b.toString();
        }
    }

    public Flags() {
        this.value = 0;
    }

    public Flags(int i10) {
        this.value = i10;
    }

    /* access modifiers changed from: package-private */
    public String decode(Hashtable hashtable) {
        StringJoiner stringJoiner = new StringJoiner(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        Enumeration keys = hashtable.keys();
        while (keys.hasMoreElements()) {
            Integer num = (Integer) keys.nextElement();
            if (isSet(num.intValue())) {
                stringJoiner.add((String) hashtable.get(num));
            }
        }
        return stringJoiner.toString();
    }

    public int getFlags() {
        return this.value;
    }

    public boolean isSet(int i10) {
        return (i10 & this.value) != 0;
    }

    public void set(int i10) {
        this.value = i10 | this.value;
    }
}
