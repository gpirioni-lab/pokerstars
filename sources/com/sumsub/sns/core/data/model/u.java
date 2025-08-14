package com.sumsub.sns.core.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;
import wn.j;
import wn.r;
import yn.c;
import yn.d;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0002\b\u0012B\u0007¢\u0006\u0004\b\u0018\u0010\u000fB3\b\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0018\u0010\u001dJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R(\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\b\u0010\n\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\b\u0010\rR*\u0010\u0017\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u000f\u001a\u0004\b\b\u0010\u0014\"\u0004\b\b\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/sumsub/sns/core/data/model/u;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "getType$annotations", "()V", "type", "Lkotlinx/serialization/json/JsonElement;", "b", "Lkotlinx/serialization/json/JsonElement;", "()Lkotlinx/serialization/json/JsonElement;", "(Lkotlinx/serialization/json/JsonElement;)V", "getPayload$annotations", "payload", "<init>", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Lkotlinx/serialization/json/JsonElement;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
final class u {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f34123a;

    /* renamed from: b  reason: collision with root package name */
    private JsonElement f34124b;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessageModel.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/u;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<u> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f34125a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f34126b;

        static {
            a aVar = new a();
            f34125a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessageModel", aVar, 2);
            pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, true);
            pluginGeneratedSerialDescriptor.k("payload", true);
            f34126b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @NotNull
        /* renamed from: a */
        public u deserialize(@NotNull e eVar) {
            int i10;
            Object obj;
            String str;
            f descriptor = getDescriptor();
            c b10 = eVar.b(descriptor);
            if (b10.o()) {
                str = b10.m(descriptor, 0);
                obj = b10.p(descriptor, 1, zn.j.f47169a, null);
                i10 = 3;
            } else {
                str = null;
                Object obj2 = null;
                int i11 = 0;
                boolean z10 = true;
                while (z10) {
                    int n10 = b10.n(descriptor);
                    if (n10 == -1) {
                        z10 = false;
                    } else if (n10 == 0) {
                        str = b10.m(descriptor, 0);
                        i11 |= 1;
                    } else if (n10 == 1) {
                        obj2 = b10.p(descriptor, 1, zn.j.f47169a, obj2);
                        i11 |= 2;
                    } else {
                        throw new r(n10);
                    }
                }
                obj = obj2;
                i10 = i11;
            }
            b10.c(descriptor);
            return new u(i10, str, (JsonElement) obj, (z1) null);
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            return new wn.c[]{e2.f43502a, xn.a.t(zn.j.f47169a)};
        }

        @NotNull
        public f getDescriptor() {
            return f34126b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull u uVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            u.a(uVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/u$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/u;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<u> serializer() {
            return a.f34125a;
        }
    }

    public u() {
        this.f34123a = "";
    }

    public static final void a(@NotNull u uVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || !Intrinsics.a(uVar.f34123a, "")) {
            dVar.y(fVar, 0, uVar.f34123a);
        }
        if (dVar.z(fVar, 1) || uVar.f34124b != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 1, zn.j.f47169a, uVar.f34124b);
        }
    }

    @NotNull
    public final String c() {
        return this.f34123a;
    }

    public /* synthetic */ u(int i10, String str, JsonElement jsonElement, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f34125a.getDescriptor());
        }
        this.f34123a = (i10 & 1) == 0 ? "" : str;
        if ((i10 & 2) == 0) {
            this.f34124b = null;
        } else {
            this.f34124b = jsonElement;
        }
    }

    public final JsonElement a() {
        return this.f34124b;
    }
}
