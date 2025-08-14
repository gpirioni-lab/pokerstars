package com.sumsub.sns.core.data.model.remote.response;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.sumsub.sns.core.data.model.IdentitySide;
import com.sumsub.sns.core.data.model.ReviewAnswerType;
import com.sumsub.sns.core.data.model.ReviewRejectType;
import com.sumsub.sns.core.data.model.ReviewStatusType;
import com.sumsub.sns.core.data.model.b;
import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.data.model.remote.e;
import com.sumsub.sns.core.data.source.applicant.remote.p;
import com.urbanairship.util.Attributes;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.j;
import wn.r;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0003\b\u0013\u001eB\u0013\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0017\u0010\u0018B'\b\u0017\u0012\u0006\u0010\u0019\u001a\u00020\r\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0017\u0010\u001cJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u000b\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "Lcom/sumsub/sns/core/data/model/remote/response/d$c;", "data", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/remote/response/d$c;", "b", "()Lcom/sumsub/sns/core/data/model/remote/response/d$c;", "getData$annotations", "()V", "<init>", "(Lcom/sumsub/sns/core/data/model/remote/response/d$c;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/remote/response/d$c;Lkotlinx/serialization/internal/z1;)V", "Companion", "c", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class d {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final c f34011a;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/response/ListApplicantsResponse.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/response/d;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<d> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f34012a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f34013b;

        static {
            a aVar = new a();
            f34012a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.response.ListApplicantsResponse", aVar, 1);
            pluginGeneratedSerialDescriptor.k("list", true);
            f34013b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @NotNull
        /* renamed from: a */
        public d deserialize(@NotNull e eVar) {
            Object obj;
            f descriptor = getDescriptor();
            yn.c b10 = eVar.b(descriptor);
            int i10 = 1;
            if (b10.o()) {
                obj = b10.p(descriptor, 0, c.a.f34015a, null);
            } else {
                obj = null;
                int i11 = 0;
                while (i10 != 0) {
                    int n10 = b10.n(descriptor);
                    if (n10 == -1) {
                        i10 = 0;
                    } else if (n10 == 0) {
                        obj = b10.p(descriptor, 0, c.a.f34015a, obj);
                        i11 |= 1;
                    } else {
                        throw new r(n10);
                    }
                }
                i10 = i11;
            }
            b10.c(descriptor);
            return new d(i10, (c) obj, (z1) null);
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            return new wn.c[]{xn.a.t(c.a.f34015a)};
        }

        @NotNull
        public f getDescriptor() {
            return f34013b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull d dVar) {
            f descriptor = getDescriptor();
            yn.d b10 = fVar.b(descriptor);
            d.a(dVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/response/d;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<d> serializer() {
            return a.f34012a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0006\b\u0014\u001f !\"B\u0019\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u0018\u0010\u0019B-\b\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u000e\u0012\u0010\b\u0001\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0018\u0010\u001dJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u001b\u0010\b\u001a\u00020\u00002\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R(\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0013\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$d;", "items", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/List;", "b", "()Ljava/util/List;", "getItems$annotations", "()V", "<init>", "(Ljava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "c", "d", "e", "f", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    @j
    public static final class c {
        @NotNull
        public static final b Companion = new b((DefaultConstructorMarker) null);

        /* renamed from: a  reason: collision with root package name */
        private final List<C0561d> f34014a;

        @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/response/ListApplicantsResponse.Data.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class a implements i0<c> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final a f34015a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ kotlinx.serialization.descriptors.f f34016b;

            static {
                a aVar = new a();
                f34015a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.response.ListApplicantsResponse.Data", aVar, 1);
                pluginGeneratedSerialDescriptor.k(FirebaseAnalytics.Param.ITEMS, true);
                f34016b = pluginGeneratedSerialDescriptor;
            }

            private a() {
            }

            @NotNull
            /* renamed from: a */
            public c deserialize(@NotNull yn.e eVar) {
                Object obj;
                kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                yn.c b10 = eVar.b(descriptor);
                int i10 = 1;
                if (b10.o()) {
                    obj = b10.p(descriptor, 0, new kotlinx.serialization.internal.f(C0561d.a.f34053a), null);
                } else {
                    obj = null;
                    int i11 = 0;
                    while (i10 != 0) {
                        int n10 = b10.n(descriptor);
                        if (n10 == -1) {
                            i10 = 0;
                        } else if (n10 == 0) {
                            obj = b10.p(descriptor, 0, new kotlinx.serialization.internal.f(C0561d.a.f34053a), obj);
                            i11 |= 1;
                        } else {
                            throw new r(n10);
                        }
                    }
                    i10 = i11;
                }
                b10.c(descriptor);
                return new c(i10, (List) obj, (z1) null);
            }

            @NotNull
            public wn.c<?>[] childSerializers() {
                return new wn.c[]{xn.a.t(new kotlinx.serialization.internal.f(C0561d.a.f34053a))};
            }

            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return f34016b;
            }

            @NotNull
            public wn.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }

            /* renamed from: a */
            public void serialize(@NotNull yn.f fVar, @NotNull c cVar) {
                kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                yn.d b10 = fVar.b(descriptor);
                c.a(cVar, b10, descriptor);
                b10.c(descriptor);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final wn.c<c> serializer() {
                return a.f34015a;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0010$\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 P2\u00020\u0001:\u0002\b\u0012B·\u0001\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t\u0012\u001e\b\u0002\u0010#\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015\u0018\u00010\u0014\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\t¢\u0006\u0004\bJ\u0010KBË\u0001\b\u0017\u0012\u0006\u0010L\u001a\u00020&\u0012\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\t\u0012\u001e\b\u0001\u0010#\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015\u0018\u00010\u0014\u0012\n\b\u0001\u0010$\u001a\u0004\u0018\u00010\t\u0012\b\u0010N\u001a\u0004\u0018\u00010M¢\u0006\u0004\bJ\u0010OJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u000b\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\tHÆ\u0003J\u001f\u0010\u0016\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015\u0018\u00010\u0014HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J¹\u0001\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t2\u001e\b\u0002\u0010#\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015\u0018\u00010\u00142\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010%\u001a\u00020\tHÖ\u0001J\t\u0010'\u001a\u00020&HÖ\u0001J\u0013\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010+\u0012\u0004\b.\u0010/\u001a\u0004\b,\u0010-R\"\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010+\u0012\u0004\b1\u0010/\u001a\u0004\b0\u0010-R\"\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010+\u0012\u0004\b3\u0010/\u001a\u0004\b2\u0010-R\"\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010+\u0012\u0004\b5\u0010/\u001a\u0004\b4\u0010-R\"\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010+\u0012\u0004\b7\u0010/\u001a\u0004\b6\u0010-R\"\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\n\u0010+\u0012\u0004\b9\u0010/\u001a\u0004\b8\u0010-R\"\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010+\u0012\u0004\b;\u0010/\u001a\u0004\b:\u0010-R\"\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\f\u0010+\u0012\u0004\b=\u0010/\u001a\u0004\b<\u0010-R\"\u0010 \u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\r\u0010+\u0012\u0004\b?\u0010/\u001a\u0004\b>\u0010-R\"\u0010!\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010+\u0012\u0004\bA\u0010/\u001a\u0004\b@\u0010-R\"\u0010\"\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010+\u0012\u0004\bC\u0010/\u001a\u0004\bB\u0010-R6\u0010#\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015\u0018\u00010\u00148\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010D\u0012\u0004\bG\u0010/\u001a\u0004\bE\u0010FR\"\u0010$\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010+\u0012\u0004\bI\u0010/\u001a\u0004\bH\u0010-¨\u0006Q"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$c$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "f", "g", "h", "i", "j", "k", "l", "m", "b", "c", "", "", "d", "e", "country", "firstName", "lastName", "middleName", "legalName", "gender", "dob", "placeOfBirth", "countryOfBirth", "stateOfBirth", "nationality", "addresses", "tin", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "getCountry$annotations", "()V", "v", "getFirstName$annotations", "z", "getLastName$annotations", "D", "getMiddleName$annotations", "B", "getLegalName$annotations", "x", "getGender$annotations", "t", "getDob$annotations", "H", "getPlaceOfBirth$annotations", "r", "getCountryOfBirth$annotations", "J", "getStateOfBirth$annotations", "F", "getNationality$annotations", "Ljava/util/List;", "n", "()Ljava/util/List;", "getAddresses$annotations", "L", "getTin$annotations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @j
        /* renamed from: com.sumsub.sns.core.data.model.remote.response.d$c$c  reason: collision with other inner class name */
        public static final class C0560c {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            /* renamed from: a  reason: collision with root package name */
            private final String f34017a;

            /* renamed from: b  reason: collision with root package name */
            private final String f34018b;

            /* renamed from: c  reason: collision with root package name */
            private final String f34019c;

            /* renamed from: d  reason: collision with root package name */
            private final String f34020d;

            /* renamed from: e  reason: collision with root package name */
            private final String f34021e;

            /* renamed from: f  reason: collision with root package name */
            private final String f34022f;

            /* renamed from: g  reason: collision with root package name */
            private final String f34023g;

            /* renamed from: h  reason: collision with root package name */
            private final String f34024h;

            /* renamed from: i  reason: collision with root package name */
            private final String f34025i;

            /* renamed from: j  reason: collision with root package name */
            private final String f34026j;

            /* renamed from: k  reason: collision with root package name */
            private final String f34027k;

            /* renamed from: l  reason: collision with root package name */
            private final List<Map<String, Object>> f34028l;

            /* renamed from: m  reason: collision with root package name */
            private final String f34029m;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/response/ListApplicantsResponse.Data.Info.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.core.data.model.remote.response.d$c$c$a */
            public static final class a implements i0<C0560c> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f34030a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f34031b;

                static {
                    a aVar = new a();
                    f34030a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.response.ListApplicantsResponse.Data.Info", aVar, 13);
                    pluginGeneratedSerialDescriptor.k(Attributes.COUNTRY, true);
                    pluginGeneratedSerialDescriptor.k("firstName", true);
                    pluginGeneratedSerialDescriptor.k("lastName", true);
                    pluginGeneratedSerialDescriptor.k("middleName", true);
                    pluginGeneratedSerialDescriptor.k("legalName", true);
                    pluginGeneratedSerialDescriptor.k(Attributes.GENDER, true);
                    pluginGeneratedSerialDescriptor.k(WebComponentsConstants.DATE_OF_BIRTH, true);
                    pluginGeneratedSerialDescriptor.k("placeOfBirth", true);
                    pluginGeneratedSerialDescriptor.k("countryOfBirth", true);
                    pluginGeneratedSerialDescriptor.k("stateOfBirth", true);
                    pluginGeneratedSerialDescriptor.k("nationality", true);
                    pluginGeneratedSerialDescriptor.k("addresses", true);
                    pluginGeneratedSerialDescriptor.k("tin", true);
                    f34031b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                /* JADX WARNING: Code restructure failed: missing block: B:17:0x0154, code lost:
                    r0 = r30;
                    r5 = r31;
                    r4 = 12;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:24:0x0210, code lost:
                    r0 = r30;
                    r5 = r31;
                    r4 = 12;
                 */
                /* JADX WARNING: Multi-variable type inference failed */
                @org.jetbrains.annotations.NotNull
                /* renamed from: a */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public com.sumsub.sns.core.data.model.remote.response.d.c.C0560c deserialize(@org.jetbrains.annotations.NotNull yn.e r34) {
                    /*
                        r33 = this;
                        java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
                        kotlinx.serialization.descriptors.f r1 = r33.getDescriptor()
                        r2 = r34
                        yn.c r2 = r2.b(r1)
                        boolean r3 = r2.o()
                        r6 = 10
                        r7 = 9
                        r8 = 7
                        r9 = 6
                        r10 = 5
                        r11 = 3
                        r12 = 8
                        r13 = 4
                        r14 = 2
                        r15 = 1
                        r4 = 0
                        r5 = 0
                        if (r3 == 0) goto L_0x0088
                        kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                        java.lang.Object r17 = r2.p(r1, r4, r3, r5)
                        java.lang.Object r15 = r2.p(r1, r15, r3, r5)
                        java.lang.Object r14 = r2.p(r1, r14, r3, r5)
                        java.lang.Object r11 = r2.p(r1, r11, r3, r5)
                        java.lang.Object r13 = r2.p(r1, r13, r3, r5)
                        java.lang.Object r10 = r2.p(r1, r10, r3, r5)
                        java.lang.Object r9 = r2.p(r1, r9, r3, r5)
                        java.lang.Object r8 = r2.p(r1, r8, r3, r5)
                        java.lang.Object r12 = r2.p(r1, r12, r3, r5)
                        java.lang.Object r7 = r2.p(r1, r7, r3, r5)
                        java.lang.Object r6 = r2.p(r1, r6, r3, r5)
                        kotlinx.serialization.internal.f r5 = new kotlinx.serialization.internal.f
                        kotlinx.serialization.internal.v0 r4 = new kotlinx.serialization.internal.v0
                        r20 = r6
                        wn.a r6 = new wn.a
                        kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
                        r21 = r7
                        r7 = 0
                        wn.c[] r7 = new wn.c[r7]
                        r19 = r8
                        r8 = 0
                        r6.<init>(r0, r8, r7)
                        wn.c r0 = xn.a.t(r6)
                        r4.<init>(r3, r0)
                        r5.<init>(r4)
                        r0 = 11
                        java.lang.Object r0 = r2.p(r1, r0, r5, r8)
                        r4 = 12
                        java.lang.Object r3 = r2.p(r1, r4, r3, r8)
                        r4 = 8191(0x1fff, float:1.1478E-41)
                        r8 = r19
                        r6 = r20
                        r7 = r21
                        r5 = 8191(0x1fff, float:1.1478E-41)
                        goto L_0x025a
                    L_0x0088:
                        r4 = 12
                        r3 = 0
                        r5 = 1
                        r9 = 0
                        r10 = 0
                        r11 = 0
                        r13 = 0
                        r14 = 0
                        r15 = 0
                        r23 = 0
                        r24 = 0
                        r25 = 0
                        r26 = 0
                        r27 = 0
                        r28 = 0
                        r29 = 0
                    L_0x00a0:
                        if (r5 == 0) goto L_0x0238
                        int r8 = r2.n(r1)
                        switch(r8) {
                            case -1: goto L_0x0217;
                            case 0: goto L_0x01f2;
                            case 1: goto L_0x01d7;
                            case 2: goto L_0x01bd;
                            case 3: goto L_0x019a;
                            case 4: goto L_0x0179;
                            case 5: goto L_0x015c;
                            case 6: goto L_0x0141;
                            case 7: goto L_0x0130;
                            case 8: goto L_0x0116;
                            case 9: goto L_0x00fd;
                            case 10: goto L_0x00e4;
                            case 11: goto L_0x00b9;
                            case 12: goto L_0x00af;
                            default: goto L_0x00a9;
                        }
                    L_0x00a9:
                        wn.r r0 = new wn.r
                        r0.<init>((int) r8)
                        throw r0
                    L_0x00af:
                        kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
                        java.lang.Object r10 = r2.p(r1, r4, r8, r10)
                        r15 = r15 | 4096(0x1000, float:5.74E-42)
                        goto L_0x012d
                    L_0x00b9:
                        kotlinx.serialization.internal.f r8 = new kotlinx.serialization.internal.f
                        kotlinx.serialization.internal.v0 r4 = new kotlinx.serialization.internal.v0
                        kotlinx.serialization.internal.e2 r12 = kotlinx.serialization.internal.e2.f43502a
                        wn.a r7 = new wn.a
                        kotlin.reflect.d r6 = kotlin.jvm.internal.n0.b(r0)
                        r30 = r0
                        r31 = r5
                        r0 = 0
                        wn.c[] r5 = new wn.c[r0]
                        r0 = 0
                        r7.<init>(r6, r0, r5)
                        wn.c r5 = xn.a.t(r7)
                        r4.<init>(r12, r5)
                        r8.<init>(r4)
                        r4 = 11
                        java.lang.Object r13 = r2.p(r1, r4, r8, r13)
                        r15 = r15 | 2048(0x800, float:2.87E-42)
                        goto L_0x0210
                    L_0x00e4:
                        r30 = r0
                        r31 = r5
                        r0 = 0
                        r4 = 11
                        kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                        r6 = 10
                        java.lang.Object r3 = r2.p(r1, r6, r5, r3)
                        r15 = r15 | 1024(0x400, float:1.435E-42)
                        r0 = r30
                        r5 = r31
                        r4 = 12
                        goto L_0x0231
                    L_0x00fd:
                        r30 = r0
                        r31 = r5
                        r0 = 0
                        r4 = 11
                        kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                        r7 = 9
                        java.lang.Object r14 = r2.p(r1, r7, r5, r14)
                        r15 = r15 | 512(0x200, float:7.175E-43)
                        r0 = r30
                        r5 = r31
                        r4 = 12
                        goto L_0x0233
                    L_0x0116:
                        r30 = r0
                        r31 = r5
                        r0 = 0
                        r4 = 11
                        kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                        r12 = 8
                        java.lang.Object r9 = r2.p(r1, r12, r5, r9)
                        r15 = r15 | 256(0x100, float:3.59E-43)
                        r0 = r30
                        r5 = r31
                        r4 = 12
                    L_0x012d:
                        r8 = 7
                        goto L_0x00a0
                    L_0x0130:
                        r30 = r0
                        r31 = r5
                        r0 = 0
                        r4 = 11
                        kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                        r8 = 7
                        java.lang.Object r11 = r2.p(r1, r8, r5, r11)
                        r15 = r15 | 128(0x80, float:1.794E-43)
                        goto L_0x0154
                    L_0x0141:
                        r30 = r0
                        r31 = r5
                        r0 = 0
                        r4 = 11
                        r8 = 7
                        kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                        r0 = r23
                        r4 = 6
                        java.lang.Object r23 = r2.p(r1, r4, r5, r0)
                        r15 = r15 | 64
                    L_0x0154:
                        r0 = r30
                        r5 = r31
                        r4 = 12
                        goto L_0x00a0
                    L_0x015c:
                        r30 = r0
                        r31 = r5
                        r0 = r23
                        r4 = 6
                        r8 = 7
                        kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                        r4 = r24
                        r6 = 5
                        java.lang.Object r24 = r2.p(r1, r6, r5, r4)
                        r15 = r15 | 32
                        r0 = r30
                        r5 = r31
                        r4 = 12
                        r6 = 10
                        goto L_0x00a0
                    L_0x0179:
                        r30 = r0
                        r31 = r5
                        r0 = r23
                        r4 = r24
                        r6 = 5
                        r8 = 7
                        kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                        r6 = r26
                        r7 = 4
                        java.lang.Object r26 = r2.p(r1, r7, r5, r6)
                        r15 = r15 | 16
                        r0 = r30
                        r5 = r31
                        r4 = 12
                        r6 = 10
                        r7 = 9
                        goto L_0x00a0
                    L_0x019a:
                        r30 = r0
                        r31 = r5
                        r0 = r23
                        r4 = r24
                        r6 = r26
                        r7 = 4
                        r8 = 7
                        kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                        r7 = r25
                        r12 = 3
                        java.lang.Object r25 = r2.p(r1, r12, r5, r7)
                        r15 = r15 | 8
                        r0 = r30
                        r5 = r31
                        r4 = 12
                        r6 = 10
                        r7 = 9
                        goto L_0x0234
                    L_0x01bd:
                        r30 = r0
                        r31 = r5
                        r0 = r23
                        r4 = r24
                        r7 = r25
                        r6 = r26
                        r8 = 7
                        r12 = 3
                        kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                        r8 = r27
                        r12 = 2
                        java.lang.Object r27 = r2.p(r1, r12, r5, r8)
                        r15 = r15 | 4
                        goto L_0x0210
                    L_0x01d7:
                        r30 = r0
                        r31 = r5
                        r0 = r23
                        r4 = r24
                        r7 = r25
                        r6 = r26
                        r8 = r27
                        r12 = 2
                        kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                        r12 = r28
                        r0 = 1
                        java.lang.Object r28 = r2.p(r1, r0, r5, r12)
                        r15 = r15 | 2
                        goto L_0x0210
                    L_0x01f2:
                        r30 = r0
                        r31 = r5
                        r4 = r24
                        r7 = r25
                        r6 = r26
                        r8 = r27
                        r12 = r28
                        r0 = 1
                        kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                        r19 = r3
                        r3 = r29
                        r0 = 0
                        java.lang.Object r29 = r2.p(r1, r0, r5, r3)
                        r15 = r15 | 1
                        r3 = r19
                    L_0x0210:
                        r0 = r30
                        r5 = r31
                        r4 = 12
                        goto L_0x022f
                    L_0x0217:
                        r30 = r0
                        r19 = r3
                        r4 = r24
                        r7 = r25
                        r6 = r26
                        r8 = r27
                        r12 = r28
                        r3 = r29
                        r0 = 0
                        r3 = r19
                        r0 = r30
                        r4 = 12
                        r5 = 0
                    L_0x022f:
                        r6 = 10
                    L_0x0231:
                        r7 = 9
                    L_0x0233:
                        r8 = 7
                    L_0x0234:
                        r12 = 8
                        goto L_0x00a0
                    L_0x0238:
                        r19 = r3
                        r4 = r24
                        r7 = r25
                        r6 = r26
                        r8 = r27
                        r12 = r28
                        r3 = r29
                        r17 = r3
                        r3 = r10
                        r0 = r13
                        r5 = r15
                        r10 = r4
                        r13 = r6
                        r15 = r12
                        r6 = r19
                        r12 = r9
                        r9 = r23
                        r32 = r11
                        r11 = r7
                        r7 = r14
                        r14 = r8
                        r8 = r32
                    L_0x025a:
                        r2.c(r1)
                        com.sumsub.sns.core.data.model.remote.response.d$c$c r1 = new com.sumsub.sns.core.data.model.remote.response.d$c$c
                        r2 = r17
                        java.lang.String r2 = (java.lang.String) r2
                        java.lang.String r15 = (java.lang.String) r15
                        java.lang.String r14 = (java.lang.String) r14
                        java.lang.String r11 = (java.lang.String) r11
                        java.lang.String r13 = (java.lang.String) r13
                        r16 = r10
                        java.lang.String r16 = (java.lang.String) r16
                        r17 = r9
                        java.lang.String r17 = (java.lang.String) r17
                        r18 = r8
                        java.lang.String r18 = (java.lang.String) r18
                        r19 = r12
                        java.lang.String r19 = (java.lang.String) r19
                        r20 = r7
                        java.lang.String r20 = (java.lang.String) r20
                        r21 = r6
                        java.lang.String r21 = (java.lang.String) r21
                        java.util.List r0 = (java.util.List) r0
                        java.lang.String r3 = (java.lang.String) r3
                        r22 = 0
                        r4 = r1
                        r6 = r2
                        r7 = r15
                        r8 = r14
                        r9 = r11
                        r10 = r13
                        r11 = r16
                        r12 = r17
                        r13 = r18
                        r14 = r19
                        r15 = r20
                        r16 = r21
                        r17 = r0
                        r18 = r3
                        r19 = r22
                        r4.<init>((int) r5, (java.lang.String) r6, (java.lang.String) r7, (java.lang.String) r8, (java.lang.String) r9, (java.lang.String) r10, (java.lang.String) r11, (java.lang.String) r12, (java.lang.String) r13, (java.lang.String) r14, (java.lang.String) r15, (java.lang.String) r16, (java.util.List) r17, (java.lang.String) r18, (kotlinx.serialization.internal.z1) r19)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.d.c.C0560c.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.response.d$c$c");
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    e2 e2Var = e2.f43502a;
                    return new wn.c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(new kotlinx.serialization.internal.f(new v0(e2Var, xn.a.t(new wn.a(n0.b(Object.class), (wn.c) null, new wn.c[0]))))), xn.a.t(e2Var)};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f34031b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull C0560c cVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    C0560c.a(cVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$c$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.core.data.model.remote.response.d$c$c$b */
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<C0560c> serializer() {
                    return a.f34030a;
                }
            }

            public C0560c() {
                this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (String) null, 8191, (DefaultConstructorMarker) null);
            }

            public /* synthetic */ C0560c(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List list, String str12, z1 z1Var) {
                int i11 = i10;
                if ((i11 & 0) != 0) {
                    p1.a(i10, 0, a.f34030a.getDescriptor());
                }
                if ((i11 & 1) == 0) {
                    this.f34017a = null;
                } else {
                    this.f34017a = str;
                }
                if ((i11 & 2) == 0) {
                    this.f34018b = null;
                } else {
                    this.f34018b = str2;
                }
                if ((i11 & 4) == 0) {
                    this.f34019c = null;
                } else {
                    this.f34019c = str3;
                }
                if ((i11 & 8) == 0) {
                    this.f34020d = null;
                } else {
                    this.f34020d = str4;
                }
                if ((i11 & 16) == 0) {
                    this.f34021e = null;
                } else {
                    this.f34021e = str5;
                }
                if ((i11 & 32) == 0) {
                    this.f34022f = null;
                } else {
                    this.f34022f = str6;
                }
                if ((i11 & 64) == 0) {
                    this.f34023g = null;
                } else {
                    this.f34023g = str7;
                }
                if ((i11 & 128) == 0) {
                    this.f34024h = null;
                } else {
                    this.f34024h = str8;
                }
                if ((i11 & 256) == 0) {
                    this.f34025i = null;
                } else {
                    this.f34025i = str9;
                }
                if ((i11 & 512) == 0) {
                    this.f34026j = null;
                } else {
                    this.f34026j = str10;
                }
                if ((i11 & 1024) == 0) {
                    this.f34027k = null;
                } else {
                    this.f34027k = str11;
                }
                if ((i11 & 2048) == 0) {
                    this.f34028l = null;
                } else {
                    this.f34028l = list;
                }
                if ((i11 & 4096) == 0) {
                    this.f34029m = null;
                } else {
                    this.f34029m = str12;
                }
            }

            public static /* synthetic */ void A() {
            }

            public static /* synthetic */ void C() {
            }

            public static /* synthetic */ void E() {
            }

            public static /* synthetic */ void G() {
            }

            public static /* synthetic */ void I() {
            }

            public static /* synthetic */ void K() {
            }

            public static /* synthetic */ void M() {
            }

            public static /* synthetic */ C0560c a(C0560c cVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List list, String str12, int i10, Object obj) {
                C0560c cVar2 = cVar;
                int i11 = i10;
                return cVar.a((i11 & 1) != 0 ? cVar2.f34017a : str, (i11 & 2) != 0 ? cVar2.f34018b : str2, (i11 & 4) != 0 ? cVar2.f34019c : str3, (i11 & 8) != 0 ? cVar2.f34020d : str4, (i11 & 16) != 0 ? cVar2.f34021e : str5, (i11 & 32) != 0 ? cVar2.f34022f : str6, (i11 & 64) != 0 ? cVar2.f34023g : str7, (i11 & 128) != 0 ? cVar2.f34024h : str8, (i11 & 256) != 0 ? cVar2.f34025i : str9, (i11 & 512) != 0 ? cVar2.f34026j : str10, (i11 & 1024) != 0 ? cVar2.f34027k : str11, (i11 & 2048) != 0 ? cVar2.f34028l : list, (i11 & 4096) != 0 ? cVar2.f34029m : str12);
            }

            public static final void a(@NotNull C0560c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                boolean z10 = false;
                if (dVar.z(fVar, 0) || cVar.f34017a != null) {
                    dVar.i(fVar, 0, e2.f43502a, cVar.f34017a);
                }
                if (dVar.z(fVar, 1) || cVar.f34018b != null) {
                    dVar.i(fVar, 1, e2.f43502a, cVar.f34018b);
                }
                if (dVar.z(fVar, 2) || cVar.f34019c != null) {
                    dVar.i(fVar, 2, e2.f43502a, cVar.f34019c);
                }
                if (dVar.z(fVar, 3) || cVar.f34020d != null) {
                    dVar.i(fVar, 3, e2.f43502a, cVar.f34020d);
                }
                if (dVar.z(fVar, 4) || cVar.f34021e != null) {
                    dVar.i(fVar, 4, e2.f43502a, cVar.f34021e);
                }
                if (dVar.z(fVar, 5) || cVar.f34022f != null) {
                    dVar.i(fVar, 5, e2.f43502a, cVar.f34022f);
                }
                if (dVar.z(fVar, 6) || cVar.f34023g != null) {
                    dVar.i(fVar, 6, e2.f43502a, cVar.f34023g);
                }
                if (dVar.z(fVar, 7) || cVar.f34024h != null) {
                    dVar.i(fVar, 7, e2.f43502a, cVar.f34024h);
                }
                if (dVar.z(fVar, 8) || cVar.f34025i != null) {
                    dVar.i(fVar, 8, e2.f43502a, cVar.f34025i);
                }
                if (dVar.z(fVar, 9) || cVar.f34026j != null) {
                    dVar.i(fVar, 9, e2.f43502a, cVar.f34026j);
                }
                if (dVar.z(fVar, 10) || cVar.f34027k != null) {
                    dVar.i(fVar, 10, e2.f43502a, cVar.f34027k);
                }
                if (dVar.z(fVar, 11) || cVar.f34028l != null) {
                    dVar.i(fVar, 11, new kotlinx.serialization.internal.f(new v0(e2.f43502a, xn.a.t(new wn.a(n0.b(Object.class), (wn.c) null, new wn.c[0])))), cVar.f34028l);
                }
                if (dVar.z(fVar, 12) || cVar.f34029m != null) {
                    z10 = true;
                }
                if (z10) {
                    dVar.i(fVar, 12, e2.f43502a, cVar.f34029m);
                }
            }

            public static /* synthetic */ void o() {
            }

            public static /* synthetic */ void q() {
            }

            public static /* synthetic */ void s() {
            }

            public static /* synthetic */ void u() {
            }

            public static /* synthetic */ void w() {
            }

            public static /* synthetic */ void y() {
            }

            public final String B() {
                return this.f34021e;
            }

            public final String D() {
                return this.f34020d;
            }

            public final String F() {
                return this.f34027k;
            }

            public final String H() {
                return this.f34024h;
            }

            public final String J() {
                return this.f34026j;
            }

            public final String L() {
                return this.f34029m;
            }

            @NotNull
            public final C0560c a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List<? extends Map<String, ? extends Object>> list, String str12) {
                return new C0560c(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, list, str12);
            }

            public final String a() {
                return this.f34017a;
            }

            public final String b() {
                return this.f34026j;
            }

            public final String c() {
                return this.f34027k;
            }

            public final List<Map<String, Object>> d() {
                return this.f34028l;
            }

            public final String e() {
                return this.f34029m;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0560c)) {
                    return false;
                }
                C0560c cVar = (C0560c) obj;
                return Intrinsics.a(this.f34017a, cVar.f34017a) && Intrinsics.a(this.f34018b, cVar.f34018b) && Intrinsics.a(this.f34019c, cVar.f34019c) && Intrinsics.a(this.f34020d, cVar.f34020d) && Intrinsics.a(this.f34021e, cVar.f34021e) && Intrinsics.a(this.f34022f, cVar.f34022f) && Intrinsics.a(this.f34023g, cVar.f34023g) && Intrinsics.a(this.f34024h, cVar.f34024h) && Intrinsics.a(this.f34025i, cVar.f34025i) && Intrinsics.a(this.f34026j, cVar.f34026j) && Intrinsics.a(this.f34027k, cVar.f34027k) && Intrinsics.a(this.f34028l, cVar.f34028l) && Intrinsics.a(this.f34029m, cVar.f34029m);
            }

            public final String f() {
                return this.f34018b;
            }

            public final String g() {
                return this.f34019c;
            }

            public final String h() {
                return this.f34020d;
            }

            public int hashCode() {
                String str = this.f34017a;
                int i10 = 0;
                int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.f34018b;
                int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.f34019c;
                int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.f34020d;
                int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.f34021e;
                int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.f34022f;
                int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
                String str7 = this.f34023g;
                int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
                String str8 = this.f34024h;
                int hashCode8 = (hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
                String str9 = this.f34025i;
                int hashCode9 = (hashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
                String str10 = this.f34026j;
                int hashCode10 = (hashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
                String str11 = this.f34027k;
                int hashCode11 = (hashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
                List<Map<String, Object>> list = this.f34028l;
                int hashCode12 = (hashCode11 + (list == null ? 0 : list.hashCode())) * 31;
                String str12 = this.f34029m;
                if (str12 != null) {
                    i10 = str12.hashCode();
                }
                return hashCode12 + i10;
            }

            public final String i() {
                return this.f34021e;
            }

            public final String j() {
                return this.f34022f;
            }

            public final String k() {
                return this.f34023g;
            }

            public final String l() {
                return this.f34024h;
            }

            public final String m() {
                return this.f34025i;
            }

            public final List<Map<String, Object>> n() {
                return this.f34028l;
            }

            public final String p() {
                return this.f34017a;
            }

            public final String r() {
                return this.f34025i;
            }

            public final String t() {
                return this.f34023g;
            }

            @NotNull
            public String toString() {
                return "Info(country=" + this.f34017a + ", firstName=" + this.f34018b + ", lastName=" + this.f34019c + ", middleName=" + this.f34020d + ", legalName=" + this.f34021e + ", gender=" + this.f34022f + ", dob=" + this.f34023g + ", placeOfBirth=" + this.f34024h + ", countryOfBirth=" + this.f34025i + ", stateOfBirth=" + this.f34026j + ", nationality=" + this.f34027k + ", addresses=" + this.f34028l + ", tin=" + this.f34029m + ')';
            }

            public final String v() {
                return this.f34018b;
            }

            public final String x() {
                return this.f34022f;
            }

            public final String z() {
                return this.f34019c;
            }

            public C0560c(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List<? extends Map<String, ? extends Object>> list, String str12) {
                this.f34017a = str;
                this.f34018b = str2;
                this.f34019c = str3;
                this.f34020d = str4;
                this.f34021e = str5;
                this.f34022f = str6;
                this.f34023g = str7;
                this.f34024h = str8;
                this.f34025i = str9;
                this.f34026j = str10;
                this.f34027k = str11;
                this.f34028l = list;
                this.f34029m = str12;
            }

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public /* synthetic */ C0560c(java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.List r26, java.lang.String r27, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
                /*
                    r14 = this;
                    r0 = r28
                    r1 = r0 & 1
                    r2 = 0
                    if (r1 == 0) goto L_0x0009
                    r1 = r2
                    goto L_0x000a
                L_0x0009:
                    r1 = r15
                L_0x000a:
                    r3 = r0 & 2
                    if (r3 == 0) goto L_0x0010
                    r3 = r2
                    goto L_0x0012
                L_0x0010:
                    r3 = r16
                L_0x0012:
                    r4 = r0 & 4
                    if (r4 == 0) goto L_0x0018
                    r4 = r2
                    goto L_0x001a
                L_0x0018:
                    r4 = r17
                L_0x001a:
                    r5 = r0 & 8
                    if (r5 == 0) goto L_0x0020
                    r5 = r2
                    goto L_0x0022
                L_0x0020:
                    r5 = r18
                L_0x0022:
                    r6 = r0 & 16
                    if (r6 == 0) goto L_0x0028
                    r6 = r2
                    goto L_0x002a
                L_0x0028:
                    r6 = r19
                L_0x002a:
                    r7 = r0 & 32
                    if (r7 == 0) goto L_0x0030
                    r7 = r2
                    goto L_0x0032
                L_0x0030:
                    r7 = r20
                L_0x0032:
                    r8 = r0 & 64
                    if (r8 == 0) goto L_0x0038
                    r8 = r2
                    goto L_0x003a
                L_0x0038:
                    r8 = r21
                L_0x003a:
                    r9 = r0 & 128(0x80, float:1.794E-43)
                    if (r9 == 0) goto L_0x0040
                    r9 = r2
                    goto L_0x0042
                L_0x0040:
                    r9 = r22
                L_0x0042:
                    r10 = r0 & 256(0x100, float:3.59E-43)
                    if (r10 == 0) goto L_0x0048
                    r10 = r2
                    goto L_0x004a
                L_0x0048:
                    r10 = r23
                L_0x004a:
                    r11 = r0 & 512(0x200, float:7.175E-43)
                    if (r11 == 0) goto L_0x0050
                    r11 = r2
                    goto L_0x0052
                L_0x0050:
                    r11 = r24
                L_0x0052:
                    r12 = r0 & 1024(0x400, float:1.435E-42)
                    if (r12 == 0) goto L_0x0058
                    r12 = r2
                    goto L_0x005a
                L_0x0058:
                    r12 = r25
                L_0x005a:
                    r13 = r0 & 2048(0x800, float:2.87E-42)
                    if (r13 == 0) goto L_0x0060
                    r13 = r2
                    goto L_0x0062
                L_0x0060:
                    r13 = r26
                L_0x0062:
                    r0 = r0 & 4096(0x1000, float:5.74E-42)
                    if (r0 == 0) goto L_0x0067
                    goto L_0x0069
                L_0x0067:
                    r2 = r27
                L_0x0069:
                    r15 = r14
                    r16 = r1
                    r17 = r3
                    r18 = r4
                    r19 = r5
                    r20 = r6
                    r21 = r7
                    r22 = r8
                    r23 = r9
                    r24 = r10
                    r25 = r11
                    r26 = r12
                    r27 = r13
                    r28 = r2
                    r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.d.c.C0560c.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 ~2\u00020\u0001:\u0002\b\u0015B\u0002\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010(\u001a\u00020\u000b\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010+\u001a\u00020\u000f\u0012\b\b\u0002\u0010,\u001a\u00020\t\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u00102\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010!\u0012\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#¢\u0006\u0004\bx\u0010yB£\u0002\b\u0017\u0012\u0006\u0010z\u001a\u00020<\u0012\n\b\u0001\u0010&\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010'\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010(\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010)\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010*\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010+\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0001\u0010,\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010-\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010.\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010/\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0001\u00100\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0001\u00101\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0001\u00102\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\n\b\u0001\u00103\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u00104\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u00105\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u00106\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u00107\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u00108\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u00109\u001a\u0004\u0018\u00010!\u0012\u0010\b\u0001\u0010:\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#\u0012\b\u0010|\u001a\u0004\u0018\u00010{¢\u0006\u0004\bx\u0010}J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u000b\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\f\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u0010\u001a\u00020\u000fHÆ\u0003J\t\u0010\u0011\u001a\u00020\tHÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010!HÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#HÆ\u0003J\u0002\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010(\u001a\u00020\u000b2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010+\u001a\u00020\u000f2\b\b\u0002\u0010,\u001a\u00020\t2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u00101\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u00102\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\n\b\u0002\u00103\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00109\u001a\u0004\u0018\u00010!2\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#HÆ\u0001J\t\u0010;\u001a\u00020\tHÖ\u0001J\t\u0010=\u001a\u00020<HÖ\u0001J\u0013\u0010@\u001a\u00020?2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010&\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010A\u0012\u0004\bD\u0010E\u001a\u0004\bB\u0010CR\"\u0010'\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010A\u0012\u0004\bG\u0010E\u001a\u0004\bF\u0010CR \u0010(\u001a\u00020\u000b8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010H\u0012\u0004\bK\u0010E\u001a\u0004\bI\u0010JR\"\u0010)\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010A\u0012\u0004\bM\u0010E\u001a\u0004\bL\u0010CR\"\u0010*\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010A\u0012\u0004\bO\u0010E\u001a\u0004\bN\u0010CR \u0010+\u001a\u00020\u000f8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010P\u0012\u0004\bS\u0010E\u001a\u0004\bQ\u0010RR \u0010,\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010A\u0012\u0004\bU\u0010E\u001a\u0004\bT\u0010CR\"\u0010-\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010A\u0012\u0004\bW\u0010E\u001a\u0004\bV\u0010CR\"\u0010.\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010A\u0012\u0004\bY\u0010E\u001a\u0004\bX\u0010CR\"\u0010/\u001a\u0004\u0018\u00010\u00148\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010Z\u0012\u0004\b]\u0010E\u001a\u0004\b[\u0010\\R\"\u00100\u001a\u0004\u0018\u00010\u00148\u0006X\u0004¢\u0006\u0012\n\u0004\b \u0010Z\u0012\u0004\b_\u0010E\u001a\u0004\b^\u0010\\R\"\u00101\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\n\u0010A\u0012\u0004\ba\u0010E\u001a\u0004\b`\u0010CR(\u00102\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006X\u0004¢\u0006\u0012\n\u0004\b\"\u0010b\u0012\u0004\be\u0010E\u001a\u0004\bc\u0010dR\"\u00103\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b%\u0010A\u0012\u0004\bg\u0010E\u001a\u0004\bf\u0010CR\"\u00104\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\f\u0010A\u0012\u0004\bi\u0010E\u001a\u0004\bh\u0010CR\"\u00105\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\r\u0010A\u0012\u0004\bk\u0010E\u001a\u0004\bj\u0010CR\"\u00106\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010A\u0012\u0004\bm\u0010E\u001a\u0004\bl\u0010CR\"\u00107\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010A\u0012\u0004\bo\u0010E\u001a\u0004\bn\u0010CR\"\u00108\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010A\u0012\u0004\bq\u0010E\u001a\u0004\bp\u0010CR\"\u00109\u001a\u0004\u0018\u00010!8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010r\u0012\u0004\bu\u0010E\u001a\u0004\bs\u0010tR(\u0010:\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010b\u0012\u0004\bw\u0010E\u001a\u0004\bv\u0010d¨\u0006"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$c$d;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "l", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$e;", "o", "p", "q", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$f;", "r", "s", "t", "u", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$c;", "b", "c", "d", "", "Lcom/sumsub/sns/core/data/model/remote/e;", "e", "f", "g", "h", "i", "j", "k", "Lcom/sumsub/sns/core/data/model/b;", "m", "", "Lcom/sumsub/sns/core/data/source/applicant/remote/p;", "n", "createdAt", "inspectionId", "requiredIdDocs", "clientId", "externalUserId", "review", "id", "env", "type", "info", "fixedInfo", "lang", "metadata", "email", "tin", "phone", "key", "applicantPlatform", "ipCountry", "agreement", "questionnaires", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "B", "()Ljava/lang/String;", "getCreatedAt$annotations", "()V", "P", "getInspectionId$annotations", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$e;", "d0", "()Lcom/sumsub/sns/core/data/model/remote/response/d$c$e;", "getRequiredIdDocs$annotations", "z", "getClientId$annotations", "H", "getExternalUserId$annotations", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$f;", "f0", "()Lcom/sumsub/sns/core/data/model/remote/response/d$c$f;", "getReview$annotations", "L", "getId$annotations", "F", "getEnv$annotations", "j0", "getType$annotations", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$c;", "N", "()Lcom/sumsub/sns/core/data/model/remote/response/d$c$c;", "getInfo$annotations", "J", "getFixedInfo$annotations", "V", "getLang$annotations", "Ljava/util/List;", "X", "()Ljava/util/List;", "getMetadata$annotations", "D", "getEmail$annotations", "h0", "getTin$annotations", "Z", "getPhone$annotations", "T", "getKey$annotations", "x", "getApplicantPlatform$annotations", "R", "getIpCountry$annotations", "Lcom/sumsub/sns/core/data/model/b;", "v", "()Lcom/sumsub/sns/core/data/model/b;", "getAgreement$annotations", "b0", "getQuestionnaires$annotations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/remote/response/d$c$e;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/remote/response/d$c$f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/remote/response/d$c$c;Lcom/sumsub/sns/core/data/model/remote/response/d$c$c;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/b;Ljava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/remote/response/d$c$e;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/remote/response/d$c$f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/remote/response/d$c$c;Lcom/sumsub/sns/core/data/model/remote/response/d$c$c;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/b;Ljava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @j
        /* renamed from: com.sumsub.sns.core.data.model.remote.response.d$c$d  reason: collision with other inner class name */
        public static final class C0561d {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            /* renamed from: a  reason: collision with root package name */
            private final String f34032a;

            /* renamed from: b  reason: collision with root package name */
            private final String f34033b;
            @NotNull

            /* renamed from: c  reason: collision with root package name */
            private final e f34034c;

            /* renamed from: d  reason: collision with root package name */
            private final String f34035d;

            /* renamed from: e  reason: collision with root package name */
            private final String f34036e;
            @NotNull

            /* renamed from: f  reason: collision with root package name */
            private final f f34037f;
            @NotNull

            /* renamed from: g  reason: collision with root package name */
            private final String f34038g;

            /* renamed from: h  reason: collision with root package name */
            private final String f34039h;

            /* renamed from: i  reason: collision with root package name */
            private final String f34040i;

            /* renamed from: j  reason: collision with root package name */
            private final C0560c f34041j;

            /* renamed from: k  reason: collision with root package name */
            private final C0560c f34042k;

            /* renamed from: l  reason: collision with root package name */
            private final String f34043l;

            /* renamed from: m  reason: collision with root package name */
            private final List<com.sumsub.sns.core.data.model.remote.e> f34044m;

            /* renamed from: n  reason: collision with root package name */
            private final String f34045n;

            /* renamed from: o  reason: collision with root package name */
            private final String f34046o;

            /* renamed from: p  reason: collision with root package name */
            private final String f34047p;

            /* renamed from: q  reason: collision with root package name */
            private final String f34048q;

            /* renamed from: r  reason: collision with root package name */
            private final String f34049r;

            /* renamed from: s  reason: collision with root package name */
            private final String f34050s;

            /* renamed from: t  reason: collision with root package name */
            private final com.sumsub.sns.core.data.model.b f34051t;

            /* renamed from: u  reason: collision with root package name */
            private final List<p> f34052u;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/response/ListApplicantsResponse.Data.Item.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$d;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.core.data.model.remote.response.d$c$d$a */
            public static final class a implements i0<C0561d> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f34053a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f34054b;

                static {
                    a aVar = new a();
                    f34053a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.response.ListApplicantsResponse.Data.Item", aVar, 21);
                    pluginGeneratedSerialDescriptor.k("createdAt", true);
                    pluginGeneratedSerialDescriptor.k("inspectionId", true);
                    pluginGeneratedSerialDescriptor.k("requiredIdDocs", false);
                    pluginGeneratedSerialDescriptor.k("clientId", true);
                    pluginGeneratedSerialDescriptor.k("externalUserId", true);
                    pluginGeneratedSerialDescriptor.k("review", false);
                    pluginGeneratedSerialDescriptor.k(TtmlNode.ATTR_ID, true);
                    pluginGeneratedSerialDescriptor.k("env", true);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, true);
                    pluginGeneratedSerialDescriptor.k("info", true);
                    pluginGeneratedSerialDescriptor.k("fixedInfo", true);
                    pluginGeneratedSerialDescriptor.k("lang", true);
                    pluginGeneratedSerialDescriptor.k(TtmlNode.TAG_METADATA, true);
                    pluginGeneratedSerialDescriptor.k("email", true);
                    pluginGeneratedSerialDescriptor.k("tin", true);
                    pluginGeneratedSerialDescriptor.k("phone", true);
                    pluginGeneratedSerialDescriptor.k("key", true);
                    pluginGeneratedSerialDescriptor.k("applicantPlatform", true);
                    pluginGeneratedSerialDescriptor.k("ipCountry", true);
                    pluginGeneratedSerialDescriptor.k("agreement", true);
                    pluginGeneratedSerialDescriptor.k("questionnaires", true);
                    f34054b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                /* JADX WARNING: Code restructure failed: missing block: B:17:0x01ed, code lost:
                    r2 = r46;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:30:0x039f, code lost:
                    r46 = r3;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:33:0x03e8, code lost:
                    r8 = r8 | r10;
                    r10 = r2;
                    r36 = r11;
                    r11 = r16;
                    r42 = r17;
                    r41 = r18;
                    r40 = r19;
                    r39 = r20;
                    r38 = r21;
                    r37 = r22;
                    r3 = r46;
                 */
                /* JADX WARNING: Multi-variable type inference failed */
                @org.jetbrains.annotations.NotNull
                /* renamed from: a */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public com.sumsub.sns.core.data.model.remote.response.d.c.C0561d deserialize(@org.jetbrains.annotations.NotNull yn.e r49) {
                    /*
                        r48 = this;
                        kotlinx.serialization.descriptors.f r0 = r48.getDescriptor()
                        r1 = r49
                        yn.c r1 = r1.b(r0)
                        boolean r2 = r1.o()
                        r12 = 10
                        r13 = 9
                        r14 = 7
                        r15 = 6
                        r3 = 5
                        r4 = 3
                        r6 = 8
                        r5 = 4
                        r7 = 2
                        r8 = 0
                        r9 = 1
                        r10 = 0
                        if (r2 == 0) goto L_0x00c5
                        kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                        java.lang.Object r8 = r1.p(r0, r8, r2, r10)
                        java.lang.Object r9 = r1.p(r0, r9, r2, r10)
                        com.sumsub.sns.core.data.model.remote.response.d$c$e$a r11 = com.sumsub.sns.core.data.model.remote.response.d.c.e.a.f34061a
                        java.lang.Object r7 = r1.z(r0, r7, r11, r10)
                        java.lang.Object r4 = r1.p(r0, r4, r2, r10)
                        java.lang.Object r5 = r1.p(r0, r5, r2, r10)
                        com.sumsub.sns.core.data.model.remote.response.d$c$f$a r11 = com.sumsub.sns.core.data.model.remote.response.d.c.f.a.f34085a
                        java.lang.Object r3 = r1.z(r0, r3, r11, r10)
                        java.lang.String r11 = r1.m(r0, r15)
                        java.lang.Object r14 = r1.p(r0, r14, r2, r10)
                        java.lang.Object r6 = r1.p(r0, r6, r2, r10)
                        com.sumsub.sns.core.data.model.remote.response.d$c$c$a r15 = com.sumsub.sns.core.data.model.remote.response.d.c.C0560c.a.f34030a
                        java.lang.Object r13 = r1.p(r0, r13, r15, r10)
                        java.lang.Object r12 = r1.p(r0, r12, r15, r10)
                        r15 = 11
                        java.lang.Object r15 = r1.p(r0, r15, r2, r10)
                        kotlinx.serialization.internal.f r10 = new kotlinx.serialization.internal.f
                        r24 = r3
                        com.sumsub.sns.core.data.model.remote.e$a r3 = com.sumsub.sns.core.data.model.remote.e.a.f33924a
                        r10.<init>(r3)
                        r23 = r8
                        r3 = 12
                        r8 = 0
                        java.lang.Object r3 = r1.p(r0, r3, r10, r8)
                        r10 = 13
                        java.lang.Object r10 = r1.p(r0, r10, r2, r8)
                        r22 = r3
                        r3 = 14
                        java.lang.Object r3 = r1.p(r0, r3, r2, r8)
                        r21 = r3
                        r3 = 15
                        java.lang.Object r3 = r1.p(r0, r3, r2, r8)
                        r20 = r3
                        r3 = 16
                        java.lang.Object r3 = r1.p(r0, r3, r2, r8)
                        r19 = r3
                        r3 = 17
                        java.lang.Object r3 = r1.p(r0, r3, r2, r8)
                        r18 = r3
                        r3 = 18
                        java.lang.Object r2 = r1.p(r0, r3, r2, r8)
                        com.sumsub.sns.core.data.model.b$a r3 = com.sumsub.sns.core.data.model.b.a.f33751a
                        r17 = r2
                        r2 = 19
                        java.lang.Object r2 = r1.p(r0, r2, r3, r8)
                        kotlinx.serialization.internal.f r3 = new kotlinx.serialization.internal.f
                        r16 = r2
                        com.sumsub.sns.core.data.source.applicant.remote.p$a r2 = com.sumsub.sns.core.data.source.applicant.remote.p.a.f34229a
                        r3.<init>(r2)
                        r2 = 20
                        java.lang.Object r2 = r1.p(r0, r2, r3, r8)
                        r3 = 2097151(0x1fffff, float:2.938734E-39)
                        r31 = r11
                        r11 = r15
                        r3 = r18
                        r8 = r23
                        r15 = r6
                        r6 = r5
                        r5 = r24
                        r24 = 2097151(0x1fffff, float:2.938734E-39)
                        goto L_0x0453
                    L_0x00c5:
                        r8 = r10
                        r2 = 20
                        r10 = 0
                        r3 = r8
                        r4 = r3
                        r5 = r4
                        r6 = r5
                        r7 = r6
                        r9 = r7
                        r10 = r9
                        r11 = r10
                        r12 = r11
                        r13 = r12
                        r14 = r13
                        r15 = r14
                        r29 = r15
                        r36 = r29
                        r37 = r36
                        r38 = r37
                        r39 = r38
                        r40 = r39
                        r41 = r40
                        r42 = r41
                        r43 = r42
                        r8 = 0
                        r44 = 1
                    L_0x00ea:
                        if (r44 == 0) goto L_0x041d
                        int r2 = r1.n(r0)
                        switch(r2) {
                            case -1: goto L_0x03fe;
                            case 0: goto L_0x03c4;
                            case 1: goto L_0x03a3;
                            case 2: goto L_0x0381;
                            case 3: goto L_0x0361;
                            case 4: goto L_0x0341;
                            case 5: goto L_0x031e;
                            case 6: goto L_0x02fe;
                            case 7: goto L_0x02d6;
                            case 8: goto L_0x02b1;
                            case 9: goto L_0x028c;
                            case 10: goto L_0x0267;
                            case 11: goto L_0x0242;
                            case 12: goto L_0x0218;
                            case 13: goto L_0x01f1;
                            case 14: goto L_0x01cb;
                            case 15: goto L_0x01a1;
                            case 16: goto L_0x017e;
                            case 17: goto L_0x015a;
                            case 18: goto L_0x0132;
                            case 19: goto L_0x0110;
                            case 20: goto L_0x00f9;
                            default: goto L_0x00f3;
                        }
                    L_0x00f3:
                        wn.r r0 = new wn.r
                        r0.<init>((int) r2)
                        throw r0
                    L_0x00f9:
                        kotlinx.serialization.internal.f r2 = new kotlinx.serialization.internal.f
                        r46 = r10
                        com.sumsub.sns.core.data.source.applicant.remote.p$a r10 = com.sumsub.sns.core.data.source.applicant.remote.p.a.f34229a
                        r2.<init>(r10)
                        r10 = 20
                        java.lang.Object r11 = r1.p(r0, r10, r2, r11)
                        r2 = 1048576(0x100000, float:1.469368E-39)
                        r8 = r8 | r2
                        r10 = r46
                    L_0x010d:
                        r2 = 20
                        goto L_0x00ea
                    L_0x0110:
                        r46 = r10
                        r10 = 20
                        com.sumsub.sns.core.data.model.b$a r2 = com.sumsub.sns.core.data.model.b.a.f33751a
                        r16 = r11
                        r10 = r42
                        r11 = 19
                        java.lang.Object r2 = r1.p(r0, r11, r2, r10)
                        r10 = 524288(0x80000, float:7.34684E-40)
                        r17 = r2
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        goto L_0x01ed
                    L_0x0132:
                        r46 = r10
                        r16 = r11
                        r10 = r42
                        r11 = 19
                        kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                        r17 = r10
                        r11 = r41
                        r10 = 18
                        java.lang.Object r2 = r1.p(r0, r10, r2, r11)
                        r11 = 262144(0x40000, float:3.67342E-40)
                        r18 = r2
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r2 = r46
                        r10 = 262144(0x40000, float:3.67342E-40)
                        goto L_0x039f
                    L_0x015a:
                        r46 = r10
                        r16 = r11
                        r11 = r41
                        r17 = r42
                        r10 = 18
                        kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                        r18 = r11
                        r10 = r40
                        r11 = 17
                        java.lang.Object r2 = r1.p(r0, r11, r2, r10)
                        r10 = 131072(0x20000, float:1.83671E-40)
                        r19 = r2
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        goto L_0x01ed
                    L_0x017e:
                        r46 = r10
                        r16 = r11
                        r10 = r40
                        r18 = r41
                        r17 = r42
                        r11 = 17
                        kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                        r19 = r10
                        r10 = r39
                        r11 = 16
                        java.lang.Object r2 = r1.p(r0, r11, r2, r10)
                        r10 = 65536(0x10000, float:9.18355E-41)
                        r20 = r2
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        goto L_0x01ed
                    L_0x01a1:
                        r46 = r10
                        r16 = r11
                        r10 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r11 = 16
                        kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                        r20 = r10
                        r11 = r38
                        r10 = 15
                        java.lang.Object r2 = r1.p(r0, r10, r2, r11)
                        r11 = 32768(0x8000, float:4.5918E-41)
                        r21 = r2
                        r11 = r36
                        r22 = r37
                        r2 = r46
                        r10 = 32768(0x8000, float:4.5918E-41)
                        goto L_0x039f
                    L_0x01cb:
                        r46 = r10
                        r16 = r11
                        r11 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r10 = 15
                        kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                        r21 = r11
                        r10 = r37
                        r11 = 14
                        java.lang.Object r2 = r1.p(r0, r11, r2, r10)
                        r10 = 16384(0x4000, float:2.2959E-41)
                        r22 = r2
                        r11 = r36
                    L_0x01ed:
                        r2 = r46
                        goto L_0x039f
                    L_0x01f1:
                        r46 = r10
                        r16 = r11
                        r10 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r11 = 14
                        kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                        r22 = r10
                        r11 = r36
                        r10 = 13
                        java.lang.Object r2 = r1.p(r0, r10, r2, r11)
                        r11 = 8192(0x2000, float:1.14794E-41)
                        r11 = r2
                        r2 = r46
                        r10 = 8192(0x2000, float:1.14794E-41)
                        goto L_0x039f
                    L_0x0218:
                        r46 = r10
                        r16 = r11
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r10 = 13
                        kotlinx.serialization.internal.f r2 = new kotlinx.serialization.internal.f
                        com.sumsub.sns.core.data.model.remote.e$a r10 = com.sumsub.sns.core.data.model.remote.e.a.f33924a
                        r2.<init>(r10)
                        r10 = 12
                        java.lang.Object r2 = r1.p(r0, r10, r2, r12)
                        r12 = 4096(0x1000, float:5.74E-42)
                        r12 = r2
                        r2 = r46
                        r10 = 4096(0x1000, float:5.74E-42)
                        goto L_0x039f
                    L_0x0242:
                        r46 = r10
                        r16 = r11
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r10 = 12
                        kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                        r10 = 11
                        java.lang.Object r2 = r1.p(r0, r10, r2, r13)
                        r13 = 2048(0x800, float:2.87E-42)
                        r13 = r2
                        r2 = r46
                        r10 = 2048(0x800, float:2.87E-42)
                        goto L_0x039f
                    L_0x0267:
                        r46 = r10
                        r16 = r11
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r10 = 11
                        com.sumsub.sns.core.data.model.remote.response.d$c$c$a r2 = com.sumsub.sns.core.data.model.remote.response.d.c.C0560c.a.f34030a
                        r10 = 10
                        java.lang.Object r2 = r1.p(r0, r10, r2, r14)
                        r14 = 1024(0x400, float:1.435E-42)
                        r14 = r2
                        r2 = r46
                        r10 = 1024(0x400, float:1.435E-42)
                        goto L_0x039f
                    L_0x028c:
                        r46 = r10
                        r16 = r11
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r10 = 10
                        com.sumsub.sns.core.data.model.remote.response.d$c$c$a r2 = com.sumsub.sns.core.data.model.remote.response.d.c.C0560c.a.f34030a
                        r10 = 9
                        java.lang.Object r2 = r1.p(r0, r10, r2, r6)
                        r6 = 512(0x200, float:7.175E-43)
                        r6 = r2
                        r2 = r46
                        r10 = 512(0x200, float:7.175E-43)
                        goto L_0x039f
                    L_0x02b1:
                        r46 = r10
                        r16 = r11
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r10 = 9
                        kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                        r10 = 8
                        java.lang.Object r2 = r1.p(r0, r10, r2, r15)
                        r15 = 256(0x100, float:3.59E-43)
                        r15 = r2
                        r2 = r46
                        r10 = 256(0x100, float:3.59E-43)
                        goto L_0x039f
                    L_0x02d6:
                        r46 = r10
                        r16 = r11
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r10 = 8
                        kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                        r10 = 7
                        java.lang.Object r2 = r1.p(r0, r10, r2, r3)
                        r3 = 128(0x80, float:1.794E-43)
                        r3 = 0
                        r10 = 128(0x80, float:1.794E-43)
                        r47 = r46
                        r46 = r2
                        r2 = r47
                        goto L_0x03e8
                    L_0x02fe:
                        r46 = r10
                        r16 = r11
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r2 = 6
                        r10 = 7
                        java.lang.String r29 = r1.m(r0, r2)
                        r31 = 64
                        r2 = r46
                        r10 = 64
                        goto L_0x039f
                    L_0x031e:
                        r46 = r10
                        r16 = r11
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r10 = 7
                        com.sumsub.sns.core.data.model.remote.response.d$c$f$a r2 = com.sumsub.sns.core.data.model.remote.response.d.c.f.a.f34085a
                        r10 = 5
                        java.lang.Object r2 = r1.z(r0, r10, r2, r5)
                        r5 = 32
                        r5 = r2
                        r2 = r46
                        r10 = 32
                        goto L_0x039f
                    L_0x0341:
                        r46 = r10
                        r16 = r11
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r10 = 5
                        kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                        r10 = 4
                        java.lang.Object r2 = r1.p(r0, r10, r2, r4)
                        r4 = r2
                        r2 = r46
                        r10 = 16
                        goto L_0x039f
                    L_0x0361:
                        r46 = r10
                        r16 = r11
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r10 = 4
                        kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                        r10 = 3
                        java.lang.Object r2 = r1.p(r0, r10, r2, r7)
                        r7 = r2
                        r2 = r46
                        r10 = 8
                        goto L_0x039f
                    L_0x0381:
                        r46 = r10
                        r16 = r11
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r10 = 3
                        com.sumsub.sns.core.data.model.remote.response.d$c$e$a r2 = com.sumsub.sns.core.data.model.remote.response.d.c.e.a.f34061a
                        r10 = 2
                        java.lang.Object r2 = r1.z(r0, r10, r2, r9)
                        r9 = r2
                        r2 = r46
                        r10 = 4
                    L_0x039f:
                        r46 = r3
                        r3 = 0
                        goto L_0x03e8
                    L_0x03a3:
                        r46 = r10
                        r16 = r11
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r10 = 2
                        kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                        r10 = r46
                        r46 = r3
                        r3 = 1
                        java.lang.Object r2 = r1.p(r0, r3, r2, r10)
                        r3 = 0
                        r10 = 2
                        goto L_0x03e8
                    L_0x03c4:
                        r46 = r3
                        r16 = r11
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r3 = 1
                        kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                        r25 = r4
                        r4 = r43
                        r3 = 0
                        java.lang.Object r2 = r1.p(r0, r3, r2, r4)
                        r43 = r2
                        r2 = r10
                        r4 = r25
                        r10 = 1
                    L_0x03e8:
                        r8 = r8 | r10
                        r10 = r2
                        r36 = r11
                        r11 = r16
                        r42 = r17
                        r41 = r18
                        r40 = r19
                        r39 = r20
                        r38 = r21
                        r37 = r22
                        r3 = r46
                        goto L_0x010d
                    L_0x03fe:
                        r46 = r3
                        r25 = r4
                        r16 = r11
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r3 = 0
                        r11 = r16
                        r3 = r46
                        r2 = 20
                        r44 = 0
                        goto L_0x00ea
                    L_0x041d:
                        r46 = r3
                        r25 = r4
                        r16 = r11
                        r11 = r36
                        r22 = r37
                        r21 = r38
                        r20 = r39
                        r19 = r40
                        r18 = r41
                        r17 = r42
                        r4 = r43
                        r24 = r8
                        r2 = r16
                        r16 = r17
                        r17 = r18
                        r3 = r19
                        r19 = r20
                        r20 = r21
                        r21 = r22
                        r31 = r29
                        r8 = r4
                        r4 = r7
                        r7 = r9
                        r9 = r10
                        r10 = r11
                        r22 = r12
                        r11 = r13
                        r12 = r14
                        r14 = r46
                        r13 = r6
                        r6 = r25
                    L_0x0453:
                        r1.c(r0)
                        com.sumsub.sns.core.data.model.remote.response.d$c$d r0 = new com.sumsub.sns.core.data.model.remote.response.d$c$d
                        r23 = r0
                        r25 = r8
                        java.lang.String r25 = (java.lang.String) r25
                        r26 = r9
                        java.lang.String r26 = (java.lang.String) r26
                        r27 = r7
                        com.sumsub.sns.core.data.model.remote.response.d$c$e r27 = (com.sumsub.sns.core.data.model.remote.response.d.c.e) r27
                        r28 = r4
                        java.lang.String r28 = (java.lang.String) r28
                        r29 = r6
                        java.lang.String r29 = (java.lang.String) r29
                        r30 = r5
                        com.sumsub.sns.core.data.model.remote.response.d$c$f r30 = (com.sumsub.sns.core.data.model.remote.response.d.c.f) r30
                        r32 = r14
                        java.lang.String r32 = (java.lang.String) r32
                        r33 = r15
                        java.lang.String r33 = (java.lang.String) r33
                        r34 = r13
                        com.sumsub.sns.core.data.model.remote.response.d$c$c r34 = (com.sumsub.sns.core.data.model.remote.response.d.c.C0560c) r34
                        r35 = r12
                        com.sumsub.sns.core.data.model.remote.response.d$c$c r35 = (com.sumsub.sns.core.data.model.remote.response.d.c.C0560c) r35
                        r36 = r11
                        java.lang.String r36 = (java.lang.String) r36
                        r37 = r22
                        java.util.List r37 = (java.util.List) r37
                        r38 = r10
                        java.lang.String r38 = (java.lang.String) r38
                        r39 = r21
                        java.lang.String r39 = (java.lang.String) r39
                        r40 = r20
                        java.lang.String r40 = (java.lang.String) r40
                        r41 = r19
                        java.lang.String r41 = (java.lang.String) r41
                        r42 = r3
                        java.lang.String r42 = (java.lang.String) r42
                        r43 = r17
                        java.lang.String r43 = (java.lang.String) r43
                        r44 = r16
                        com.sumsub.sns.core.data.model.b r44 = (com.sumsub.sns.core.data.model.b) r44
                        r45 = r2
                        java.util.List r45 = (java.util.List) r45
                        r46 = 0
                        r23.<init>((int) r24, (java.lang.String) r25, (java.lang.String) r26, (com.sumsub.sns.core.data.model.remote.response.d.c.e) r27, (java.lang.String) r28, (java.lang.String) r29, (com.sumsub.sns.core.data.model.remote.response.d.c.f) r30, (java.lang.String) r31, (java.lang.String) r32, (java.lang.String) r33, (com.sumsub.sns.core.data.model.remote.response.d.c.C0560c) r34, (com.sumsub.sns.core.data.model.remote.response.d.c.C0560c) r35, (java.lang.String) r36, (java.util.List) r37, (java.lang.String) r38, (java.lang.String) r39, (java.lang.String) r40, (java.lang.String) r41, (java.lang.String) r42, (java.lang.String) r43, (com.sumsub.sns.core.data.model.b) r44, (java.util.List) r45, (kotlinx.serialization.internal.z1) r46)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.d.c.C0561d.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.response.d$c$d");
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    e2 e2Var = e2.f43502a;
                    C0560c.a aVar = C0560c.a.f34030a;
                    return new wn.c[]{xn.a.t(e2Var), xn.a.t(e2Var), e.a.f34061a, xn.a.t(e2Var), xn.a.t(e2Var), f.a.f34085a, e2Var, xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(aVar), xn.a.t(aVar), xn.a.t(e2Var), xn.a.t(new kotlinx.serialization.internal.f(e.a.f33924a)), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(b.a.f33751a), xn.a.t(new kotlinx.serialization.internal.f(p.a.f34229a))};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f34054b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull C0561d dVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    C0561d.a(dVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$c$d$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$d;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.core.data.model.remote.response.d$c$d$b */
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<C0561d> serializer() {
                    return a.f34053a;
                }
            }

            public /* synthetic */ C0561d(int i10, String str, String str2, e eVar, String str3, String str4, f fVar, String str5, String str6, String str7, C0560c cVar, C0560c cVar2, String str8, List list, String str9, String str10, String str11, String str12, String str13, String str14, com.sumsub.sns.core.data.model.b bVar, List list2, z1 z1Var) {
                int i11 = i10;
                if (36 != (i11 & 36)) {
                    p1.a(i10, 36, a.f34053a.getDescriptor());
                }
                if ((i11 & 1) == 0) {
                    this.f34032a = null;
                } else {
                    this.f34032a = str;
                }
                if ((i11 & 2) == 0) {
                    this.f34033b = null;
                } else {
                    this.f34033b = str2;
                }
                this.f34034c = eVar;
                if ((i11 & 8) == 0) {
                    this.f34035d = null;
                } else {
                    this.f34035d = str3;
                }
                if ((i11 & 16) == 0) {
                    this.f34036e = null;
                } else {
                    this.f34036e = str4;
                }
                this.f34037f = fVar;
                this.f34038g = (i11 & 64) == 0 ? "" : str5;
                if ((i11 & 128) == 0) {
                    this.f34039h = null;
                } else {
                    this.f34039h = str6;
                }
                if ((i11 & 256) == 0) {
                    this.f34040i = null;
                } else {
                    this.f34040i = str7;
                }
                if ((i11 & 512) == 0) {
                    this.f34041j = null;
                } else {
                    this.f34041j = cVar;
                }
                if ((i11 & 1024) == 0) {
                    this.f34042k = null;
                } else {
                    this.f34042k = cVar2;
                }
                if ((i11 & 2048) == 0) {
                    this.f34043l = null;
                } else {
                    this.f34043l = str8;
                }
                if ((i11 & 4096) == 0) {
                    this.f34044m = null;
                } else {
                    this.f34044m = list;
                }
                if ((i11 & 8192) == 0) {
                    this.f34045n = null;
                } else {
                    this.f34045n = str9;
                }
                if ((i11 & 16384) == 0) {
                    this.f34046o = null;
                } else {
                    this.f34046o = str10;
                }
                if ((32768 & i11) == 0) {
                    this.f34047p = null;
                } else {
                    this.f34047p = str11;
                }
                if ((65536 & i11) == 0) {
                    this.f34048q = null;
                } else {
                    this.f34048q = str12;
                }
                if ((131072 & i11) == 0) {
                    this.f34049r = null;
                } else {
                    this.f34049r = str13;
                }
                if ((262144 & i11) == 0) {
                    this.f34050s = null;
                } else {
                    this.f34050s = str14;
                }
                if ((524288 & i11) == 0) {
                    this.f34051t = null;
                } else {
                    this.f34051t = bVar;
                }
                if ((i11 & 1048576) == 0) {
                    this.f34052u = null;
                } else {
                    this.f34052u = list2;
                }
            }

            public static /* synthetic */ void A() {
            }

            public static /* synthetic */ void C() {
            }

            public static /* synthetic */ void E() {
            }

            public static /* synthetic */ void G() {
            }

            public static /* synthetic */ void I() {
            }

            public static /* synthetic */ void K() {
            }

            public static /* synthetic */ void M() {
            }

            public static /* synthetic */ void O() {
            }

            public static /* synthetic */ void Q() {
            }

            public static /* synthetic */ void S() {
            }

            public static /* synthetic */ void U() {
            }

            public static /* synthetic */ void W() {
            }

            public static /* synthetic */ void Y() {
            }

            public static /* synthetic */ C0561d a(C0561d dVar, String str, String str2, e eVar, String str3, String str4, f fVar, String str5, String str6, String str7, C0560c cVar, C0560c cVar2, String str8, List list, String str9, String str10, String str11, String str12, String str13, String str14, com.sumsub.sns.core.data.model.b bVar, List list2, int i10, Object obj) {
                C0561d dVar2 = dVar;
                int i11 = i10;
                return dVar.a((i11 & 1) != 0 ? dVar2.f34032a : str, (i11 & 2) != 0 ? dVar2.f34033b : str2, (i11 & 4) != 0 ? dVar2.f34034c : eVar, (i11 & 8) != 0 ? dVar2.f34035d : str3, (i11 & 16) != 0 ? dVar2.f34036e : str4, (i11 & 32) != 0 ? dVar2.f34037f : fVar, (i11 & 64) != 0 ? dVar2.f34038g : str5, (i11 & 128) != 0 ? dVar2.f34039h : str6, (i11 & 256) != 0 ? dVar2.f34040i : str7, (i11 & 512) != 0 ? dVar2.f34041j : cVar, (i11 & 1024) != 0 ? dVar2.f34042k : cVar2, (i11 & 2048) != 0 ? dVar2.f34043l : str8, (i11 & 4096) != 0 ? dVar2.f34044m : list, (i11 & 8192) != 0 ? dVar2.f34045n : str9, (i11 & 16384) != 0 ? dVar2.f34046o : str10, (i11 & 32768) != 0 ? dVar2.f34047p : str11, (i11 & 65536) != 0 ? dVar2.f34048q : str12, (i11 & 131072) != 0 ? dVar2.f34049r : str13, (i11 & 262144) != 0 ? dVar2.f34050s : str14, (i11 & 524288) != 0 ? dVar2.f34051t : bVar, (i11 & 1048576) != 0 ? dVar2.f34052u : list2);
            }

            public static final void a(@NotNull C0561d dVar, @NotNull yn.d dVar2, @NotNull kotlinx.serialization.descriptors.f fVar) {
                boolean z10;
                boolean z11;
                boolean z12;
                boolean z13;
                boolean z14;
                boolean z15;
                boolean z16;
                boolean z17;
                boolean z18;
                boolean z19;
                boolean z20;
                boolean z21;
                boolean z22;
                boolean z23;
                boolean z24;
                boolean z25;
                boolean z26;
                boolean z27;
                boolean z28 = false;
                if (!dVar2.z(fVar, 0) && dVar.f34032a == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    dVar2.i(fVar, 0, e2.f43502a, dVar.f34032a);
                }
                if (!dVar2.z(fVar, 1) && dVar.f34033b == null) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    dVar2.i(fVar, 1, e2.f43502a, dVar.f34033b);
                }
                dVar2.e(fVar, 2, e.a.f34061a, dVar.f34034c);
                if (!dVar2.z(fVar, 3) && dVar.f34035d == null) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (z12) {
                    dVar2.i(fVar, 3, e2.f43502a, dVar.f34035d);
                }
                if (!dVar2.z(fVar, 4) && dVar.f34036e == null) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                if (z13) {
                    dVar2.i(fVar, 4, e2.f43502a, dVar.f34036e);
                }
                dVar2.e(fVar, 5, f.a.f34085a, dVar.f34037f);
                if (!dVar2.z(fVar, 6) && Intrinsics.a(dVar.f34038g, "")) {
                    z14 = false;
                } else {
                    z14 = true;
                }
                if (z14) {
                    dVar2.y(fVar, 6, dVar.f34038g);
                }
                if (!dVar2.z(fVar, 7) && dVar.f34039h == null) {
                    z15 = false;
                } else {
                    z15 = true;
                }
                if (z15) {
                    dVar2.i(fVar, 7, e2.f43502a, dVar.f34039h);
                }
                if (!dVar2.z(fVar, 8) && dVar.f34040i == null) {
                    z16 = false;
                } else {
                    z16 = true;
                }
                if (z16) {
                    dVar2.i(fVar, 8, e2.f43502a, dVar.f34040i);
                }
                if (!dVar2.z(fVar, 9) && dVar.f34041j == null) {
                    z17 = false;
                } else {
                    z17 = true;
                }
                if (z17) {
                    dVar2.i(fVar, 9, C0560c.a.f34030a, dVar.f34041j);
                }
                if (!dVar2.z(fVar, 10) && dVar.f34042k == null) {
                    z18 = false;
                } else {
                    z18 = true;
                }
                if (z18) {
                    dVar2.i(fVar, 10, C0560c.a.f34030a, dVar.f34042k);
                }
                if (!dVar2.z(fVar, 11) && dVar.f34043l == null) {
                    z19 = false;
                } else {
                    z19 = true;
                }
                if (z19) {
                    dVar2.i(fVar, 11, e2.f43502a, dVar.f34043l);
                }
                if (!dVar2.z(fVar, 12) && dVar.f34044m == null) {
                    z20 = false;
                } else {
                    z20 = true;
                }
                if (z20) {
                    dVar2.i(fVar, 12, new kotlinx.serialization.internal.f(e.a.f33924a), dVar.f34044m);
                }
                if (!dVar2.z(fVar, 13) && dVar.f34045n == null) {
                    z21 = false;
                } else {
                    z21 = true;
                }
                if (z21) {
                    dVar2.i(fVar, 13, e2.f43502a, dVar.f34045n);
                }
                if (!dVar2.z(fVar, 14) && dVar.f34046o == null) {
                    z22 = false;
                } else {
                    z22 = true;
                }
                if (z22) {
                    dVar2.i(fVar, 14, e2.f43502a, dVar.f34046o);
                }
                if (!dVar2.z(fVar, 15) && dVar.f34047p == null) {
                    z23 = false;
                } else {
                    z23 = true;
                }
                if (z23) {
                    dVar2.i(fVar, 15, e2.f43502a, dVar.f34047p);
                }
                if (!dVar2.z(fVar, 16) && dVar.f34048q == null) {
                    z24 = false;
                } else {
                    z24 = true;
                }
                if (z24) {
                    dVar2.i(fVar, 16, e2.f43502a, dVar.f34048q);
                }
                if (!dVar2.z(fVar, 17) && dVar.f34049r == null) {
                    z25 = false;
                } else {
                    z25 = true;
                }
                if (z25) {
                    dVar2.i(fVar, 17, e2.f43502a, dVar.f34049r);
                }
                if (!dVar2.z(fVar, 18) && dVar.f34050s == null) {
                    z26 = false;
                } else {
                    z26 = true;
                }
                if (z26) {
                    dVar2.i(fVar, 18, e2.f43502a, dVar.f34050s);
                }
                if (!dVar2.z(fVar, 19) && dVar.f34051t == null) {
                    z27 = false;
                } else {
                    z27 = true;
                }
                if (z27) {
                    dVar2.i(fVar, 19, b.a.f33751a, dVar.f34051t);
                }
                if (dVar2.z(fVar, 20) || dVar.f34052u != null) {
                    z28 = true;
                }
                if (z28) {
                    dVar2.i(fVar, 20, new kotlinx.serialization.internal.f(p.a.f34229a), dVar.f34052u);
                }
            }

            public static /* synthetic */ void a0() {
            }

            public static /* synthetic */ void c0() {
            }

            public static /* synthetic */ void e0() {
            }

            public static /* synthetic */ void g0() {
            }

            public static /* synthetic */ void i0() {
            }

            public static /* synthetic */ void k0() {
            }

            public static /* synthetic */ void w() {
            }

            public static /* synthetic */ void y() {
            }

            public final String B() {
                return this.f34032a;
            }

            public final String D() {
                return this.f34045n;
            }

            public final String F() {
                return this.f34039h;
            }

            public final String H() {
                return this.f34036e;
            }

            public final C0560c J() {
                return this.f34042k;
            }

            @NotNull
            public final String L() {
                return this.f34038g;
            }

            public final C0560c N() {
                return this.f34041j;
            }

            public final String P() {
                return this.f34033b;
            }

            public final String R() {
                return this.f34050s;
            }

            public final String T() {
                return this.f34048q;
            }

            public final String V() {
                return this.f34043l;
            }

            public final List<com.sumsub.sns.core.data.model.remote.e> X() {
                return this.f34044m;
            }

            public final String Z() {
                return this.f34047p;
            }

            @NotNull
            public final C0561d a(String str, String str2, @NotNull e eVar, String str3, String str4, @NotNull f fVar, @NotNull String str5, String str6, String str7, C0560c cVar, C0560c cVar2, String str8, List<com.sumsub.sns.core.data.model.remote.e> list, String str9, String str10, String str11, String str12, String str13, String str14, com.sumsub.sns.core.data.model.b bVar, List<p> list2) {
                return new C0561d(str, str2, eVar, str3, str4, fVar, str5, str6, str7, cVar, cVar2, str8, list, str9, str10, str11, str12, str13, str14, bVar, list2);
            }

            public final String a() {
                return this.f34032a;
            }

            public final C0560c b() {
                return this.f34041j;
            }

            public final List<p> b0() {
                return this.f34052u;
            }

            public final C0560c c() {
                return this.f34042k;
            }

            public final String d() {
                return this.f34043l;
            }

            @NotNull
            public final e d0() {
                return this.f34034c;
            }

            public final List<com.sumsub.sns.core.data.model.remote.e> e() {
                return this.f34044m;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0561d)) {
                    return false;
                }
                C0561d dVar = (C0561d) obj;
                return Intrinsics.a(this.f34032a, dVar.f34032a) && Intrinsics.a(this.f34033b, dVar.f34033b) && Intrinsics.a(this.f34034c, dVar.f34034c) && Intrinsics.a(this.f34035d, dVar.f34035d) && Intrinsics.a(this.f34036e, dVar.f34036e) && Intrinsics.a(this.f34037f, dVar.f34037f) && Intrinsics.a(this.f34038g, dVar.f34038g) && Intrinsics.a(this.f34039h, dVar.f34039h) && Intrinsics.a(this.f34040i, dVar.f34040i) && Intrinsics.a(this.f34041j, dVar.f34041j) && Intrinsics.a(this.f34042k, dVar.f34042k) && Intrinsics.a(this.f34043l, dVar.f34043l) && Intrinsics.a(this.f34044m, dVar.f34044m) && Intrinsics.a(this.f34045n, dVar.f34045n) && Intrinsics.a(this.f34046o, dVar.f34046o) && Intrinsics.a(this.f34047p, dVar.f34047p) && Intrinsics.a(this.f34048q, dVar.f34048q) && Intrinsics.a(this.f34049r, dVar.f34049r) && Intrinsics.a(this.f34050s, dVar.f34050s) && Intrinsics.a(this.f34051t, dVar.f34051t) && Intrinsics.a(this.f34052u, dVar.f34052u);
            }

            public final String f() {
                return this.f34045n;
            }

            @NotNull
            public final f f0() {
                return this.f34037f;
            }

            public final String g() {
                return this.f34046o;
            }

            public final String h() {
                return this.f34047p;
            }

            public final String h0() {
                return this.f34046o;
            }

            public int hashCode() {
                String str = this.f34032a;
                int i10 = 0;
                int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.f34033b;
                int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f34034c.hashCode()) * 31;
                String str3 = this.f34035d;
                int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.f34036e;
                int hashCode4 = (((((hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.f34037f.hashCode()) * 31) + this.f34038g.hashCode()) * 31;
                String str5 = this.f34039h;
                int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.f34040i;
                int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
                C0560c cVar = this.f34041j;
                int hashCode7 = (hashCode6 + (cVar == null ? 0 : cVar.hashCode())) * 31;
                C0560c cVar2 = this.f34042k;
                int hashCode8 = (hashCode7 + (cVar2 == null ? 0 : cVar2.hashCode())) * 31;
                String str7 = this.f34043l;
                int hashCode9 = (hashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
                List<com.sumsub.sns.core.data.model.remote.e> list = this.f34044m;
                int hashCode10 = (hashCode9 + (list == null ? 0 : list.hashCode())) * 31;
                String str8 = this.f34045n;
                int hashCode11 = (hashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
                String str9 = this.f34046o;
                int hashCode12 = (hashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
                String str10 = this.f34047p;
                int hashCode13 = (hashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
                String str11 = this.f34048q;
                int hashCode14 = (hashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
                String str12 = this.f34049r;
                int hashCode15 = (hashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
                String str13 = this.f34050s;
                int hashCode16 = (hashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
                com.sumsub.sns.core.data.model.b bVar = this.f34051t;
                int hashCode17 = (hashCode16 + (bVar == null ? 0 : bVar.hashCode())) * 31;
                List<p> list2 = this.f34052u;
                if (list2 != null) {
                    i10 = list2.hashCode();
                }
                return hashCode17 + i10;
            }

            public final String i() {
                return this.f34048q;
            }

            public final String j() {
                return this.f34049r;
            }

            public final String j0() {
                return this.f34040i;
            }

            public final String k() {
                return this.f34050s;
            }

            public final String l() {
                return this.f34033b;
            }

            public final com.sumsub.sns.core.data.model.b m() {
                return this.f34051t;
            }

            public final List<p> n() {
                return this.f34052u;
            }

            @NotNull
            public final e o() {
                return this.f34034c;
            }

            public final String p() {
                return this.f34035d;
            }

            public final String q() {
                return this.f34036e;
            }

            @NotNull
            public final f r() {
                return this.f34037f;
            }

            @NotNull
            public final String s() {
                return this.f34038g;
            }

            public final String t() {
                return this.f34039h;
            }

            @NotNull
            public String toString() {
                return "Item(createdAt=" + this.f34032a + ", inspectionId=" + this.f34033b + ", requiredIdDocs=" + this.f34034c + ", clientId=" + this.f34035d + ", externalUserId=" + this.f34036e + ", review=" + this.f34037f + ", id=" + this.f34038g + ", env=" + this.f34039h + ", type=" + this.f34040i + ", info=" + this.f34041j + ", fixedInfo=" + this.f34042k + ", lang=" + this.f34043l + ", metadata=" + this.f34044m + ", email=" + this.f34045n + ", tin=" + this.f34046o + ", phone=" + this.f34047p + ", key=" + this.f34048q + ", applicantPlatform=" + this.f34049r + ", ipCountry=" + this.f34050s + ", agreement=" + this.f34051t + ", questionnaires=" + this.f34052u + ')';
            }

            public final String u() {
                return this.f34040i;
            }

            public final com.sumsub.sns.core.data.model.b v() {
                return this.f34051t;
            }

            public final String x() {
                return this.f34049r;
            }

            public final String z() {
                return this.f34035d;
            }

            public C0561d(String str, String str2, @NotNull e eVar, String str3, String str4, @NotNull f fVar, @NotNull String str5, String str6, String str7, C0560c cVar, C0560c cVar2, String str8, List<com.sumsub.sns.core.data.model.remote.e> list, String str9, String str10, String str11, String str12, String str13, String str14, com.sumsub.sns.core.data.model.b bVar, List<p> list2) {
                this.f34032a = str;
                this.f34033b = str2;
                this.f34034c = eVar;
                this.f34035d = str3;
                this.f34036e = str4;
                this.f34037f = fVar;
                this.f34038g = str5;
                this.f34039h = str6;
                this.f34040i = str7;
                this.f34041j = cVar;
                this.f34042k = cVar2;
                this.f34043l = str8;
                this.f34044m = list;
                this.f34045n = str9;
                this.f34046o = str10;
                this.f34047p = str11;
                this.f34048q = str12;
                this.f34049r = str13;
                this.f34050s = str14;
                this.f34051t = bVar;
                this.f34052u = list2;
            }

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public /* synthetic */ C0561d(java.lang.String r26, java.lang.String r27, com.sumsub.sns.core.data.model.remote.response.d.c.e r28, java.lang.String r29, java.lang.String r30, com.sumsub.sns.core.data.model.remote.response.d.c.f r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, com.sumsub.sns.core.data.model.remote.response.d.c.C0560c r35, com.sumsub.sns.core.data.model.remote.response.d.c.C0560c r36, java.lang.String r37, java.util.List r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, com.sumsub.sns.core.data.model.b r45, java.util.List r46, int r47, kotlin.jvm.internal.DefaultConstructorMarker r48) {
                /*
                    r25 = this;
                    r0 = r47
                    r1 = r0 & 1
                    r2 = 0
                    if (r1 == 0) goto L_0x0009
                    r4 = r2
                    goto L_0x000b
                L_0x0009:
                    r4 = r26
                L_0x000b:
                    r1 = r0 & 2
                    if (r1 == 0) goto L_0x0011
                    r5 = r2
                    goto L_0x0013
                L_0x0011:
                    r5 = r27
                L_0x0013:
                    r1 = r0 & 8
                    if (r1 == 0) goto L_0x0019
                    r7 = r2
                    goto L_0x001b
                L_0x0019:
                    r7 = r29
                L_0x001b:
                    r1 = r0 & 16
                    if (r1 == 0) goto L_0x0021
                    r8 = r2
                    goto L_0x0023
                L_0x0021:
                    r8 = r30
                L_0x0023:
                    r1 = r0 & 64
                    if (r1 == 0) goto L_0x002b
                    java.lang.String r1 = ""
                    r10 = r1
                    goto L_0x002d
                L_0x002b:
                    r10 = r32
                L_0x002d:
                    r1 = r0 & 128(0x80, float:1.794E-43)
                    if (r1 == 0) goto L_0x0033
                    r11 = r2
                    goto L_0x0035
                L_0x0033:
                    r11 = r33
                L_0x0035:
                    r1 = r0 & 256(0x100, float:3.59E-43)
                    if (r1 == 0) goto L_0x003b
                    r12 = r2
                    goto L_0x003d
                L_0x003b:
                    r12 = r34
                L_0x003d:
                    r1 = r0 & 512(0x200, float:7.175E-43)
                    if (r1 == 0) goto L_0x0043
                    r13 = r2
                    goto L_0x0045
                L_0x0043:
                    r13 = r35
                L_0x0045:
                    r1 = r0 & 1024(0x400, float:1.435E-42)
                    if (r1 == 0) goto L_0x004b
                    r14 = r2
                    goto L_0x004d
                L_0x004b:
                    r14 = r36
                L_0x004d:
                    r1 = r0 & 2048(0x800, float:2.87E-42)
                    if (r1 == 0) goto L_0x0053
                    r15 = r2
                    goto L_0x0055
                L_0x0053:
                    r15 = r37
                L_0x0055:
                    r1 = r0 & 4096(0x1000, float:5.74E-42)
                    if (r1 == 0) goto L_0x005c
                    r16 = r2
                    goto L_0x005e
                L_0x005c:
                    r16 = r38
                L_0x005e:
                    r1 = r0 & 8192(0x2000, float:1.14794E-41)
                    if (r1 == 0) goto L_0x0065
                    r17 = r2
                    goto L_0x0067
                L_0x0065:
                    r17 = r39
                L_0x0067:
                    r1 = r0 & 16384(0x4000, float:2.2959E-41)
                    if (r1 == 0) goto L_0x006e
                    r18 = r2
                    goto L_0x0070
                L_0x006e:
                    r18 = r40
                L_0x0070:
                    r1 = 32768(0x8000, float:4.5918E-41)
                    r1 = r1 & r0
                    if (r1 == 0) goto L_0x0079
                    r19 = r2
                    goto L_0x007b
                L_0x0079:
                    r19 = r41
                L_0x007b:
                    r1 = 65536(0x10000, float:9.18355E-41)
                    r1 = r1 & r0
                    if (r1 == 0) goto L_0x0083
                    r20 = r2
                    goto L_0x0085
                L_0x0083:
                    r20 = r42
                L_0x0085:
                    r1 = 131072(0x20000, float:1.83671E-40)
                    r1 = r1 & r0
                    if (r1 == 0) goto L_0x008d
                    r21 = r2
                    goto L_0x008f
                L_0x008d:
                    r21 = r43
                L_0x008f:
                    r1 = 262144(0x40000, float:3.67342E-40)
                    r1 = r1 & r0
                    if (r1 == 0) goto L_0x0097
                    r22 = r2
                    goto L_0x0099
                L_0x0097:
                    r22 = r44
                L_0x0099:
                    r1 = 524288(0x80000, float:7.34684E-40)
                    r1 = r1 & r0
                    if (r1 == 0) goto L_0x00a1
                    r23 = r2
                    goto L_0x00a3
                L_0x00a1:
                    r23 = r45
                L_0x00a3:
                    r1 = 1048576(0x100000, float:1.469368E-39)
                    r0 = r0 & r1
                    if (r0 == 0) goto L_0x00ab
                    r24 = r2
                    goto L_0x00ad
                L_0x00ab:
                    r24 = r46
                L_0x00ad:
                    r3 = r25
                    r6 = r28
                    r9 = r31
                    r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.d.c.C0561d.<init>(java.lang.String, java.lang.String, com.sumsub.sns.core.data.model.remote.response.d$c$e, java.lang.String, java.lang.String, com.sumsub.sns.core.data.model.remote.response.d$c$f, java.lang.String, java.lang.String, java.lang.String, com.sumsub.sns.core.data.model.remote.response.d$c$c, com.sumsub.sns.core.data.model.remote.response.d$c$c, java.lang.String, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.sumsub.sns.core.data.model.b, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b6\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 R2\u00020\u0001:\u0003\b\u0019\u001bB\u0001\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bL\u0010MB\u0001\b\u0017\u0012\u0006\u0010N\u001a\u00020\t\u0012\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0001\u0010$\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0001\u0010%\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0001\u0010&\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010P\u001a\u0004\u0018\u00010O¢\u0006\u0004\bL\u0010QJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0012\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\b\u0010\nJ\u000b\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0012\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\r\u0010\nJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0001\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0004\b\b\u0010'J\t\u0010(\u001a\u00020\u000eHÖ\u0001J\t\u0010)\u001a\u00020\tHÖ\u0001J\u0013\u0010+\u001a\u00020\u00132\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010,\u0012\u0004\b.\u0010/\u001a\u0004\b-\u0010\nR\"\u0010\u001d\u001a\u0004\u0018\u00010\u000b8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0019\u00100\u0012\u0004\b3\u0010/\u001a\u0004\b1\u00102R\"\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010,\u0012\u0004\b5\u0010/\u001a\u0004\b4\u0010\nR\"\u0010\u001f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0004¢\u0006\u0012\n\u0004\b\f\u00106\u0012\u0004\b9\u0010/\u001a\u0004\b7\u00108R\"\u0010 \u001a\u0004\u0018\u00010\u00108\u0006X\u0004¢\u0006\u0012\n\u0004\b\r\u0010:\u0012\u0004\b=\u0010/\u001a\u0004\b;\u0010<R\"\u0010!\u001a\u0004\u0018\u00010\u000e8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000f\u00106\u0012\u0004\b?\u0010/\u001a\u0004\b>\u00108R\"\u0010\"\u001a\u0004\u0018\u00010\u00138\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010@\u0012\u0004\bB\u0010/\u001a\u0004\bA\u0010\u0015R\"\u0010#\u001a\u0004\u0018\u00010\u000e8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0012\u00106\u0012\u0004\bD\u0010/\u001a\u0004\bC\u00108R\"\u0010$\u001a\u0004\u0018\u00010\u00138\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010@\u0012\u0004\bF\u0010/\u001a\u0004\bE\u0010\u0015R\"\u0010%\u001a\u0004\u0018\u00010\u00188\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010G\u0012\u0004\bI\u0010/\u001a\u0004\bH\u0010\u001aR\"\u0010&\u001a\u0004\u0018\u00010\u00188\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010G\u0012\u0004\bK\u0010/\u001a\u0004\bJ\u0010\u001a¨\u0006S"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$c$f;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "()Ljava/lang/Integer;", "Lcom/sumsub/sns/core/data/model/ReviewStatusType;", "d", "e", "", "f", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$f$c;", "g", "h", "", "i", "()Ljava/lang/Boolean;", "j", "k", "", "b", "()Ljava/lang/Long;", "c", "notificationFailureCnt", "reviewStatus", "priority", "createDate", "result", "reviewId", "reprocessing", "levelName", "autoChecked", "elapsedSinceQueuedMs", "elapsedSincePendingMs", "(Ljava/lang/Integer;Lcom/sumsub/sns/core/data/model/ReviewStatusType;Ljava/lang/Integer;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/remote/response/d$c$f$c;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;)Lcom/sumsub/sns/core/data/model/remote/response/d$c$f;", "toString", "hashCode", "other", "equals", "Ljava/lang/Integer;", "v", "getNotificationFailureCnt$annotations", "()V", "Lcom/sumsub/sns/core/data/model/ReviewStatusType;", "F", "()Lcom/sumsub/sns/core/data/model/ReviewStatusType;", "getReviewStatus$annotations", "x", "getPriority$annotations", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "getCreateDate$annotations", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$f$c;", "B", "()Lcom/sumsub/sns/core/data/model/remote/response/d$c$f$c;", "getResult$annotations", "D", "getReviewId$annotations", "Ljava/lang/Boolean;", "z", "getReprocessing$annotations", "t", "getLevelName$annotations", "l", "getAutoChecked$annotations", "Ljava/lang/Long;", "r", "getElapsedSinceQueuedMs$annotations", "p", "getElapsedSincePendingMs$annotations", "<init>", "(Ljava/lang/Integer;Lcom/sumsub/sns/core/data/model/ReviewStatusType;Ljava/lang/Integer;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/remote/response/d$c$f$c;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/Integer;Lcom/sumsub/sns/core/data/model/ReviewStatusType;Ljava/lang/Integer;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/remote/response/d$c$f$c;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @j
        public static final class f {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            /* renamed from: a  reason: collision with root package name */
            private final Integer f34074a;

            /* renamed from: b  reason: collision with root package name */
            private final ReviewStatusType f34075b;

            /* renamed from: c  reason: collision with root package name */
            private final Integer f34076c;

            /* renamed from: d  reason: collision with root package name */
            private final String f34077d;

            /* renamed from: e  reason: collision with root package name */
            private final C0563c f34078e;

            /* renamed from: f  reason: collision with root package name */
            private final String f34079f;

            /* renamed from: g  reason: collision with root package name */
            private final Boolean f34080g;

            /* renamed from: h  reason: collision with root package name */
            private final String f34081h;

            /* renamed from: i  reason: collision with root package name */
            private final Boolean f34082i;

            /* renamed from: j  reason: collision with root package name */
            private final Long f34083j;

            /* renamed from: k  reason: collision with root package name */
            private final Long f34084k;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/response/ListApplicantsResponse.Data.Review.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$f;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<f> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f34085a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f34086b;

                static {
                    a aVar = new a();
                    f34085a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.response.ListApplicantsResponse.Data.Review", aVar, 11);
                    pluginGeneratedSerialDescriptor.k("notificationFailureCnt", true);
                    pluginGeneratedSerialDescriptor.k("reviewStatus", true);
                    pluginGeneratedSerialDescriptor.k("priority", true);
                    pluginGeneratedSerialDescriptor.k("createDate", true);
                    pluginGeneratedSerialDescriptor.k("reviewResult", true);
                    pluginGeneratedSerialDescriptor.k("reviewId", true);
                    pluginGeneratedSerialDescriptor.k("reprocessing", true);
                    pluginGeneratedSerialDescriptor.k("levelName", true);
                    pluginGeneratedSerialDescriptor.k("autoChecked", true);
                    pluginGeneratedSerialDescriptor.k("elapsedSinceQueuedMs", true);
                    pluginGeneratedSerialDescriptor.k("elapsedSincePendingMs", true);
                    f34086b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                /* JADX WARNING: Multi-variable type inference failed */
                @org.jetbrains.annotations.NotNull
                /* renamed from: a */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public com.sumsub.sns.core.data.model.remote.response.d.c.f deserialize(@org.jetbrains.annotations.NotNull yn.e r27) {
                    /*
                        r26 = this;
                        kotlinx.serialization.descriptors.f r0 = r26.getDescriptor()
                        r1 = r27
                        yn.c r1 = r1.b(r0)
                        boolean r2 = r1.o()
                        r3 = 10
                        r4 = 9
                        r5 = 7
                        r6 = 6
                        r7 = 5
                        r8 = 3
                        r9 = 8
                        r10 = 4
                        r11 = 2
                        r12 = 0
                        r13 = 1
                        r14 = 0
                        if (r2 == 0) goto L_0x005e
                        kotlinx.serialization.internal.r0 r2 = kotlinx.serialization.internal.r0.f43577a
                        java.lang.Object r12 = r1.p(r0, r12, r2, r14)
                        com.sumsub.sns.core.data.model.ReviewStatusType$a r15 = com.sumsub.sns.core.data.model.ReviewStatusType.a.f33627a
                        java.lang.Object r13 = r1.p(r0, r13, r15, r14)
                        java.lang.Object r2 = r1.p(r0, r11, r2, r14)
                        kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                        java.lang.Object r8 = r1.p(r0, r8, r11, r14)
                        com.sumsub.sns.core.data.model.remote.response.d$c$f$c$a r15 = com.sumsub.sns.core.data.model.remote.response.d.c.f.C0563c.a.f34092a
                        java.lang.Object r10 = r1.p(r0, r10, r15, r14)
                        java.lang.Object r7 = r1.p(r0, r7, r11, r14)
                        kotlinx.serialization.internal.i r15 = kotlinx.serialization.internal.i.f43529a
                        java.lang.Object r6 = r1.p(r0, r6, r15, r14)
                        java.lang.Object r5 = r1.p(r0, r5, r11, r14)
                        java.lang.Object r9 = r1.p(r0, r9, r15, r14)
                        kotlinx.serialization.internal.b1 r11 = kotlinx.serialization.internal.b1.f43468a
                        java.lang.Object r4 = r1.p(r0, r4, r11, r14)
                        java.lang.Object r3 = r1.p(r0, r3, r11, r14)
                        r11 = 2047(0x7ff, float:2.868E-42)
                        r14 = r12
                        r12 = 2047(0x7ff, float:2.868E-42)
                        goto L_0x0111
                    L_0x005e:
                        r5 = r14
                        r6 = r5
                        r7 = r6
                        r8 = r7
                        r9 = r8
                        r10 = r9
                        r11 = r10
                        r12 = r11
                        r13 = r12
                        r15 = r13
                        r2 = 0
                        r24 = 1
                    L_0x006b:
                        if (r24 == 0) goto L_0x0103
                        int r4 = r1.n(r0)
                        switch(r4) {
                            case -1: goto L_0x00fa;
                            case 0: goto L_0x00ea;
                            case 1: goto L_0x00df;
                            case 2: goto L_0x00d4;
                            case 3: goto L_0x00c9;
                            case 4: goto L_0x00be;
                            case 5: goto L_0x00b3;
                            case 6: goto L_0x00a8;
                            case 7: goto L_0x009c;
                            case 8: goto L_0x008f;
                            case 9: goto L_0x0084;
                            case 10: goto L_0x007a;
                            default: goto L_0x0074;
                        }
                    L_0x0074:
                        wn.r r0 = new wn.r
                        r0.<init>((int) r4)
                        throw r0
                    L_0x007a:
                        kotlinx.serialization.internal.b1 r4 = kotlinx.serialization.internal.b1.f43468a
                        java.lang.Object r9 = r1.p(r0, r3, r4, r9)
                        r2 = r2 | 1024(0x400, float:1.435E-42)
                        goto L_0x00f6
                    L_0x0084:
                        kotlinx.serialization.internal.b1 r4 = kotlinx.serialization.internal.b1.f43468a
                        r3 = 9
                        java.lang.Object r5 = r1.p(r0, r3, r4, r5)
                        r2 = r2 | 512(0x200, float:7.175E-43)
                        goto L_0x00f4
                    L_0x008f:
                        r3 = 9
                        kotlinx.serialization.internal.i r4 = kotlinx.serialization.internal.i.f43529a
                        r3 = 8
                        java.lang.Object r6 = r1.p(r0, r3, r4, r6)
                        r2 = r2 | 256(0x100, float:3.59E-43)
                        goto L_0x00f4
                    L_0x009c:
                        r3 = 8
                        kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                        r3 = 7
                        java.lang.Object r7 = r1.p(r0, r3, r4, r7)
                        r2 = r2 | 128(0x80, float:1.794E-43)
                        goto L_0x00f4
                    L_0x00a8:
                        r3 = 7
                        kotlinx.serialization.internal.i r4 = kotlinx.serialization.internal.i.f43529a
                        r3 = 6
                        java.lang.Object r10 = r1.p(r0, r3, r4, r10)
                        r2 = r2 | 64
                        goto L_0x00f4
                    L_0x00b3:
                        r3 = 6
                        kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                        r3 = 5
                        java.lang.Object r8 = r1.p(r0, r3, r4, r8)
                        r2 = r2 | 32
                        goto L_0x00f4
                    L_0x00be:
                        r3 = 5
                        com.sumsub.sns.core.data.model.remote.response.d$c$f$c$a r4 = com.sumsub.sns.core.data.model.remote.response.d.c.f.C0563c.a.f34092a
                        r3 = 4
                        java.lang.Object r11 = r1.p(r0, r3, r4, r11)
                        r2 = r2 | 16
                        goto L_0x00f4
                    L_0x00c9:
                        r3 = 4
                        kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                        r3 = 3
                        java.lang.Object r13 = r1.p(r0, r3, r4, r13)
                        r2 = r2 | 8
                        goto L_0x00f4
                    L_0x00d4:
                        r3 = 3
                        kotlinx.serialization.internal.r0 r4 = kotlinx.serialization.internal.r0.f43577a
                        r3 = 2
                        java.lang.Object r12 = r1.p(r0, r3, r4, r12)
                        r2 = r2 | 4
                        goto L_0x00f4
                    L_0x00df:
                        r3 = 2
                        com.sumsub.sns.core.data.model.ReviewStatusType$a r4 = com.sumsub.sns.core.data.model.ReviewStatusType.a.f33627a
                        r3 = 1
                        java.lang.Object r15 = r1.p(r0, r3, r4, r15)
                        r2 = r2 | 2
                        goto L_0x00f4
                    L_0x00ea:
                        r3 = 1
                        kotlinx.serialization.internal.r0 r4 = kotlinx.serialization.internal.r0.f43577a
                        r3 = 0
                        java.lang.Object r14 = r1.p(r0, r3, r4, r14)
                        r2 = r2 | 1
                    L_0x00f4:
                        r3 = 10
                    L_0x00f6:
                        r4 = 9
                        goto L_0x006b
                    L_0x00fa:
                        r3 = 0
                        r3 = 10
                        r4 = 9
                        r24 = 0
                        goto L_0x006b
                    L_0x0103:
                        r4 = r5
                        r5 = r7
                        r7 = r8
                        r3 = r9
                        r8 = r13
                        r13 = r15
                        r9 = r6
                        r6 = r10
                        r10 = r11
                        r25 = r12
                        r12 = r2
                        r2 = r25
                    L_0x0111:
                        r1.c(r0)
                        com.sumsub.sns.core.data.model.remote.response.d$c$f r0 = new com.sumsub.sns.core.data.model.remote.response.d$c$f
                        r1 = r14
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        r14 = r13
                        com.sumsub.sns.core.data.model.ReviewStatusType r14 = (com.sumsub.sns.core.data.model.ReviewStatusType) r14
                        r15 = r2
                        java.lang.Integer r15 = (java.lang.Integer) r15
                        r16 = r8
                        java.lang.String r16 = (java.lang.String) r16
                        r17 = r10
                        com.sumsub.sns.core.data.model.remote.response.d$c$f$c r17 = (com.sumsub.sns.core.data.model.remote.response.d.c.f.C0563c) r17
                        r18 = r7
                        java.lang.String r18 = (java.lang.String) r18
                        r19 = r6
                        java.lang.Boolean r19 = (java.lang.Boolean) r19
                        r20 = r5
                        java.lang.String r20 = (java.lang.String) r20
                        r21 = r9
                        java.lang.Boolean r21 = (java.lang.Boolean) r21
                        r22 = r4
                        java.lang.Long r22 = (java.lang.Long) r22
                        r23 = r3
                        java.lang.Long r23 = (java.lang.Long) r23
                        r24 = 0
                        r11 = r0
                        r13 = r1
                        r11.<init>((int) r12, (java.lang.Integer) r13, (com.sumsub.sns.core.data.model.ReviewStatusType) r14, (java.lang.Integer) r15, (java.lang.String) r16, (com.sumsub.sns.core.data.model.remote.response.d.c.f.C0563c) r17, (java.lang.String) r18, (java.lang.Boolean) r19, (java.lang.String) r20, (java.lang.Boolean) r21, (java.lang.Long) r22, (java.lang.Long) r23, (kotlinx.serialization.internal.z1) r24)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.d.c.f.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.response.d$c$f");
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    r0 r0Var = r0.f43577a;
                    e2 e2Var = e2.f43502a;
                    i iVar = i.f43529a;
                    b1 b1Var = b1.f43468a;
                    return new wn.c[]{xn.a.t(r0Var), xn.a.t(ReviewStatusType.a.f33627a), xn.a.t(r0Var), xn.a.t(e2Var), xn.a.t(C0563c.a.f34092a), xn.a.t(e2Var), xn.a.t(iVar), xn.a.t(e2Var), xn.a.t(iVar), xn.a.t(b1Var), xn.a.t(b1Var)};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f34086b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull f fVar2) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    f.a(fVar2, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$c$f$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$f;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<f> serializer() {
                    return a.f34085a;
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 52\u00020\u0001:\u0002\b\nBI\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b/\u00100B]\b\u0017\u0012\u0006\u00101\u001a\u00020\u0017\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0001\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b/\u00104J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u000b\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\rHÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0003JK\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\t\u0010\u0016\u001a\u00020\tHÖ\u0001J\t\u0010\u0018\u001a\u00020\u0017HÖ\u0001J\u0013\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u001c\u0012\u0004\b\"\u0010 \u001a\u0004\b!\u0010\u001eR\"\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006X\u0004¢\u0006\u0012\n\u0004\b\f\u0010#\u0012\u0004\b&\u0010 \u001a\u0004\b$\u0010%R(\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010'\u0012\u0004\b*\u0010 \u001a\u0004\b(\u0010)R\"\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010+\u0012\u0004\b.\u0010 \u001a\u0004\b,\u0010-¨\u00066"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$c$f$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "b", "Lcom/sumsub/sns/core/data/model/ReviewAnswerType;", "c", "", "d", "Lcom/sumsub/sns/core/data/model/ReviewRejectType;", "e", "moderationComment", "clientComment", "reviewAnswer", "rejectLabels", "reviewRejectType", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "getModerationComment$annotations", "()V", "f", "getClientComment$annotations", "Lcom/sumsub/sns/core/data/model/ReviewAnswerType;", "l", "()Lcom/sumsub/sns/core/data/model/ReviewAnswerType;", "getReviewAnswer$annotations", "Ljava/util/List;", "j", "()Ljava/util/List;", "getRejectLabels$annotations", "Lcom/sumsub/sns/core/data/model/ReviewRejectType;", "n", "()Lcom/sumsub/sns/core/data/model/ReviewRejectType;", "getReviewRejectType$annotations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/ReviewAnswerType;Ljava/util/List;Lcom/sumsub/sns/core/data/model/ReviewRejectType;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/ReviewAnswerType;Ljava/util/List;Lcom/sumsub/sns/core/data/model/ReviewRejectType;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            @j
            /* renamed from: com.sumsub.sns.core.data.model.remote.response.d$c$f$c  reason: collision with other inner class name */
            public static final class C0563c {
                @NotNull
                public static final b Companion = new b((DefaultConstructorMarker) null);

                /* renamed from: a  reason: collision with root package name */
                private final String f34087a;

                /* renamed from: b  reason: collision with root package name */
                private final String f34088b;

                /* renamed from: c  reason: collision with root package name */
                private final ReviewAnswerType f34089c;

                /* renamed from: d  reason: collision with root package name */
                private final List<String> f34090d;

                /* renamed from: e  reason: collision with root package name */
                private final ReviewRejectType f34091e;

                @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/response/ListApplicantsResponse.Data.Review.Result.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$f$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                /* renamed from: com.sumsub.sns.core.data.model.remote.response.d$c$f$c$a */
                public static final class a implements i0<C0563c> {
                    @NotNull

                    /* renamed from: a  reason: collision with root package name */
                    public static final a f34092a;

                    /* renamed from: b  reason: collision with root package name */
                    public static final /* synthetic */ kotlinx.serialization.descriptors.f f34093b;

                    static {
                        a aVar = new a();
                        f34092a = aVar;
                        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.response.ListApplicantsResponse.Data.Review.Result", aVar, 5);
                        pluginGeneratedSerialDescriptor.k("moderationComment", true);
                        pluginGeneratedSerialDescriptor.k("clientComment", true);
                        pluginGeneratedSerialDescriptor.k("reviewAnswer", true);
                        pluginGeneratedSerialDescriptor.k("rejectLabels", true);
                        pluginGeneratedSerialDescriptor.k("reviewRejectType", true);
                        f34093b = pluginGeneratedSerialDescriptor;
                    }

                    private a() {
                    }

                    /* JADX WARNING: Multi-variable type inference failed */
                    @org.jetbrains.annotations.NotNull
                    /* renamed from: a */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public com.sumsub.sns.core.data.model.remote.response.d.c.f.C0563c deserialize(@org.jetbrains.annotations.NotNull yn.e r17) {
                        /*
                            r16 = this;
                            kotlinx.serialization.descriptors.f r0 = r16.getDescriptor()
                            r1 = r17
                            yn.c r1 = r1.b(r0)
                            boolean r2 = r1.o()
                            r3 = 3
                            r4 = 4
                            r5 = 2
                            r6 = 0
                            r7 = 0
                            r8 = 1
                            if (r2 == 0) goto L_0x003c
                            kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                            java.lang.Object r6 = r1.p(r0, r6, r2, r7)
                            java.lang.Object r8 = r1.p(r0, r8, r2, r7)
                            com.sumsub.sns.core.data.model.ReviewAnswerType$a r9 = com.sumsub.sns.core.data.model.ReviewAnswerType.a.f33623a
                            java.lang.Object r5 = r1.p(r0, r5, r9, r7)
                            kotlinx.serialization.internal.f r9 = new kotlinx.serialization.internal.f
                            r9.<init>(r2)
                            java.lang.Object r2 = r1.p(r0, r3, r9, r7)
                            com.sumsub.sns.core.data.model.ReviewRejectType$a r3 = com.sumsub.sns.core.data.model.ReviewRejectType.a.f33625a
                            java.lang.Object r3 = r1.p(r0, r4, r3, r7)
                            r4 = 31
                            r10 = r5
                            r5 = 31
                            goto L_0x0094
                        L_0x003c:
                            r9 = r7
                            r10 = r9
                            r11 = r10
                            r12 = r11
                            r2 = 0
                            r13 = 1
                        L_0x0042:
                            if (r13 == 0) goto L_0x008f
                            int r14 = r1.n(r0)
                            r15 = -1
                            if (r14 == r15) goto L_0x008d
                            if (r14 == 0) goto L_0x0084
                            if (r14 == r8) goto L_0x007b
                            if (r14 == r5) goto L_0x0072
                            if (r14 == r3) goto L_0x0064
                            if (r14 != r4) goto L_0x005e
                            com.sumsub.sns.core.data.model.ReviewRejectType$a r14 = com.sumsub.sns.core.data.model.ReviewRejectType.a.f33625a
                            java.lang.Object r12 = r1.p(r0, r4, r14, r12)
                            r2 = r2 | 16
                            goto L_0x0042
                        L_0x005e:
                            wn.r r0 = new wn.r
                            r0.<init>((int) r14)
                            throw r0
                        L_0x0064:
                            kotlinx.serialization.internal.f r14 = new kotlinx.serialization.internal.f
                            kotlinx.serialization.internal.e2 r15 = kotlinx.serialization.internal.e2.f43502a
                            r14.<init>(r15)
                            java.lang.Object r11 = r1.p(r0, r3, r14, r11)
                            r2 = r2 | 8
                            goto L_0x0042
                        L_0x0072:
                            com.sumsub.sns.core.data.model.ReviewAnswerType$a r14 = com.sumsub.sns.core.data.model.ReviewAnswerType.a.f33623a
                            java.lang.Object r10 = r1.p(r0, r5, r14, r10)
                            r2 = r2 | 4
                            goto L_0x0042
                        L_0x007b:
                            kotlinx.serialization.internal.e2 r14 = kotlinx.serialization.internal.e2.f43502a
                            java.lang.Object r9 = r1.p(r0, r8, r14, r9)
                            r2 = r2 | 2
                            goto L_0x0042
                        L_0x0084:
                            kotlinx.serialization.internal.e2 r14 = kotlinx.serialization.internal.e2.f43502a
                            java.lang.Object r7 = r1.p(r0, r6, r14, r7)
                            r2 = r2 | 1
                            goto L_0x0042
                        L_0x008d:
                            r13 = 0
                            goto L_0x0042
                        L_0x008f:
                            r5 = r2
                            r6 = r7
                            r8 = r9
                            r2 = r11
                            r3 = r12
                        L_0x0094:
                            r1.c(r0)
                            com.sumsub.sns.core.data.model.remote.response.d$c$f$c r0 = new com.sumsub.sns.core.data.model.remote.response.d$c$f$c
                            java.lang.String r6 = (java.lang.String) r6
                            r7 = r8
                            java.lang.String r7 = (java.lang.String) r7
                            r8 = r10
                            com.sumsub.sns.core.data.model.ReviewAnswerType r8 = (com.sumsub.sns.core.data.model.ReviewAnswerType) r8
                            r9 = r2
                            java.util.List r9 = (java.util.List) r9
                            r10 = r3
                            com.sumsub.sns.core.data.model.ReviewRejectType r10 = (com.sumsub.sns.core.data.model.ReviewRejectType) r10
                            r11 = 0
                            r4 = r0
                            r4.<init>((int) r5, (java.lang.String) r6, (java.lang.String) r7, (com.sumsub.sns.core.data.model.ReviewAnswerType) r8, (java.util.List) r9, (com.sumsub.sns.core.data.model.ReviewRejectType) r10, (kotlinx.serialization.internal.z1) r11)
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.d.c.f.C0563c.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.response.d$c$f$c");
                    }

                    @NotNull
                    public wn.c<?>[] childSerializers() {
                        e2 e2Var = e2.f43502a;
                        return new wn.c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(ReviewAnswerType.a.f33623a), xn.a.t(new kotlinx.serialization.internal.f(e2Var)), xn.a.t(ReviewRejectType.a.f33625a)};
                    }

                    @NotNull
                    public kotlinx.serialization.descriptors.f getDescriptor() {
                        return f34093b;
                    }

                    @NotNull
                    public wn.c<?>[] typeParametersSerializers() {
                        return i0.a.a(this);
                    }

                    /* renamed from: a */
                    public void serialize(@NotNull yn.f fVar, @NotNull C0563c cVar) {
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.d b10 = fVar.b(descriptor);
                        C0563c.a(cVar, b10, descriptor);
                        b10.c(descriptor);
                    }
                }

                @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$c$f$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$f$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                /* renamed from: com.sumsub.sns.core.data.model.remote.response.d$c$f$c$b */
                public static final class b {
                    private b() {
                    }

                    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @NotNull
                    public final wn.c<C0563c> serializer() {
                        return a.f34092a;
                    }
                }

                public C0563c() {
                    this((String) null, (String) null, (ReviewAnswerType) null, (List) null, (ReviewRejectType) null, 31, (DefaultConstructorMarker) null);
                }

                public /* synthetic */ C0563c(int i10, String str, String str2, ReviewAnswerType reviewAnswerType, List list, ReviewRejectType reviewRejectType, z1 z1Var) {
                    if ((i10 & 0) != 0) {
                        p1.a(i10, 0, a.f34092a.getDescriptor());
                    }
                    if ((i10 & 1) == 0) {
                        this.f34087a = null;
                    } else {
                        this.f34087a = str;
                    }
                    if ((i10 & 2) == 0) {
                        this.f34088b = null;
                    } else {
                        this.f34088b = str2;
                    }
                    if ((i10 & 4) == 0) {
                        this.f34089c = null;
                    } else {
                        this.f34089c = reviewAnswerType;
                    }
                    if ((i10 & 8) == 0) {
                        this.f34090d = null;
                    } else {
                        this.f34090d = list;
                    }
                    if ((i10 & 16) == 0) {
                        this.f34091e = null;
                    } else {
                        this.f34091e = reviewRejectType;
                    }
                }

                public static /* synthetic */ C0563c a(C0563c cVar, String str, String str2, ReviewAnswerType reviewAnswerType, List<String> list, ReviewRejectType reviewRejectType, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = cVar.f34087a;
                    }
                    if ((i10 & 2) != 0) {
                        str2 = cVar.f34088b;
                    }
                    String str3 = str2;
                    if ((i10 & 4) != 0) {
                        reviewAnswerType = cVar.f34089c;
                    }
                    ReviewAnswerType reviewAnswerType2 = reviewAnswerType;
                    if ((i10 & 8) != 0) {
                        list = cVar.f34090d;
                    }
                    List<String> list2 = list;
                    if ((i10 & 16) != 0) {
                        reviewRejectType = cVar.f34091e;
                    }
                    return cVar.a(str, str3, reviewAnswerType2, list2, reviewRejectType);
                }

                public static final void a(@NotNull C0563c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                    boolean z10 = false;
                    if (dVar.z(fVar, 0) || cVar.f34087a != null) {
                        dVar.i(fVar, 0, e2.f43502a, cVar.f34087a);
                    }
                    if (dVar.z(fVar, 1) || cVar.f34088b != null) {
                        dVar.i(fVar, 1, e2.f43502a, cVar.f34088b);
                    }
                    if (dVar.z(fVar, 2) || cVar.f34089c != null) {
                        dVar.i(fVar, 2, ReviewAnswerType.a.f33623a, cVar.f34089c);
                    }
                    if (dVar.z(fVar, 3) || cVar.f34090d != null) {
                        dVar.i(fVar, 3, new kotlinx.serialization.internal.f(e2.f43502a), cVar.f34090d);
                    }
                    if (dVar.z(fVar, 4) || cVar.f34091e != null) {
                        z10 = true;
                    }
                    if (z10) {
                        dVar.i(fVar, 4, ReviewRejectType.a.f33625a, cVar.f34091e);
                    }
                }

                public static /* synthetic */ void g() {
                }

                public static /* synthetic */ void i() {
                }

                public static /* synthetic */ void k() {
                }

                public static /* synthetic */ void m() {
                }

                public static /* synthetic */ void o() {
                }

                @NotNull
                public final C0563c a(String str, String str2, ReviewAnswerType reviewAnswerType, List<String> list, ReviewRejectType reviewRejectType) {
                    return new C0563c(str, str2, reviewAnswerType, list, reviewRejectType);
                }

                public final String a() {
                    return this.f34087a;
                }

                public final String b() {
                    return this.f34088b;
                }

                public final ReviewAnswerType c() {
                    return this.f34089c;
                }

                public final List<String> d() {
                    return this.f34090d;
                }

                public final ReviewRejectType e() {
                    return this.f34091e;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0563c)) {
                        return false;
                    }
                    C0563c cVar = (C0563c) obj;
                    return Intrinsics.a(this.f34087a, cVar.f34087a) && Intrinsics.a(this.f34088b, cVar.f34088b) && this.f34089c == cVar.f34089c && Intrinsics.a(this.f34090d, cVar.f34090d) && this.f34091e == cVar.f34091e;
                }

                public final String f() {
                    return this.f34088b;
                }

                public final String h() {
                    return this.f34087a;
                }

                public int hashCode() {
                    String str = this.f34087a;
                    int i10 = 0;
                    int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.f34088b;
                    int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    ReviewAnswerType reviewAnswerType = this.f34089c;
                    int hashCode3 = (hashCode2 + (reviewAnswerType == null ? 0 : reviewAnswerType.hashCode())) * 31;
                    List<String> list = this.f34090d;
                    int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
                    ReviewRejectType reviewRejectType = this.f34091e;
                    if (reviewRejectType != null) {
                        i10 = reviewRejectType.hashCode();
                    }
                    return hashCode4 + i10;
                }

                public final List<String> j() {
                    return this.f34090d;
                }

                public final ReviewAnswerType l() {
                    return this.f34089c;
                }

                public final ReviewRejectType n() {
                    return this.f34091e;
                }

                @NotNull
                public String toString() {
                    return "Result(moderationComment=" + this.f34087a + ", clientComment=" + this.f34088b + ", reviewAnswer=" + this.f34089c + ", rejectLabels=" + this.f34090d + ", reviewRejectType=" + this.f34091e + ')';
                }

                public C0563c(String str, String str2, ReviewAnswerType reviewAnswerType, List<String> list, ReviewRejectType reviewRejectType) {
                    this.f34087a = str;
                    this.f34088b = str2;
                    this.f34089c = reviewAnswerType;
                    this.f34090d = list;
                    this.f34091e = reviewRejectType;
                }

                /* JADX WARNING: Illegal instructions before constructor call */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public /* synthetic */ C0563c(java.lang.String r5, java.lang.String r6, com.sumsub.sns.core.data.model.ReviewAnswerType r7, java.util.List r8, com.sumsub.sns.core.data.model.ReviewRejectType r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
                    /*
                        r4 = this;
                        r11 = r10 & 1
                        r0 = 0
                        if (r11 == 0) goto L_0x0007
                        r11 = r0
                        goto L_0x0008
                    L_0x0007:
                        r11 = r5
                    L_0x0008:
                        r5 = r10 & 2
                        if (r5 == 0) goto L_0x000e
                        r1 = r0
                        goto L_0x000f
                    L_0x000e:
                        r1 = r6
                    L_0x000f:
                        r5 = r10 & 4
                        if (r5 == 0) goto L_0x0015
                        r2 = r0
                        goto L_0x0016
                    L_0x0015:
                        r2 = r7
                    L_0x0016:
                        r5 = r10 & 8
                        if (r5 == 0) goto L_0x001c
                        r3 = r0
                        goto L_0x001d
                    L_0x001c:
                        r3 = r8
                    L_0x001d:
                        r5 = r10 & 16
                        if (r5 == 0) goto L_0x0023
                        r10 = r0
                        goto L_0x0024
                    L_0x0023:
                        r10 = r9
                    L_0x0024:
                        r5 = r4
                        r6 = r11
                        r7 = r1
                        r8 = r2
                        r9 = r3
                        r5.<init>(r6, r7, r8, r9, r10)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.d.c.f.C0563c.<init>(java.lang.String, java.lang.String, com.sumsub.sns.core.data.model.ReviewAnswerType, java.util.List, com.sumsub.sns.core.data.model.ReviewRejectType, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
                }
            }

            public f() {
                this((Integer) null, (ReviewStatusType) null, (Integer) null, (String) null, (C0563c) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Long) null, (Long) null, 2047, (DefaultConstructorMarker) null);
            }

            public /* synthetic */ f(int i10, Integer num, ReviewStatusType reviewStatusType, Integer num2, String str, C0563c cVar, String str2, Boolean bool, String str3, Boolean bool2, Long l10, Long l11, z1 z1Var) {
                if ((i10 & 0) != 0) {
                    p1.a(i10, 0, a.f34085a.getDescriptor());
                }
                if ((i10 & 1) == 0) {
                    this.f34074a = null;
                } else {
                    this.f34074a = num;
                }
                if ((i10 & 2) == 0) {
                    this.f34075b = null;
                } else {
                    this.f34075b = reviewStatusType;
                }
                if ((i10 & 4) == 0) {
                    this.f34076c = null;
                } else {
                    this.f34076c = num2;
                }
                if ((i10 & 8) == 0) {
                    this.f34077d = null;
                } else {
                    this.f34077d = str;
                }
                if ((i10 & 16) == 0) {
                    this.f34078e = null;
                } else {
                    this.f34078e = cVar;
                }
                if ((i10 & 32) == 0) {
                    this.f34079f = null;
                } else {
                    this.f34079f = str2;
                }
                if ((i10 & 64) == 0) {
                    this.f34080g = null;
                } else {
                    this.f34080g = bool;
                }
                if ((i10 & 128) == 0) {
                    this.f34081h = null;
                } else {
                    this.f34081h = str3;
                }
                if ((i10 & 256) == 0) {
                    this.f34082i = null;
                } else {
                    this.f34082i = bool2;
                }
                if ((i10 & 512) == 0) {
                    this.f34083j = null;
                } else {
                    this.f34083j = l10;
                }
                if ((i10 & 1024) == 0) {
                    this.f34084k = null;
                } else {
                    this.f34084k = l11;
                }
            }

            public static /* synthetic */ void A() {
            }

            public static /* synthetic */ void C() {
            }

            public static /* synthetic */ void E() {
            }

            public static /* synthetic */ void G() {
            }

            public static /* synthetic */ f a(f fVar, Integer num, ReviewStatusType reviewStatusType, Integer num2, String str, C0563c cVar, String str2, Boolean bool, String str3, Boolean bool2, Long l10, Long l11, int i10, Object obj) {
                f fVar2 = fVar;
                int i11 = i10;
                return fVar.a((i11 & 1) != 0 ? fVar2.f34074a : num, (i11 & 2) != 0 ? fVar2.f34075b : reviewStatusType, (i11 & 4) != 0 ? fVar2.f34076c : num2, (i11 & 8) != 0 ? fVar2.f34077d : str, (i11 & 16) != 0 ? fVar2.f34078e : cVar, (i11 & 32) != 0 ? fVar2.f34079f : str2, (i11 & 64) != 0 ? fVar2.f34080g : bool, (i11 & 128) != 0 ? fVar2.f34081h : str3, (i11 & 256) != 0 ? fVar2.f34082i : bool2, (i11 & 512) != 0 ? fVar2.f34083j : l10, (i11 & 1024) != 0 ? fVar2.f34084k : l11);
            }

            public static final void a(@NotNull f fVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar2) {
                boolean z10 = false;
                if (dVar.z(fVar2, 0) || fVar.f34074a != null) {
                    dVar.i(fVar2, 0, r0.f43577a, fVar.f34074a);
                }
                if (dVar.z(fVar2, 1) || fVar.f34075b != null) {
                    dVar.i(fVar2, 1, ReviewStatusType.a.f33627a, fVar.f34075b);
                }
                if (dVar.z(fVar2, 2) || fVar.f34076c != null) {
                    dVar.i(fVar2, 2, r0.f43577a, fVar.f34076c);
                }
                if (dVar.z(fVar2, 3) || fVar.f34077d != null) {
                    dVar.i(fVar2, 3, e2.f43502a, fVar.f34077d);
                }
                if (dVar.z(fVar2, 4) || fVar.f34078e != null) {
                    dVar.i(fVar2, 4, C0563c.a.f34092a, fVar.f34078e);
                }
                if (dVar.z(fVar2, 5) || fVar.f34079f != null) {
                    dVar.i(fVar2, 5, e2.f43502a, fVar.f34079f);
                }
                if (dVar.z(fVar2, 6) || fVar.f34080g != null) {
                    dVar.i(fVar2, 6, i.f43529a, fVar.f34080g);
                }
                if (dVar.z(fVar2, 7) || fVar.f34081h != null) {
                    dVar.i(fVar2, 7, e2.f43502a, fVar.f34081h);
                }
                if (dVar.z(fVar2, 8) || fVar.f34082i != null) {
                    dVar.i(fVar2, 8, i.f43529a, fVar.f34082i);
                }
                if (dVar.z(fVar2, 9) || fVar.f34083j != null) {
                    dVar.i(fVar2, 9, b1.f43468a, fVar.f34083j);
                }
                if (dVar.z(fVar2, 10) || fVar.f34084k != null) {
                    z10 = true;
                }
                if (z10) {
                    dVar.i(fVar2, 10, b1.f43468a, fVar.f34084k);
                }
            }

            public static /* synthetic */ void m() {
            }

            public static /* synthetic */ void o() {
            }

            public static /* synthetic */ void q() {
            }

            public static /* synthetic */ void s() {
            }

            public static /* synthetic */ void u() {
            }

            public static /* synthetic */ void w() {
            }

            public static /* synthetic */ void y() {
            }

            public final C0563c B() {
                return this.f34078e;
            }

            public final String D() {
                return this.f34079f;
            }

            public final ReviewStatusType F() {
                return this.f34075b;
            }

            @NotNull
            public final f a(Integer num, ReviewStatusType reviewStatusType, Integer num2, String str, C0563c cVar, String str2, Boolean bool, String str3, Boolean bool2, Long l10, Long l11) {
                return new f(num, reviewStatusType, num2, str, cVar, str2, bool, str3, bool2, l10, l11);
            }

            public final Integer a() {
                return this.f34074a;
            }

            public final Long b() {
                return this.f34083j;
            }

            public final Long c() {
                return this.f34084k;
            }

            public final ReviewStatusType d() {
                return this.f34075b;
            }

            public final Integer e() {
                return this.f34076c;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof f)) {
                    return false;
                }
                f fVar = (f) obj;
                return Intrinsics.a(this.f34074a, fVar.f34074a) && this.f34075b == fVar.f34075b && Intrinsics.a(this.f34076c, fVar.f34076c) && Intrinsics.a(this.f34077d, fVar.f34077d) && Intrinsics.a(this.f34078e, fVar.f34078e) && Intrinsics.a(this.f34079f, fVar.f34079f) && Intrinsics.a(this.f34080g, fVar.f34080g) && Intrinsics.a(this.f34081h, fVar.f34081h) && Intrinsics.a(this.f34082i, fVar.f34082i) && Intrinsics.a(this.f34083j, fVar.f34083j) && Intrinsics.a(this.f34084k, fVar.f34084k);
            }

            public final String f() {
                return this.f34077d;
            }

            public final C0563c g() {
                return this.f34078e;
            }

            public final String h() {
                return this.f34079f;
            }

            public int hashCode() {
                Integer num = this.f34074a;
                int i10 = 0;
                int hashCode = (num == null ? 0 : num.hashCode()) * 31;
                ReviewStatusType reviewStatusType = this.f34075b;
                int hashCode2 = (hashCode + (reviewStatusType == null ? 0 : reviewStatusType.hashCode())) * 31;
                Integer num2 = this.f34076c;
                int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
                String str = this.f34077d;
                int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
                C0563c cVar = this.f34078e;
                int hashCode5 = (hashCode4 + (cVar == null ? 0 : cVar.hashCode())) * 31;
                String str2 = this.f34079f;
                int hashCode6 = (hashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Boolean bool = this.f34080g;
                int hashCode7 = (hashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
                String str3 = this.f34081h;
                int hashCode8 = (hashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
                Boolean bool2 = this.f34082i;
                int hashCode9 = (hashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
                Long l10 = this.f34083j;
                int hashCode10 = (hashCode9 + (l10 == null ? 0 : l10.hashCode())) * 31;
                Long l11 = this.f34084k;
                if (l11 != null) {
                    i10 = l11.hashCode();
                }
                return hashCode10 + i10;
            }

            public final Boolean i() {
                return this.f34080g;
            }

            public final String j() {
                return this.f34081h;
            }

            public final Boolean k() {
                return this.f34082i;
            }

            public final Boolean l() {
                return this.f34082i;
            }

            public final String n() {
                return this.f34077d;
            }

            public final Long p() {
                return this.f34084k;
            }

            public final Long r() {
                return this.f34083j;
            }

            public final String t() {
                return this.f34081h;
            }

            @NotNull
            public String toString() {
                return "Review(notificationFailureCnt=" + this.f34074a + ", reviewStatus=" + this.f34075b + ", priority=" + this.f34076c + ", createDate=" + this.f34077d + ", result=" + this.f34078e + ", reviewId=" + this.f34079f + ", reprocessing=" + this.f34080g + ", levelName=" + this.f34081h + ", autoChecked=" + this.f34082i + ", elapsedSinceQueuedMs=" + this.f34083j + ", elapsedSincePendingMs=" + this.f34084k + ')';
            }

            public final Integer v() {
                return this.f34074a;
            }

            public final Integer x() {
                return this.f34076c;
            }

            public final Boolean z() {
                return this.f34080g;
            }

            public f(Integer num, ReviewStatusType reviewStatusType, Integer num2, String str, C0563c cVar, String str2, Boolean bool, String str3, Boolean bool2, Long l10, Long l11) {
                this.f34074a = num;
                this.f34075b = reviewStatusType;
                this.f34076c = num2;
                this.f34077d = str;
                this.f34078e = cVar;
                this.f34079f = str2;
                this.f34080g = bool;
                this.f34081h = str3;
                this.f34082i = bool2;
                this.f34083j = l10;
                this.f34084k = l11;
            }

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public /* synthetic */ f(java.lang.Integer r13, com.sumsub.sns.core.data.model.ReviewStatusType r14, java.lang.Integer r15, java.lang.String r16, com.sumsub.sns.core.data.model.remote.response.d.c.f.C0563c r17, java.lang.String r18, java.lang.Boolean r19, java.lang.String r20, java.lang.Boolean r21, java.lang.Long r22, java.lang.Long r23, int r24, kotlin.jvm.internal.DefaultConstructorMarker r25) {
                /*
                    r12 = this;
                    r0 = r24
                    r1 = r0 & 1
                    r2 = 0
                    if (r1 == 0) goto L_0x0009
                    r1 = r2
                    goto L_0x000a
                L_0x0009:
                    r1 = r13
                L_0x000a:
                    r3 = r0 & 2
                    if (r3 == 0) goto L_0x0010
                    r3 = r2
                    goto L_0x0011
                L_0x0010:
                    r3 = r14
                L_0x0011:
                    r4 = r0 & 4
                    if (r4 == 0) goto L_0x0017
                    r4 = r2
                    goto L_0x0018
                L_0x0017:
                    r4 = r15
                L_0x0018:
                    r5 = r0 & 8
                    if (r5 == 0) goto L_0x001e
                    r5 = r2
                    goto L_0x0020
                L_0x001e:
                    r5 = r16
                L_0x0020:
                    r6 = r0 & 16
                    if (r6 == 0) goto L_0x0026
                    r6 = r2
                    goto L_0x0028
                L_0x0026:
                    r6 = r17
                L_0x0028:
                    r7 = r0 & 32
                    if (r7 == 0) goto L_0x002e
                    r7 = r2
                    goto L_0x0030
                L_0x002e:
                    r7 = r18
                L_0x0030:
                    r8 = r0 & 64
                    if (r8 == 0) goto L_0x0036
                    r8 = r2
                    goto L_0x0038
                L_0x0036:
                    r8 = r19
                L_0x0038:
                    r9 = r0 & 128(0x80, float:1.794E-43)
                    if (r9 == 0) goto L_0x003e
                    r9 = r2
                    goto L_0x0040
                L_0x003e:
                    r9 = r20
                L_0x0040:
                    r10 = r0 & 256(0x100, float:3.59E-43)
                    if (r10 == 0) goto L_0x0046
                    r10 = r2
                    goto L_0x0048
                L_0x0046:
                    r10 = r21
                L_0x0048:
                    r11 = r0 & 512(0x200, float:7.175E-43)
                    if (r11 == 0) goto L_0x004e
                    r11 = r2
                    goto L_0x0050
                L_0x004e:
                    r11 = r22
                L_0x0050:
                    r0 = r0 & 1024(0x400, float:1.435E-42)
                    if (r0 == 0) goto L_0x0055
                    goto L_0x0057
                L_0x0055:
                    r2 = r23
                L_0x0057:
                    r13 = r12
                    r14 = r1
                    r15 = r3
                    r16 = r4
                    r17 = r5
                    r18 = r6
                    r19 = r7
                    r20 = r8
                    r21 = r9
                    r22 = r10
                    r23 = r11
                    r24 = r2
                    r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.d.c.f.<init>(java.lang.Integer, com.sumsub.sns.core.data.model.ReviewStatusType, java.lang.Integer, java.lang.String, com.sumsub.sns.core.data.model.remote.response.d$c$f$c, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.Boolean, java.lang.Long, java.lang.Long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
            }
        }

        public c() {
            this((List) null, 1, (DefaultConstructorMarker) null);
        }

        public /* synthetic */ c(int i10, List list, z1 z1Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, a.f34015a.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.f34014a = null;
            } else {
                this.f34014a = list;
            }
        }

        public static /* synthetic */ c a(c cVar, List<C0561d> list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = cVar.f34014a;
            }
            return cVar.a(list);
        }

        public static final void a(@NotNull c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
            if (dVar.z(fVar, 0) || cVar.f34014a != null) {
                dVar.i(fVar, 0, new kotlinx.serialization.internal.f(C0561d.a.f34053a), cVar.f34014a);
            }
        }

        public static /* synthetic */ void c() {
        }

        @NotNull
        public final c a(List<C0561d> list) {
            return new c(list);
        }

        public final List<C0561d> a() {
            return this.f34014a;
        }

        public final List<C0561d> b() {
            return this.f34014a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.a(this.f34014a, ((c) obj).f34014a);
        }

        public int hashCode() {
            List<C0561d> list = this.f34014a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(items=" + this.f34014a + ')';
        }

        public c(List<C0561d> list) {
            this.f34014a = list;
        }

        @Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 52\u00020\u0001:\u0003\b\f\u000fBm\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t¢\u0006\u0004\b/\u00100B\u0001\b\u0017\u0012\u0006\u00101\u001a\u00020\u001b\u0012\u0010\b\u0001\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0001\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t\u0012\u0010\b\u0001\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t\u0012\u0010\b\u0001\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t\u0012\u0010\b\u0001\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t\u0012\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b/\u00104J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tHÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tHÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tHÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tHÆ\u0003Jv\u0010\b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\b\u0010\u0019J\t\u0010\u001a\u001a\u00020\u000eHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001bHÖ\u0001J\u0013\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003R(\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\"\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006X\u0004¢\u0006\u0012\n\u0004\b\f\u0010$\u0012\u0004\b&\u0010#\u001a\u0004\b%\u0010\rR(\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u001f\u0012\u0004\b(\u0010#\u001a\u0004\b'\u0010!R(\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u001f\u0012\u0004\b*\u0010#\u001a\u0004\b)\u0010!R(\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u001f\u0012\u0004\b,\u0010#\u001a\u0004\b+\u0010!R(\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u001f\u0012\u0004\b.\u0010#\u001a\u0004\b-\u0010!¨\u00066"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$c$e;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$e$c;", "", "b", "()Ljava/lang/Boolean;", "", "c", "d", "e", "f", "docSets", "videoIdent", "videoIdentUploadTypes", "stepsOutsideVideoId", "includedCountries", "excludedCountries", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/sumsub/sns/core/data/model/remote/response/d$c$e;", "toString", "", "hashCode", "other", "equals", "Ljava/util/List;", "g", "()Ljava/util/List;", "getDocSets$annotations", "()V", "Ljava/lang/Boolean;", "o", "getVideoIdent$annotations", "q", "getVideoIdentUploadTypes$annotations", "m", "getStepsOutsideVideoId$annotations", "k", "getIncludedCountries$annotations", "i", "getExcludedCountries$annotations", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @j
        public static final class e {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            /* renamed from: a  reason: collision with root package name */
            private final List<C0562c> f34055a;

            /* renamed from: b  reason: collision with root package name */
            private final Boolean f34056b;

            /* renamed from: c  reason: collision with root package name */
            private final List<String> f34057c;

            /* renamed from: d  reason: collision with root package name */
            private final List<String> f34058d;

            /* renamed from: e  reason: collision with root package name */
            private final List<String> f34059e;

            /* renamed from: f  reason: collision with root package name */
            private final List<String> f34060f;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/response/ListApplicantsResponse.Data.RequiredIdDocs.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$e;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<e> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f34061a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f34062b;

                static {
                    a aVar = new a();
                    f34061a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.response.ListApplicantsResponse.Data.RequiredIdDocs", aVar, 6);
                    pluginGeneratedSerialDescriptor.k("docSets", true);
                    pluginGeneratedSerialDescriptor.k("videoIdent", true);
                    pluginGeneratedSerialDescriptor.k("videoIdentUploadTypes", true);
                    pluginGeneratedSerialDescriptor.k("stepsOutsideVideoId", true);
                    pluginGeneratedSerialDescriptor.k("includedCountries", true);
                    pluginGeneratedSerialDescriptor.k("excludedCountries", true);
                    f34062b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                /* JADX WARNING: Multi-variable type inference failed */
                @org.jetbrains.annotations.NotNull
                /* renamed from: a */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public com.sumsub.sns.core.data.model.remote.response.d.c.e deserialize(@org.jetbrains.annotations.NotNull yn.e r19) {
                    /*
                        r18 = this;
                        kotlinx.serialization.descriptors.f r0 = r18.getDescriptor()
                        r1 = r19
                        yn.c r1 = r1.b(r0)
                        boolean r2 = r1.o()
                        r3 = 5
                        r4 = 3
                        r5 = 4
                        r6 = 2
                        r7 = 0
                        r8 = 1
                        r9 = 0
                        if (r2 == 0) goto L_0x0054
                        kotlinx.serialization.internal.f r2 = new kotlinx.serialization.internal.f
                        com.sumsub.sns.core.data.model.remote.response.d$c$e$c$a r10 = com.sumsub.sns.core.data.model.remote.response.d.c.e.C0562c.a.f34072a
                        r2.<init>(r10)
                        java.lang.Object r2 = r1.p(r0, r7, r2, r9)
                        kotlinx.serialization.internal.i r7 = kotlinx.serialization.internal.i.f43529a
                        java.lang.Object r7 = r1.p(r0, r8, r7, r9)
                        kotlinx.serialization.internal.f r8 = new kotlinx.serialization.internal.f
                        kotlinx.serialization.internal.e2 r10 = kotlinx.serialization.internal.e2.f43502a
                        r8.<init>(r10)
                        java.lang.Object r6 = r1.p(r0, r6, r8, r9)
                        kotlinx.serialization.internal.f r8 = new kotlinx.serialization.internal.f
                        r8.<init>(r10)
                        java.lang.Object r4 = r1.p(r0, r4, r8, r9)
                        kotlinx.serialization.internal.f r8 = new kotlinx.serialization.internal.f
                        r8.<init>(r10)
                        java.lang.Object r5 = r1.p(r0, r5, r8, r9)
                        kotlinx.serialization.internal.f r8 = new kotlinx.serialization.internal.f
                        r8.<init>(r10)
                        java.lang.Object r3 = r1.p(r0, r3, r8, r9)
                        r8 = 63
                        r9 = 63
                        goto L_0x00ce
                    L_0x0054:
                        r10 = r9
                        r11 = r10
                        r12 = r11
                        r13 = r12
                        r14 = r13
                        r2 = 0
                        r15 = 1
                    L_0x005b:
                        if (r15 == 0) goto L_0x00c4
                        int r7 = r1.n(r0)
                        switch(r7) {
                            case -1: goto L_0x00bf;
                            case 0: goto L_0x00ae;
                            case 1: goto L_0x00a4;
                            case 2: goto L_0x0094;
                            case 3: goto L_0x0086;
                            case 4: goto L_0x0078;
                            case 5: goto L_0x006a;
                            default: goto L_0x0064;
                        }
                    L_0x0064:
                        wn.r r0 = new wn.r
                        r0.<init>((int) r7)
                        throw r0
                    L_0x006a:
                        kotlinx.serialization.internal.f r7 = new kotlinx.serialization.internal.f
                        kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
                        r7.<init>(r8)
                        java.lang.Object r14 = r1.p(r0, r3, r7, r14)
                        r2 = r2 | 32
                        goto L_0x00a1
                    L_0x0078:
                        kotlinx.serialization.internal.f r7 = new kotlinx.serialization.internal.f
                        kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
                        r7.<init>(r8)
                        java.lang.Object r13 = r1.p(r0, r5, r7, r13)
                        r2 = r2 | 16
                        goto L_0x00a1
                    L_0x0086:
                        kotlinx.serialization.internal.f r7 = new kotlinx.serialization.internal.f
                        kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
                        r7.<init>(r8)
                        java.lang.Object r12 = r1.p(r0, r4, r7, r12)
                        r2 = r2 | 8
                        goto L_0x00a1
                    L_0x0094:
                        kotlinx.serialization.internal.f r7 = new kotlinx.serialization.internal.f
                        kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
                        r7.<init>(r8)
                        java.lang.Object r11 = r1.p(r0, r6, r7, r11)
                        r2 = r2 | 4
                    L_0x00a1:
                        r7 = 0
                        r8 = 1
                        goto L_0x005b
                    L_0x00a4:
                        kotlinx.serialization.internal.i r7 = kotlinx.serialization.internal.i.f43529a
                        r8 = 1
                        java.lang.Object r10 = r1.p(r0, r8, r7, r10)
                        r2 = r2 | 2
                        goto L_0x00bd
                    L_0x00ae:
                        kotlinx.serialization.internal.f r7 = new kotlinx.serialization.internal.f
                        com.sumsub.sns.core.data.model.remote.response.d$c$e$c$a r3 = com.sumsub.sns.core.data.model.remote.response.d.c.e.C0562c.a.f34072a
                        r7.<init>(r3)
                        r3 = 0
                        java.lang.Object r9 = r1.p(r0, r3, r7, r9)
                        r2 = r2 | 1
                        r3 = 5
                    L_0x00bd:
                        r7 = 0
                        goto L_0x005b
                    L_0x00bf:
                        r3 = 0
                        r3 = 5
                        r7 = 0
                        r15 = 0
                        goto L_0x005b
                    L_0x00c4:
                        r7 = r10
                        r6 = r11
                        r4 = r12
                        r5 = r13
                        r3 = r14
                        r17 = r9
                        r9 = r2
                        r2 = r17
                    L_0x00ce:
                        r1.c(r0)
                        com.sumsub.sns.core.data.model.remote.response.d$c$e r0 = new com.sumsub.sns.core.data.model.remote.response.d$c$e
                        r10 = r2
                        java.util.List r10 = (java.util.List) r10
                        r11 = r7
                        java.lang.Boolean r11 = (java.lang.Boolean) r11
                        r12 = r6
                        java.util.List r12 = (java.util.List) r12
                        r13 = r4
                        java.util.List r13 = (java.util.List) r13
                        r14 = r5
                        java.util.List r14 = (java.util.List) r14
                        r15 = r3
                        java.util.List r15 = (java.util.List) r15
                        r16 = 0
                        r8 = r0
                        r8.<init>((int) r9, (java.util.List) r10, (java.lang.Boolean) r11, (java.util.List) r12, (java.util.List) r13, (java.util.List) r14, (java.util.List) r15, (kotlinx.serialization.internal.z1) r16)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.d.c.e.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.response.d$c$e");
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    e2 e2Var = e2.f43502a;
                    return new wn.c[]{xn.a.t(new kotlinx.serialization.internal.f(C0562c.a.f34072a)), xn.a.t(i.f43529a), xn.a.t(new kotlinx.serialization.internal.f(e2Var)), xn.a.t(new kotlinx.serialization.internal.f(e2Var)), xn.a.t(new kotlinx.serialization.internal.f(e2Var)), xn.a.t(new kotlinx.serialization.internal.f(e2Var))};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f34062b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull e eVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    e.a(eVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$c$e$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$e;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<e> serializer() {
                    return a.f34061a;
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 B2\u00020\u0001:\u0002\b\u000bB\u0001\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b<\u0010=B\u0001\b\u0017\u0012\u0006\u0010>\u001a\u00020 \u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0001\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\n\u0012\u0010\b\u0001\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0001\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n\u0012\u0010\b\u0001\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\t\u0012\b\u0010@\u001a\u0004\u0018\u00010?¢\u0006\u0004\b<\u0010AJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u000b\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\nHÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nHÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\nHÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0001\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\n2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\u001f\u001a\u00020\tHÖ\u0001J\t\u0010!\u001a\u00020 HÖ\u0001J\u0013\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010%\u0012\u0004\b(\u0010)\u001a\u0004\b&\u0010'R(\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010*\u0012\u0004\b-\u0010)\u001a\u0004\b+\u0010,R(\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\r\u0010*\u0012\u0004\b/\u0010)\u001a\u0004\b.\u0010,R\"\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010%\u0012\u0004\b1\u0010)\u001a\u0004\b0\u0010'R(\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010*\u0012\u0004\b3\u0010)\u001a\u0004\b2\u0010,R(\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010*\u0012\u0004\b5\u0010)\u001a\u0004\b4\u0010,R\"\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010%\u0012\u0004\b7\u0010)\u001a\u0004\b6\u0010'R\"\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010%\u0012\u0004\b9\u0010)\u001a\u0004\b8\u0010'R\"\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010%\u0012\u0004\b;\u0010)\u001a\u0004\b:\u0010'¨\u0006C"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$c$e$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "", "b", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "c", "d", "Lcom/sumsub/sns/core/data/model/h$d;", "e", "Lcom/sumsub/sns/core/data/model/h$c;", "f", "g", "h", "i", "idDocSetType", "types", "sides", "videoRequired", "fields", "customFields", "questionnaireId", "questionnaireDefId", "captureMode", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "getIdDocSetType$annotations", "()V", "Ljava/util/List;", "x", "()Ljava/util/List;", "getTypes$annotations", "v", "getSides$annotations", "z", "getVideoRequired$annotations", "n", "getFields$annotations", "l", "getCustomFields$annotations", "t", "getQuestionnaireId$annotations", "r", "getQuestionnaireDefId$annotations", "j", "getCaptureMode$annotations", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            @j
            /* renamed from: com.sumsub.sns.core.data.model.remote.response.d$c$e$c  reason: collision with other inner class name */
            public static final class C0562c {
                @NotNull
                public static final b Companion = new b((DefaultConstructorMarker) null);

                /* renamed from: a  reason: collision with root package name */
                private final String f34063a;

                /* renamed from: b  reason: collision with root package name */
                private final List<String> f34064b;

                /* renamed from: c  reason: collision with root package name */
                private final List<IdentitySide> f34065c;

                /* renamed from: d  reason: collision with root package name */
                private final String f34066d;

                /* renamed from: e  reason: collision with root package name */
                private final List<h.d> f34067e;

                /* renamed from: f  reason: collision with root package name */
                private final List<h.c> f34068f;

                /* renamed from: g  reason: collision with root package name */
                private final String f34069g;

                /* renamed from: h  reason: collision with root package name */
                private final String f34070h;

                /* renamed from: i  reason: collision with root package name */
                private final String f34071i;

                @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/response/ListApplicantsResponse.Data.RequiredIdDocs.DocSetsItem.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$e$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                /* renamed from: com.sumsub.sns.core.data.model.remote.response.d$c$e$c$a */
                public static final class a implements i0<C0562c> {
                    @NotNull

                    /* renamed from: a  reason: collision with root package name */
                    public static final a f34072a;

                    /* renamed from: b  reason: collision with root package name */
                    public static final /* synthetic */ kotlinx.serialization.descriptors.f f34073b;

                    static {
                        a aVar = new a();
                        f34072a = aVar;
                        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.response.ListApplicantsResponse.Data.RequiredIdDocs.DocSetsItem", aVar, 9);
                        pluginGeneratedSerialDescriptor.k("idDocSetType", true);
                        pluginGeneratedSerialDescriptor.k("types", true);
                        pluginGeneratedSerialDescriptor.k("subTypes", true);
                        pluginGeneratedSerialDescriptor.k("videoRequired", true);
                        pluginGeneratedSerialDescriptor.k("fields", true);
                        pluginGeneratedSerialDescriptor.k("customFields", true);
                        pluginGeneratedSerialDescriptor.k("questionnaireId", true);
                        pluginGeneratedSerialDescriptor.k("questionnaireDefId", true);
                        pluginGeneratedSerialDescriptor.k("captureMode", true);
                        f34073b = pluginGeneratedSerialDescriptor;
                    }

                    private a() {
                    }

                    /* JADX WARNING: Multi-variable type inference failed */
                    @org.jetbrains.annotations.NotNull
                    /* renamed from: a */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public com.sumsub.sns.core.data.model.remote.response.d.c.e.C0562c deserialize(@org.jetbrains.annotations.NotNull yn.e r22) {
                        /*
                            r21 = this;
                            kotlinx.serialization.descriptors.f r0 = r21.getDescriptor()
                            r1 = r22
                            yn.c r1 = r1.b(r0)
                            boolean r2 = r1.o()
                            r3 = 7
                            r4 = 6
                            r5 = 5
                            r6 = 3
                            r7 = 8
                            r8 = 4
                            r9 = 2
                            r10 = 0
                            r11 = 1
                            r12 = 0
                            if (r2 == 0) goto L_0x0063
                            kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                            java.lang.Object r10 = r1.p(r0, r10, r2, r12)
                            kotlinx.serialization.internal.f r13 = new kotlinx.serialization.internal.f
                            r13.<init>(r2)
                            java.lang.Object r11 = r1.p(r0, r11, r13, r12)
                            kotlinx.serialization.internal.f r13 = new kotlinx.serialization.internal.f
                            com.sumsub.sns.core.data.model.IdentitySide$a r14 = com.sumsub.sns.core.data.model.IdentitySide.a.f33617a
                            r13.<init>(r14)
                            java.lang.Object r9 = r1.p(r0, r9, r13, r12)
                            java.lang.Object r6 = r1.p(r0, r6, r2, r12)
                            kotlinx.serialization.internal.f r13 = new kotlinx.serialization.internal.f
                            com.sumsub.sns.core.data.model.h$d$a r14 = com.sumsub.sns.core.data.model.h.d.a.f33848a
                            r13.<init>(r14)
                            java.lang.Object r8 = r1.p(r0, r8, r13, r12)
                            kotlinx.serialization.internal.f r13 = new kotlinx.serialization.internal.f
                            com.sumsub.sns.core.data.model.h$c$a r14 = com.sumsub.sns.core.data.model.h.c.a.f33839a
                            r13.<init>(r14)
                            java.lang.Object r5 = r1.p(r0, r5, r13, r12)
                            java.lang.Object r4 = r1.p(r0, r4, r2, r12)
                            java.lang.Object r3 = r1.p(r0, r3, r2, r12)
                            java.lang.Object r2 = r1.p(r0, r7, r2, r12)
                            r7 = 511(0x1ff, float:7.16E-43)
                            r12 = r10
                            r10 = r8
                            r8 = 511(0x1ff, float:7.16E-43)
                            goto L_0x0102
                        L_0x0063:
                            r6 = r12
                            r8 = r6
                            r9 = r8
                            r10 = r9
                            r11 = r10
                            r13 = r11
                            r14 = r13
                            r15 = r14
                            r2 = 0
                            r19 = 1
                        L_0x006e:
                            if (r19 == 0) goto L_0x00f7
                            int r5 = r1.n(r0)
                            switch(r5) {
                                case -1: goto L_0x00f0;
                                case 0: goto L_0x00e2;
                                case 1: goto L_0x00d2;
                                case 2: goto L_0x00c2;
                                case 3: goto L_0x00b7;
                                case 4: goto L_0x00a7;
                                case 5: goto L_0x0098;
                                case 6: goto L_0x008f;
                                case 7: goto L_0x0086;
                                case 8: goto L_0x007d;
                                default: goto L_0x0077;
                            }
                        L_0x0077:
                            wn.r r0 = new wn.r
                            r0.<init>((int) r5)
                            throw r0
                        L_0x007d:
                            kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                            java.lang.Object r8 = r1.p(r0, r7, r5, r8)
                            r2 = r2 | 256(0x100, float:3.59E-43)
                            goto L_0x00ed
                        L_0x0086:
                            kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                            java.lang.Object r6 = r1.p(r0, r3, r5, r6)
                            r2 = r2 | 128(0x80, float:1.794E-43)
                            goto L_0x00ed
                        L_0x008f:
                            kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                            java.lang.Object r9 = r1.p(r0, r4, r5, r9)
                            r2 = r2 | 64
                            goto L_0x00ed
                        L_0x0098:
                            kotlinx.serialization.internal.f r5 = new kotlinx.serialization.internal.f
                            com.sumsub.sns.core.data.model.h$c$a r3 = com.sumsub.sns.core.data.model.h.c.a.f33839a
                            r5.<init>(r3)
                            r3 = 5
                            java.lang.Object r11 = r1.p(r0, r3, r5, r11)
                            r2 = r2 | 32
                            goto L_0x00ec
                        L_0x00a7:
                            r3 = 5
                            kotlinx.serialization.internal.f r5 = new kotlinx.serialization.internal.f
                            com.sumsub.sns.core.data.model.h$d$a r3 = com.sumsub.sns.core.data.model.h.d.a.f33848a
                            r5.<init>(r3)
                            r3 = 4
                            java.lang.Object r10 = r1.p(r0, r3, r5, r10)
                            r2 = r2 | 16
                            goto L_0x00ec
                        L_0x00b7:
                            r3 = 4
                            kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                            r3 = 3
                            java.lang.Object r15 = r1.p(r0, r3, r5, r15)
                            r2 = r2 | 8
                            goto L_0x00ec
                        L_0x00c2:
                            r3 = 3
                            kotlinx.serialization.internal.f r5 = new kotlinx.serialization.internal.f
                            com.sumsub.sns.core.data.model.IdentitySide$a r3 = com.sumsub.sns.core.data.model.IdentitySide.a.f33617a
                            r5.<init>(r3)
                            r3 = 2
                            java.lang.Object r14 = r1.p(r0, r3, r5, r14)
                            r2 = r2 | 4
                            goto L_0x00ec
                        L_0x00d2:
                            r3 = 2
                            kotlinx.serialization.internal.f r5 = new kotlinx.serialization.internal.f
                            kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                            r5.<init>(r3)
                            r3 = 1
                            java.lang.Object r13 = r1.p(r0, r3, r5, r13)
                            r2 = r2 | 2
                            goto L_0x00ec
                        L_0x00e2:
                            r3 = 1
                            kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                            r3 = 0
                            java.lang.Object r12 = r1.p(r0, r3, r5, r12)
                            r2 = r2 | 1
                        L_0x00ec:
                            r3 = 7
                        L_0x00ed:
                            r5 = 5
                            goto L_0x006e
                        L_0x00f0:
                            r3 = 0
                            r3 = 7
                            r5 = 5
                            r19 = 0
                            goto L_0x006e
                        L_0x00f7:
                            r3 = r6
                            r4 = r9
                            r5 = r11
                            r11 = r13
                            r9 = r14
                            r6 = r15
                            r20 = r8
                            r8 = r2
                            r2 = r20
                        L_0x0102:
                            r1.c(r0)
                            com.sumsub.sns.core.data.model.remote.response.d$c$e$c r0 = new com.sumsub.sns.core.data.model.remote.response.d$c$e$c
                            r1 = r12
                            java.lang.String r1 = (java.lang.String) r1
                            java.util.List r11 = (java.util.List) r11
                            r12 = r9
                            java.util.List r12 = (java.util.List) r12
                            java.lang.String r6 = (java.lang.String) r6
                            r13 = r10
                            java.util.List r13 = (java.util.List) r13
                            r14 = r5
                            java.util.List r14 = (java.util.List) r14
                            r15 = r4
                            java.lang.String r15 = (java.lang.String) r15
                            r16 = r3
                            java.lang.String r16 = (java.lang.String) r16
                            r17 = r2
                            java.lang.String r17 = (java.lang.String) r17
                            r18 = 0
                            r7 = r0
                            r9 = r1
                            r10 = r11
                            r11 = r12
                            r12 = r6
                            r7.<init>((int) r8, (java.lang.String) r9, (java.util.List) r10, (java.util.List) r11, (java.lang.String) r12, (java.util.List) r13, (java.util.List) r14, (java.lang.String) r15, (java.lang.String) r16, (java.lang.String) r17, (kotlinx.serialization.internal.z1) r18)
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.d.c.e.C0562c.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.response.d$c$e$c");
                    }

                    @NotNull
                    public wn.c<?>[] childSerializers() {
                        e2 e2Var = e2.f43502a;
                        return new wn.c[]{xn.a.t(e2Var), xn.a.t(new kotlinx.serialization.internal.f(e2Var)), xn.a.t(new kotlinx.serialization.internal.f(IdentitySide.a.f33617a)), xn.a.t(e2Var), xn.a.t(new kotlinx.serialization.internal.f(h.d.a.f33848a)), xn.a.t(new kotlinx.serialization.internal.f(h.c.a.f33839a)), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var)};
                    }

                    @NotNull
                    public kotlinx.serialization.descriptors.f getDescriptor() {
                        return f34073b;
                    }

                    @NotNull
                    public wn.c<?>[] typeParametersSerializers() {
                        return i0.a.a(this);
                    }

                    /* renamed from: a */
                    public void serialize(@NotNull yn.f fVar, @NotNull C0562c cVar) {
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.d b10 = fVar.b(descriptor);
                        C0562c.a(cVar, b10, descriptor);
                        b10.c(descriptor);
                    }
                }

                @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$c$e$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$e$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                /* renamed from: com.sumsub.sns.core.data.model.remote.response.d$c$e$c$b */
                public static final class b {
                    private b() {
                    }

                    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @NotNull
                    public final wn.c<C0562c> serializer() {
                        return a.f34072a;
                    }
                }

                public C0562c() {
                    this((String) null, (List) null, (List) null, (String) null, (List) null, (List) null, (String) null, (String) null, (String) null, 511, (DefaultConstructorMarker) null);
                }

                public /* synthetic */ C0562c(int i10, String str, List list, List list2, String str2, List list3, List list4, String str3, String str4, String str5, z1 z1Var) {
                    if ((i10 & 0) != 0) {
                        p1.a(i10, 0, a.f34072a.getDescriptor());
                    }
                    if ((i10 & 1) == 0) {
                        this.f34063a = null;
                    } else {
                        this.f34063a = str;
                    }
                    if ((i10 & 2) == 0) {
                        this.f34064b = null;
                    } else {
                        this.f34064b = list;
                    }
                    if ((i10 & 4) == 0) {
                        this.f34065c = null;
                    } else {
                        this.f34065c = list2;
                    }
                    if ((i10 & 8) == 0) {
                        this.f34066d = null;
                    } else {
                        this.f34066d = str2;
                    }
                    if ((i10 & 16) == 0) {
                        this.f34067e = null;
                    } else {
                        this.f34067e = list3;
                    }
                    if ((i10 & 32) == 0) {
                        this.f34068f = null;
                    } else {
                        this.f34068f = list4;
                    }
                    if ((i10 & 64) == 0) {
                        this.f34069g = null;
                    } else {
                        this.f34069g = str3;
                    }
                    if ((i10 & 128) == 0) {
                        this.f34070h = null;
                    } else {
                        this.f34070h = str4;
                    }
                    if ((i10 & 256) == 0) {
                        this.f34071i = null;
                    } else {
                        this.f34071i = str5;
                    }
                }

                public static /* synthetic */ void A() {
                }

                public static /* synthetic */ C0562c a(C0562c cVar, String str, List list, List list2, String str2, List list3, List list4, String str3, String str4, String str5, int i10, Object obj) {
                    C0562c cVar2 = cVar;
                    int i11 = i10;
                    return cVar.a((i11 & 1) != 0 ? cVar2.f34063a : str, (i11 & 2) != 0 ? cVar2.f34064b : list, (i11 & 4) != 0 ? cVar2.f34065c : list2, (i11 & 8) != 0 ? cVar2.f34066d : str2, (i11 & 16) != 0 ? cVar2.f34067e : list3, (i11 & 32) != 0 ? cVar2.f34068f : list4, (i11 & 64) != 0 ? cVar2.f34069g : str3, (i11 & 128) != 0 ? cVar2.f34070h : str4, (i11 & 256) != 0 ? cVar2.f34071i : str5);
                }

                public static final void a(@NotNull C0562c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                    boolean z10 = false;
                    if (dVar.z(fVar, 0) || cVar.f34063a != null) {
                        dVar.i(fVar, 0, e2.f43502a, cVar.f34063a);
                    }
                    if (dVar.z(fVar, 1) || cVar.f34064b != null) {
                        dVar.i(fVar, 1, new kotlinx.serialization.internal.f(e2.f43502a), cVar.f34064b);
                    }
                    if (dVar.z(fVar, 2) || cVar.f34065c != null) {
                        dVar.i(fVar, 2, new kotlinx.serialization.internal.f(IdentitySide.a.f33617a), cVar.f34065c);
                    }
                    if (dVar.z(fVar, 3) || cVar.f34066d != null) {
                        dVar.i(fVar, 3, e2.f43502a, cVar.f34066d);
                    }
                    if (dVar.z(fVar, 4) || cVar.f34067e != null) {
                        dVar.i(fVar, 4, new kotlinx.serialization.internal.f(h.d.a.f33848a), cVar.f34067e);
                    }
                    if (dVar.z(fVar, 5) || cVar.f34068f != null) {
                        dVar.i(fVar, 5, new kotlinx.serialization.internal.f(h.c.a.f33839a), cVar.f34068f);
                    }
                    if (dVar.z(fVar, 6) || cVar.f34069g != null) {
                        dVar.i(fVar, 6, e2.f43502a, cVar.f34069g);
                    }
                    if (dVar.z(fVar, 7) || cVar.f34070h != null) {
                        dVar.i(fVar, 7, e2.f43502a, cVar.f34070h);
                    }
                    if (dVar.z(fVar, 8) || cVar.f34071i != null) {
                        z10 = true;
                    }
                    if (z10) {
                        dVar.i(fVar, 8, e2.f43502a, cVar.f34071i);
                    }
                }

                public static /* synthetic */ void k() {
                }

                public static /* synthetic */ void m() {
                }

                public static /* synthetic */ void o() {
                }

                public static /* synthetic */ void q() {
                }

                public static /* synthetic */ void s() {
                }

                public static /* synthetic */ void u() {
                }

                public static /* synthetic */ void w() {
                }

                public static /* synthetic */ void y() {
                }

                @NotNull
                public final C0562c a(String str, List<String> list, List<? extends IdentitySide> list2, String str2, List<h.d> list3, List<h.c> list4, String str3, String str4, String str5) {
                    return new C0562c(str, list, list2, str2, list3, list4, str3, str4, str5);
                }

                public final String a() {
                    return this.f34063a;
                }

                public final List<String> b() {
                    return this.f34064b;
                }

                public final List<IdentitySide> c() {
                    return this.f34065c;
                }

                public final String d() {
                    return this.f34066d;
                }

                public final List<h.d> e() {
                    return this.f34067e;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0562c)) {
                        return false;
                    }
                    C0562c cVar = (C0562c) obj;
                    return Intrinsics.a(this.f34063a, cVar.f34063a) && Intrinsics.a(this.f34064b, cVar.f34064b) && Intrinsics.a(this.f34065c, cVar.f34065c) && Intrinsics.a(this.f34066d, cVar.f34066d) && Intrinsics.a(this.f34067e, cVar.f34067e) && Intrinsics.a(this.f34068f, cVar.f34068f) && Intrinsics.a(this.f34069g, cVar.f34069g) && Intrinsics.a(this.f34070h, cVar.f34070h) && Intrinsics.a(this.f34071i, cVar.f34071i);
                }

                public final List<h.c> f() {
                    return this.f34068f;
                }

                public final String g() {
                    return this.f34069g;
                }

                public final String h() {
                    return this.f34070h;
                }

                public int hashCode() {
                    String str = this.f34063a;
                    int i10 = 0;
                    int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                    List<String> list = this.f34064b;
                    int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
                    List<IdentitySide> list2 = this.f34065c;
                    int hashCode3 = (hashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
                    String str2 = this.f34066d;
                    int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
                    List<h.d> list3 = this.f34067e;
                    int hashCode5 = (hashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
                    List<h.c> list4 = this.f34068f;
                    int hashCode6 = (hashCode5 + (list4 == null ? 0 : list4.hashCode())) * 31;
                    String str3 = this.f34069g;
                    int hashCode7 = (hashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
                    String str4 = this.f34070h;
                    int hashCode8 = (hashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
                    String str5 = this.f34071i;
                    if (str5 != null) {
                        i10 = str5.hashCode();
                    }
                    return hashCode8 + i10;
                }

                public final String i() {
                    return this.f34071i;
                }

                public final String j() {
                    return this.f34071i;
                }

                public final List<h.c> l() {
                    return this.f34068f;
                }

                public final List<h.d> n() {
                    return this.f34067e;
                }

                public final String p() {
                    return this.f34063a;
                }

                public final String r() {
                    return this.f34070h;
                }

                public final String t() {
                    return this.f34069g;
                }

                @NotNull
                public String toString() {
                    return "DocSetsItem(idDocSetType=" + this.f34063a + ", types=" + this.f34064b + ", sides=" + this.f34065c + ", videoRequired=" + this.f34066d + ", fields=" + this.f34067e + ", customFields=" + this.f34068f + ", questionnaireId=" + this.f34069g + ", questionnaireDefId=" + this.f34070h + ", captureMode=" + this.f34071i + ')';
                }

                public final List<IdentitySide> v() {
                    return this.f34065c;
                }

                public final List<String> x() {
                    return this.f34064b;
                }

                public final String z() {
                    return this.f34066d;
                }

                public C0562c(String str, List<String> list, List<? extends IdentitySide> list2, String str2, List<h.d> list3, List<h.c> list4, String str3, String str4, String str5) {
                    this.f34063a = str;
                    this.f34064b = list;
                    this.f34065c = list2;
                    this.f34066d = str2;
                    this.f34067e = list3;
                    this.f34068f = list4;
                    this.f34069g = str3;
                    this.f34070h = str4;
                    this.f34071i = str5;
                }

                /* JADX WARNING: Illegal instructions before constructor call */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public /* synthetic */ C0562c(java.lang.String r11, java.util.List r12, java.util.List r13, java.lang.String r14, java.util.List r15, java.util.List r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
                    /*
                        r10 = this;
                        r0 = r20
                        r1 = r0 & 1
                        r2 = 0
                        if (r1 == 0) goto L_0x0009
                        r1 = r2
                        goto L_0x000a
                    L_0x0009:
                        r1 = r11
                    L_0x000a:
                        r3 = r0 & 2
                        if (r3 == 0) goto L_0x0010
                        r3 = r2
                        goto L_0x0011
                    L_0x0010:
                        r3 = r12
                    L_0x0011:
                        r4 = r0 & 4
                        if (r4 == 0) goto L_0x0017
                        r4 = r2
                        goto L_0x0018
                    L_0x0017:
                        r4 = r13
                    L_0x0018:
                        r5 = r0 & 8
                        if (r5 == 0) goto L_0x001e
                        r5 = r2
                        goto L_0x001f
                    L_0x001e:
                        r5 = r14
                    L_0x001f:
                        r6 = r0 & 16
                        if (r6 == 0) goto L_0x0025
                        r6 = r2
                        goto L_0x0026
                    L_0x0025:
                        r6 = r15
                    L_0x0026:
                        r7 = r0 & 32
                        if (r7 == 0) goto L_0x002c
                        r7 = r2
                        goto L_0x002e
                    L_0x002c:
                        r7 = r16
                    L_0x002e:
                        r8 = r0 & 64
                        if (r8 == 0) goto L_0x0034
                        r8 = r2
                        goto L_0x0036
                    L_0x0034:
                        r8 = r17
                    L_0x0036:
                        r9 = r0 & 128(0x80, float:1.794E-43)
                        if (r9 == 0) goto L_0x003c
                        r9 = r2
                        goto L_0x003e
                    L_0x003c:
                        r9 = r18
                    L_0x003e:
                        r0 = r0 & 256(0x100, float:3.59E-43)
                        if (r0 == 0) goto L_0x0043
                        goto L_0x0045
                    L_0x0043:
                        r2 = r19
                    L_0x0045:
                        r11 = r10
                        r12 = r1
                        r13 = r3
                        r14 = r4
                        r15 = r5
                        r16 = r6
                        r17 = r7
                        r18 = r8
                        r19 = r9
                        r20 = r2
                        r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.d.c.e.C0562c.<init>(java.lang.String, java.util.List, java.util.List, java.lang.String, java.util.List, java.util.List, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
                }
            }

            public e() {
                this((List) null, (Boolean) null, (List) null, (List) null, (List) null, (List) null, 63, (DefaultConstructorMarker) null);
            }

            public /* synthetic */ e(int i10, List list, Boolean bool, List list2, List list3, List list4, List list5, z1 z1Var) {
                if ((i10 & 0) != 0) {
                    p1.a(i10, 0, a.f34061a.getDescriptor());
                }
                if ((i10 & 1) == 0) {
                    this.f34055a = null;
                } else {
                    this.f34055a = list;
                }
                if ((i10 & 2) == 0) {
                    this.f34056b = Boolean.FALSE;
                } else {
                    this.f34056b = bool;
                }
                if ((i10 & 4) == 0) {
                    this.f34057c = null;
                } else {
                    this.f34057c = list2;
                }
                if ((i10 & 8) == 0) {
                    this.f34058d = null;
                } else {
                    this.f34058d = list3;
                }
                if ((i10 & 16) == 0) {
                    this.f34059e = null;
                } else {
                    this.f34059e = list4;
                }
                if ((i10 & 32) == 0) {
                    this.f34060f = null;
                } else {
                    this.f34060f = list5;
                }
            }

            public static /* synthetic */ e a(e eVar, List<C0562c> list, Boolean bool, List<String> list2, List<String> list3, List<String> list4, List<String> list5, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    list = eVar.f34055a;
                }
                if ((i10 & 2) != 0) {
                    bool = eVar.f34056b;
                }
                Boolean bool2 = bool;
                if ((i10 & 4) != 0) {
                    list2 = eVar.f34057c;
                }
                List<String> list6 = list2;
                if ((i10 & 8) != 0) {
                    list3 = eVar.f34058d;
                }
                List<String> list7 = list3;
                if ((i10 & 16) != 0) {
                    list4 = eVar.f34059e;
                }
                List<String> list8 = list4;
                if ((i10 & 32) != 0) {
                    list5 = eVar.f34060f;
                }
                return eVar.a(list, bool2, list6, list7, list8, list5);
            }

            public static final void a(@NotNull e eVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                boolean z10;
                boolean z11;
                boolean z12;
                boolean z13;
                boolean z14;
                boolean z15 = false;
                if (!dVar.z(fVar, 0) && eVar.f34055a == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    dVar.i(fVar, 0, new kotlinx.serialization.internal.f(C0562c.a.f34072a), eVar.f34055a);
                }
                if (!dVar.z(fVar, 1) && Intrinsics.a(eVar.f34056b, Boolean.FALSE)) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    dVar.i(fVar, 1, i.f43529a, eVar.f34056b);
                }
                if (!dVar.z(fVar, 2) && eVar.f34057c == null) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (z12) {
                    dVar.i(fVar, 2, new kotlinx.serialization.internal.f(e2.f43502a), eVar.f34057c);
                }
                if (!dVar.z(fVar, 3) && eVar.f34058d == null) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                if (z13) {
                    dVar.i(fVar, 3, new kotlinx.serialization.internal.f(e2.f43502a), eVar.f34058d);
                }
                if (!dVar.z(fVar, 4) && eVar.f34059e == null) {
                    z14 = false;
                } else {
                    z14 = true;
                }
                if (z14) {
                    dVar.i(fVar, 4, new kotlinx.serialization.internal.f(e2.f43502a), eVar.f34059e);
                }
                if (dVar.z(fVar, 5) || eVar.f34060f != null) {
                    z15 = true;
                }
                if (z15) {
                    dVar.i(fVar, 5, new kotlinx.serialization.internal.f(e2.f43502a), eVar.f34060f);
                }
            }

            public static /* synthetic */ void h() {
            }

            public static /* synthetic */ void j() {
            }

            public static /* synthetic */ void l() {
            }

            public static /* synthetic */ void n() {
            }

            public static /* synthetic */ void p() {
            }

            public static /* synthetic */ void r() {
            }

            @NotNull
            public final e a(List<C0562c> list, Boolean bool, List<String> list2, List<String> list3, List<String> list4, List<String> list5) {
                return new e(list, bool, list2, list3, list4, list5);
            }

            public final List<C0562c> a() {
                return this.f34055a;
            }

            public final Boolean b() {
                return this.f34056b;
            }

            public final List<String> c() {
                return this.f34057c;
            }

            public final List<String> d() {
                return this.f34058d;
            }

            public final List<String> e() {
                return this.f34059e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                return Intrinsics.a(this.f34055a, eVar.f34055a) && Intrinsics.a(this.f34056b, eVar.f34056b) && Intrinsics.a(this.f34057c, eVar.f34057c) && Intrinsics.a(this.f34058d, eVar.f34058d) && Intrinsics.a(this.f34059e, eVar.f34059e) && Intrinsics.a(this.f34060f, eVar.f34060f);
            }

            public final List<String> f() {
                return this.f34060f;
            }

            public final List<C0562c> g() {
                return this.f34055a;
            }

            public int hashCode() {
                List<C0562c> list = this.f34055a;
                int i10 = 0;
                int hashCode = (list == null ? 0 : list.hashCode()) * 31;
                Boolean bool = this.f34056b;
                int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
                List<String> list2 = this.f34057c;
                int hashCode3 = (hashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
                List<String> list3 = this.f34058d;
                int hashCode4 = (hashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
                List<String> list4 = this.f34059e;
                int hashCode5 = (hashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
                List<String> list5 = this.f34060f;
                if (list5 != null) {
                    i10 = list5.hashCode();
                }
                return hashCode5 + i10;
            }

            public final List<String> i() {
                return this.f34060f;
            }

            public final List<String> k() {
                return this.f34059e;
            }

            public final List<String> m() {
                return this.f34058d;
            }

            public final Boolean o() {
                return this.f34056b;
            }

            public final List<String> q() {
                return this.f34057c;
            }

            @NotNull
            public String toString() {
                return "RequiredIdDocs(docSets=" + this.f34055a + ", videoIdent=" + this.f34056b + ", videoIdentUploadTypes=" + this.f34057c + ", stepsOutsideVideoId=" + this.f34058d + ", includedCountries=" + this.f34059e + ", excludedCountries=" + this.f34060f + ')';
            }

            public e(List<C0562c> list, Boolean bool, List<String> list2, List<String> list3, List<String> list4, List<String> list5) {
                this.f34055a = list;
                this.f34056b = bool;
                this.f34057c = list2;
                this.f34058d = list3;
                this.f34059e = list4;
                this.f34060f = list5;
            }

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public /* synthetic */ e(java.util.List r6, java.lang.Boolean r7, java.util.List r8, java.util.List r9, java.util.List r10, java.util.List r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
                /*
                    r5 = this;
                    r13 = r12 & 1
                    r0 = 0
                    if (r13 == 0) goto L_0x0007
                    r13 = r0
                    goto L_0x0008
                L_0x0007:
                    r13 = r6
                L_0x0008:
                    r6 = r12 & 2
                    if (r6 == 0) goto L_0x000e
                    java.lang.Boolean r7 = java.lang.Boolean.FALSE
                L_0x000e:
                    r1 = r7
                    r6 = r12 & 4
                    if (r6 == 0) goto L_0x0015
                    r2 = r0
                    goto L_0x0016
                L_0x0015:
                    r2 = r8
                L_0x0016:
                    r6 = r12 & 8
                    if (r6 == 0) goto L_0x001c
                    r3 = r0
                    goto L_0x001d
                L_0x001c:
                    r3 = r9
                L_0x001d:
                    r6 = r12 & 16
                    if (r6 == 0) goto L_0x0023
                    r4 = r0
                    goto L_0x0024
                L_0x0023:
                    r4 = r10
                L_0x0024:
                    r6 = r12 & 32
                    if (r6 == 0) goto L_0x002a
                    r12 = r0
                    goto L_0x002b
                L_0x002a:
                    r12 = r11
                L_0x002b:
                    r6 = r5
                    r7 = r13
                    r8 = r1
                    r9 = r2
                    r10 = r3
                    r11 = r4
                    r6.<init>(r7, r8, r9, r10, r11, r12)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.d.c.e.<init>(java.util.List, java.lang.Boolean, java.util.List, java.util.List, java.util.List, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ c(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : list);
        }
    }

    public d() {
        this((c) null, 1, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ d(int i10, c cVar, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f34012a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f34011a = null;
        } else {
            this.f34011a = cVar;
        }
    }

    public static /* synthetic */ d a(d dVar, c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = dVar.f34011a;
        }
        return dVar.a(cVar);
    }

    public static final void a(@NotNull d dVar, @NotNull yn.d dVar2, @NotNull f fVar) {
        if (dVar2.z(fVar, 0) || dVar.f34011a != null) {
            dVar2.i(fVar, 0, c.a.f34015a, dVar.f34011a);
        }
    }

    public static /* synthetic */ void c() {
    }

    public final c a() {
        return this.f34011a;
    }

    @NotNull
    public final d a(c cVar) {
        return new d(cVar);
    }

    public final c b() {
        return this.f34011a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.a(this.f34011a, ((d) obj).f34011a);
    }

    public int hashCode() {
        c cVar = this.f34011a;
        if (cVar == null) {
            return 0;
        }
        return cVar.hashCode();
    }

    @NotNull
    public String toString() {
        return "ListApplicantsResponse(data=" + this.f34011a + ')';
    }

    public d(c cVar) {
        this.f34011a = cVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : cVar);
    }
}
