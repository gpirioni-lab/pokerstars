package com.plaid.internal;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;

public final class xd {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f23627a = new a();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static i9 f23628b = n9.f22921a;

    public static final class a {
        public static void a(a aVar, String str, Object[] objArr, boolean z10, int i10) {
            if ((i10 & 4) != 0) {
                z10 = true;
            }
            xd.f23628b.a(str, new Object[]{objArr}, z10);
        }

        public static void b(a aVar, String str, Object[] objArr, boolean z10, int i10) {
            if ((i10 & 4) != 0) {
                z10 = true;
            }
            xd.f23628b.c(str, new Object[]{objArr}, z10);
        }

        public static void c(a aVar, String str, boolean z10, int i10) {
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            xd.f23628b.b(str, Arrays.copyOf(new Object[0], 0), z10);
        }

        public static void a(a aVar, String str, boolean z10, int i10) {
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            xd.f23628b.a(str, Arrays.copyOf(new Object[0], 0), z10);
        }

        public static void b(a aVar, String str, boolean z10, int i10) {
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            xd.f23628b.c(str, Arrays.copyOf(new Object[0], 0), z10);
        }

        public static void a(a aVar, Throwable th2, String str, boolean z10, int i10) {
            if ((i10 & 4) != 0) {
                z10 = true;
            }
            xd.f23628b.b(th2, str, Arrays.copyOf(new Object[0], 0), z10);
        }

        public static void b(a aVar, Throwable th2, String str, boolean z10, int i10) {
            if ((i10 & 4) != 0) {
                z10 = true;
            }
            xd.f23628b.a(th2, str, Arrays.copyOf(new Object[0], 0), z10);
        }

        public static void a(a aVar, Throwable th2, boolean z10, int i10) {
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            xd.f23628b.a(th2, z10);
        }
    }
}
