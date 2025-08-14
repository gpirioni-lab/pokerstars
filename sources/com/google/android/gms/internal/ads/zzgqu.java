package com.google.android.gms.internal.ads;

import java.io.IOException;

public final class zzgqu extends IOException {
    zzgqu() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    zzgqu(String str, Throwable th2) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.valueOf(str)), th2);
    }

    zzgqu(Throwable th2) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th2);
    }
}
