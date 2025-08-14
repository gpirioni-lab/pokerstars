package com.sumsub.sentry;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 `2\u00020\u0001:\u0002\b\u0011B\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0015\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\t\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010;\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010;\u0012\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bZ\u0010[BÏ\u0001\b\u0017\u0012\u0006\u0010\\\u001a\u00020\u001c\u0012\n\b\u0001\u0010&\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010*\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010-\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u00103\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0001\u00105\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0001\u00108\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010:\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010A\u001a\u0004\u0018\u00010;\u0012\n\b\u0001\u0010E\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010I\u001a\u0004\u0018\u00010;\u0012\n\b\u0001\u0010L\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010O\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010S\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010V\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010Y\u001a\u0004\u0018\u00010\n\u0012\b\u0010^\u001a\u0004\u0018\u00010]¢\u0006\u0004\bZ\u0010_J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R(\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u000b\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR(\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u0012\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0012\u0010\rR.\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00158\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\u000f\u001a\u0004\b\u0018\u0010\u0019R(\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u000b\u0012\u0004\b\u001f\u0010\u000f\u001a\u0004\b\u001e\u0010\rR\"\u0010&\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b%\u0010\u000f\u001a\u0004\b#\u0010$R\"\u0010*\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b'\u0010\"\u0012\u0004\b)\u0010\u000f\u001a\u0004\b(\u0010$R\"\u0010-\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b#\u0010\"\u0012\u0004\b,\u0010\u000f\u001a\u0004\b+\u0010$R\"\u00103\u001a\u0004\u0018\u00010\u001c8\u0006X\u0004¢\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b2\u0010\u000f\u001a\u0004\b0\u00101R\"\u00105\u001a\u0004\u0018\u00010\u001c8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010/\u0012\u0004\b4\u0010\u000f\u001a\u0004\b\u0016\u00101R\"\u00108\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b6\u0010\"\u0012\u0004\b7\u0010\u000f\u001a\u0004\b\b\u0010$R\"\u0010:\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b(\u0010\"\u0012\u0004\b9\u0010\u000f\u001a\u0004\b!\u0010$R\"\u0010A\u001a\u0004\u0018\u00010;8\u0006X\u0004¢\u0006\u0012\n\u0004\b<\u0010=\u0012\u0004\b@\u0010\u000f\u001a\u0004\b>\u0010?R\"\u0010E\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\bB\u0010\"\u0012\u0004\bD\u0010\u000f\u001a\u0004\bC\u0010$R\"\u0010I\u001a\u0004\u0018\u00010;8\u0006X\u0004¢\u0006\u0012\n\u0004\bF\u0010=\u0012\u0004\bH\u0010\u000f\u001a\u0004\bG\u0010?R\"\u0010L\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b>\u0010\"\u0012\u0004\bK\u0010\u000f\u001a\u0004\bJ\u0010$R\"\u0010O\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\bM\u0010\"\u0012\u0004\bN\u0010\u000f\u001a\u0004\bB\u0010$R\"\u0010S\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\bP\u0010\"\u0012\u0004\bR\u0010\u000f\u001a\u0004\bQ\u0010$R\"\u0010V\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\bT\u0010\"\u0012\u0004\bU\u0010\u000f\u001a\u0004\bP\u0010$R\"\u0010Y\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b0\u0010\"\u0012\u0004\bX\u0010\u000f\u001a\u0004\bW\u0010$¨\u0006a"}, d2 = {"Lcom/sumsub/sentry/h0;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "", "Ljava/util/List;", "C", "()Ljava/util/List;", "getPreContext$annotations", "()V", "preContext", "b", "A", "getPostContext$annotations", "postContext", "", "c", "Ljava/util/Map;", "I", "()Ljava/util/Map;", "getVars$annotations", "vars", "", "d", "i", "getFramesOmitted$annotations", "framesOmitted", "e", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "getFilename$annotations", "filename", "f", "k", "getFunction$annotations", "function", "u", "getModule$annotations", "module", "h", "Ljava/lang/Integer;", "s", "()Ljava/lang/Integer;", "getLineno$annotations", "lineno", "getColno$annotations", "colno", "j", "getAbsPath$annotations", "absPath", "getContextLine$annotations", "contextLine", "", "l", "Ljava/lang/Boolean;", "o", "()Ljava/lang/Boolean;", "getInApp$annotations", "inApp", "m", "w", "getPkg$annotations", "pkg", "n", "K", "isNative$annotations", "isNative", "y", "getPlatform$annotations", "platform", "p", "getImageAddr$annotations", "imageAddr", "q", "G", "getSymbolAddr$annotations", "symbolAddr", "r", "getInstructionAddr$annotations", "instructionAddr", "E", "getRawFunction$annotations", "rawFunction", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class h0 {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f32841a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f32842b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, String> f32843c;

    /* renamed from: d  reason: collision with root package name */
    private final List<Integer> f32844d;

    /* renamed from: e  reason: collision with root package name */
    private final String f32845e;

    /* renamed from: f  reason: collision with root package name */
    private final String f32846f;

    /* renamed from: g  reason: collision with root package name */
    private final String f32847g;

    /* renamed from: h  reason: collision with root package name */
    private final Integer f32848h;

    /* renamed from: i  reason: collision with root package name */
    private final Integer f32849i;

    /* renamed from: j  reason: collision with root package name */
    private final String f32850j;

    /* renamed from: k  reason: collision with root package name */
    private final String f32851k;

    /* renamed from: l  reason: collision with root package name */
    private final Boolean f32852l;

    /* renamed from: m  reason: collision with root package name */
    private final String f32853m;

    /* renamed from: n  reason: collision with root package name */
    private final Boolean f32854n;

    /* renamed from: o  reason: collision with root package name */
    private final String f32855o;

    /* renamed from: p  reason: collision with root package name */
    private final String f32856p;

    /* renamed from: q  reason: collision with root package name */
    private final String f32857q;

    /* renamed from: r  reason: collision with root package name */
    private final String f32858r;

    /* renamed from: s  reason: collision with root package name */
    private final String f32859s;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/SentryStackFrame.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/h0;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<h0> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32860a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32861b;

        static {
            a aVar = new a();
            f32860a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.SentryStackFrame", aVar, 15);
            pluginGeneratedSerialDescriptor.k("filename", true);
            pluginGeneratedSerialDescriptor.k("function", true);
            pluginGeneratedSerialDescriptor.k("module", true);
            pluginGeneratedSerialDescriptor.k("lineno", true);
            pluginGeneratedSerialDescriptor.k("colno", true);
            pluginGeneratedSerialDescriptor.k("abs_path", true);
            pluginGeneratedSerialDescriptor.k("context_line", true);
            pluginGeneratedSerialDescriptor.k("in_app", true);
            pluginGeneratedSerialDescriptor.k("package", true);
            pluginGeneratedSerialDescriptor.k("native", true);
            pluginGeneratedSerialDescriptor.k("platform", true);
            pluginGeneratedSerialDescriptor.k("image_addr", true);
            pluginGeneratedSerialDescriptor.k("symbol_addr", true);
            pluginGeneratedSerialDescriptor.k("instruction_addr", true);
            pluginGeneratedSerialDescriptor.k("raw_function", true);
            f32861b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:22:0x01a6, code lost:
            r6 = r16;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x01a8, code lost:
            r2 = r34;
         */
        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.h0 deserialize(@org.jetbrains.annotations.NotNull yn.e r39) {
            /*
                r38 = this;
                kotlinx.serialization.descriptors.f r0 = r38.getDescriptor()
                r1 = r39
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r7 = 10
                r8 = 9
                r9 = 7
                r10 = 6
                r11 = 5
                r12 = 3
                r13 = 8
                r14 = 4
                r15 = 2
                r3 = 0
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L_0x0077
                kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r3 = r1.p(r0, r3, r2, r5)
                java.lang.Object r4 = r1.p(r0, r4, r2, r5)
                java.lang.Object r15 = r1.p(r0, r15, r2, r5)
                kotlinx.serialization.internal.r0 r6 = kotlinx.serialization.internal.r0.f43577a
                java.lang.Object r12 = r1.p(r0, r12, r6, r5)
                java.lang.Object r6 = r1.p(r0, r14, r6, r5)
                java.lang.Object r11 = r1.p(r0, r11, r2, r5)
                java.lang.Object r10 = r1.p(r0, r10, r2, r5)
                kotlinx.serialization.internal.i r14 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r9 = r1.p(r0, r9, r14, r5)
                java.lang.Object r13 = r1.p(r0, r13, r2, r5)
                java.lang.Object r8 = r1.p(r0, r8, r14, r5)
                java.lang.Object r7 = r1.p(r0, r7, r2, r5)
                r14 = 11
                java.lang.Object r14 = r1.p(r0, r14, r2, r5)
                r18 = r3
                r3 = 12
                java.lang.Object r3 = r1.p(r0, r3, r2, r5)
                r17 = r3
                r3 = 13
                java.lang.Object r3 = r1.p(r0, r3, r2, r5)
                r16 = r3
                r3 = 14
                java.lang.Object r2 = r1.p(r0, r3, r2, r5)
                r3 = 32767(0x7fff, float:4.5916E-41)
                r3 = r16
                r20 = 32767(0x7fff, float:4.5916E-41)
                goto L_0x0229
            L_0x0077:
                r2 = 0
                r3 = 14
                r2 = r5
                r4 = r2
                r6 = r4
                r7 = r6
                r8 = r7
                r9 = r8
                r10 = r9
                r11 = r10
                r12 = r11
                r13 = r12
                r14 = r13
                r15 = r14
                r29 = r15
                r30 = r29
                r31 = r30
                r5 = 0
                r32 = 1
            L_0x008f:
                if (r32 == 0) goto L_0x0203
                int r3 = r1.n(r0)
                switch(r3) {
                    case -1: goto L_0x01e8;
                    case 0: goto L_0x01c6;
                    case 1: goto L_0x01ab;
                    case 2: goto L_0x0194;
                    case 3: goto L_0x0181;
                    case 4: goto L_0x016e;
                    case 5: goto L_0x015b;
                    case 6: goto L_0x0148;
                    case 7: goto L_0x0134;
                    case 8: goto L_0x011e;
                    case 9: goto L_0x0108;
                    case 10: goto L_0x00f2;
                    case 11: goto L_0x00dc;
                    case 12: goto L_0x00c0;
                    case 13: goto L_0x00ac;
                    case 14: goto L_0x009e;
                    default: goto L_0x0098;
                }
            L_0x0098:
                wn.r r0 = new wn.r
                r0.<init>((int) r3)
                throw r0
            L_0x009e:
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r34 = r2
                r2 = 14
                java.lang.Object r6 = r1.p(r0, r2, r3, r6)
                r5 = r5 | 16384(0x4000, float:2.2959E-41)
                goto L_0x01a8
            L_0x00ac:
                r34 = r2
                r2 = 14
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r16 = r6
                r2 = r30
                r6 = 13
                java.lang.Object r30 = r1.p(r0, r6, r3, r2)
                r5 = r5 | 8192(0x2000, float:1.14794E-41)
                goto L_0x01a6
            L_0x00c0:
                r34 = r2
                r16 = r6
                r2 = r30
                r6 = 13
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r17 = r2
                r6 = r29
                r2 = 12
                java.lang.Object r29 = r1.p(r0, r2, r3, r6)
                r5 = r5 | 4096(0x1000, float:5.74E-42)
                r6 = r16
                r30 = r17
                goto L_0x01a8
            L_0x00dc:
                r34 = r2
                r16 = r6
                r6 = r29
                r17 = r30
                r2 = 12
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r2 = 11
                java.lang.Object r7 = r1.p(r0, r2, r3, r7)
                r5 = r5 | 2048(0x800, float:2.87E-42)
                goto L_0x01a6
            L_0x00f2:
                r34 = r2
                r16 = r6
                r6 = r29
                r17 = r30
                r2 = 11
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r2 = 10
                java.lang.Object r8 = r1.p(r0, r2, r3, r8)
                r5 = r5 | 1024(0x400, float:1.435E-42)
                goto L_0x01a6
            L_0x0108:
                r34 = r2
                r16 = r6
                r6 = r29
                r17 = r30
                r2 = 10
                kotlinx.serialization.internal.i r3 = kotlinx.serialization.internal.i.f43529a
                r2 = 9
                java.lang.Object r13 = r1.p(r0, r2, r3, r13)
                r5 = r5 | 512(0x200, float:7.175E-43)
                goto L_0x01a6
            L_0x011e:
                r34 = r2
                r16 = r6
                r6 = r29
                r17 = r30
                r2 = 9
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r2 = 8
                java.lang.Object r9 = r1.p(r0, r2, r3, r9)
                r5 = r5 | 256(0x100, float:3.59E-43)
                goto L_0x01a6
            L_0x0134:
                r34 = r2
                r16 = r6
                r6 = r29
                r17 = r30
                r2 = 8
                kotlinx.serialization.internal.i r3 = kotlinx.serialization.internal.i.f43529a
                r2 = 7
                java.lang.Object r10 = r1.p(r0, r2, r3, r10)
                r5 = r5 | 128(0x80, float:1.794E-43)
                goto L_0x01a6
            L_0x0148:
                r34 = r2
                r16 = r6
                r6 = r29
                r17 = r30
                r2 = 7
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r2 = 6
                java.lang.Object r11 = r1.p(r0, r2, r3, r11)
                r5 = r5 | 64
                goto L_0x01a6
            L_0x015b:
                r34 = r2
                r16 = r6
                r6 = r29
                r17 = r30
                r2 = 6
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r2 = 5
                java.lang.Object r14 = r1.p(r0, r2, r3, r14)
                r5 = r5 | 32
                goto L_0x01a6
            L_0x016e:
                r34 = r2
                r16 = r6
                r6 = r29
                r17 = r30
                r2 = 5
                kotlinx.serialization.internal.r0 r3 = kotlinx.serialization.internal.r0.f43577a
                r2 = 4
                java.lang.Object r12 = r1.p(r0, r2, r3, r12)
                r5 = r5 | 16
                goto L_0x01a6
            L_0x0181:
                r34 = r2
                r16 = r6
                r6 = r29
                r17 = r30
                r2 = 4
                kotlinx.serialization.internal.r0 r3 = kotlinx.serialization.internal.r0.f43577a
                r2 = 3
                java.lang.Object r15 = r1.p(r0, r2, r3, r15)
                r5 = r5 | 8
                goto L_0x01a6
            L_0x0194:
                r34 = r2
                r16 = r6
                r6 = r29
                r17 = r30
                r2 = 3
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r2 = 2
                java.lang.Object r4 = r1.p(r0, r2, r3, r4)
                r5 = r5 | 4
            L_0x01a6:
                r6 = r16
            L_0x01a8:
                r2 = r34
                goto L_0x01e4
            L_0x01ab:
                r34 = r2
                r16 = r6
                r6 = r29
                r17 = r30
                r2 = 2
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r19 = r4
                r2 = r34
                r4 = 1
                java.lang.Object r2 = r1.p(r0, r4, r3, r2)
                r5 = r5 | 2
                r6 = r16
                r4 = r19
                goto L_0x01e4
            L_0x01c6:
                r19 = r4
                r16 = r6
                r6 = r29
                r17 = r30
                r4 = 1
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r4 = r31
                r31 = r2
                r2 = 0
                java.lang.Object r3 = r1.p(r0, r2, r3, r4)
                r5 = r5 | 1
                r6 = r16
                r4 = r19
                r2 = r31
                r31 = r3
            L_0x01e4:
                r3 = 14
                goto L_0x008f
            L_0x01e8:
                r19 = r4
                r16 = r6
                r6 = r29
                r17 = r30
                r4 = r31
                r31 = r2
                r2 = 0
                r6 = r16
                r2 = r31
                r3 = 14
                r32 = 0
                r31 = r4
                r4 = r19
                goto L_0x008f
            L_0x0203:
                r19 = r4
                r16 = r6
                r6 = r29
                r17 = r30
                r4 = r31
                r31 = r2
                r18 = r4
                r20 = r5
                r2 = r16
                r3 = r17
                r4 = r31
                r17 = r6
                r6 = r12
                r12 = r15
                r15 = r19
                r37 = r14
                r14 = r7
                r7 = r8
                r8 = r13
                r13 = r9
                r9 = r10
                r10 = r11
                r11 = r37
            L_0x0229:
                r1.c(r0)
                com.sumsub.sentry.h0 r0 = new com.sumsub.sentry.h0
                r19 = r0
                r21 = r18
                java.lang.String r21 = (java.lang.String) r21
                r22 = r4
                java.lang.String r22 = (java.lang.String) r22
                r23 = r15
                java.lang.String r23 = (java.lang.String) r23
                r24 = r12
                java.lang.Integer r24 = (java.lang.Integer) r24
                r25 = r6
                java.lang.Integer r25 = (java.lang.Integer) r25
                r26 = r11
                java.lang.String r26 = (java.lang.String) r26
                r27 = r10
                java.lang.String r27 = (java.lang.String) r27
                r28 = r9
                java.lang.Boolean r28 = (java.lang.Boolean) r28
                r29 = r13
                java.lang.String r29 = (java.lang.String) r29
                r30 = r8
                java.lang.Boolean r30 = (java.lang.Boolean) r30
                r31 = r7
                java.lang.String r31 = (java.lang.String) r31
                r32 = r14
                java.lang.String r32 = (java.lang.String) r32
                r33 = r17
                java.lang.String r33 = (java.lang.String) r33
                r34 = r3
                java.lang.String r34 = (java.lang.String) r34
                r35 = r2
                java.lang.String r35 = (java.lang.String) r35
                r36 = 0
                r19.<init>(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.h0.a.deserialize(yn.e):com.sumsub.sentry.h0");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            r0 r0Var = r0.f43577a;
            i iVar = i.f43529a;
            return new c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(r0Var), xn.a.t(r0Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(iVar), xn.a.t(e2Var), xn.a.t(iVar), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var)};
        }

        @NotNull
        public f getDescriptor() {
            return f32861b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull h0 h0Var) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            h0.a(h0Var, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sentry/h0$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/h0;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<h0> serializer() {
            return a.f32860a;
        }
    }

    public h0() {
        this((List) null, (List) null, (Map) null, (List) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ h0(int i10, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Boolean bool, String str6, Boolean bool2, String str7, String str8, String str9, String str10, String str11, z1 z1Var) {
        int i11 = i10;
        if ((i11 & 0) != 0) {
            p1.a(i10, 0, a.f32860a.getDescriptor());
        }
        this.f32841a = null;
        this.f32842b = null;
        this.f32843c = null;
        this.f32844d = null;
        if ((i11 & 1) == 0) {
            this.f32845e = null;
        } else {
            this.f32845e = str;
        }
        if ((i11 & 2) == 0) {
            this.f32846f = null;
        } else {
            this.f32846f = str2;
        }
        if ((i11 & 4) == 0) {
            this.f32847g = null;
        } else {
            this.f32847g = str3;
        }
        if ((i11 & 8) == 0) {
            this.f32848h = null;
        } else {
            this.f32848h = num;
        }
        if ((i11 & 16) == 0) {
            this.f32849i = null;
        } else {
            this.f32849i = num2;
        }
        if ((i11 & 32) == 0) {
            this.f32850j = null;
        } else {
            this.f32850j = str4;
        }
        if ((i11 & 64) == 0) {
            this.f32851k = null;
        } else {
            this.f32851k = str5;
        }
        if ((i11 & 128) == 0) {
            this.f32852l = null;
        } else {
            this.f32852l = bool;
        }
        if ((i11 & 256) == 0) {
            this.f32853m = null;
        } else {
            this.f32853m = str6;
        }
        if ((i11 & 512) == 0) {
            this.f32854n = null;
        } else {
            this.f32854n = bool2;
        }
        if ((i11 & 1024) == 0) {
            this.f32855o = null;
        } else {
            this.f32855o = str7;
        }
        if ((i11 & 2048) == 0) {
            this.f32856p = null;
        } else {
            this.f32856p = str8;
        }
        if ((i11 & 4096) == 0) {
            this.f32857q = null;
        } else {
            this.f32857q = str9;
        }
        if ((i11 & 8192) == 0) {
            this.f32858r = null;
        } else {
            this.f32858r = str10;
        }
        if ((i11 & 16384) == 0) {
            this.f32859s = null;
        } else {
            this.f32859s = str11;
        }
    }

    public static /* synthetic */ void B() {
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

    public static final void a(@NotNull h0 h0Var, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || h0Var.f32845e != null) {
            dVar.i(fVar, 0, e2.f43502a, h0Var.f32845e);
        }
        if (dVar.z(fVar, 1) || h0Var.f32846f != null) {
            dVar.i(fVar, 1, e2.f43502a, h0Var.f32846f);
        }
        if (dVar.z(fVar, 2) || h0Var.f32847g != null) {
            dVar.i(fVar, 2, e2.f43502a, h0Var.f32847g);
        }
        if (dVar.z(fVar, 3) || h0Var.f32848h != null) {
            dVar.i(fVar, 3, r0.f43577a, h0Var.f32848h);
        }
        if (dVar.z(fVar, 4) || h0Var.f32849i != null) {
            dVar.i(fVar, 4, r0.f43577a, h0Var.f32849i);
        }
        if (dVar.z(fVar, 5) || h0Var.f32850j != null) {
            dVar.i(fVar, 5, e2.f43502a, h0Var.f32850j);
        }
        if (dVar.z(fVar, 6) || h0Var.f32851k != null) {
            dVar.i(fVar, 6, e2.f43502a, h0Var.f32851k);
        }
        if (dVar.z(fVar, 7) || h0Var.f32852l != null) {
            dVar.i(fVar, 7, i.f43529a, h0Var.f32852l);
        }
        if (dVar.z(fVar, 8) || h0Var.f32853m != null) {
            dVar.i(fVar, 8, e2.f43502a, h0Var.f32853m);
        }
        if (dVar.z(fVar, 9) || h0Var.f32854n != null) {
            dVar.i(fVar, 9, i.f43529a, h0Var.f32854n);
        }
        if (dVar.z(fVar, 10) || h0Var.f32855o != null) {
            dVar.i(fVar, 10, e2.f43502a, h0Var.f32855o);
        }
        if (dVar.z(fVar, 11) || h0Var.f32856p != null) {
            dVar.i(fVar, 11, e2.f43502a, h0Var.f32856p);
        }
        if (dVar.z(fVar, 12) || h0Var.f32857q != null) {
            dVar.i(fVar, 12, e2.f43502a, h0Var.f32857q);
        }
        if (dVar.z(fVar, 13) || h0Var.f32858r != null) {
            dVar.i(fVar, 13, e2.f43502a, h0Var.f32858r);
        }
        if (dVar.z(fVar, 14) || h0Var.f32859s != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 14, e2.f43502a, h0Var.f32859s);
        }
    }

    public static /* synthetic */ void b() {
    }

    public static /* synthetic */ void d() {
    }

    public static /* synthetic */ void f() {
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

    public static /* synthetic */ void t() {
    }

    public static /* synthetic */ void v() {
    }

    public static /* synthetic */ void x() {
    }

    public static /* synthetic */ void z() {
    }

    public final List<String> A() {
        return this.f32842b;
    }

    public final List<String> C() {
        return this.f32841a;
    }

    public final String E() {
        return this.f32859s;
    }

    public final String G() {
        return this.f32857q;
    }

    public final Map<String, String> I() {
        return this.f32843c;
    }

    public final Boolean K() {
        return this.f32854n;
    }

    public final Integer c() {
        return this.f32849i;
    }

    public final String e() {
        return this.f32851k;
    }

    public final String g() {
        return this.f32845e;
    }

    public final List<Integer> i() {
        return this.f32844d;
    }

    public final String k() {
        return this.f32846f;
    }

    public final String m() {
        return this.f32856p;
    }

    public final Boolean o() {
        return this.f32852l;
    }

    public final String q() {
        return this.f32858r;
    }

    public final Integer s() {
        return this.f32848h;
    }

    public final String u() {
        return this.f32847g;
    }

    public final String w() {
        return this.f32853m;
    }

    public final String y() {
        return this.f32855o;
    }

    public h0(List<String> list, List<String> list2, Map<String, String> map, List<Integer> list3, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Boolean bool, String str6, Boolean bool2, String str7, String str8, String str9, String str10, String str11) {
        this.f32841a = list;
        this.f32842b = list2;
        this.f32843c = map;
        this.f32844d = list3;
        this.f32845e = str;
        this.f32846f = str2;
        this.f32847g = str3;
        this.f32848h = num;
        this.f32849i = num2;
        this.f32850j = str4;
        this.f32851k = str5;
        this.f32852l = bool;
        this.f32853m = str6;
        this.f32854n = bool2;
        this.f32855o = str7;
        this.f32856p = str8;
        this.f32857q = str9;
        this.f32858r = str10;
        this.f32859s = str11;
    }

    public final String a() {
        return this.f32850j;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ h0(java.util.List r21, java.util.List r22, java.util.Map r23, java.util.List r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.Integer r28, java.lang.Integer r29, java.lang.String r30, java.lang.String r31, java.lang.Boolean r32, java.lang.String r33, java.lang.Boolean r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, int r40, kotlin.jvm.internal.DefaultConstructorMarker r41) {
        /*
            r20 = this;
            r0 = r40
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r21
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r22
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r23
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r24
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r25
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r26
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r27
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r28
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r29
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r30
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r31
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r32
        L_0x0062:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r33
        L_0x006a:
            r15 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r34
        L_0x0072:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0078
            r2 = 0
            goto L_0x007a
        L_0x0078:
            r2 = r35
        L_0x007a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0084
            r16 = 0
            goto L_0x0086
        L_0x0084:
            r16 = r36
        L_0x0086:
            r17 = 65536(0x10000, float:9.18355E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x008f
            r17 = 0
            goto L_0x0091
        L_0x008f:
            r17 = r37
        L_0x0091:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x009a
            r18 = 0
            goto L_0x009c
        L_0x009a:
            r18 = r38
        L_0x009c:
            r19 = 262144(0x40000, float:3.67342E-40)
            r0 = r0 & r19
            if (r0 == 0) goto L_0x00a4
            r0 = 0
            goto L_0x00a6
        L_0x00a4:
            r0 = r39
        L_0x00a6:
            r21 = r20
            r22 = r1
            r23 = r3
            r24 = r4
            r25 = r5
            r26 = r6
            r27 = r7
            r28 = r8
            r29 = r9
            r30 = r10
            r31 = r11
            r32 = r12
            r33 = r13
            r34 = r14
            r35 = r15
            r36 = r2
            r37 = r16
            r38 = r17
            r39 = r18
            r40 = r0
            r21.<init>(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.h0.<init>(java.util.List, java.util.List, java.util.Map, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
