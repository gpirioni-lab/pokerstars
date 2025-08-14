package jm;

import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.h0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

public final class a extends km.a {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final C0769a f42384g = new C0769a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f42385h = new a(1, 0, 7);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f42386i = new a(new int[0]);

    /* renamed from: jm.a$a  reason: collision with other inner class name */
    public static final class C0769a {
        private C0769a() {
        }

        public /* synthetic */ C0769a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@NotNull InputStream inputStream) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            IntRange intRange = new IntRange(1, dataInputStream.readInt());
            ArrayList arrayList = new ArrayList(s.u(intRange, 10));
            Iterator it = intRange.iterator();
            while (it.hasNext()) {
                ((h0) it).nextInt();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            int[] S0 = z.S0(arrayList);
            return new a(Arrays.copyOf(S0, S0.length));
        }
    }

    public a(@NotNull int... iArr) {
        super(Arrays.copyOf(iArr, iArr.length));
    }

    public boolean h() {
        return f(f42385h);
    }
}
