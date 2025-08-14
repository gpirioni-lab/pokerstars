package com.pokerstars.mf;

import com.google.android.gms.common.util.VisibleForTesting;
import com.google.gson.JsonElement;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tf.q;

public final class s3 {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f31650c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f31651d = {"New", "Exclusive", "Hot", "High Roller", "LoggedIn", "multiplier20000", "multiplier10000", "multiplier500", "multiplier300", "multiplier100", "o_Exclusive", "multiplier2500", "multiplier5000", "multiplier7500", "multiplier15000"};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f31652a;

    /* renamed from: b  reason: collision with root package name */
    private final String f31653b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting
        public final s3 a(JsonElement jsonElement) {
            boolean z10;
            String N = w1.N(jsonElement);
            if (N == null || r.E(N)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                return b(N);
            }
            return null;
        }

        @VisibleForTesting
        public final s3 b(@NotNull String str) {
            int i10;
            boolean z10;
            boolean z11 = false;
            for (String str2 : s3.f31651d) {
                if (r.R(str, str2, false, 2, (Object) null)) {
                    String substring = str.substring(str2.length());
                    int length = substring.length() - 1;
                    int i11 = 0;
                    boolean z12 = false;
                    while (i11 <= length) {
                        if (!z12) {
                            i10 = i11;
                        } else {
                            i10 = length;
                        }
                        if (Intrinsics.b(substring.charAt(i10), 32) <= 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (!z12) {
                            if (!z10) {
                                z12 = true;
                            } else {
                                i11++;
                            }
                        } else if (!z10) {
                            break;
                        } else {
                            length--;
                        }
                    }
                    String obj = substring.subSequence(i11, length + 1).toString();
                    if (obj.length() == 0) {
                        z11 = true;
                    }
                    if (z11) {
                        obj = q.f39878t0.o();
                    }
                    return new s3(str2, obj, (DefaultConstructorMarker) null);
                }
            }
            return null;
        }
    }

    private s3(String str, String str2) {
        this.f31652a = str;
        this.f31653b = str2;
    }

    public /* synthetic */ s3(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    @VisibleForTesting
    public static final s3 d(@NotNull String str) {
        return f31650c.b(str);
    }

    public final String b() {
        return this.f31653b;
    }

    @NotNull
    public final String c() {
        return this.f31652a;
    }
}
