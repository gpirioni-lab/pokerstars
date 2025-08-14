package com.sumsub.sentry;

import com.google.android.gms.tagmanager.DataLayer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\n\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sentry/SentryItemType;", "", "", "itemType", "Ljava/lang/String;", "getItemType", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "b", "Event", "Unknown", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public enum SentryItemType {
    Event(DataLayer.EVENT_KEY),
    Unknown("__unknown__");
    
    @NotNull
    public static final b Companion = null;
    @NotNull
    private final String itemType;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/SentryItemType.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/SentryItemType;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<SentryItemType> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32720a = null;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32721b = null;

        static {
            f32720a = new a();
            d0 d0Var = new d0("com.sumsub.sentry.SentryItemType", 2);
            d0Var.k(DataLayer.EVENT_KEY, false);
            d0Var.k("__unknown__", false);
            f32721b = d0Var;
        }

        private a() {
        }

        @NotNull
        /* renamed from: a */
        public SentryItemType deserialize(@NotNull e eVar) {
            return SentryItemType.values()[eVar.e(getDescriptor())];
        }

        @NotNull
        public c<?>[] childSerializers() {
            return new c[]{e2.f43502a};
        }

        @NotNull
        public f getDescriptor() {
            return f32721b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull SentryItemType sentryItemType) {
            fVar.k(getDescriptor(), sentryItemType.ordinal());
        }
    }

    static {
        Companion = new b((DefaultConstructorMarker) null);
    }

    private SentryItemType(String str) {
        this.itemType = str;
    }

    @NotNull
    public final String getItemType() {
        return this.itemType;
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001J\u000e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sentry/SentryItemType$b;", "", "item", "Lcom/sumsub/sentry/SentryItemType;", "a", "", "itemType", "Lwn/c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SentryItemType a(Object obj) {
            if (obj instanceof z) {
                return SentryItemType.Event;
            }
            return SentryItemType.Unknown;
        }

        @NotNull
        public final c<SentryItemType> serializer() {
            return a.f32720a;
        }

        @NotNull
        public final SentryItemType a(@NotNull String str) {
            for (SentryItemType sentryItemType : SentryItemType.values()) {
                if (Intrinsics.a(sentryItemType.getItemType(), str)) {
                    return sentryItemType;
                }
            }
            return SentryItemType.Unknown;
        }
    }
}
