package com.sumsub.sns.core.data.model.remote;

import com.sumsub.sns.core.data.model.FlowActionType;
import com.sumsub.sns.core.data.model.FlowActionType$$serializer;
import com.sumsub.sns.core.data.model.FlowType;
import com.sumsub.sns.core.data.model.FlowType$$serializer;
import com.sumsub.sns.core.data.model.remote.a;
import com.sumsub.sns.core.data.model.remote.c;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 a2\u00020\u0001:\u0002\b\u0015B\u0002\u0012\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\n\u0012\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\t\u0012\u0016\b\u0002\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b[\u0010\\B\u0002\b\u0017\u0012\u0006\u0010]\u001a\u00020-\u0012\u0016\b\u0001\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\r\u0012\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0001\u0010$\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010%\u001a\u0004\u0018\u00010\n\u0012\u0016\b\u0001\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\u0016\b\u0001\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\u0016\b\u0001\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\t\u0012\u0016\b\u0001\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\u0016\b\u0001\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0001\u0010+\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010_\u001a\u0004\u0018\u00010^¢\u0006\u0004\b[\u0010`J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0017\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tHÆ\u0003J\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tHÆ\u0003J\u0017\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\tHÆ\u0003J\u0017\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tHÆ\u0003J\u0017\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u0002\u0010\b\u001a\u00020\u00002\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\n2\u0016\b\u0002\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\t2\u0016\b\u0002\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001bHÆ\u0001J\t\u0010,\u001a\u00020\nHÖ\u0001J\t\u0010.\u001a\u00020-HÖ\u0001J\u0013\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003R.\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u00102\u0012\u0004\b5\u00106\u001a\u0004\b3\u00104R\"\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0015\u00107\u0012\u0004\b:\u00106\u001a\u0004\b8\u00109R\"\u0010\u001f\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0016\u00107\u0012\u0004\b<\u00106\u001a\u0004\b;\u00109R\"\u0010 \u001a\u0004\u0018\u00010\r8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010=\u0012\u0004\b@\u00106\u001a\u0004\b>\u0010?R\"\u0010!\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0019\u00107\u0012\u0004\bB\u00106\u001a\u0004\bA\u00109R\"\u0010\"\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001a\u00107\u0012\u0004\bD\u00106\u001a\u0004\bC\u00109R\"\u0010#\u001a\u0004\u0018\u00010\u00118\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010E\u0012\u0004\bH\u00106\u001a\u0004\bF\u0010GR\"\u0010$\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000b\u00107\u0012\u0004\bJ\u00106\u001a\u0004\bI\u00109R\"\u0010%\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\f\u00107\u0012\u0004\bL\u00106\u001a\u0004\bK\u00109R.\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000e\u00102\u0012\u0004\bN\u00106\u001a\u0004\bM\u00104R.\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000f\u00102\u0012\u0004\bP\u00106\u001a\u0004\bO\u00104R.\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0010\u00102\u0012\u0004\bR\u00106\u001a\u0004\bQ\u00104R.\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0012\u00102\u0012\u0004\bT\u00106\u001a\u0004\bS\u00104R.\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0013\u00102\u0012\u0004\bV\u00106\u001a\u0004\bU\u00104R\"\u0010+\u001a\u0004\u0018\u00010\u001b8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010W\u0012\u0004\bZ\u00106\u001a\u0004\bX\u0010Y¨\u0006b"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/i;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "", "h", "i", "Lcom/sumsub/sns/core/data/model/FlowType;", "j", "k", "l", "Lcom/sumsub/sns/core/data/model/FlowActionType;", "m", "n", "o", "b", "c", "Lcom/sumsub/sns/core/data/model/remote/c;", "d", "e", "f", "Lcom/sumsub/sns/core/data/model/remote/a;", "g", "uiConf", "applicantId", "flowName", "flowType", "idDocSetType", "actionId", "actionType", "faceLivenessLic", "facemapPublicKey", "sdkDict", "documentsByCountries", "phoneCountryCodeWithMasks", "tinCountryInfo", "initMetadata", "eKycConfig", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/Map;", "R", "()Ljava/util/Map;", "getUiConf$annotations", "()V", "Ljava/lang/String;", "t", "()Ljava/lang/String;", "getApplicantId$annotations", "D", "getFlowName$annotations", "Lcom/sumsub/sns/core/data/model/FlowType;", "F", "()Lcom/sumsub/sns/core/data/model/FlowType;", "getFlowType$annotations", "H", "getIdDocSetType$annotations", "p", "getActionId$annotations", "Lcom/sumsub/sns/core/data/model/FlowActionType;", "r", "()Lcom/sumsub/sns/core/data/model/FlowActionType;", "getActionType$annotations", "z", "getFaceLivenessLic$annotations", "B", "getFacemapPublicKey$annotations", "N", "getSdkDict$annotations", "v", "getDocumentsByCountries$annotations", "L", "getPhoneCountryCodeWithMasks$annotations", "P", "getTinCountryInfo$annotations", "J", "getInitMetadata$annotations", "Lcom/sumsub/sns/core/data/model/remote/a;", "x", "()Lcom/sumsub/sns/core/data/model/remote/a;", "getEKycConfig$annotations", "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/FlowType;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/FlowActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Lcom/sumsub/sns/core/data/model/remote/a;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/FlowType;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/FlowActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Lcom/sumsub/sns/core/data/model/remote/a;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class i {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Object> f33956a;

    /* renamed from: b  reason: collision with root package name */
    private final String f33957b;

    /* renamed from: c  reason: collision with root package name */
    private final String f33958c;

    /* renamed from: d  reason: collision with root package name */
    private final FlowType f33959d;

    /* renamed from: e  reason: collision with root package name */
    private final String f33960e;

    /* renamed from: f  reason: collision with root package name */
    private final String f33961f;

    /* renamed from: g  reason: collision with root package name */
    private final FlowActionType f33962g;

    /* renamed from: h  reason: collision with root package name */
    private final String f33963h;

    /* renamed from: i  reason: collision with root package name */
    private final String f33964i;

    /* renamed from: j  reason: collision with root package name */
    private final Map<Object, Object> f33965j;

    /* renamed from: k  reason: collision with root package name */
    private final Map<String, Object> f33966k;

    /* renamed from: l  reason: collision with root package name */
    private final Map<String, c> f33967l;

    /* renamed from: m  reason: collision with root package name */
    private final Map<String, Object> f33968m;

    /* renamed from: n  reason: collision with root package name */
    private final Map<String, String> f33969n;

    /* renamed from: o  reason: collision with root package name */
    private final a f33970o;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/RemoteConfig.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/i;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<i> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f33971a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f33972b;

        static {
            a aVar = new a();
            f33971a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.RemoteConfig", aVar, 15);
            pluginGeneratedSerialDescriptor.k("uiConf", true);
            pluginGeneratedSerialDescriptor.k("applicantId", true);
            pluginGeneratedSerialDescriptor.k("flowName", true);
            pluginGeneratedSerialDescriptor.k("flowType", true);
            pluginGeneratedSerialDescriptor.k("idDocSetType", true);
            pluginGeneratedSerialDescriptor.k("actionId", true);
            pluginGeneratedSerialDescriptor.k("actionType", true);
            pluginGeneratedSerialDescriptor.k("faceLivenessLic", true);
            pluginGeneratedSerialDescriptor.k("facemapPublicKey", true);
            pluginGeneratedSerialDescriptor.k("sdkDict", false);
            pluginGeneratedSerialDescriptor.k("documentsByCountries", true);
            pluginGeneratedSerialDescriptor.k("phoneCountryCodeWithMasks", true);
            pluginGeneratedSerialDescriptor.k("tinCountryInfo", true);
            pluginGeneratedSerialDescriptor.k("initMetadata", true);
            pluginGeneratedSerialDescriptor.k("eKycConfig", true);
            f33972b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0121, code lost:
            r7 = r27;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0198, code lost:
            r7 = r27;
            r12 = r28;
            r15 = r29;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x019e, code lost:
            r3 = r30;
            r10 = r31;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x02be, code lost:
            r7 = r27;
            r12 = r28;
            r15 = r29;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x02c4, code lost:
            r3 = r30;
            r10 = r31;
            r4 = r32;
         */
        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.model.remote.i deserialize(@org.jetbrains.annotations.NotNull yn.e r42) {
            /*
                r41 = this;
                java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
                kotlinx.serialization.descriptors.f r1 = r41.getDescriptor()
                r2 = r42
                yn.c r2 = r2.b(r1)
                boolean r3 = r2.o()
                r11 = 6
                r12 = 5
                r13 = 3
                r15 = 4
                r4 = 2
                r5 = 1
                r6 = 0
                r7 = 0
                if (r3 == 0) goto L_0x00da
                kotlinx.serialization.internal.v0 r3 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
                wn.a r9 = new wn.a
                kotlin.reflect.d r14 = kotlin.jvm.internal.n0.b(r0)
                wn.c[] r10 = new wn.c[r6]
                r9.<init>(r14, r7, r10)
                r3.<init>(r8, r9)
                java.lang.Object r3 = r2.p(r1, r6, r3, r7)
                java.lang.Object r5 = r2.p(r1, r5, r8, r7)
                java.lang.Object r4 = r2.p(r1, r4, r8, r7)
                com.sumsub.sns.core.data.model.FlowType$$serializer r9 = com.sumsub.sns.core.data.model.FlowType$$serializer.INSTANCE
                java.lang.Object r9 = r2.p(r1, r13, r9, r7)
                java.lang.Object r10 = r2.p(r1, r15, r8, r7)
                java.lang.Object r12 = r2.p(r1, r12, r8, r7)
                com.sumsub.sns.core.data.model.FlowActionType$$serializer r13 = com.sumsub.sns.core.data.model.FlowActionType$$serializer.INSTANCE
                java.lang.Object r11 = r2.p(r1, r11, r13, r7)
                r13 = 7
                java.lang.Object r13 = r2.p(r1, r13, r8, r7)
                r14 = 8
                java.lang.Object r14 = r2.p(r1, r14, r8, r7)
                kotlinx.serialization.internal.v0 r15 = new kotlinx.serialization.internal.v0
                wn.a r7 = new wn.a
                r16 = r3
                kotlin.reflect.d r3 = kotlin.jvm.internal.n0.b(r0)
                r17 = r4
                wn.c[] r4 = new wn.c[r6]
                r6 = 0
                r7.<init>(r3, r6, r4)
                wn.a r3 = new wn.a
                kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r0)
                r18 = r5
                r19 = r9
                r5 = 0
                wn.c[] r9 = new wn.c[r5]
                r3.<init>(r4, r6, r9)
                r15.<init>(r7, r3)
                r3 = 9
                java.lang.Object r3 = r2.p(r1, r3, r15, r6)
                kotlinx.serialization.internal.v0 r4 = new kotlinx.serialization.internal.v0
                wn.a r7 = new wn.a
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r0)
                wn.c[] r15 = new wn.c[r5]
                r7.<init>(r9, r6, r15)
                r4.<init>(r8, r7)
                r7 = 10
                java.lang.Object r4 = r2.p(r1, r7, r4, r6)
                kotlinx.serialization.internal.v0 r7 = new kotlinx.serialization.internal.v0
                com.sumsub.sns.core.data.model.remote.c$a r9 = com.sumsub.sns.core.data.model.remote.c.a.f33914a
                r7.<init>(r8, r9)
                r9 = 11
                java.lang.Object r7 = r2.p(r1, r9, r7, r6)
                kotlinx.serialization.internal.v0 r9 = new kotlinx.serialization.internal.v0
                wn.a r15 = new wn.a
                kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
                wn.c[] r5 = new wn.c[r5]
                r15.<init>(r0, r6, r5)
                r9.<init>(r8, r15)
                r0 = 12
                java.lang.Object r0 = r2.p(r1, r0, r9, r6)
                kotlinx.serialization.internal.v0 r5 = new kotlinx.serialization.internal.v0
                r5.<init>(r8, r8)
                r8 = 13
                java.lang.Object r5 = r2.p(r1, r8, r5, r6)
                com.sumsub.sns.core.data.model.remote.a$a r8 = com.sumsub.sns.core.data.model.remote.a.C0554a.f33904a
                r9 = 14
                java.lang.Object r6 = r2.p(r1, r9, r8, r6)
                r8 = 32767(0x7fff, float:4.5916E-41)
                r22 = r17
                r15 = r18
                r9 = r19
                r24 = 32767(0x7fff, float:4.5916E-41)
                goto L_0x03ad
            L_0x00da:
                r9 = 14
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 1
                r8 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                r20 = 0
                r21 = 0
                r22 = 0
                r23 = 0
                r25 = 0
            L_0x00f2:
                if (r7 == 0) goto L_0x0383
                int r9 = r2.n(r1)
                switch(r9) {
                    case -1: goto L_0x035b;
                    case 0: goto L_0x0303;
                    case 1: goto L_0x02cc;
                    case 2: goto L_0x029e;
                    case 3: goto L_0x027c;
                    case 4: goto L_0x025b;
                    case 5: goto L_0x0238;
                    case 6: goto L_0x0218;
                    case 7: goto L_0x01f7;
                    case 8: goto L_0x01d9;
                    case 9: goto L_0x01a4;
                    case 10: goto L_0x016e;
                    case 11: goto L_0x014e;
                    case 12: goto L_0x0125;
                    case 13: goto L_0x010e;
                    case 14: goto L_0x0101;
                    default: goto L_0x00fb;
                }
            L_0x00fb:
                wn.r r0 = new wn.r
                r0.<init>((int) r9)
                throw r0
            L_0x0101:
                com.sumsub.sns.core.data.model.remote.a$a r9 = com.sumsub.sns.core.data.model.remote.a.C0554a.f33904a
                r27 = r7
                r7 = 14
                java.lang.Object r12 = r2.p(r1, r7, r9, r12)
                r8 = r8 | 16384(0x4000, float:2.2959E-41)
                goto L_0x0121
            L_0x010e:
                r27 = r7
                r7 = 14
                kotlinx.serialization.internal.v0 r9 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                r9.<init>(r7, r7)
                r7 = 13
                java.lang.Object r15 = r2.p(r1, r7, r9, r15)
                r8 = r8 | 8192(0x2000, float:1.14794E-41)
            L_0x0121:
                r7 = r27
                goto L_0x037f
            L_0x0125:
                r27 = r7
                r7 = 13
                kotlinx.serialization.internal.v0 r9 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                r28 = r12
                wn.a r12 = new wn.a
                r29 = r15
                kotlin.reflect.d r15 = kotlin.jvm.internal.n0.b(r0)
                r30 = r3
                r31 = r10
                r3 = 0
                wn.c[] r10 = new wn.c[r3]
                r3 = 0
                r12.<init>(r15, r3, r10)
                r9.<init>(r7, r12)
                r3 = 12
                java.lang.Object r13 = r2.p(r1, r3, r9, r13)
                r8 = r8 | 4096(0x1000, float:5.74E-42)
                goto L_0x0198
            L_0x014e:
                r30 = r3
                r27 = r7
                r31 = r10
                r28 = r12
                r29 = r15
                r3 = 12
                kotlinx.serialization.internal.v0 r7 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                com.sumsub.sns.core.data.model.remote.c$a r10 = com.sumsub.sns.core.data.model.remote.c.a.f33914a
                r7.<init>(r9, r10)
                r10 = 11
                java.lang.Object r4 = r2.p(r1, r10, r7, r4)
                r8 = r8 | 2048(0x800, float:2.87E-42)
                r7 = r27
                goto L_0x019e
            L_0x016e:
                r30 = r3
                r27 = r7
                r31 = r10
                r28 = r12
                r29 = r15
                r3 = 12
                r10 = 11
                kotlinx.serialization.internal.v0 r7 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                wn.a r12 = new wn.a
                kotlin.reflect.d r15 = kotlin.jvm.internal.n0.b(r0)
                r3 = 0
                wn.c[] r10 = new wn.c[r3]
                r3 = 0
                r12.<init>(r15, r3, r10)
                r7.<init>(r9, r12)
                r10 = 10
                java.lang.Object r5 = r2.p(r1, r10, r7, r5)
                r8 = r8 | 1024(0x400, float:1.435E-42)
            L_0x0198:
                r7 = r27
                r12 = r28
                r15 = r29
            L_0x019e:
                r3 = r30
                r10 = r31
                goto L_0x037f
            L_0x01a4:
                r30 = r3
                r27 = r7
                r31 = r10
                r28 = r12
                r29 = r15
                r3 = 0
                r10 = 10
                kotlinx.serialization.internal.v0 r7 = new kotlinx.serialization.internal.v0
                wn.a r9 = new wn.a
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r0)
                r15 = 0
                wn.c[] r10 = new wn.c[r15]
                r9.<init>(r12, r3, r10)
                wn.a r10 = new wn.a
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r0)
                r32 = r4
                wn.c[] r4 = new wn.c[r15]
                r10.<init>(r12, r3, r4)
                r7.<init>(r9, r10)
                r3 = 9
                java.lang.Object r14 = r2.p(r1, r3, r7, r14)
                r8 = r8 | 512(0x200, float:7.175E-43)
                goto L_0x02be
            L_0x01d9:
                r30 = r3
                r32 = r4
                r27 = r7
                r31 = r10
                r28 = r12
                r29 = r15
                r3 = 9
                kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                r7 = r25
                r10 = 8
                java.lang.Object r25 = r2.p(r1, r10, r4, r7)
                r8 = r8 | 256(0x100, float:3.59E-43)
                r7 = r27
                goto L_0x02c4
            L_0x01f7:
                r30 = r3
                r32 = r4
                r27 = r7
                r31 = r10
                r28 = r12
                r29 = r15
                r7 = r25
                r3 = 9
                r10 = 8
                kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                r12 = 7
                java.lang.Object r11 = r2.p(r1, r12, r4, r11)
                r8 = r8 | 128(0x80, float:1.794E-43)
                r7 = r27
                r12 = r28
                goto L_0x02c4
            L_0x0218:
                r30 = r3
                r32 = r4
                r27 = r7
                r31 = r10
                r28 = r12
                r29 = r15
                r7 = r25
                r3 = 9
                r10 = 8
                r12 = 7
                com.sumsub.sns.core.data.model.FlowActionType$$serializer r4 = com.sumsub.sns.core.data.model.FlowActionType$$serializer.INSTANCE
                r9 = r22
                r15 = 6
                java.lang.Object r22 = r2.p(r1, r15, r4, r9)
                r8 = r8 | 64
                goto L_0x02be
            L_0x0238:
                r30 = r3
                r32 = r4
                r27 = r7
                r31 = r10
                r28 = r12
                r29 = r15
                r9 = r22
                r7 = r25
                r3 = 9
                r10 = 8
                r12 = 7
                r15 = 6
                kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                r3 = r23
                r10 = 5
                java.lang.Object r23 = r2.p(r1, r10, r4, r3)
                r8 = r8 | 32
                goto L_0x02be
            L_0x025b:
                r30 = r3
                r32 = r4
                r27 = r7
                r31 = r10
                r28 = r12
                r29 = r15
                r9 = r22
                r3 = r23
                r7 = r25
                r10 = 5
                r12 = 7
                r15 = 6
                kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                r10 = r21
                r12 = 4
                java.lang.Object r21 = r2.p(r1, r12, r4, r10)
                r8 = r8 | 16
                goto L_0x02be
            L_0x027c:
                r30 = r3
                r32 = r4
                r27 = r7
                r31 = r10
                r28 = r12
                r29 = r15
                r10 = r21
                r9 = r22
                r3 = r23
                r7 = r25
                r12 = 4
                r15 = 6
                com.sumsub.sns.core.data.model.FlowType$$serializer r4 = com.sumsub.sns.core.data.model.FlowType$$serializer.INSTANCE
                r12 = r20
                r15 = 3
                java.lang.Object r20 = r2.p(r1, r15, r4, r12)
                r8 = r8 | 8
                goto L_0x02be
            L_0x029e:
                r30 = r3
                r32 = r4
                r27 = r7
                r31 = r10
                r28 = r12
                r29 = r15
                r12 = r20
                r10 = r21
                r9 = r22
                r3 = r23
                r7 = r25
                r15 = 3
                kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                r15 = 2
                java.lang.Object r6 = r2.p(r1, r15, r4, r6)
                r8 = r8 | 4
            L_0x02be:
                r7 = r27
                r12 = r28
                r15 = r29
            L_0x02c4:
                r3 = r30
                r10 = r31
                r4 = r32
                goto L_0x037f
            L_0x02cc:
                r30 = r3
                r32 = r4
                r27 = r7
                r31 = r10
                r28 = r12
                r29 = r15
                r12 = r20
                r10 = r21
                r9 = r22
                r3 = r23
                r7 = r25
                r15 = 2
                kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                r20 = r3
                r15 = r31
                r3 = 1
                java.lang.Object r4 = r2.p(r1, r3, r4, r15)
                r8 = r8 | 2
                r23 = r20
                r7 = r27
                r15 = r29
                r3 = r30
                r9 = 14
                r10 = r4
                r20 = r12
                r12 = r28
                r4 = r32
                goto L_0x00f2
            L_0x0303:
                r30 = r3
                r32 = r4
                r27 = r7
                r28 = r12
                r29 = r15
                r12 = r20
                r9 = r22
                r20 = r23
                r7 = r25
                r3 = 1
                r15 = r10
                r10 = r21
                kotlinx.serialization.internal.v0 r4 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r21 = r5
                wn.a r5 = new wn.a
                r22 = r6
                kotlin.reflect.d r6 = kotlin.jvm.internal.n0.b(r0)
                r23 = r0
                r19 = r7
                r0 = 0
                wn.c[] r7 = new wn.c[r0]
                r0 = 0
                r5.<init>(r6, r0, r7)
                r4.<init>(r3, r5)
                r3 = r30
                r5 = 0
                java.lang.Object r3 = r2.p(r1, r5, r4, r3)
                r8 = r8 | 1
                r25 = r19
                r5 = r21
                r6 = r22
                r0 = r23
                r7 = r27
                r4 = r32
                r22 = r9
                r21 = r10
                r10 = r15
                r23 = r20
                r15 = r29
                r9 = 14
                r20 = r12
                r12 = r28
                goto L_0x00f2
            L_0x035b:
                r32 = r4
                r28 = r12
                r29 = r15
                r12 = r20
                r9 = r22
                r20 = r23
                r19 = r25
                r22 = r6
                r15 = r10
                r10 = r21
                r21 = r5
                r5 = 0
                r5 = r21
                r7 = 0
                r22 = r9
                r21 = r10
                r20 = r12
                r10 = r15
                r12 = r28
                r15 = r29
            L_0x037f:
                r9 = 14
                goto L_0x00f2
            L_0x0383:
                r32 = r4
                r28 = r12
                r29 = r15
                r12 = r20
                r9 = r22
                r20 = r23
                r19 = r25
                r22 = r6
                r15 = r10
                r10 = r21
                r21 = r5
                r16 = r3
                r24 = r8
                r0 = r13
                r3 = r14
                r14 = r19
                r4 = r21
                r6 = r28
                r5 = r29
                r7 = r32
                r13 = r11
                r11 = r9
                r9 = r12
                r12 = r20
            L_0x03ad:
                r2.c(r1)
                com.sumsub.sns.core.data.model.remote.i r1 = new com.sumsub.sns.core.data.model.remote.i
                r23 = r1
                r25 = r16
                java.util.Map r25 = (java.util.Map) r25
                r26 = r15
                java.lang.String r26 = (java.lang.String) r26
                r27 = r22
                java.lang.String r27 = (java.lang.String) r27
                r28 = r9
                com.sumsub.sns.core.data.model.FlowType r28 = (com.sumsub.sns.core.data.model.FlowType) r28
                r29 = r10
                java.lang.String r29 = (java.lang.String) r29
                r30 = r12
                java.lang.String r30 = (java.lang.String) r30
                r31 = r11
                com.sumsub.sns.core.data.model.FlowActionType r31 = (com.sumsub.sns.core.data.model.FlowActionType) r31
                r32 = r13
                java.lang.String r32 = (java.lang.String) r32
                r33 = r14
                java.lang.String r33 = (java.lang.String) r33
                r34 = r3
                java.util.Map r34 = (java.util.Map) r34
                r35 = r4
                java.util.Map r35 = (java.util.Map) r35
                r36 = r7
                java.util.Map r36 = (java.util.Map) r36
                r37 = r0
                java.util.Map r37 = (java.util.Map) r37
                r38 = r5
                java.util.Map r38 = (java.util.Map) r38
                r39 = r6
                com.sumsub.sns.core.data.model.remote.a r39 = (com.sumsub.sns.core.data.model.remote.a) r39
                r40 = 0
                r23.<init>((int) r24, (java.util.Map) r25, (java.lang.String) r26, (java.lang.String) r27, (com.sumsub.sns.core.data.model.FlowType) r28, (java.lang.String) r29, (java.lang.String) r30, (com.sumsub.sns.core.data.model.FlowActionType) r31, (java.lang.String) r32, (java.lang.String) r33, (java.util.Map) r34, (java.util.Map) r35, (java.util.Map) r36, (java.util.Map) r37, (java.util.Map) r38, (com.sumsub.sns.core.data.model.remote.a) r39, (kotlinx.serialization.internal.z1) r40)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.i.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.i");
        }

        @NotNull
        public c<?>[] childSerializers() {
            Class<Object> cls = Object.class;
            e2 e2Var = e2.f43502a;
            return new c[]{xn.a.t(new v0(e2Var, new wn.a(n0.b(cls), (c) null, new c[0]))), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(FlowType$$serializer.INSTANCE), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(FlowActionType$$serializer.INSTANCE), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(new v0(new wn.a(n0.b(cls), (c) null, new c[0]), new wn.a(n0.b(cls), (c) null, new c[0]))), xn.a.t(new v0(e2Var, new wn.a(n0.b(cls), (c) null, new c[0]))), xn.a.t(new v0(e2Var, c.a.f33914a)), xn.a.t(new v0(e2Var, new wn.a(n0.b(cls), (wn.c) null, new wn.c[0]))), xn.a.t(new v0(e2Var, e2Var)), xn.a.t(a.C0554a.f33904a)};
        }

        @NotNull
        public f getDescriptor() {
            return f33972b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull i iVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            i.a(iVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/i$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/i;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<i> serializer() {
            return a.f33971a;
        }
    }

    public /* synthetic */ i(int i10, Map map, String str, String str2, FlowType flowType, String str3, String str4, FlowActionType flowActionType, String str5, String str6, Map map2, Map map3, Map map4, Map map5, Map map6, a aVar, z1 z1Var) {
        int i11 = i10;
        if (512 != (i11 & 512)) {
            p1.a(i10, 512, a.f33971a.getDescriptor());
        }
        if ((i11 & 1) == 0) {
            this.f33956a = null;
        } else {
            this.f33956a = map;
        }
        if ((i11 & 2) == 0) {
            this.f33957b = null;
        } else {
            this.f33957b = str;
        }
        if ((i11 & 4) == 0) {
            this.f33958c = null;
        } else {
            this.f33958c = str2;
        }
        if ((i11 & 8) == 0) {
            this.f33959d = null;
        } else {
            this.f33959d = flowType;
        }
        if ((i11 & 16) == 0) {
            this.f33960e = null;
        } else {
            this.f33960e = str3;
        }
        if ((i11 & 32) == 0) {
            this.f33961f = null;
        } else {
            this.f33961f = str4;
        }
        if ((i11 & 64) == 0) {
            this.f33962g = null;
        } else {
            this.f33962g = flowActionType;
        }
        if ((i11 & 128) == 0) {
            this.f33963h = null;
        } else {
            this.f33963h = str5;
        }
        if ((i11 & 256) == 0) {
            this.f33964i = null;
        } else {
            this.f33964i = str6;
        }
        this.f33965j = map2;
        if ((i11 & 1024) == 0) {
            this.f33966k = null;
        } else {
            this.f33966k = map3;
        }
        if ((i11 & 2048) == 0) {
            this.f33967l = null;
        } else {
            this.f33967l = map4;
        }
        if ((i11 & 4096) == 0) {
            this.f33968m = null;
        } else {
            this.f33968m = map5;
        }
        if ((i11 & 8192) == 0) {
            this.f33969n = null;
        } else {
            this.f33969n = map6;
        }
        if ((i11 & 16384) == 0) {
            this.f33970o = null;
        } else {
            this.f33970o = aVar;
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

    public static /* synthetic */ i a(i iVar, Map map, String str, String str2, FlowType flowType, String str3, String str4, FlowActionType flowActionType, String str5, String str6, Map map2, Map map3, Map map4, Map map5, Map map6, a aVar, int i10, Object obj) {
        i iVar2 = iVar;
        int i11 = i10;
        return iVar.a((i11 & 1) != 0 ? iVar2.f33956a : map, (i11 & 2) != 0 ? iVar2.f33957b : str, (i11 & 4) != 0 ? iVar2.f33958c : str2, (i11 & 8) != 0 ? iVar2.f33959d : flowType, (i11 & 16) != 0 ? iVar2.f33960e : str3, (i11 & 32) != 0 ? iVar2.f33961f : str4, (i11 & 64) != 0 ? iVar2.f33962g : flowActionType, (i11 & 128) != 0 ? iVar2.f33963h : str5, (i11 & 256) != 0 ? iVar2.f33964i : str6, (i11 & 512) != 0 ? iVar2.f33965j : map2, (i11 & 1024) != 0 ? iVar2.f33966k : map3, (i11 & 2048) != 0 ? iVar2.f33967l : map4, (i11 & 4096) != 0 ? iVar2.f33968m : map5, (i11 & 8192) != 0 ? iVar2.f33969n : map6, (i11 & 16384) != 0 ? iVar2.f33970o : aVar);
    }

    public static final void a(@NotNull i iVar, @NotNull d dVar, @NotNull f fVar) {
        Class<Object> cls = Object.class;
        boolean z10 = false;
        if (dVar.z(fVar, 0) || iVar.f33956a != null) {
            dVar.i(fVar, 0, new v0(e2.f43502a, new wn.a(n0.b(cls), (wn.c) null, new wn.c[0])), iVar.f33956a);
        }
        if (dVar.z(fVar, 1) || iVar.f33957b != null) {
            dVar.i(fVar, 1, e2.f43502a, iVar.f33957b);
        }
        if (dVar.z(fVar, 2) || iVar.f33958c != null) {
            dVar.i(fVar, 2, e2.f43502a, iVar.f33958c);
        }
        if (dVar.z(fVar, 3) || iVar.f33959d != null) {
            dVar.i(fVar, 3, FlowType$$serializer.INSTANCE, iVar.f33959d);
        }
        if (dVar.z(fVar, 4) || iVar.f33960e != null) {
            dVar.i(fVar, 4, e2.f43502a, iVar.f33960e);
        }
        if (dVar.z(fVar, 5) || iVar.f33961f != null) {
            dVar.i(fVar, 5, e2.f43502a, iVar.f33961f);
        }
        if (dVar.z(fVar, 6) || iVar.f33962g != null) {
            dVar.i(fVar, 6, FlowActionType$$serializer.INSTANCE, iVar.f33962g);
        }
        if (dVar.z(fVar, 7) || iVar.f33963h != null) {
            dVar.i(fVar, 7, e2.f43502a, iVar.f33963h);
        }
        if (dVar.z(fVar, 8) || iVar.f33964i != null) {
            dVar.i(fVar, 8, e2.f43502a, iVar.f33964i);
        }
        dVar.i(fVar, 9, new v0(new wn.a(n0.b(cls), (wn.c) null, new wn.c[0]), new wn.a(n0.b(cls), (wn.c) null, new wn.c[0])), iVar.f33965j);
        if (dVar.z(fVar, 10) || iVar.f33966k != null) {
            dVar.i(fVar, 10, new v0(e2.f43502a, new wn.a(n0.b(cls), (wn.c) null, new wn.c[0])), iVar.f33966k);
        }
        if (dVar.z(fVar, 11) || iVar.f33967l != null) {
            dVar.i(fVar, 11, new v0(e2.f43502a, c.a.f33914a), iVar.f33967l);
        }
        if (dVar.z(fVar, 12) || iVar.f33968m != null) {
            dVar.i(fVar, 12, new v0(e2.f43502a, new wn.a(n0.b(cls), (wn.c) null, new wn.c[0])), iVar.f33968m);
        }
        if (dVar.z(fVar, 13) || iVar.f33969n != null) {
            e2 e2Var = e2.f43502a;
            dVar.i(fVar, 13, new v0(e2Var, e2Var), iVar.f33969n);
        }
        if (dVar.z(fVar, 14) || iVar.f33970o != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 14, a.C0554a.f33904a, iVar.f33970o);
        }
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
        return this.f33964i;
    }

    public final String D() {
        return this.f33958c;
    }

    public final FlowType F() {
        return this.f33959d;
    }

    public final String H() {
        return this.f33960e;
    }

    public final Map<String, String> J() {
        return this.f33969n;
    }

    public final Map<String, c> L() {
        return this.f33967l;
    }

    public final Map<Object, Object> N() {
        return this.f33965j;
    }

    public final Map<String, Object> P() {
        return this.f33968m;
    }

    public final Map<String, Object> R() {
        return this.f33956a;
    }

    @NotNull
    public final i a(Map<String, ? extends Object> map, String str, String str2, FlowType flowType, String str3, String str4, FlowActionType flowActionType, String str5, String str6, Map<Object, ? extends Object> map2, Map<String, ? extends Object> map3, Map<String, c> map4, Map<String, ? extends Object> map5, Map<String, String> map6, a aVar) {
        return new i(map, str, str2, flowType, str3, str4, flowActionType, str5, str6, map2, map3, map4, map5, map6, aVar);
    }

    public final Map<String, Object> a() {
        return this.f33956a;
    }

    public final Map<Object, Object> b() {
        return this.f33965j;
    }

    public final Map<String, Object> c() {
        return this.f33966k;
    }

    public final Map<String, c> d() {
        return this.f33967l;
    }

    public final Map<String, Object> e() {
        return this.f33968m;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.a(this.f33956a, iVar.f33956a) && Intrinsics.a(this.f33957b, iVar.f33957b) && Intrinsics.a(this.f33958c, iVar.f33958c) && this.f33959d == iVar.f33959d && Intrinsics.a(this.f33960e, iVar.f33960e) && Intrinsics.a(this.f33961f, iVar.f33961f) && this.f33962g == iVar.f33962g && Intrinsics.a(this.f33963h, iVar.f33963h) && Intrinsics.a(this.f33964i, iVar.f33964i) && Intrinsics.a(this.f33965j, iVar.f33965j) && Intrinsics.a(this.f33966k, iVar.f33966k) && Intrinsics.a(this.f33967l, iVar.f33967l) && Intrinsics.a(this.f33968m, iVar.f33968m) && Intrinsics.a(this.f33969n, iVar.f33969n) && Intrinsics.a(this.f33970o, iVar.f33970o);
    }

    public final Map<String, String> f() {
        return this.f33969n;
    }

    public final a g() {
        return this.f33970o;
    }

    public final String h() {
        return this.f33957b;
    }

    public int hashCode() {
        Map<String, Object> map = this.f33956a;
        int i10 = 0;
        int hashCode = (map == null ? 0 : map.hashCode()) * 31;
        String str = this.f33957b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f33958c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        FlowType flowType = this.f33959d;
        int hashCode4 = (hashCode3 + (flowType == null ? 0 : flowType.hashCode())) * 31;
        String str3 = this.f33960e;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f33961f;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        FlowActionType flowActionType = this.f33962g;
        int hashCode7 = (hashCode6 + (flowActionType == null ? 0 : flowActionType.hashCode())) * 31;
        String str5 = this.f33963h;
        int hashCode8 = (hashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f33964i;
        int hashCode9 = (hashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Map<Object, Object> map2 = this.f33965j;
        int hashCode10 = (hashCode9 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.f33966k;
        int hashCode11 = (hashCode10 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, c> map4 = this.f33967l;
        int hashCode12 = (hashCode11 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map<String, Object> map5 = this.f33968m;
        int hashCode13 = (hashCode12 + (map5 == null ? 0 : map5.hashCode())) * 31;
        Map<String, String> map6 = this.f33969n;
        int hashCode14 = (hashCode13 + (map6 == null ? 0 : map6.hashCode())) * 31;
        a aVar = this.f33970o;
        if (aVar != null) {
            i10 = aVar.hashCode();
        }
        return hashCode14 + i10;
    }

    public final String i() {
        return this.f33958c;
    }

    public final FlowType j() {
        return this.f33959d;
    }

    public final String k() {
        return this.f33960e;
    }

    public final String l() {
        return this.f33961f;
    }

    public final FlowActionType m() {
        return this.f33962g;
    }

    public final String n() {
        return this.f33963h;
    }

    public final String o() {
        return this.f33964i;
    }

    public final String p() {
        return this.f33961f;
    }

    public final FlowActionType r() {
        return this.f33962g;
    }

    public final String t() {
        return this.f33957b;
    }

    @NotNull
    public String toString() {
        return "RemoteConfig(uiConf=" + this.f33956a + ", applicantId=" + this.f33957b + ", flowName=" + this.f33958c + ", flowType=" + this.f33959d + ", idDocSetType=" + this.f33960e + ", actionId=" + this.f33961f + ", actionType=" + this.f33962g + ", faceLivenessLic=" + this.f33963h + ", facemapPublicKey=" + this.f33964i + ", sdkDict=" + this.f33965j + ", documentsByCountries=" + this.f33966k + ", phoneCountryCodeWithMasks=" + this.f33967l + ", tinCountryInfo=" + this.f33968m + ", initMetadata=" + this.f33969n + ", eKycConfig=" + this.f33970o + ')';
    }

    public final Map<String, Object> v() {
        return this.f33966k;
    }

    public final a x() {
        return this.f33970o;
    }

    public final String z() {
        return this.f33963h;
    }

    public i(Map<String, ? extends Object> map, String str, String str2, FlowType flowType, String str3, String str4, FlowActionType flowActionType, String str5, String str6, Map<Object, ? extends Object> map2, Map<String, ? extends Object> map3, Map<String, c> map4, Map<String, ? extends Object> map5, Map<String, String> map6, a aVar) {
        this.f33956a = map;
        this.f33957b = str;
        this.f33958c = str2;
        this.f33959d = flowType;
        this.f33960e = str3;
        this.f33961f = str4;
        this.f33962g = flowActionType;
        this.f33963h = str5;
        this.f33964i = str6;
        this.f33965j = map2;
        this.f33966k = map3;
        this.f33967l = map4;
        this.f33968m = map5;
        this.f33969n = map6;
        this.f33970o = aVar;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ i(java.util.Map r20, java.lang.String r21, java.lang.String r22, com.sumsub.sns.core.data.model.FlowType r23, java.lang.String r24, java.lang.String r25, com.sumsub.sns.core.data.model.FlowActionType r26, java.lang.String r27, java.lang.String r28, java.util.Map r29, java.util.Map r30, java.util.Map r31, java.util.Map r32, java.util.Map r33, com.sumsub.sns.core.data.model.remote.a r34, int r35, kotlin.jvm.internal.DefaultConstructorMarker r36) {
        /*
            r19 = this;
            r0 = r35
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r4 = r2
            goto L_0x000b
        L_0x0009:
            r4 = r20
        L_0x000b:
            r1 = r0 & 2
            if (r1 == 0) goto L_0x0011
            r5 = r2
            goto L_0x0013
        L_0x0011:
            r5 = r21
        L_0x0013:
            r1 = r0 & 4
            if (r1 == 0) goto L_0x0019
            r6 = r2
            goto L_0x001b
        L_0x0019:
            r6 = r22
        L_0x001b:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0021
            r7 = r2
            goto L_0x0023
        L_0x0021:
            r7 = r23
        L_0x0023:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0029
            r8 = r2
            goto L_0x002b
        L_0x0029:
            r8 = r24
        L_0x002b:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0031
            r9 = r2
            goto L_0x0033
        L_0x0031:
            r9 = r25
        L_0x0033:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0039
            r10 = r2
            goto L_0x003b
        L_0x0039:
            r10 = r26
        L_0x003b:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x0041
            r11 = r2
            goto L_0x0043
        L_0x0041:
            r11 = r27
        L_0x0043:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0049
            r12 = r2
            goto L_0x004b
        L_0x0049:
            r12 = r28
        L_0x004b:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0051
            r14 = r2
            goto L_0x0053
        L_0x0051:
            r14 = r30
        L_0x0053:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0059
            r15 = r2
            goto L_0x005b
        L_0x0059:
            r15 = r31
        L_0x005b:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x0062
            r16 = r2
            goto L_0x0064
        L_0x0062:
            r16 = r32
        L_0x0064:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r1 == 0) goto L_0x006b
            r17 = r2
            goto L_0x006d
        L_0x006b:
            r17 = r33
        L_0x006d:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L_0x0074
            r18 = r2
            goto L_0x0076
        L_0x0074:
            r18 = r34
        L_0x0076:
            r3 = r19
            r13 = r29
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.i.<init>(java.util.Map, java.lang.String, java.lang.String, com.sumsub.sns.core.data.model.FlowType, java.lang.String, java.lang.String, com.sumsub.sns.core.data.model.FlowActionType, java.lang.String, java.lang.String, java.util.Map, java.util.Map, java.util.Map, java.util.Map, java.util.Map, com.sumsub.sns.core.data.model.remote.a, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
