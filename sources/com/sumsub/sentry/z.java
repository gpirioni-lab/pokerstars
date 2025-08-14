package com.sumsub.sentry;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.sumsub.sentry.SentryLevel;
import com.sumsub.sentry.a0;
import com.sumsub.sentry.b;
import com.sumsub.sentry.d;
import com.sumsub.sentry.d0;
import com.sumsub.sentry.g;
import com.sumsub.sentry.k0;
import com.sumsub.sentry.m0;
import com.sumsub.sentry.p;
import com.sumsub.sentry.q0;
import com.sumsub.sentry.s;
import com.urbanairship.actions.FetchDeviceInfoAction;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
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

@Metadata(bv = {}, d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 p2\u00020\u0001:\u0002\b)B¦\u0001\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#\u0012\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010#\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010=\u0012\u0016\b\u0002\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010D\u0012\b\b\u0002\u0010Q\u001a\u00020Kø\u0001\u0000¢\u0006\u0004\bX\u0010YBâ\u0002\b\u0017\u0012\u0006\u0010[\u001a\u00020Z\u0012\n\b\u0001\u0010]\u001a\u0004\u0018\u00010\\\u0012\n\b\u0001\u0010_\u001a\u0004\u0018\u00010^\u0012\u0016\b\u0001\u0010`\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010D\u0012\n\b\u0001\u0010a\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0001\u0010b\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0001\u0010c\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0001\u0010e\u001a\u0004\u0018\u00010d\u0012\n\b\u0001\u0010f\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0001\u0010g\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0001\u0010j\u001a\n\u0012\u0004\u0012\u00020i\u0018\u00010h\u0012\u0016\b\u0001\u0010l\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020k\u0018\u00010D\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0001\u0010,\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#\u0012\u0010\b\u0001\u00101\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010#\u0012\n\b\u0001\u00108\u001a\u0004\u0018\u000102\u0012\n\b\u0001\u0010<\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0001\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010=\u0012\u0016\b\u0001\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010D\u0012\n\b\u0001\u0010Q\u001a\u0004\u0018\u00010K\u0012\b\u0010n\u001a\u0004\u0018\u00010mø\u0001\u0000¢\u0006\u0004\bX\u0010oJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R1\u0010\u0012\u001a\u00020\t8\u0016@\u0016X\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0018\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0017\u001a\u00020\u00138\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u000b\u0012\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0015\u0010\rR\"\u0010\u001e\u001a\u0004\u0018\u00010\u00188\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\"\u001a\u0004\u0018\u00010\u00138\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u000b\u0012\u0004\b!\u0010\u0011\u001a\u0004\b \u0010\rR0\u0010,\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b%\u0010&\u0012\u0004\b+\u0010\u0011\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R0\u00101\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b.\u0010&\u0012\u0004\b0\u0010\u0011\u001a\u0004\b/\u0010(\"\u0004\b\b\u0010*R\"\u00108\u001a\u0004\u0018\u0001028\u0006X\u0004¢\u0006\u0012\n\u0004\b3\u00104\u0012\u0004\b7\u0010\u0011\u001a\u0004\b5\u00106R\"\u0010<\u001a\u0004\u0018\u00010\u00138\u0006X\u0004¢\u0006\u0012\n\u0004\b9\u0010\u000b\u0012\u0004\b;\u0010\u0011\u001a\u0004\b:\u0010\rR(\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010=8\u0006X\u0004¢\u0006\u0012\n\u0004\b>\u0010?\u0012\u0004\bB\u0010\u0011\u001a\u0004\b@\u0010AR.\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010D8\u0006X\u0004¢\u0006\u0012\n\u0004\bE\u0010F\u0012\u0004\bI\u0010\u0011\u001a\u0004\bG\u0010HR \u0010Q\u001a\u00020K8\u0006X\u0004¢\u0006\u0012\n\u0004\bL\u0010M\u0012\u0004\bP\u0010\u0011\u001a\u0004\bN\u0010OR\u0011\u0010U\u001a\u00020R8F¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0011\u0010W\u001a\u00020R8F¢\u0006\u0006\u001a\u0004\bV\u0010T\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006q"}, d2 = {"Lcom/sumsub/sentry/z;", "Lcom/sumsub/sentry/u;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "Lcom/sumsub/sentry/d0;", "o", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "d", "(Ljava/lang/String;)V", "getEventId-uFNw5ug$annotations", "()V", "eventId", "", "p", "S", "getTimestamp$annotations", "timestamp", "Lcom/sumsub/sentry/p;", "q", "Lcom/sumsub/sentry/p;", "M", "()Lcom/sumsub/sentry/p;", "getMessage$annotations", "message", "r", "K", "getLogger$annotations", "logger", "Lcom/sumsub/sentry/m0;", "Lcom/sumsub/sentry/k0;", "s", "Lcom/sumsub/sentry/m0;", "Q", "()Lcom/sumsub/sentry/m0;", "b", "(Lcom/sumsub/sentry/m0;)V", "getThreads$annotations", "threads", "Lcom/sumsub/sentry/a0;", "t", "E", "getException$annotations", "exception", "Lcom/sumsub/sentry/SentryLevel;", "u", "Lcom/sumsub/sentry/SentryLevel;", "I", "()Lcom/sumsub/sentry/SentryLevel;", "getLevel$annotations", "level", "v", "U", "getTransaction$annotations", "transaction", "", "w", "Ljava/util/List;", "G", "()Ljava/util/List;", "getFingerprint$annotations", "fingerprint", "", "x", "Ljava/util/Map;", "O", "()Ljava/util/Map;", "getModules$annotations", "modules", "Lcom/sumsub/sentry/g;", "y", "Lcom/sumsub/sentry/g;", "B", "()Lcom/sumsub/sentry/g;", "getDebugMeta$annotations", "debugMeta", "", "W", "()Z", "isCrashed", "X", "isErrored", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sentry/p;Ljava/lang/String;Lcom/sumsub/sentry/m0;Lcom/sumsub/sentry/m0;Lcom/sumsub/sentry/SentryLevel;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lcom/sumsub/sentry/g;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "seen1", "Lcom/sumsub/sentry/d;", "contexts", "Lcom/sumsub/sentry/s;", "sdk", "tags", "release", "environment", "platform", "Lcom/sumsub/sentry/q0;", "user", "serverName", "dist", "", "Lcom/sumsub/sentry/b;", "breadcrumbs", "", "extra", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sentry/d;Lcom/sumsub/sentry/s;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sentry/q0;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sentry/p;Ljava/lang/String;Lcom/sumsub/sentry/m0;Lcom/sumsub/sentry/m0;Lcom/sumsub/sentry/SentryLevel;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lcom/sumsub/sentry/g;Lkotlinx/serialization/internal/z1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class z extends u {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private String f33016o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final String f33017p;

    /* renamed from: q  reason: collision with root package name */
    private final p f33018q;

    /* renamed from: r  reason: collision with root package name */
    private final String f33019r;

    /* renamed from: s  reason: collision with root package name */
    private m0<k0> f33020s;

    /* renamed from: t  reason: collision with root package name */
    private m0<a0> f33021t;

    /* renamed from: u  reason: collision with root package name */
    private final SentryLevel f33022u;

    /* renamed from: v  reason: collision with root package name */
    private final String f33023v;

    /* renamed from: w  reason: collision with root package name */
    private final List<String> f33024w;

    /* renamed from: x  reason: collision with root package name */
    private final Map<String, String> f33025x;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private final g f33026y;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/SentryEvent.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/z;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<z> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f33027a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f33028b;

        static {
            a aVar = new a();
            f33027a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.SentryEvent", aVar, 22);
            pluginGeneratedSerialDescriptor.k("contexts", true);
            pluginGeneratedSerialDescriptor.k("sdk", true);
            pluginGeneratedSerialDescriptor.k(FetchDeviceInfoAction.TAGS_KEY, true);
            pluginGeneratedSerialDescriptor.k("release", true);
            pluginGeneratedSerialDescriptor.k("environment", true);
            pluginGeneratedSerialDescriptor.k("platform", true);
            pluginGeneratedSerialDescriptor.k("user", true);
            pluginGeneratedSerialDescriptor.k("server_name", true);
            pluginGeneratedSerialDescriptor.k("dist", true);
            pluginGeneratedSerialDescriptor.k("breadcrumbs", true);
            pluginGeneratedSerialDescriptor.k("extra", true);
            pluginGeneratedSerialDescriptor.k("event_id", true);
            pluginGeneratedSerialDescriptor.k("timestamp", true);
            pluginGeneratedSerialDescriptor.k(WebComponentsConstants.StarsWebConstants.MESSAGE, true);
            pluginGeneratedSerialDescriptor.k("logger", true);
            pluginGeneratedSerialDescriptor.k("threads", true);
            pluginGeneratedSerialDescriptor.k("exception", true);
            pluginGeneratedSerialDescriptor.k(FirebaseAnalytics.Param.LEVEL, true);
            pluginGeneratedSerialDescriptor.k(WebComponentsConstants.TRANSACTION, true);
            pluginGeneratedSerialDescriptor.k("fingerprint", true);
            pluginGeneratedSerialDescriptor.k("modules", true);
            pluginGeneratedSerialDescriptor.k("debug_meta", true);
            f33028b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v2, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v3, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r44v2, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v4, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r44v3, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v5, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v3, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v4, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v5, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v6, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v13, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v7, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v15, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v8, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v17, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v9, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v19, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v32, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v21, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v10, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v6, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v23, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v36, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v7, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v26, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r44v4, resolved type: java.util.List} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v46, resolved type: java.util.List} */
        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.z deserialize(@org.jetbrains.annotations.NotNull yn.e r55) {
            /*
                r54 = this;
                java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
                kotlinx.serialization.descriptors.f r1 = r54.getDescriptor()
                r2 = r55
                yn.c r2 = r2.b(r1)
                boolean r3 = r2.o()
                r13 = 9
                r14 = 7
                r15 = 6
                r4 = 5
                r5 = 3
                r6 = 8
                r7 = 4
                r8 = 2
                r9 = 1
                r10 = 0
                r11 = 0
                if (r3 == 0) goto L_0x0107
                com.sumsub.sentry.d$b r3 = com.sumsub.sentry.d.b.f32797a
                java.lang.Object r3 = r2.z(r1, r10, r3, r11)
                com.sumsub.sentry.s$a r12 = com.sumsub.sentry.s.a.f32978a
                java.lang.Object r9 = r2.p(r1, r9, r12, r11)
                kotlinx.serialization.internal.v0 r12 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.e2 r10 = kotlinx.serialization.internal.e2.f43502a
                r12.<init>(r10, r10)
                java.lang.Object r8 = r2.p(r1, r8, r12, r11)
                java.lang.Object r5 = r2.p(r1, r5, r10, r11)
                java.lang.Object r7 = r2.p(r1, r7, r10, r11)
                java.lang.Object r4 = r2.p(r1, r4, r10, r11)
                com.sumsub.sentry.q0$a r12 = com.sumsub.sentry.q0.a.f32966a
                java.lang.Object r12 = r2.p(r1, r15, r12, r11)
                java.lang.Object r14 = r2.p(r1, r14, r10, r11)
                java.lang.Object r6 = r2.p(r1, r6, r10, r11)
                kotlinx.serialization.internal.f r15 = new kotlinx.serialization.internal.f
                r24 = r3
                com.sumsub.sentry.b$a r3 = com.sumsub.sentry.b.a.f32779a
                r15.<init>(r3)
                java.lang.Object r3 = r2.p(r1, r13, r15, r11)
                kotlinx.serialization.internal.v0 r13 = new kotlinx.serialization.internal.v0
                wn.a r15 = new wn.a
                kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
                r25 = r3
                r3 = 0
                wn.c[] r3 = new wn.c[r3]
                r15.<init>(r0, r11, r3)
                r13.<init>(r10, r15)
                r0 = 10
                java.lang.Object r0 = r2.p(r1, r0, r13, r11)
                com.sumsub.sentry.d0$a r3 = com.sumsub.sentry.d0.a.f32801a
                r13 = 11
                java.lang.Object r3 = r2.z(r1, r13, r3, r11)
                r13 = 12
                java.lang.String r13 = r2.m(r1, r13)
                com.sumsub.sentry.p$a r15 = com.sumsub.sentry.p.a.f32949a
                r22 = r0
                r0 = 13
                java.lang.Object r0 = r2.p(r1, r0, r15, r11)
                r15 = 14
                java.lang.Object r15 = r2.p(r1, r15, r10, r11)
                com.sumsub.sentry.m0$b r11 = com.sumsub.sentry.m0.Companion
                r20 = r0
                com.sumsub.sentry.k0$a r0 = com.sumsub.sentry.k0.a.f32907a
                wn.c r0 = r11.serializer(r0)
                r21 = r3
                r19 = r4
                r3 = 15
                r4 = 0
                java.lang.Object r0 = r2.p(r1, r3, r0, r4)
                com.sumsub.sentry.a0$a r3 = com.sumsub.sentry.a0.a.f32742a
                wn.c r3 = r11.serializer(r3)
                r11 = 16
                java.lang.Object r3 = r2.p(r1, r11, r3, r4)
                com.sumsub.sentry.SentryLevel$a r11 = com.sumsub.sentry.SentryLevel.a.f32722a
                r18 = r0
                r0 = 17
                java.lang.Object r0 = r2.p(r1, r0, r11, r4)
                r11 = 18
                java.lang.Object r11 = r2.p(r1, r11, r10, r4)
                r16 = r0
                kotlinx.serialization.internal.f r0 = new kotlinx.serialization.internal.f
                r0.<init>(r10)
                r17 = r3
                r3 = 19
                java.lang.Object r0 = r2.p(r1, r3, r0, r4)
                kotlinx.serialization.internal.v0 r3 = new kotlinx.serialization.internal.v0
                r3.<init>(r10, r10)
                r10 = 20
                java.lang.Object r3 = r2.p(r1, r10, r3, r4)
                com.sumsub.sentry.g$a r10 = com.sumsub.sentry.g.a.f32832a
                r55 = r0
                r0 = 21
                java.lang.Object r0 = r2.z(r1, r0, r10, r4)
                r4 = 4194303(0x3fffff, float:5.87747E-39)
                r30 = r6
                r28 = r12
                r42 = r13
                r49 = r15
                r15 = r16
                r27 = r19
                r4 = r24
                r6 = r25
                r29 = 4194303(0x3fffff, float:5.87747E-39)
                r12 = r0
                r13 = r3
                r0 = r22
                r3 = r55
                goto L_0x05f2
            L_0x0107:
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                r33 = 0
                r34 = 0
                r35 = 0
                r36 = 0
                r37 = 0
                r38 = 0
                r39 = 0
                r40 = 0
                r41 = 0
                r42 = 0
                r43 = 1
            L_0x012a:
                if (r43 == 0) goto L_0x05bd
                r44 = r9
                int r9 = r2.n(r1)
                switch(r9) {
                    case -1: goto L_0x05a8;
                    case 0: goto L_0x055a;
                    case 1: goto L_0x0522;
                    case 2: goto L_0x04e4;
                    case 3: goto L_0x04aa;
                    case 4: goto L_0x0470;
                    case 5: goto L_0x0432;
                    case 6: goto L_0x03f9;
                    case 7: goto L_0x03c0;
                    case 8: goto L_0x0389;
                    case 9: goto L_0x0351;
                    case 10: goto L_0x030b;
                    case 11: goto L_0x02df;
                    case 12: goto L_0x02b5;
                    case 13: goto L_0x0289;
                    case 14: goto L_0x025d;
                    case 15: goto L_0x0228;
                    case 16: goto L_0x01f5;
                    case 17: goto L_0x01c9;
                    case 18: goto L_0x01a1;
                    case 19: goto L_0x0177;
                    case 20: goto L_0x014d;
                    case 21: goto L_0x013b;
                    default: goto L_0x0135;
                }
            L_0x0135:
                wn.r r0 = new wn.r
                r0.<init>((int) r9)
                throw r0
            L_0x013b:
                com.sumsub.sentry.g$a r9 = com.sumsub.sentry.g.a.f32832a
                r45 = r3
                r3 = 21
                java.lang.Object r12 = r2.z(r1, r3, r9, r12)
                r3 = 2097152(0x200000, float:2.938736E-39)
                r11 = r11 | r3
                r9 = r44
                r3 = r45
                goto L_0x012a
            L_0x014d:
                r45 = r3
                kotlinx.serialization.internal.v0 r3 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                r3.<init>(r9, r9)
                r9 = 20
                java.lang.Object r3 = r2.p(r1, r9, r3, r13)
                r9 = 1048576(0x100000, float:1.469368E-39)
                r48 = r0
                r13 = r3
                r23 = r15
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r28 = r38
                r3 = r45
                r0 = 0
                r9 = 9
                r15 = r14
                r14 = 1048576(0x100000, float:1.469368E-39)
                goto L_0x0594
            L_0x0177:
                r45 = r3
                kotlinx.serialization.internal.f r3 = new kotlinx.serialization.internal.f
                kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                r3.<init>(r9)
                r9 = 19
                java.lang.Object r3 = r2.p(r1, r9, r3, r6)
                r6 = 524288(0x80000, float:7.34684E-40)
                r48 = r0
                r6 = r3
                r23 = r15
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r28 = r38
                r3 = r45
                r0 = 0
                r9 = 9
                r15 = r14
                r14 = 524288(0x80000, float:7.34684E-40)
                goto L_0x0594
            L_0x01a1:
                r45 = r3
                r9 = 19
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r55 = r6
                r6 = 18
                java.lang.Object r3 = r2.p(r1, r6, r3, r14)
                r14 = 262144(0x40000, float:3.67342E-40)
                r6 = r55
                r48 = r0
                r23 = r15
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r28 = r38
                r0 = 0
                r9 = 9
                r15 = r3
                r3 = r45
                goto L_0x0594
            L_0x01c9:
                r45 = r3
                r55 = r6
                r6 = 18
                r9 = 19
                com.sumsub.sentry.SentryLevel$a r3 = com.sumsub.sentry.SentryLevel.a.f32722a
                r6 = 17
                java.lang.Object r3 = r2.p(r1, r6, r3, r15)
                r15 = 131072(0x20000, float:1.83671E-40)
                r6 = r55
                r48 = r0
                r23 = r3
                r15 = r14
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r28 = r38
                r3 = r45
                r0 = 0
                r9 = 9
                r14 = 131072(0x20000, float:1.83671E-40)
                goto L_0x0594
            L_0x01f5:
                r45 = r3
                r55 = r6
                r6 = 17
                r9 = 19
                com.sumsub.sentry.m0$b r3 = com.sumsub.sentry.m0.Companion
                com.sumsub.sentry.a0$a r6 = com.sumsub.sentry.a0.a.f32742a
                wn.c r3 = r3.serializer(r6)
                r6 = 16
                java.lang.Object r3 = r2.p(r1, r6, r3, r4)
                r4 = 65536(0x10000, float:9.18355E-41)
                r6 = r55
                r48 = r0
                r4 = r3
                r23 = r15
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r28 = r38
                r3 = r45
                r0 = 0
                r9 = 9
                r15 = r14
                r14 = 65536(0x10000, float:9.18355E-41)
                goto L_0x0594
            L_0x0228:
                r45 = r3
                r55 = r6
                r6 = 16
                r9 = 19
                com.sumsub.sentry.m0$b r3 = com.sumsub.sentry.m0.Companion
                com.sumsub.sentry.k0$a r6 = com.sumsub.sentry.k0.a.f32907a
                wn.c r3 = r3.serializer(r6)
                r6 = 15
                java.lang.Object r3 = r2.p(r1, r6, r3, r7)
                r7 = 32768(0x8000, float:4.5918E-41)
                r6 = r55
                r48 = r0
                r7 = r3
                r23 = r15
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r28 = r38
                r3 = r45
                r0 = 0
                r9 = 9
                r15 = r14
                r14 = 32768(0x8000, float:4.5918E-41)
                goto L_0x0594
            L_0x025d:
                r45 = r3
                r55 = r6
                r6 = 15
                r9 = 19
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r6 = 14
                java.lang.Object r5 = r2.p(r1, r6, r3, r5)
                r3 = 16384(0x4000, float:2.2959E-41)
                r6 = r55
                r48 = r0
                r23 = r15
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r28 = r38
                r3 = r45
                r0 = 0
                r9 = 9
                r15 = r14
                r14 = 16384(0x4000, float:2.2959E-41)
                goto L_0x0594
            L_0x0289:
                r45 = r3
                r55 = r6
                r6 = 14
                r9 = 19
                com.sumsub.sentry.p$a r3 = com.sumsub.sentry.p.a.f32949a
                r6 = 13
                java.lang.Object r10 = r2.p(r1, r6, r3, r10)
                r3 = 8192(0x2000, float:1.14794E-41)
                r6 = r55
                r48 = r0
                r23 = r15
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r28 = r38
                r3 = r45
                r0 = 0
                r9 = 9
                r15 = r14
                r14 = 8192(0x2000, float:1.14794E-41)
                goto L_0x0594
            L_0x02b5:
                r45 = r3
                r55 = r6
                r3 = 12
                r6 = 13
                r9 = 19
                java.lang.String r40 = r2.m(r1, r3)
                r21 = 4096(0x1000, float:5.74E-42)
                r6 = r55
                r48 = r0
                r23 = r15
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r28 = r38
                r3 = r45
                r0 = 0
                r9 = 9
                r15 = r14
                r14 = 4096(0x1000, float:5.74E-42)
                goto L_0x0594
            L_0x02df:
                r45 = r3
                r55 = r6
                r6 = 13
                r9 = 19
                com.sumsub.sentry.d0$a r3 = com.sumsub.sentry.d0.a.f32801a
                r6 = 11
                java.lang.Object r8 = r2.z(r1, r6, r3, r8)
                r3 = 2048(0x800, float:2.87E-42)
                r6 = r55
                r48 = r0
                r23 = r15
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r28 = r38
                r3 = r45
                r0 = 0
                r9 = 9
                r15 = r14
                r14 = 2048(0x800, float:2.87E-42)
                goto L_0x0594
            L_0x030b:
                r45 = r3
                r55 = r6
                r6 = 11
                r9 = 19
                kotlinx.serialization.internal.v0 r3 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
                wn.a r9 = new wn.a
                r47 = r4
                kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r0)
                r48 = r0
                r49 = r5
                r0 = 0
                wn.c[] r5 = new wn.c[r0]
                r0 = 0
                r9.<init>(r4, r0, r5)
                r3.<init>(r6, r9)
                r4 = r45
                r5 = 10
                java.lang.Object r3 = r2.p(r1, r5, r3, r4)
                r4 = 1024(0x400, float:1.435E-42)
                r6 = r55
                r23 = r15
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r28 = r38
                r4 = r47
                r5 = r49
                r0 = 0
                r9 = 9
                r15 = r14
                r14 = 1024(0x400, float:1.435E-42)
                goto L_0x0594
            L_0x0351:
                r48 = r0
                r47 = r4
                r49 = r5
                r55 = r6
                r0 = 0
                r5 = 10
                r4 = r3
                kotlinx.serialization.internal.f r3 = new kotlinx.serialization.internal.f
                com.sumsub.sentry.b$a r6 = com.sumsub.sentry.b.a.f32779a
                r3.<init>(r6)
                r6 = r44
                r9 = 9
                java.lang.Object r3 = r2.p(r1, r9, r3, r6)
                r6 = 512(0x200, float:7.175E-43)
                r6 = r55
                r44 = r3
                r3 = r4
                r23 = r15
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r28 = r38
                r4 = r47
                r5 = r49
                r0 = 0
                r15 = r14
                r14 = 512(0x200, float:7.175E-43)
                goto L_0x0594
            L_0x0389:
                r48 = r0
                r47 = r4
                r49 = r5
                r55 = r6
                r6 = r44
                r0 = 0
                r5 = 10
                r9 = 9
                r4 = r3
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r0 = r42
                r5 = 8
                java.lang.Object r0 = r2.p(r1, r5, r3, r0)
                r3 = 256(0x100, float:3.59E-43)
                r42 = r0
                r3 = r4
                r23 = r15
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r28 = r38
                r4 = r47
                r5 = r49
                r0 = 0
                r6 = r55
                r15 = r14
                r14 = 256(0x100, float:3.59E-43)
                goto L_0x0594
            L_0x03c0:
                r48 = r0
                r47 = r4
                r49 = r5
                r55 = r6
                r0 = r42
                r6 = r44
                r5 = 8
                r9 = 9
                r4 = r3
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r30 = r0
                r5 = r41
                r0 = 7
                java.lang.Object r41 = r2.p(r1, r0, r3, r5)
                r3 = 128(0x80, float:1.794E-43)
                r3 = r4
                r23 = r15
                r42 = r30
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r28 = r38
                r4 = r47
                r5 = r49
                r0 = 0
                r6 = r55
                r15 = r14
                r14 = 128(0x80, float:1.794E-43)
                goto L_0x0594
            L_0x03f9:
                r48 = r0
                r47 = r4
                r49 = r5
                r55 = r6
                r5 = r41
                r30 = r42
                r6 = r44
                r0 = 7
                r9 = 9
                r4 = r3
                com.sumsub.sentry.q0$a r3 = com.sumsub.sentry.q0.a.f32966a
                r45 = r4
                r0 = r39
                r4 = 6
                java.lang.Object r39 = r2.p(r1, r4, r3, r0)
                r0 = 64
                r23 = r15
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r28 = r38
                r3 = r45
                r4 = r47
                r5 = r49
                r0 = 0
                r6 = r55
                r15 = r14
                r14 = 64
                goto L_0x0594
            L_0x0432:
                r48 = r0
                r45 = r3
                r47 = r4
                r49 = r5
                r55 = r6
                r0 = r39
                r5 = r41
                r30 = r42
                r6 = r44
                r4 = 6
                r9 = 9
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r28 = r0
                r4 = r35
                r0 = 5
                java.lang.Object r3 = r2.p(r1, r0, r3, r4)
                r4 = 32
                r27 = r3
                r23 = r15
                r39 = r28
                r25 = r34
                r26 = r36
                r24 = r37
                r28 = r38
                r3 = r45
                r4 = r47
                r5 = r49
                r0 = 0
                r6 = r55
                r15 = r14
                r14 = 32
                goto L_0x0594
            L_0x0470:
                r48 = r0
                r45 = r3
                r47 = r4
                r49 = r5
                r55 = r6
                r4 = r35
                r28 = r39
                r5 = r41
                r30 = r42
                r6 = r44
                r0 = 5
                r9 = 9
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r27 = r4
                r0 = r36
                r4 = 4
                java.lang.Object r36 = r2.p(r1, r4, r3, r0)
                r23 = r15
                r25 = r34
                r26 = r36
                r24 = r37
                r28 = r38
                r3 = r45
                r4 = r47
                r5 = r49
                r0 = 0
                r6 = r55
                r15 = r14
                r14 = 16
                goto L_0x0594
            L_0x04aa:
                r48 = r0
                r45 = r3
                r47 = r4
                r49 = r5
                r55 = r6
                r27 = r35
                r0 = r36
                r28 = r39
                r5 = r41
                r30 = r42
                r6 = r44
                r4 = 4
                r9 = 9
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r26 = r0
                r4 = r34
                r0 = 3
                java.lang.Object r34 = r2.p(r1, r0, r3, r4)
                r23 = r15
                r25 = r34
                r24 = r37
                r28 = r38
                r3 = r45
                r4 = r47
                r5 = r49
                r0 = 0
                r6 = r55
                r15 = r14
                r14 = 8
                goto L_0x0594
            L_0x04e4:
                r48 = r0
                r45 = r3
                r47 = r4
                r49 = r5
                r55 = r6
                r4 = r34
                r27 = r35
                r26 = r36
                r28 = r39
                r5 = r41
                r30 = r42
                r6 = r44
                r0 = 3
                r9 = 9
                kotlinx.serialization.internal.v0 r3 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.e2 r0 = kotlinx.serialization.internal.e2.f43502a
                r3.<init>(r0, r0)
                r25 = r4
                r0 = r37
                r4 = 2
                java.lang.Object r37 = r2.p(r1, r4, r3, r0)
                r23 = r15
                r24 = r37
                r28 = r38
                r3 = r45
                r4 = r47
                r5 = r49
                r0 = 0
                r6 = r55
                r15 = r14
                r14 = 4
                goto L_0x0594
            L_0x0522:
                r48 = r0
                r45 = r3
                r47 = r4
                r49 = r5
                r55 = r6
                r25 = r34
                r27 = r35
                r26 = r36
                r0 = r37
                r28 = r39
                r5 = r41
                r30 = r42
                r6 = r44
                r4 = 2
                r9 = 9
                com.sumsub.sentry.s$a r3 = com.sumsub.sentry.s.a.f32978a
                r24 = r0
                r4 = r38
                r0 = 1
                java.lang.Object r38 = r2.p(r1, r0, r3, r4)
                r23 = r15
                r28 = r38
                r3 = r45
                r4 = r47
                r5 = r49
                r0 = 0
                r6 = r55
                r15 = r14
                r14 = 2
                goto L_0x0594
            L_0x055a:
                r48 = r0
                r45 = r3
                r47 = r4
                r49 = r5
                r55 = r6
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r4 = r38
                r28 = r39
                r5 = r41
                r30 = r42
                r6 = r44
                r0 = 1
                r9 = 9
                com.sumsub.sentry.d$b r3 = com.sumsub.sentry.d.b.f32797a
                r23 = r4
                r4 = r33
                r0 = 0
                java.lang.Object r3 = r2.z(r1, r0, r3, r4)
                r33 = r3
                r3 = r45
                r4 = r47
                r5 = r49
                r6 = r55
                r28 = r23
                r23 = r15
                r15 = r14
                r14 = 1
            L_0x0594:
                r11 = r11 | r14
                r14 = r15
                r15 = r23
                r37 = r24
                r34 = r25
                r36 = r26
                r35 = r27
                r38 = r28
                r9 = r44
                r0 = r48
                goto L_0x012a
            L_0x05a8:
                r48 = r0
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r23 = r38
                r0 = 0
                r9 = r44
                r0 = r48
                r43 = 0
                goto L_0x012a
            L_0x05bd:
                r45 = r3
                r47 = r4
                r49 = r5
                r55 = r6
                r6 = r9
                r4 = r33
                r25 = r34
                r27 = r35
                r26 = r36
                r24 = r37
                r23 = r38
                r28 = r39
                r5 = r41
                r30 = r42
                r3 = r55
                r18 = r7
                r21 = r8
                r20 = r10
                r29 = r11
                r11 = r14
                r9 = r23
                r8 = r24
                r7 = r26
                r42 = r40
                r0 = r45
                r17 = r47
                r14 = r5
                r5 = r25
            L_0x05f2:
                r2.c(r1)
                com.sumsub.sentry.z r1 = new com.sumsub.sentry.z
                r2 = r4
                com.sumsub.sentry.d r2 = (com.sumsub.sentry.d) r2
                r31 = r9
                com.sumsub.sentry.s r31 = (com.sumsub.sentry.s) r31
                r32 = r8
                java.util.Map r32 = (java.util.Map) r32
                r33 = r5
                java.lang.String r33 = (java.lang.String) r33
                r34 = r7
                java.lang.String r34 = (java.lang.String) r34
                r35 = r27
                java.lang.String r35 = (java.lang.String) r35
                r36 = r28
                com.sumsub.sentry.q0 r36 = (com.sumsub.sentry.q0) r36
                r37 = r14
                java.lang.String r37 = (java.lang.String) r37
                r38 = r30
                java.lang.String r38 = (java.lang.String) r38
                r39 = r6
                java.util.List r39 = (java.util.List) r39
                r40 = r0
                java.util.Map r40 = (java.util.Map) r40
                com.sumsub.sentry.d0 r21 = (com.sumsub.sentry.d0) r21
                if (r21 == 0) goto L_0x062d
                java.lang.String r0 = r21.b()
                r41 = r0
                goto L_0x062f
            L_0x062d:
                r41 = 0
            L_0x062f:
                r43 = r20
                com.sumsub.sentry.p r43 = (com.sumsub.sentry.p) r43
                r44 = r49
                java.lang.String r44 = (java.lang.String) r44
                r45 = r18
                com.sumsub.sentry.m0 r45 = (com.sumsub.sentry.m0) r45
                r46 = r17
                com.sumsub.sentry.m0 r46 = (com.sumsub.sentry.m0) r46
                r47 = r15
                com.sumsub.sentry.SentryLevel r47 = (com.sumsub.sentry.SentryLevel) r47
                r48 = r11
                java.lang.String r48 = (java.lang.String) r48
                r49 = r3
                java.util.List r49 = (java.util.List) r49
                r50 = r13
                java.util.Map r50 = (java.util.Map) r50
                r51 = r12
                com.sumsub.sentry.g r51 = (com.sumsub.sentry.g) r51
                r52 = 0
                r53 = 0
                r28 = r1
                r30 = r2
                r28.<init>(r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.z.a.deserialize(yn.e):com.sumsub.sentry.z");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            m0.b bVar = m0.Companion;
            return new c[]{d.b.f32797a, xn.a.t(s.a.f32978a), xn.a.t(new v0(e2Var, e2Var)), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(q0.a.f32966a), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(new kotlinx.serialization.internal.f(b.a.f32779a)), xn.a.t(new v0(e2Var, new wn.a(n0.b(Object.class), (c) null, new c[0]))), d0.a.f32801a, e2Var, xn.a.t(p.a.f32949a), xn.a.t(e2Var), xn.a.t(bVar.serializer(k0.a.f32907a)), xn.a.t(bVar.serializer(a0.a.f32742a)), xn.a.t(SentryLevel.a.f32722a), xn.a.t(e2Var), xn.a.t(new kotlinx.serialization.internal.f(e2Var)), xn.a.t(new v0(e2Var, e2Var)), g.a.f32832a};
        }

        @NotNull
        public f getDescriptor() {
            return f33028b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull z zVar) {
            f descriptor = getDescriptor();
            yn.d b10 = fVar.b(descriptor);
            z.a(zVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sentry/z$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/z;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<z> serializer() {
            return a.f33027a;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    private z(int i10, d dVar, s sVar, Map<String, String> map, String str, String str2, String str3, q0 q0Var, String str4, String str5, List<b> list, Map<String, Object> map2, String str6, String str7, p pVar, String str8, m0<k0> m0Var, m0<a0> m0Var2, SentryLevel sentryLevel, String str9, List<String> list2, Map<String, String> map3, g gVar, z1 z1Var) {
        super(i10, dVar, sVar, map, str, str2, str3, q0Var, str4, str5, list, map2, z1Var);
        String str10;
        int i11 = i10;
        if ((i11 & 0) != 0) {
            p1.a(i11, 0, a.f33027a.getDescriptor());
        }
        this.f33016o = (i11 & 2048) == 0 ? d0.a((String) null, 1, (DefaultConstructorMarker) null) : str6;
        if ((i11 & 4096) == 0) {
            e eVar = e.f32803a;
            str10 = eVar.a(eVar.a());
        } else {
            str10 = str7;
        }
        this.f33017p = str10;
        if ((i11 & 8192) == 0) {
            this.f33018q = null;
        } else {
            this.f33018q = pVar;
        }
        if ((i11 & 16384) == 0) {
            this.f33019r = null;
        } else {
            this.f33019r = str8;
        }
        if ((32768 & i11) == 0) {
            this.f33020s = null;
        } else {
            this.f33020s = m0Var;
        }
        if ((65536 & i11) == 0) {
            this.f33021t = null;
        } else {
            this.f33021t = m0Var2;
        }
        if ((131072 & i11) == 0) {
            this.f33022u = null;
        } else {
            this.f33022u = sentryLevel;
        }
        if ((262144 & i11) == 0) {
            this.f33023v = null;
        } else {
            this.f33023v = str9;
        }
        if ((524288 & i11) == 0) {
            this.f33024w = null;
        } else {
            this.f33024w = list2;
        }
        if ((1048576 & i11) == 0) {
            this.f33025x = null;
        } else {
            this.f33025x = map3;
        }
        this.f33026y = (2097152 & i11) == 0 ? new g((r) null, (List) null, 3, (DefaultConstructorMarker) null) : gVar;
    }

    public /* synthetic */ z(int i10, d dVar, s sVar, Map map, String str, String str2, String str3, q0 q0Var, String str4, String str5, List list, Map map2, String str6, String str7, p pVar, String str8, m0 m0Var, m0 m0Var2, SentryLevel sentryLevel, String str9, List list2, Map map3, g gVar, z1 z1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, dVar, sVar, map, str, str2, str3, q0Var, str4, str5, list, map2, str6, str7, pVar, str8, m0Var, m0Var2, sentryLevel, str9, list2, map3, gVar, z1Var);
    }

    public /* synthetic */ z(String str, String str2, p pVar, String str3, m0 m0Var, m0 m0Var2, SentryLevel sentryLevel, String str4, List list, Map map, g gVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, pVar, str3, m0Var, m0Var2, sentryLevel, str4, list, map, gVar);
    }

    public static /* synthetic */ void C() {
    }

    public static /* synthetic */ void D() {
    }

    public static /* synthetic */ void F() {
    }

    public static /* synthetic */ void H() {
    }

    public static /* synthetic */ void J() {
    }

    public static /* synthetic */ void L() {
    }

    public static /* synthetic */ void N() {
    }

    public static /* synthetic */ void P() {
    }

    public static /* synthetic */ void R() {
    }

    public static /* synthetic */ void T() {
    }

    public static /* synthetic */ void V() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(@org.jetbrains.annotations.NotNull com.sumsub.sentry.z r7, @org.jetbrains.annotations.NotNull yn.d r8, @org.jetbrains.annotations.NotNull kotlinx.serialization.descriptors.f r9) {
        /*
            com.sumsub.sentry.u.a(r7, r8, r9)
            r0 = 11
            boolean r1 = r8.z(r9, r0)
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x000f
            goto L_0x001d
        L_0x000f:
            java.lang.String r1 = r7.j()
            java.lang.String r5 = com.sumsub.sentry.d0.a(r2, r4, r2)
            boolean r1 = com.sumsub.sentry.d0.a((java.lang.String) r1, (java.lang.String) r5)
            if (r1 != 0) goto L_0x001f
        L_0x001d:
            r1 = 1
            goto L_0x0020
        L_0x001f:
            r1 = 0
        L_0x0020:
            if (r1 == 0) goto L_0x002f
            com.sumsub.sentry.d0$a r1 = com.sumsub.sentry.d0.a.f32801a
            java.lang.String r5 = r7.j()
            com.sumsub.sentry.d0 r5 = com.sumsub.sentry.d0.a(r5)
            r8.e(r9, r0, r1, r5)
        L_0x002f:
            r0 = 12
            boolean r1 = r8.z(r9, r0)
            if (r1 == 0) goto L_0x0038
            goto L_0x004a
        L_0x0038:
            java.lang.String r1 = r7.f33017p
            com.sumsub.sentry.e r5 = com.sumsub.sentry.e.f32803a
            java.util.Date r6 = r5.a()
            java.lang.String r5 = r5.a((java.util.Date) r6)
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r5)
            if (r1 != 0) goto L_0x004c
        L_0x004a:
            r1 = 1
            goto L_0x004d
        L_0x004c:
            r1 = 0
        L_0x004d:
            if (r1 == 0) goto L_0x0054
            java.lang.String r1 = r7.f33017p
            r8.y(r9, r0, r1)
        L_0x0054:
            r0 = 13
            boolean r1 = r8.z(r9, r0)
            if (r1 == 0) goto L_0x005d
            goto L_0x0061
        L_0x005d:
            com.sumsub.sentry.p r1 = r7.f33018q
            if (r1 == 0) goto L_0x0063
        L_0x0061:
            r1 = 1
            goto L_0x0064
        L_0x0063:
            r1 = 0
        L_0x0064:
            if (r1 == 0) goto L_0x006d
            com.sumsub.sentry.p$a r1 = com.sumsub.sentry.p.a.f32949a
            com.sumsub.sentry.p r5 = r7.f33018q
            r8.i(r9, r0, r1, r5)
        L_0x006d:
            r0 = 14
            boolean r1 = r8.z(r9, r0)
            if (r1 == 0) goto L_0x0076
            goto L_0x007a
        L_0x0076:
            java.lang.String r1 = r7.f33019r
            if (r1 == 0) goto L_0x007c
        L_0x007a:
            r1 = 1
            goto L_0x007d
        L_0x007c:
            r1 = 0
        L_0x007d:
            if (r1 == 0) goto L_0x0086
            kotlinx.serialization.internal.e2 r1 = kotlinx.serialization.internal.e2.f43502a
            java.lang.String r5 = r7.f33019r
            r8.i(r9, r0, r1, r5)
        L_0x0086:
            r0 = 15
            boolean r1 = r8.z(r9, r0)
            if (r1 == 0) goto L_0x008f
            goto L_0x0093
        L_0x008f:
            com.sumsub.sentry.m0<com.sumsub.sentry.k0> r1 = r7.f33020s
            if (r1 == 0) goto L_0x0095
        L_0x0093:
            r1 = 1
            goto L_0x0096
        L_0x0095:
            r1 = 0
        L_0x0096:
            if (r1 == 0) goto L_0x00a5
            com.sumsub.sentry.m0$b r1 = com.sumsub.sentry.m0.Companion
            com.sumsub.sentry.k0$a r5 = com.sumsub.sentry.k0.a.f32907a
            wn.c r1 = r1.serializer(r5)
            com.sumsub.sentry.m0<com.sumsub.sentry.k0> r5 = r7.f33020s
            r8.i(r9, r0, r1, r5)
        L_0x00a5:
            r0 = 16
            boolean r1 = r8.z(r9, r0)
            if (r1 == 0) goto L_0x00ae
            goto L_0x00b2
        L_0x00ae:
            com.sumsub.sentry.m0<com.sumsub.sentry.a0> r1 = r7.f33021t
            if (r1 == 0) goto L_0x00b4
        L_0x00b2:
            r1 = 1
            goto L_0x00b5
        L_0x00b4:
            r1 = 0
        L_0x00b5:
            if (r1 == 0) goto L_0x00c4
            com.sumsub.sentry.m0$b r1 = com.sumsub.sentry.m0.Companion
            com.sumsub.sentry.a0$a r5 = com.sumsub.sentry.a0.a.f32742a
            wn.c r1 = r1.serializer(r5)
            com.sumsub.sentry.m0<com.sumsub.sentry.a0> r5 = r7.f33021t
            r8.i(r9, r0, r1, r5)
        L_0x00c4:
            r0 = 17
            boolean r1 = r8.z(r9, r0)
            if (r1 == 0) goto L_0x00cd
            goto L_0x00d1
        L_0x00cd:
            com.sumsub.sentry.SentryLevel r1 = r7.f33022u
            if (r1 == 0) goto L_0x00d3
        L_0x00d1:
            r1 = 1
            goto L_0x00d4
        L_0x00d3:
            r1 = 0
        L_0x00d4:
            if (r1 == 0) goto L_0x00dd
            com.sumsub.sentry.SentryLevel$a r1 = com.sumsub.sentry.SentryLevel.a.f32722a
            com.sumsub.sentry.SentryLevel r5 = r7.f33022u
            r8.i(r9, r0, r1, r5)
        L_0x00dd:
            r0 = 18
            boolean r1 = r8.z(r9, r0)
            if (r1 == 0) goto L_0x00e6
            goto L_0x00ea
        L_0x00e6:
            java.lang.String r1 = r7.f33023v
            if (r1 == 0) goto L_0x00ec
        L_0x00ea:
            r1 = 1
            goto L_0x00ed
        L_0x00ec:
            r1 = 0
        L_0x00ed:
            if (r1 == 0) goto L_0x00f6
            kotlinx.serialization.internal.e2 r1 = kotlinx.serialization.internal.e2.f43502a
            java.lang.String r5 = r7.f33023v
            r8.i(r9, r0, r1, r5)
        L_0x00f6:
            r0 = 19
            boolean r1 = r8.z(r9, r0)
            if (r1 == 0) goto L_0x00ff
            goto L_0x0103
        L_0x00ff:
            java.util.List<java.lang.String> r1 = r7.f33024w
            if (r1 == 0) goto L_0x0105
        L_0x0103:
            r1 = 1
            goto L_0x0106
        L_0x0105:
            r1 = 0
        L_0x0106:
            if (r1 == 0) goto L_0x0114
            kotlinx.serialization.internal.f r1 = new kotlinx.serialization.internal.f
            kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
            r1.<init>(r5)
            java.util.List<java.lang.String> r5 = r7.f33024w
            r8.i(r9, r0, r1, r5)
        L_0x0114:
            r0 = 20
            boolean r1 = r8.z(r9, r0)
            if (r1 == 0) goto L_0x011d
            goto L_0x0121
        L_0x011d:
            java.util.Map<java.lang.String, java.lang.String> r1 = r7.f33025x
            if (r1 == 0) goto L_0x0123
        L_0x0121:
            r1 = 1
            goto L_0x0124
        L_0x0123:
            r1 = 0
        L_0x0124:
            if (r1 == 0) goto L_0x0132
            kotlinx.serialization.internal.v0 r1 = new kotlinx.serialization.internal.v0
            kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
            r1.<init>(r5, r5)
            java.util.Map<java.lang.String, java.lang.String> r5 = r7.f33025x
            r8.i(r9, r0, r1, r5)
        L_0x0132:
            r0 = 21
            boolean r1 = r8.z(r9, r0)
            if (r1 == 0) goto L_0x013b
            goto L_0x0149
        L_0x013b:
            com.sumsub.sentry.g r1 = r7.f33026y
            com.sumsub.sentry.g r5 = new com.sumsub.sentry.g
            r6 = 3
            r5.<init>((com.sumsub.sentry.r) r2, (java.util.List) r2, (int) r6, (kotlin.jvm.internal.DefaultConstructorMarker) r2)
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r5)
            if (r1 != 0) goto L_0x014a
        L_0x0149:
            r3 = 1
        L_0x014a:
            if (r3 == 0) goto L_0x0153
            com.sumsub.sentry.g$a r1 = com.sumsub.sentry.g.a.f32832a
            com.sumsub.sentry.g r7 = r7.f33026y
            r8.e(r9, r0, r1, r7)
        L_0x0153:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.z.a(com.sumsub.sentry.z, yn.d, kotlinx.serialization.descriptors.f):void");
    }

    @NotNull
    public final g B() {
        return this.f33026y;
    }

    public final m0<a0> E() {
        return this.f33021t;
    }

    public final List<String> G() {
        return this.f33024w;
    }

    public final SentryLevel I() {
        return this.f33022u;
    }

    public final String K() {
        return this.f33019r;
    }

    public final p M() {
        return this.f33018q;
    }

    public final Map<String, String> O() {
        return this.f33025x;
    }

    public final m0<k0> Q() {
        return this.f33020s;
    }

    @NotNull
    public final String S() {
        return this.f33017p;
    }

    public final String U() {
        return this.f33023v;
    }

    public final boolean W() {
        List<a0> a10;
        m0<a0> m0Var = this.f33021t;
        if (m0Var == null || (a10 = m0Var.a()) == null) {
            return false;
        }
        for (a0 a0Var : a10) {
            if (a0Var.a() != null && a0Var.a().e() != null && !a0Var.a().e().booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.a();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean X() {
        /*
            r2 = this;
            com.sumsub.sentry.m0<com.sumsub.sentry.a0> r0 = r2.f33021t
            r1 = 1
            if (r0 == 0) goto L_0x0013
            java.util.List r0 = r0.a()
            if (r0 == 0) goto L_0x0013
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r1
            if (r0 != r1) goto L_0x0013
            goto L_0x0014
        L_0x0013:
            r1 = 0
        L_0x0014:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.z.X():boolean");
    }

    public final void b(m0<k0> m0Var) {
        this.f33020s = m0Var;
    }

    public void d(@NotNull String str) {
        this.f33016o = str;
    }

    @NotNull
    public String j() {
        return this.f33016o;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ z(java.lang.String r14, java.lang.String r15, com.sumsub.sentry.p r16, java.lang.String r17, com.sumsub.sentry.m0 r18, com.sumsub.sentry.m0 r19, com.sumsub.sentry.SentryLevel r20, java.lang.String r21, java.util.List r22, java.util.Map r23, com.sumsub.sentry.g r24, int r25, kotlin.jvm.internal.DefaultConstructorMarker r26) {
        /*
            r13 = this;
            r0 = r25
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x000d
            r1 = 1
            java.lang.String r1 = com.sumsub.sentry.d0.a(r2, r1, r2)
            goto L_0x000e
        L_0x000d:
            r1 = r14
        L_0x000e:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x001d
            com.sumsub.sentry.e r3 = com.sumsub.sentry.e.f32803a
            java.util.Date r4 = r3.a()
            java.lang.String r3 = r3.a((java.util.Date) r4)
            goto L_0x001e
        L_0x001d:
            r3 = r15
        L_0x001e:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0024
            r4 = r2
            goto L_0x0026
        L_0x0024:
            r4 = r16
        L_0x0026:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x002c
            r5 = r2
            goto L_0x002e
        L_0x002c:
            r5 = r17
        L_0x002e:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0034
            r6 = r2
            goto L_0x0036
        L_0x0034:
            r6 = r18
        L_0x0036:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x003c
            r7 = r2
            goto L_0x003e
        L_0x003c:
            r7 = r19
        L_0x003e:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0044
            r8 = r2
            goto L_0x0046
        L_0x0044:
            r8 = r20
        L_0x0046:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x004c
            r9 = r2
            goto L_0x004e
        L_0x004c:
            r9 = r21
        L_0x004e:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0054
            r10 = r2
            goto L_0x0056
        L_0x0054:
            r10 = r22
        L_0x0056:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x005c
            r11 = r2
            goto L_0x005e
        L_0x005c:
            r11 = r23
        L_0x005e:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0069
            com.sumsub.sentry.g r0 = new com.sumsub.sentry.g
            r12 = 3
            r0.<init>((com.sumsub.sentry.r) r2, (java.util.List) r2, (int) r12, (kotlin.jvm.internal.DefaultConstructorMarker) r2)
            goto L_0x006b
        L_0x0069:
            r0 = r24
        L_0x006b:
            r2 = 0
            r14 = r13
            r15 = r1
            r16 = r3
            r17 = r4
            r18 = r5
            r19 = r6
            r20 = r7
            r21 = r8
            r22 = r9
            r23 = r10
            r24 = r11
            r25 = r0
            r26 = r2
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.z.<init>(java.lang.String, java.lang.String, com.sumsub.sentry.p, java.lang.String, com.sumsub.sentry.m0, com.sumsub.sentry.m0, com.sumsub.sentry.SentryLevel, java.lang.String, java.util.List, java.util.Map, com.sumsub.sentry.g, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final void a(m0<a0> m0Var) {
        this.f33021t = m0Var;
    }

    private z(String str, String str2, p pVar, String str3, m0<k0> m0Var, m0<a0> m0Var2, SentryLevel sentryLevel, String str4, List<String> list, Map<String, String> map, g gVar) {
        this.f33016o = str;
        this.f33017p = str2;
        this.f33018q = pVar;
        this.f33019r = str3;
        this.f33020s = m0Var;
        this.f33021t = m0Var2;
        this.f33022u = sentryLevel;
        this.f33023v = str4;
        this.f33024w = list;
        this.f33025x = map;
        this.f33026y = gVar;
    }
}
