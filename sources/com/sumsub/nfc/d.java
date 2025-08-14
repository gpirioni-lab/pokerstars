package com.sumsub.nfc;

import android.nfc.TagLostException;
import android.nfc.tech.IsoDep;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ln.w0;
import org.jetbrains.annotations.NotNull;
import org.jmrtd.BACKeySpec;
import org.jmrtd.PassportService;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\n\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0002\u0006\u0004B\u001f\u0012\u0006\u0010\u001f\u001a\u00020\u001d\u0012\u0006\u0010!\u001a\u00020\u0011\u0012\u0006\u0010%\u001a\u00020\"¢\u0006\u0004\b&\u0010'J\u0017\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u0003*\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0003*\u0004\u0018\u00010\u0007H\u0002JO\u0010\u0006\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0013J;\u0010\u0006\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0019J\u0013\u0010\u0006\u001a\u00020\u000bH@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u001aJ'\u0010\u0006\u001a\u00020\u001b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0014\u0010!\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, d2 = {"Lcom/sumsub/nfc/d;", "", "Lorg/jmrtd/PassportService;", "", "b", "(Lorg/jmrtd/PassportService;Lkotlin/coroutines/d;)Ljava/lang/Object;", "a", "", "", "totalFiles", "Lkotlin/Function1;", "", "progressCallback", "", "", "files", "", "", "output", "(Lorg/jmrtd/PassportService;ILkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "fileId", "", "logTag", "retryCount", "delayBeforeRetryMs", "(Lorg/jmrtd/PassportService;SLjava/lang/String;IILkotlin/coroutines/d;)Ljava/lang/Object;", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/nfc/NfcResult;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Landroid/nfc/tech/IsoDep;", "Landroid/nfc/tech/IsoDep;", "isoDep", "[B", "seed", "Lcom/sumsub/nfc/a;", "c", "Lcom/sumsub/nfc/a;", "nfcConfig", "<init>", "(Landroid/nfc/tech/IsoDep;[BLcom/sumsub/nfc/a;)V", "d", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class d {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final b f32639d = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final Map<Short, String> f32640h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final Map<String, Short> f32641i;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final IsoDep f32642a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f32643b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f32644c;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/sumsub/nfc/d$a;", "Lorg/jmrtd/BACKeySpec;", "", "getAlgorithm", "", "getKey", "getDocumentNumber", "getDateOfBirth", "getDateOfExpiry", "a", "[B", "key", "keyData", "<init>", "([B)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a implements BACKeySpec {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f32645a;

        public a(@NotNull byte[] bArr) {
            this.f32645a = Arrays.copyOf(bArr, 16);
        }

        @NotNull
        public String getAlgorithm() {
            return "BAC";
        }

        @NotNull
        public String getDateOfBirth() {
            return "";
        }

        @NotNull
        public String getDateOfExpiry() {
            return "";
        }

        @NotNull
        public String getDocumentNumber() {
            return "";
        }

        @NotNull
        public byte[] getKey() {
            return this.f32645a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\b\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\tR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\tR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/sumsub/nfc/d$b;", "", "", "files", "", "", "a", "", "BLOCK_LENGTH", "I", "", "FILE_TO_NAME", "Ljava/util/Map;", "MAX_TRANCEIVE_LENGTH", "NAME_TO_FILE", "TAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<Short> a(@NotNull String str) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : s.O0(str, new String[]{","}, false, 0, 6, (Object) null)) {
                Short sh2 = (Short) d.f32641i.get(str2);
                if (sh2 != null) {
                    arrayList.add(Short.valueOf(sh2.shortValue()));
                }
            }
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.nfc.NfcReader", f = "NfcReader.kt", l = {40, 46, 48, 52, 56, 57, 65}, m = "read")
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f32646a;

        /* renamed from: b  reason: collision with root package name */
        Object f32647b;

        /* renamed from: c  reason: collision with root package name */
        Object f32648c;

        /* renamed from: d  reason: collision with root package name */
        int f32649d;

        /* renamed from: e  reason: collision with root package name */
        boolean f32650e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f32651f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ d f32652g;

        /* renamed from: h  reason: collision with root package name */
        int f32653h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(d dVar, kotlin.coroutines.d<? super c> dVar2) {
            super(dVar2);
            this.f32652g = dVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f32651f = obj;
            this.f32653h |= Integer.MIN_VALUE;
            return this.f32652g.a((Function1<? super Integer, Unit>) null, (kotlin.coroutines.d<? super NfcResult>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.nfc.NfcReader", f = "NfcReader.kt", l = {195}, m = "readFile")
    /* renamed from: com.sumsub.nfc.d$d  reason: collision with other inner class name */
    static final class C0513d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        short f32654a;

        /* renamed from: b  reason: collision with root package name */
        Object f32655b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f32656c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ d f32657d;

        /* renamed from: e  reason: collision with root package name */
        int f32658e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0513d(d dVar, kotlin.coroutines.d<? super C0513d> dVar2) {
            super(dVar2);
            this.f32657d = dVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f32656c = obj;
            this.f32658e |= Integer.MIN_VALUE;
            return this.f32657d.a((PassportService) null, 0, (String) null, 0, 0, (kotlin.coroutines.d<? super byte[]>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()[B"}, k = 3, mv = {1, 7, 1})
    static final class e extends t implements Function0<byte[]> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PassportService f32659a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ short f32660b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(PassportService passportService, short s10) {
            super(0);
            this.f32659a = passportService;
            this.f32660b = s10;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0024, code lost:
            r3 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
            al.c.a(r2, r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x0028, code lost:
            throw r3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x002b, code lost:
            r2 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x002c, code lost:
            al.c.a(r0, r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x002f, code lost:
            throw r2;
         */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final byte[] invoke() {
            /*
                r4 = this;
                org.jmrtd.PassportService r0 = r4.f32659a
                short r1 = r4.f32660b
                r2 = 223(0xdf, float:3.12E-43)
                net.sf.scuba.smartcards.CardFileInputStream r0 = r0.getInputStream(r1, r2)
                int r1 = r0.getLength()     // Catch:{ all -> 0x0029 }
                byte[] r1 = new byte[r1]     // Catch:{ all -> 0x0029 }
                java.io.DataInputStream r2 = new java.io.DataInputStream     // Catch:{ all -> 0x0029 }
                r2.<init>(r0)     // Catch:{ all -> 0x0029 }
                r2.readFully(r1)     // Catch:{ all -> 0x0022 }
                kotlin.Unit r3 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0022 }
                r3 = 0
                al.c.a(r2, r3)     // Catch:{ all -> 0x0029 }
                al.c.a(r0, r3)
                return r1
            L_0x0022:
                r1 = move-exception
                throw r1     // Catch:{ all -> 0x0024 }
            L_0x0024:
                r3 = move-exception
                al.c.a(r2, r1)     // Catch:{ all -> 0x0029 }
                throw r3     // Catch:{ all -> 0x0029 }
            L_0x0029:
                r1 = move-exception
                throw r1     // Catch:{ all -> 0x002b }
            L_0x002b:
                r2 = move-exception
                al.c.a(r0, r1)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.nfc.d.e.invoke():byte[]");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.nfc.NfcReader", f = "NfcReader.kt", l = {172, 184}, m = "readFiles")
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f32661a;

        /* renamed from: b  reason: collision with root package name */
        Object f32662b;

        /* renamed from: c  reason: collision with root package name */
        Object f32663c;

        /* renamed from: d  reason: collision with root package name */
        Object f32664d;

        /* renamed from: e  reason: collision with root package name */
        Object f32665e;

        /* renamed from: f  reason: collision with root package name */
        Object f32666f;

        /* renamed from: g  reason: collision with root package name */
        Object f32667g;

        /* renamed from: h  reason: collision with root package name */
        int f32668h;

        /* renamed from: i  reason: collision with root package name */
        /* synthetic */ Object f32669i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ d f32670j;

        /* renamed from: k  reason: collision with root package name */
        int f32671k;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(d dVar, kotlin.coroutines.d<? super f> dVar2) {
            super(dVar2);
            this.f32670j = dVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f32669i = obj;
            this.f32671k |= Integer.MIN_VALUE;
            return this.f32670j.a((PassportService) null, 0, (Function1<? super Integer, Unit>) null, (List<Short>) null, (List<byte[]>) null, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.nfc.NfcReader", f = "NfcReader.kt", l = {139}, m = "tryBac")
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f32672a;

        /* renamed from: b  reason: collision with root package name */
        Object f32673b;

        /* renamed from: c  reason: collision with root package name */
        int f32674c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f32675d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ d f32676e;

        /* renamed from: f  reason: collision with root package name */
        int f32677f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(d dVar, kotlin.coroutines.d<? super g> dVar2) {
            super(dVar2);
            this.f32676e = dVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f32675d = obj;
            this.f32677f |= Integer.MIN_VALUE;
            return this.f32676e.a((PassportService) null, (kotlin.coroutines.d<? super Boolean>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.nfc.NfcReader", f = "NfcReader.kt", l = {100}, m = "tryPace")
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f32678a;

        /* renamed from: b  reason: collision with root package name */
        Object f32679b;

        /* renamed from: c  reason: collision with root package name */
        int f32680c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f32681d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ d f32682e;

        /* renamed from: f  reason: collision with root package name */
        int f32683f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(d dVar, kotlin.coroutines.d<? super h> dVar2) {
            super(dVar2);
            this.f32682e = dVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f32681d = obj;
            this.f32683f |= Integer.MIN_VALUE;
            return this.f32682e.b((PassportService) null, this);
        }
    }

    static {
        Map<Short, String> l10 = n0.l(y.a(Short.valueOf(PassportService.EF_COM), "COM"), y.a((short) 285, "SOD"), y.a(Short.valueOf(PassportService.EF_DG1), "DG1"), y.a(Short.valueOf(PassportService.EF_DG2), "DG2"), y.a(Short.valueOf(PassportService.EF_DG3), "DG3"), y.a(Short.valueOf(PassportService.EF_DG4), "DG4"), y.a(Short.valueOf(PassportService.EF_DG5), "DG5"), y.a(Short.valueOf(PassportService.EF_DG6), "DG6"), y.a(Short.valueOf(PassportService.EF_DG7), "DG7"), y.a(Short.valueOf(PassportService.EF_DG8), "DG8"), y.a(Short.valueOf(PassportService.EF_DG9), "DG9"), y.a(Short.valueOf(PassportService.EF_DG10), "DG10"), y.a(Short.valueOf(PassportService.EF_DG11), "DG11"), y.a(Short.valueOf(PassportService.EF_DG12), "DG12"), y.a(Short.valueOf(PassportService.EF_DG13), "DG13"), y.a(Short.valueOf(PassportService.EF_DG14), "DG14"), y.a(Short.valueOf(PassportService.EF_DG15), "DG15"), y.a(Short.valueOf(PassportService.EF_DG16), "DG16"));
        f32640h = l10;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : l10.entrySet()) {
            linkedHashMap.put(next.getValue(), next.getKey());
        }
        f32641i = linkedHashMap;
    }

    public d(@NotNull IsoDep isoDep, @NotNull byte[] bArr, @NotNull a aVar) {
        this.f32642a = isoDep;
        this.f32643b = bArr;
        this.f32644c = aVar;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00a5 A[Catch:{ Exception -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(org.jmrtd.PassportService r13, kotlin.coroutines.d<? super java.lang.Boolean> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.sumsub.nfc.d.h
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.sumsub.nfc.d$h r0 = (com.sumsub.nfc.d.h) r0
            int r1 = r0.f32683f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f32683f = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.nfc.d$h r0 = new com.sumsub.nfc.d$h
            r0.<init>(r12, r14)
        L_0x0018:
            r7 = r0
            java.lang.Object r14 = r7.f32681d
            java.lang.Object r0 = vk.d.f()
            int r1 = r7.f32683f
            r10 = 0
            r11 = 1
            if (r1 == 0) goto L_0x0040
            if (r1 != r11) goto L_0x0038
            int r13 = r7.f32680c
            java.lang.Object r0 = r7.f32679b
            org.jmrtd.PassportService r0 = (org.jmrtd.PassportService) r0
            java.lang.Object r1 = r7.f32678a
            com.sumsub.nfc.d r1 = (com.sumsub.nfc.d) r1
            sk.u.b(r14)     // Catch:{ Exception -> 0x0035 }
            goto L_0x006c
        L_0x0035:
            r14 = move-exception
            goto L_0x010b
        L_0x0038:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0040:
            sk.u.b(r14)
            com.sumsub.nfc.b r1 = com.sumsub.nfc.b.f32631a
            r4 = 0
            r5 = 4
            r6 = 0
            java.lang.String r2 = "NfcReader"
            java.lang.String r3 = "Trying PACE"
            com.sumsub.nfc.b.a(r1, r2, r3, r4, r5, r6)
            r3 = 284(0x11c, float:3.98E-43)
            java.lang.String r4 = "EF_CARD_ACCESS"
            r5 = 0
            r6 = 0
            r8 = 12
            r9 = 0
            r7.f32678a = r12     // Catch:{ Exception -> 0x0108 }
            r7.f32679b = r13     // Catch:{ Exception -> 0x0108 }
            r7.f32680c = r10     // Catch:{ Exception -> 0x0108 }
            r7.f32683f = r11     // Catch:{ Exception -> 0x0108 }
            r1 = r12
            r2 = r13
            java.lang.Object r14 = a(r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x0108 }
            if (r14 != r0) goto L_0x0069
            return r0
        L_0x0069:
            r1 = r12
            r0 = r13
            r13 = 0
        L_0x006c:
            byte[] r14 = (byte[]) r14     // Catch:{ Exception -> 0x0035 }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ Exception -> 0x0035 }
            r2.<init>(r14)     // Catch:{ Exception -> 0x0035 }
            org.jmrtd.lds.CardAccessFile r14 = new org.jmrtd.lds.CardAccessFile     // Catch:{ Exception -> 0x0035 }
            r14.<init>((java.io.InputStream) r2)     // Catch:{ Exception -> 0x0035 }
            org.jmrtd.PACEKeySpec r2 = new org.jmrtd.PACEKeySpec     // Catch:{ Exception -> 0x0035 }
            byte[] r1 = r1.f32643b     // Catch:{ Exception -> 0x0035 }
            r2.<init>((byte[]) r1, (byte) r11)     // Catch:{ Exception -> 0x0035 }
            com.sumsub.nfc.b r1 = com.sumsub.nfc.b.f32631a     // Catch:{ Exception -> 0x0035 }
            java.lang.String r4 = "NfcReader"
            java.lang.String r5 = "Got input stream for EF_CARD_ACCESS"
            r6 = 0
            r7 = 4
            r8 = 0
            r3 = r1
            com.sumsub.nfc.b.a(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0035 }
            java.util.Collection r14 = r14.getSecurityInfos()     // Catch:{ Exception -> 0x0035 }
            java.lang.String r4 = "NfcReader"
            java.lang.String r5 = "Iteration securityInfos"
            r6 = 0
            r7 = 4
            r8 = 0
            r3 = r1
            com.sumsub.nfc.b.a(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0035 }
            java.util.Iterator r14 = r14.iterator()     // Catch:{ Exception -> 0x0035 }
        L_0x009f:
            boolean r1 = r14.hasNext()     // Catch:{ Exception -> 0x0035 }
            if (r1 == 0) goto L_0x0114
            java.lang.Object r1 = r14.next()     // Catch:{ Exception -> 0x0035 }
            org.jmrtd.lds.SecurityInfo r1 = (org.jmrtd.lds.SecurityInfo) r1     // Catch:{ Exception -> 0x0035 }
            com.sumsub.nfc.b r9 = com.sumsub.nfc.b.f32631a     // Catch:{ Exception -> 0x0035 }
            java.lang.String r4 = "NfcReader"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0035 }
            r3.<init>()     // Catch:{ Exception -> 0x0035 }
            java.lang.String r5 = "Reading "
            r3.append(r5)     // Catch:{ Exception -> 0x0035 }
            java.lang.String r5 = r1.getProtocolOIDString()     // Catch:{ Exception -> 0x0035 }
            r3.append(r5)     // Catch:{ Exception -> 0x0035 }
            java.lang.String r5 = ", "
            r3.append(r5)     // Catch:{ Exception -> 0x0035 }
            java.lang.String r5 = r1.getObjectIdentifier()     // Catch:{ Exception -> 0x0035 }
            r3.append(r5)     // Catch:{ Exception -> 0x0035 }
            java.lang.String r5 = r3.toString()     // Catch:{ Exception -> 0x0035 }
            r6 = 0
            r7 = 4
            r8 = 0
            r3 = r9
            com.sumsub.nfc.b.a(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0035 }
            boolean r3 = r1 instanceof org.jmrtd.lds.PACEInfo     // Catch:{ Exception -> 0x0035 }
            if (r3 == 0) goto L_0x009f
            java.lang.String r4 = "NfcReader"
            java.lang.String r5 = "Found PACEInfo, trying it"
            r6 = 0
            r7 = 4
            r8 = 0
            r3 = r9
            com.sumsub.nfc.b.a(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0035 }
            r3 = r1
            org.jmrtd.lds.PACEInfo r3 = (org.jmrtd.lds.PACEInfo) r3     // Catch:{ Exception -> 0x0035 }
            java.lang.String r3 = r3.getObjectIdentifier()     // Catch:{ Exception -> 0x0035 }
            org.jmrtd.lds.PACEInfo r1 = (org.jmrtd.lds.PACEInfo) r1     // Catch:{ Exception -> 0x0035 }
            java.math.BigInteger r1 = r1.getParameterId()     // Catch:{ Exception -> 0x0035 }
            java.security.spec.AlgorithmParameterSpec r1 = org.jmrtd.lds.PACEInfo.toParameterSpec((java.math.BigInteger) r1)     // Catch:{ Exception -> 0x0035 }
            r4 = 0
            r0.doPACE(r2, r3, r1, r4)     // Catch:{ Exception -> 0x0035 }
            java.lang.String r4 = "NfcReader"
            java.lang.String r5 = "PACE succeeded"
            r6 = 0
            r7 = 4
            r8 = 0
            r3 = r9
            com.sumsub.nfc.b.a(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0035 }
            r13 = 1
            goto L_0x009f
        L_0x0108:
            r13 = move-exception
            r14 = r13
            r13 = 0
        L_0x010b:
            com.sumsub.nfc.b r0 = com.sumsub.nfc.b.f32631a
            java.lang.String r1 = "NfcReader"
            java.lang.String r2 = "Failed to do PACE"
            r0.a(r1, r2, r14)
        L_0x0114:
            com.sumsub.nfc.b r0 = com.sumsub.nfc.b.f32631a
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r1 = "paceSucceeded = "
            r14.append(r1)
            if (r13 == 0) goto L_0x0124
            r1 = 1
            goto L_0x0125
        L_0x0124:
            r1 = 0
        L_0x0125:
            r14.append(r1)
            java.lang.String r2 = r14.toString()
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r1 = "NfcReader"
            com.sumsub.nfc.b.a(r0, r1, r2, r3, r4, r5)
            if (r13 == 0) goto L_0x0137
            r10 = 1
        L_0x0137:
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.b.a(r10)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.nfc.d.b(org.jmrtd.PassportService, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v14, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v15, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v17, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v33, resolved type: com.sumsub.nfc.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v37, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v38, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v39, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v40, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v41, resolved type: boolean} */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:102:?, code lost:
        return new com.sumsub.nfc.NfcResult.a(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:?, code lost:
        return new com.sumsub.nfc.NfcResult.Failed(com.sumsub.nfc.NfcResult.Failed.Reason.READ_FAILED);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0117, code lost:
        if (r7.f32644c.d() == false) goto L_0x0135;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0119, code lost:
        r9.f32646a = r7;
        r9.f32647b = r0;
        r9.f32648c = r3;
        r9.f32653h = 2;
        r6 = r7.b(r3, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0126, code lost:
        if (r6 != r2) goto L_0x0129;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0128, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0129, code lost:
        r17 = r6;
        r6 = r0;
        r0 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x012e, code lost:
        r0 = ((java.lang.Boolean) r0).booleanValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0135, code lost:
        r6 = r0;
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0137, code lost:
        r9.f32646a = r7;
        r9.f32647b = r6;
        r9.f32648c = r3;
        r9.f32649d = r0;
        r9.f32653h = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0146, code lost:
        if (r7.a((kotlin.coroutines.d<? super kotlin.Unit>) r9) != r2) goto L_0x0149;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0148, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0149, code lost:
        r8 = r7;
        r7 = r6;
        r6 = r3;
        r3 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x014d, code lost:
        if (r3 == false) goto L_0x0150;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0150, code lost:
        r4 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:?, code lost:
        r6.sendSelectApplet(r4);
        r9.f32646a = r8;
        r9.f32647b = r7;
        r9.f32648c = r6;
        r9.f32649d = r3;
        r9.f32653h = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0163, code lost:
        if (r8.a((kotlin.coroutines.d<? super kotlin.Unit>) r9) != r2) goto L_0x0166;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0165, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0166, code lost:
        r4 = r6;
        r5 = r7;
        r6 = r8;
        r3 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0169, code lost:
        if (r3 != false) goto L_0x0198;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:?, code lost:
        r9.f32646a = r6;
        r9.f32647b = r5;
        r9.f32648c = r4;
        r9.f32653h = 5;
        r0 = r6.a(r4, (kotlin.coroutines.d<? super java.lang.Boolean>) r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0178, code lost:
        if (r0 != r2) goto L_0x017b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x017a, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x017b, code lost:
        r3 = ((java.lang.Boolean) r0).booleanValue();
        r9.f32646a = r6;
        r9.f32647b = r5;
        r9.f32648c = r4;
        r9.f32650e = r3;
        r9.f32653h = 6;
        r3 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0190, code lost:
        if (r6.a((kotlin.coroutines.d<? super kotlin.Unit>) r9) != r2) goto L_0x0198;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0192, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0198, code lost:
        r10 = r6;
        r6 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x019a, code lost:
        if (r3 == false) goto L_0x0205;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:?, code lost:
        com.sumsub.nfc.b.a(com.sumsub.nfc.b.f32631a, "NfcReader", "Reading files", (java.lang.Exception) null, 4, (java.lang.Object) null);
        r0 = new java.util.ArrayList();
        r11 = r10.f32644c.c().size();
        r7 = r10.f32644c.c();
        r9.f32646a = r10;
        r9.f32647b = r0;
        r9.f32648c = null;
        r9.f32649d = r11;
        r9.f32653h = 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01d1, code lost:
        if (r10.a(r4, r11, r6, r7, (java.util.List<byte[]>) r0, (kotlin.coroutines.d<? super kotlin.Unit>) r9) != r2) goto L_0x01d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01d3, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01d4, code lost:
        r3 = r0;
        r4 = r10;
        r2 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01db, code lost:
        if (r3.isEmpty() == false) goto L_0x01f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01dd, code lost:
        if (r2 <= 0) goto L_0x01f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01df, code lost:
        com.sumsub.nfc.b.a(com.sumsub.nfc.b.f32631a, "NfcReader", "No files was read", (java.lang.Exception) null, 4, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01f3, code lost:
        com.sumsub.nfc.b.a(com.sumsub.nfc.b.f32631a, "NfcReader", "NFC read success!", (java.lang.Exception) null, 4, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:?, code lost:
        com.sumsub.nfc.b.a(com.sumsub.nfc.b.f32631a, "NfcReader", "Auth failed", (java.lang.Exception) null, 4, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0218, code lost:
        return new com.sumsub.nfc.NfcResult.Failed(com.sumsub.nfc.NfcResult.Failed.Reason.AUTH_FAILED);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0219, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x021a, code lost:
        r4 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x021c, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x021d, code lost:
        r4 = r8;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0230  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0242  */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r19, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.nfc.NfcResult> r20) {
        /*
            r18 = this;
            r1 = r18
            r0 = r20
            boolean r2 = r0 instanceof com.sumsub.nfc.d.c
            if (r2 == 0) goto L_0x0017
            r2 = r0
            com.sumsub.nfc.d$c r2 = (com.sumsub.nfc.d.c) r2
            int r3 = r2.f32653h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f32653h = r3
            goto L_0x001c
        L_0x0017:
            com.sumsub.nfc.d$c r2 = new com.sumsub.nfc.d$c
            r2.<init>(r1, r0)
        L_0x001c:
            r9 = r2
            java.lang.Object r0 = r9.f32651f
            java.lang.Object r2 = vk.d.f()
            int r3 = r9.f32653h
            r4 = 1
            r5 = 0
            switch(r3) {
                case 0: goto L_0x00bf;
                case 1: goto L_0x00aa;
                case 2: goto L_0x0095;
                case 3: goto L_0x007e;
                case 4: goto L_0x006b;
                case 5: goto L_0x0057;
                case 6: goto L_0x0044;
                case 7: goto L_0x0032;
                default: goto L_0x002a;
            }
        L_0x002a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0032:
            int r2 = r9.f32649d
            java.lang.Object r3 = r9.f32647b
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r4 = r9.f32646a
            com.sumsub.nfc.d r4 = (com.sumsub.nfc.d) r4
            sk.u.b(r0)     // Catch:{ Exception -> 0x0041 }
            goto L_0x01d7
        L_0x0041:
            r0 = move-exception
            goto L_0x0221
        L_0x0044:
            boolean r3 = r9.f32650e
            java.lang.Object r4 = r9.f32648c
            org.jmrtd.PassportService r4 = (org.jmrtd.PassportService) r4
            java.lang.Object r5 = r9.f32647b
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r6 = r9.f32646a
            com.sumsub.nfc.d r6 = (com.sumsub.nfc.d) r6
            sk.u.b(r0)     // Catch:{ Exception -> 0x0196 }
            goto L_0x0198
        L_0x0057:
            java.lang.Object r3 = r9.f32648c
            org.jmrtd.PassportService r3 = (org.jmrtd.PassportService) r3
            java.lang.Object r4 = r9.f32647b
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            java.lang.Object r5 = r9.f32646a
            r6 = r5
            com.sumsub.nfc.d r6 = (com.sumsub.nfc.d) r6
            sk.u.b(r0)     // Catch:{ Exception -> 0x0196 }
            r5 = r4
            r4 = r3
            goto L_0x017b
        L_0x006b:
            int r3 = r9.f32649d
            java.lang.Object r4 = r9.f32648c
            org.jmrtd.PassportService r4 = (org.jmrtd.PassportService) r4
            java.lang.Object r5 = r9.f32647b
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r6 = r9.f32646a
            com.sumsub.nfc.d r6 = (com.sumsub.nfc.d) r6
            sk.u.b(r0)     // Catch:{ Exception -> 0x0196 }
            goto L_0x0169
        L_0x007e:
            int r3 = r9.f32649d
            java.lang.Object r6 = r9.f32648c
            org.jmrtd.PassportService r6 = (org.jmrtd.PassportService) r6
            java.lang.Object r7 = r9.f32647b
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r8 = r9.f32646a
            com.sumsub.nfc.d r8 = (com.sumsub.nfc.d) r8
            sk.u.b(r0)     // Catch:{ Exception -> 0x0091 }
            goto L_0x014d
        L_0x0091:
            r0 = move-exception
            r6 = r8
            goto L_0x0193
        L_0x0095:
            java.lang.Object r3 = r9.f32648c
            org.jmrtd.PassportService r3 = (org.jmrtd.PassportService) r3
            java.lang.Object r6 = r9.f32647b
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Object r7 = r9.f32646a
            com.sumsub.nfc.d r7 = (com.sumsub.nfc.d) r7
            sk.u.b(r0)     // Catch:{ Exception -> 0x00a6 }
            goto L_0x012e
        L_0x00a6:
            r0 = move-exception
            r6 = r7
            goto L_0x0193
        L_0x00aa:
            java.lang.Object r3 = r9.f32648c
            org.jmrtd.PassportService r3 = (org.jmrtd.PassportService) r3
            java.lang.Object r6 = r9.f32647b
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Object r7 = r9.f32646a
            com.sumsub.nfc.d r7 = (com.sumsub.nfc.d) r7
            sk.u.b(r0)     // Catch:{ Exception -> 0x00bb }
            r0 = r6
            goto L_0x0111
        L_0x00bb:
            r0 = move-exception
            r4 = r7
            goto L_0x0221
        L_0x00bf:
            sk.u.b(r0)
            com.sumsub.nfc.b r0 = com.sumsub.nfc.b.f32631a     // Catch:{ Exception -> 0x021f }
            java.lang.String r11 = "NfcReader"
            java.lang.String r12 = "Starting NFC reading"
            r13 = 0
            r14 = 4
            r15 = 0
            r10 = r0
            com.sumsub.nfc.b.a(r10, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x021f }
            android.nfc.tech.IsoDep r3 = r1.f32642a     // Catch:{ Exception -> 0x021f }
            net.sf.scuba.smartcards.CardService r3 = net.sf.scuba.smartcards.CardService.getInstance(r3)     // Catch:{ Exception -> 0x021f }
            r3.open()     // Catch:{ Exception -> 0x021f }
            java.lang.String r11 = "NfcReader"
            java.lang.String r12 = "CardService is opened"
            r13 = 0
            r14 = 4
            r15 = 0
            r10 = r0
            com.sumsub.nfc.b.a(r10, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x021f }
            org.jmrtd.PassportService r6 = new org.jmrtd.PassportService     // Catch:{ Exception -> 0x021f }
            r12 = 256(0x100, float:3.59E-43)
            r13 = 223(0xdf, float:3.12E-43)
            r14 = 0
            r15 = 0
            r10 = r6
            r11 = r3
            r10.<init>(r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x021f }
            r6.open()     // Catch:{ Exception -> 0x021f }
            java.lang.String r11 = "NfcReader"
            java.lang.String r12 = "Passport service is opened"
            r13 = 0
            r14 = 4
            r15 = 0
            r10 = r0
            com.sumsub.nfc.b.a(r10, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x021f }
            r9.f32646a = r1     // Catch:{ Exception -> 0x021f }
            r0 = r19
            r9.f32647b = r0     // Catch:{ Exception -> 0x021f }
            r9.f32648c = r6     // Catch:{ Exception -> 0x021f }
            r9.f32653h = r4     // Catch:{ Exception -> 0x021f }
            java.lang.Object r3 = r1.a((kotlin.coroutines.d<? super kotlin.Unit>) r9)     // Catch:{ Exception -> 0x021f }
            if (r3 != r2) goto L_0x010f
            return r2
        L_0x010f:
            r7 = r1
            r3 = r6
        L_0x0111:
            com.sumsub.nfc.a r6 = r7.f32644c     // Catch:{ Exception -> 0x00bb }
            boolean r6 = r6.d()     // Catch:{ Exception -> 0x00bb }
            if (r6 == 0) goto L_0x0135
            r9.f32646a = r7     // Catch:{ Exception -> 0x00bb }
            r9.f32647b = r0     // Catch:{ Exception -> 0x00bb }
            r9.f32648c = r3     // Catch:{ Exception -> 0x00bb }
            r6 = 2
            r9.f32653h = r6     // Catch:{ Exception -> 0x00bb }
            java.lang.Object r6 = r7.b(r3, r9)     // Catch:{ Exception -> 0x00bb }
            if (r6 != r2) goto L_0x0129
            return r2
        L_0x0129:
            r17 = r6
            r6 = r0
            r0 = r17
        L_0x012e:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ Exception -> 0x00bb }
            boolean r0 = r0.booleanValue()     // Catch:{ Exception -> 0x00bb }
            goto L_0x0137
        L_0x0135:
            r6 = r0
            r0 = 0
        L_0x0137:
            r9.f32646a = r7     // Catch:{ Exception -> 0x00bb }
            r9.f32647b = r6     // Catch:{ Exception -> 0x00bb }
            r9.f32648c = r3     // Catch:{ Exception -> 0x00bb }
            r9.f32649d = r0     // Catch:{ Exception -> 0x00bb }
            r8 = 3
            r9.f32653h = r8     // Catch:{ Exception -> 0x00bb }
            java.lang.Object r8 = r7.a((kotlin.coroutines.d<? super kotlin.Unit>) r9)     // Catch:{ Exception -> 0x00bb }
            if (r8 != r2) goto L_0x0149
            return r2
        L_0x0149:
            r8 = r7
            r7 = r6
            r6 = r3
            r3 = r0
        L_0x014d:
            if (r3 == 0) goto L_0x0150
            goto L_0x0151
        L_0x0150:
            r4 = 0
        L_0x0151:
            r6.sendSelectApplet(r4)     // Catch:{ Exception -> 0x021c }
            r9.f32646a = r8     // Catch:{ Exception -> 0x021c }
            r9.f32647b = r7     // Catch:{ Exception -> 0x021c }
            r9.f32648c = r6     // Catch:{ Exception -> 0x021c }
            r9.f32649d = r3     // Catch:{ Exception -> 0x021c }
            r0 = 4
            r9.f32653h = r0     // Catch:{ Exception -> 0x021c }
            java.lang.Object r0 = r8.a((kotlin.coroutines.d<? super kotlin.Unit>) r9)     // Catch:{ Exception -> 0x021c }
            if (r0 != r2) goto L_0x0166
            return r2
        L_0x0166:
            r4 = r6
            r5 = r7
            r6 = r8
        L_0x0169:
            if (r3 != 0) goto L_0x0198
            r9.f32646a = r6     // Catch:{ Exception -> 0x0196 }
            r9.f32647b = r5     // Catch:{ Exception -> 0x0196 }
            r9.f32648c = r4     // Catch:{ Exception -> 0x0196 }
            r0 = 5
            r9.f32653h = r0     // Catch:{ Exception -> 0x0196 }
            java.lang.Object r0 = r6.a((org.jmrtd.PassportService) r4, (kotlin.coroutines.d<? super java.lang.Boolean>) r9)     // Catch:{ Exception -> 0x0196 }
            if (r0 != r2) goto L_0x017b
            return r2
        L_0x017b:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ Exception -> 0x0196 }
            boolean r3 = r0.booleanValue()     // Catch:{ Exception -> 0x0196 }
            r9.f32646a = r6     // Catch:{ Exception -> 0x0196 }
            r9.f32647b = r5     // Catch:{ Exception -> 0x0196 }
            r9.f32648c = r4     // Catch:{ Exception -> 0x0196 }
            r9.f32650e = r3     // Catch:{ Exception -> 0x0196 }
            r0 = 6
            r9.f32653h = r0     // Catch:{ Exception -> 0x0196 }
            java.lang.Object r0 = r6.a((kotlin.coroutines.d<? super kotlin.Unit>) r9)     // Catch:{ Exception -> 0x0196 }
            if (r0 != r2) goto L_0x0198
            return r2
        L_0x0193:
            r4 = r6
            goto L_0x0221
        L_0x0196:
            r0 = move-exception
            goto L_0x0193
        L_0x0198:
            r10 = r6
            r6 = r5
            if (r3 == 0) goto L_0x0205
            com.sumsub.nfc.b r11 = com.sumsub.nfc.b.f32631a     // Catch:{ Exception -> 0x0219 }
            java.lang.String r12 = "NfcReader"
            java.lang.String r13 = "Reading files"
            r14 = 0
            r15 = 4
            r16 = 0
            com.sumsub.nfc.b.a(r11, r12, r13, r14, r15, r16)     // Catch:{ Exception -> 0x0219 }
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ Exception -> 0x0219 }
            r0.<init>()     // Catch:{ Exception -> 0x0219 }
            com.sumsub.nfc.a r3 = r10.f32644c     // Catch:{ Exception -> 0x0219 }
            java.util.List r3 = r3.c()     // Catch:{ Exception -> 0x0219 }
            int r11 = r3.size()     // Catch:{ Exception -> 0x0219 }
            com.sumsub.nfc.a r3 = r10.f32644c     // Catch:{ Exception -> 0x0219 }
            java.util.List r7 = r3.c()     // Catch:{ Exception -> 0x0219 }
            r9.f32646a = r10     // Catch:{ Exception -> 0x0219 }
            r9.f32647b = r0     // Catch:{ Exception -> 0x0219 }
            r3 = 0
            r9.f32648c = r3     // Catch:{ Exception -> 0x0219 }
            r9.f32649d = r11     // Catch:{ Exception -> 0x0219 }
            r3 = 7
            r9.f32653h = r3     // Catch:{ Exception -> 0x0219 }
            r3 = r10
            r5 = r11
            r8 = r0
            java.lang.Object r3 = r3.a((org.jmrtd.PassportService) r4, (int) r5, (kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit>) r6, (java.util.List<java.lang.Short>) r7, (java.util.List<byte[]>) r8, (kotlin.coroutines.d<? super kotlin.Unit>) r9)     // Catch:{ Exception -> 0x0219 }
            if (r3 != r2) goto L_0x01d4
            return r2
        L_0x01d4:
            r3 = r0
            r4 = r10
            r2 = r11
        L_0x01d7:
            boolean r0 = r3.isEmpty()     // Catch:{ Exception -> 0x0041 }
            if (r0 == 0) goto L_0x01f3
            if (r2 <= 0) goto L_0x01f3
            com.sumsub.nfc.b r5 = com.sumsub.nfc.b.f32631a     // Catch:{ Exception -> 0x0041 }
            java.lang.String r6 = "NfcReader"
            java.lang.String r7 = "No files was read"
            r8 = 0
            r9 = 4
            r10 = 0
            com.sumsub.nfc.b.a(r5, r6, r7, r8, r9, r10)     // Catch:{ Exception -> 0x0041 }
            com.sumsub.nfc.NfcResult$Failed r0 = new com.sumsub.nfc.NfcResult$Failed     // Catch:{ Exception -> 0x0041 }
            com.sumsub.nfc.NfcResult$Failed$Reason r2 = com.sumsub.nfc.NfcResult.Failed.Reason.READ_FAILED     // Catch:{ Exception -> 0x0041 }
            r0.<init>(r2)     // Catch:{ Exception -> 0x0041 }
            goto L_0x0204
        L_0x01f3:
            com.sumsub.nfc.b r5 = com.sumsub.nfc.b.f32631a     // Catch:{ Exception -> 0x0041 }
            java.lang.String r6 = "NfcReader"
            java.lang.String r7 = "NFC read success!"
            r8 = 0
            r9 = 4
            r10 = 0
            com.sumsub.nfc.b.a(r5, r6, r7, r8, r9, r10)     // Catch:{ Exception -> 0x0041 }
            com.sumsub.nfc.NfcResult$a r0 = new com.sumsub.nfc.NfcResult$a     // Catch:{ Exception -> 0x0041 }
            r0.<init>(r3)     // Catch:{ Exception -> 0x0041 }
        L_0x0204:
            return r0
        L_0x0205:
            com.sumsub.nfc.b r2 = com.sumsub.nfc.b.f32631a     // Catch:{ Exception -> 0x0219 }
            java.lang.String r3 = "NfcReader"
            java.lang.String r4 = "Auth failed"
            r5 = 0
            r6 = 4
            r7 = 0
            com.sumsub.nfc.b.a(r2, r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x0219 }
            com.sumsub.nfc.NfcResult$Failed r0 = new com.sumsub.nfc.NfcResult$Failed     // Catch:{ Exception -> 0x0219 }
            com.sumsub.nfc.NfcResult$Failed$Reason r2 = com.sumsub.nfc.NfcResult.Failed.Reason.AUTH_FAILED     // Catch:{ Exception -> 0x0219 }
            r0.<init>(r2)     // Catch:{ Exception -> 0x0219 }
            return r0
        L_0x0219:
            r0 = move-exception
            r4 = r10
            goto L_0x0221
        L_0x021c:
            r0 = move-exception
            r4 = r8
            goto L_0x0221
        L_0x021f:
            r0 = move-exception
            r4 = r1
        L_0x0221:
            com.sumsub.nfc.b r5 = com.sumsub.nfc.b.f32631a
            java.lang.String r2 = "NfcReader"
            java.lang.String r3 = "Failed to auth or read"
            r5.a(r2, r3, r0)
            boolean r0 = r4.a((java.lang.Throwable) r0)
            if (r0 == 0) goto L_0x0242
            r8 = 0
            r9 = 4
            r10 = 0
            java.lang.String r6 = "NfcReader"
            java.lang.String r7 = "Tag was lost"
            com.sumsub.nfc.b.a(r5, r6, r7, r8, r9, r10)
            com.sumsub.nfc.NfcResult$Failed r0 = new com.sumsub.nfc.NfcResult$Failed
            com.sumsub.nfc.NfcResult$Failed$Reason r2 = com.sumsub.nfc.NfcResult.Failed.Reason.TAG_WAS_LOST
            r0.<init>(r2)
            goto L_0x0253
        L_0x0242:
            r8 = 0
            r9 = 4
            r10 = 0
            java.lang.String r6 = "NfcReader"
            java.lang.String r7 = "Generic read failure"
            com.sumsub.nfc.b.a(r5, r6, r7, r8, r9, r10)
            com.sumsub.nfc.NfcResult$Failed r0 = new com.sumsub.nfc.NfcResult$Failed
            com.sumsub.nfc.NfcResult$Failed$Reason r2 = com.sumsub.nfc.NfcResult.Failed.Reason.READ_FAILED
            r0.<init>(r2)
        L_0x0253:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.nfc.d.a(kotlin.jvm.functions.Function1, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(org.jmrtd.PassportService r13, kotlin.coroutines.d<? super java.lang.Boolean> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.sumsub.nfc.d.g
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.sumsub.nfc.d$g r0 = (com.sumsub.nfc.d.g) r0
            int r1 = r0.f32677f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f32677f = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.nfc.d$g r0 = new com.sumsub.nfc.d$g
            r0.<init>(r12, r14)
        L_0x0018:
            r7 = r0
            java.lang.Object r14 = r7.f32675d
            java.lang.Object r0 = vk.d.f()
            int r1 = r7.f32677f
            r10 = 0
            r11 = 1
            if (r1 == 0) goto L_0x0040
            if (r1 != r11) goto L_0x0038
            int r13 = r7.f32674c
            java.lang.Object r0 = r7.f32673b
            org.jmrtd.PassportService r0 = (org.jmrtd.PassportService) r0
            java.lang.Object r1 = r7.f32672a
            com.sumsub.nfc.d r1 = (com.sumsub.nfc.d) r1
            sk.u.b(r14)     // Catch:{ Exception -> 0x0035 }
            goto L_0x0075
        L_0x0035:
            r14 = r13
            r13 = r0
            goto L_0x006b
        L_0x0038:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0040:
            sk.u.b(r14)
            com.sumsub.nfc.b r1 = com.sumsub.nfc.b.f32631a
            r4 = 0
            r5 = 4
            r6 = 0
            java.lang.String r2 = "NfcReader"
            java.lang.String r3 = "Trying BAC"
            com.sumsub.nfc.b.a(r1, r2, r3, r4, r5, r6)
            r3 = 286(0x11e, float:4.01E-43)
            java.lang.String r4 = "EF_COM"
            r5 = 0
            r6 = 0
            r8 = 12
            r9 = 0
            r7.f32672a = r12     // Catch:{ Exception -> 0x0069 }
            r7.f32673b = r13     // Catch:{ Exception -> 0x0069 }
            r7.f32674c = r10     // Catch:{ Exception -> 0x0069 }
            r7.f32677f = r11     // Catch:{ Exception -> 0x0069 }
            r1 = r12
            r2 = r13
            java.lang.Object r13 = a(r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x0069 }
            if (r13 != r0) goto L_0x0075
            return r0
        L_0x0069:
            r14 = 0
            r1 = r12
        L_0x006b:
            com.sumsub.nfc.d$a r0 = new com.sumsub.nfc.d$a     // Catch:{ Exception -> 0x0077 }
            byte[] r1 = r1.f32643b     // Catch:{ Exception -> 0x0077 }
            r0.<init>(r1)     // Catch:{ Exception -> 0x0077 }
            r13.doBAC(r0)     // Catch:{ Exception -> 0x0077 }
        L_0x0075:
            r14 = 1
            goto L_0x0081
        L_0x0077:
            r13 = move-exception
            com.sumsub.nfc.b r0 = com.sumsub.nfc.b.f32631a
            java.lang.String r1 = "NfcReader"
            java.lang.String r2 = "Failed to do BAC"
            r0.a(r1, r2, r13)
        L_0x0081:
            com.sumsub.nfc.b r0 = com.sumsub.nfc.b.f32631a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r1 = "bacSucceeded = "
            r13.append(r1)
            if (r14 == 0) goto L_0x0091
            r1 = 1
            goto L_0x0092
        L_0x0091:
            r1 = 0
        L_0x0092:
            r13.append(r1)
            java.lang.String r2 = r13.toString()
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r1 = "NfcReader"
            com.sumsub.nfc.b.a(r0, r1, r2, r3, r4, r5)
            if (r14 == 0) goto L_0x00a4
            r10 = 1
        L_0x00a4:
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.b.a(r10)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.nfc.d.a(org.jmrtd.PassportService, kotlin.coroutines.d):java.lang.Object");
    }

    private final boolean a(Throwable th2) {
        if (th2 == null) {
            return false;
        }
        if (th2 instanceof TagLostException) {
            return true;
        }
        return a(th2.getCause());
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(11:20|(1:22)(1:23)|24|25|(1:27)|28|29|30|31|(1:33)(7:34|35|36|37|44|(0)|46)|33) */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0166, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0168, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0169, code lost:
        r18 = r10;
        r19 = r11;
        r5 = r12;
        r6 = r13;
        r20 = r14;
        r16 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0173, code lost:
        r12 = r5;
        r13 = r6;
        r15 = r16;
        r10 = r18;
        r11 = r19;
        r14 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x017d, code lost:
        r5 = com.sumsub.nfc.b.f32631a;
        r5.a("NfcReader", "Error while reading " + r10 + ". Ignoring...", r0);
        r0 = r4;
        r7 = r14;
        r10 = r15;
        r4 = r3;
        r3 = r12;
        r12 = r1;
        r1 = r13;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x01d3 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x01d4  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(org.jmrtd.PassportService r23, int r24, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r25, java.util.List<java.lang.Short> r26, java.util.List<byte[]> r27, kotlin.coroutines.d<? super kotlin.Unit> r28) {
        /*
            r22 = this;
            r0 = r28
            boolean r1 = r0 instanceof com.sumsub.nfc.d.f
            if (r1 == 0) goto L_0x0017
            r1 = r0
            com.sumsub.nfc.d$f r1 = (com.sumsub.nfc.d.f) r1
            int r2 = r1.f32671k
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.f32671k = r2
            r2 = r22
            goto L_0x001e
        L_0x0017:
            com.sumsub.nfc.d$f r1 = new com.sumsub.nfc.d$f
            r2 = r22
            r1.<init>(r2, r0)
        L_0x001e:
            java.lang.Object r0 = r1.f32669i
            java.lang.Object r3 = vk.d.f()
            int r4 = r1.f32671k
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L_0x007d
            if (r4 == r6) goto L_0x0057
            if (r4 != r5) goto L_0x004f
            int r4 = r1.f32668h
            java.lang.Object r7 = r1.f32665e
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r1.f32664d
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r9 = r1.f32663c
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            java.lang.Object r10 = r1.f32662b
            org.jmrtd.PassportService r10 = (org.jmrtd.PassportService) r10
            java.lang.Object r11 = r1.f32661a
            com.sumsub.nfc.d r11 = (com.sumsub.nfc.d) r11
            sk.u.b(r0)
            r13 = r1
            r12 = r3
            r3 = r4
            r14 = r7
            r15 = r8
            r4 = r9
            r1 = r10
            goto L_0x0090
        L_0x004f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0057:
            int r4 = r1.f32668h
            java.lang.Object r7 = r1.f32667g
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r1.f32666f
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r1.f32665e
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r10 = r1.f32664d
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r11 = r1.f32663c
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            java.lang.Object r12 = r1.f32662b
            org.jmrtd.PassportService r12 = (org.jmrtd.PassportService) r12
            java.lang.Object r13 = r1.f32661a
            com.sumsub.nfc.d r13 = (com.sumsub.nfc.d) r13
            sk.u.b(r0)     // Catch:{ Exception -> 0x007a }
            goto L_0x012b
        L_0x007a:
            r0 = move-exception
            goto L_0x0159
        L_0x007d:
            sk.u.b(r0)
            java.util.Iterator r0 = r26.iterator()
            r4 = r25
            r15 = r27
            r14 = r0
            r13 = r1
            r11 = r2
            r12 = r3
            r1 = r23
            r3 = r24
        L_0x0090:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto L_0x01dd
            java.lang.Object r0 = r14.next()
            java.lang.Number r0 = (java.lang.Number) r0
            short r0 = r0.shortValue()
            java.util.Map<java.lang.Short, java.lang.String> r7 = f32640h
            short r9 = (short) r0
            java.lang.Short r0 = kotlin.coroutines.jvm.internal.b.e(r9)
            java.lang.Object r0 = r7.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r8 = "Unknown file"
            if (r0 != 0) goto L_0x00b3
            r10 = r8
            goto L_0x00b4
        L_0x00b3:
            r10 = r0
        L_0x00b4:
            com.sumsub.nfc.b r0 = com.sumsub.nfc.b.f32631a     // Catch:{ Exception -> 0x0168 }
            java.lang.String r16 = "NfcReader"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0168 }
            r5.<init>()     // Catch:{ Exception -> 0x0168 }
            java.lang.String r6 = "Reading "
            r5.append(r6)     // Catch:{ Exception -> 0x0168 }
            r5.append(r10)     // Catch:{ Exception -> 0x0168 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0168 }
            r6 = 0
            r17 = 4
            r18 = 0
            r23 = r0
            r24 = r16
            r25 = r5
            r26 = r6
            r27 = r17
            r28 = r18
            com.sumsub.nfc.b.a(r23, r24, r25, r26, r27, r28)     // Catch:{ Exception -> 0x0168 }
            java.lang.Short r0 = kotlin.coroutines.jvm.internal.b.e(r9)     // Catch:{ Exception -> 0x0168 }
            java.lang.Object r0 = r7.get(r0)     // Catch:{ Exception -> 0x0168 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0168 }
            if (r0 != 0) goto L_0x00ea
            r0 = r8
        L_0x00ea:
            r5 = 0
            r6 = 0
            r16 = 12
            r17 = 0
            r13.f32661a = r11     // Catch:{ Exception -> 0x0168 }
            r13.f32662b = r1     // Catch:{ Exception -> 0x0168 }
            r13.f32663c = r4     // Catch:{ Exception -> 0x0168 }
            r13.f32664d = r15     // Catch:{ Exception -> 0x0168 }
            r13.f32665e = r14     // Catch:{ Exception -> 0x0168 }
            r13.f32666f = r10     // Catch:{ Exception -> 0x0168 }
            r13.f32667g = r15     // Catch:{ Exception -> 0x0168 }
            r13.f32668h = r3     // Catch:{ Exception -> 0x0168 }
            r7 = 1
            r13.f32671k = r7     // Catch:{ Exception -> 0x0168 }
            r7 = r11
            r8 = r1
            r18 = r10
            r10 = r0
            r19 = r11
            r11 = r5
            r5 = r12
            r12 = r6
            r6 = r13
            r20 = r14
            r14 = r16
            r16 = r15
            r15 = r17
            java.lang.Object r0 = a(r7, r8, r9, r10, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x0166 }
            if (r0 != r5) goto L_0x011d
            return r5
        L_0x011d:
            r12 = r1
            r11 = r4
            r1 = r6
            r7 = r16
            r10 = r7
            r8 = r18
            r13 = r19
            r9 = r20
            r4 = r3
            r3 = r5
        L_0x012b:
            r7.add(r0)     // Catch:{ Exception -> 0x007a }
            com.sumsub.nfc.b r0 = com.sumsub.nfc.b.f32631a     // Catch:{ Exception -> 0x007a }
            java.lang.String r5 = "NfcReader"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x007a }
            r6.<init>()     // Catch:{ Exception -> 0x007a }
            r6.append(r8)     // Catch:{ Exception -> 0x007a }
            java.lang.String r7 = " read successfully"
            r6.append(r7)     // Catch:{ Exception -> 0x007a }
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x007a }
            r7 = 0
            r14 = 4
            r15 = 0
            r23 = r0
            r24 = r5
            r25 = r6
            r26 = r7
            r27 = r14
            r28 = r15
            com.sumsub.nfc.b.a(r23, r24, r25, r26, r27, r28)     // Catch:{ Exception -> 0x007a }
            r7 = r9
            r0 = r11
            r11 = r13
            goto L_0x01a1
        L_0x0159:
            r14 = r9
            r15 = r10
            r10 = r8
            r21 = r13
            r13 = r1
            r1 = r12
            r12 = r3
            r3 = r4
            r4 = r11
            r11 = r21
            goto L_0x017d
        L_0x0166:
            r0 = move-exception
            goto L_0x0173
        L_0x0168:
            r0 = move-exception
            r18 = r10
            r19 = r11
            r5 = r12
            r6 = r13
            r20 = r14
            r16 = r15
        L_0x0173:
            r12 = r5
            r13 = r6
            r15 = r16
            r10 = r18
            r11 = r19
            r14 = r20
        L_0x017d:
            com.sumsub.nfc.b r5 = com.sumsub.nfc.b.f32631a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Error while reading "
            r6.append(r7)
            r6.append(r10)
            java.lang.String r7 = ". Ignoring..."
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "NfcReader"
            r5.a(r7, r6, r0)
            r0 = r4
            r7 = r14
            r10 = r15
            r4 = r3
            r3 = r12
            r12 = r1
            r1 = r13
        L_0x01a1:
            int r5 = r10.size()
            float r5 = (float) r5
            r6 = 1
            int r8 = java.lang.Math.max(r4, r6)
            float r8 = (float) r8
            float r5 = r5 / r8
            r8 = 1120403456(0x42c80000, float:100.0)
            float r5 = r5 * r8
            int r5 = (int) r5
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.b.c(r5)
            r0.invoke(r5)
            r1.f32661a = r11
            r1.f32662b = r12
            r1.f32663c = r0
            r1.f32664d = r10
            r1.f32665e = r7
            r5 = 0
            r1.f32666f = r5
            r1.f32667g = r5
            r1.f32668h = r4
            r5 = 2
            r1.f32671k = r5
            java.lang.Object r8 = r11.a((kotlin.coroutines.d<? super kotlin.Unit>) r1)
            if (r8 != r3) goto L_0x01d4
            return r3
        L_0x01d4:
            r13 = r1
            r14 = r7
            r15 = r10
            r1 = r12
            r12 = r3
            r3 = r4
            r4 = r0
            goto L_0x0090
        L_0x01dd:
            kotlin.Unit r0 = kotlin.Unit.f39065a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.nfc.d.a(org.jmrtd.PassportService, int, kotlin.jvm.functions.Function1, java.util.List, java.util.List, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: java.lang.String} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(org.jmrtd.PassportService r5, short r6, java.lang.String r7, int r8, int r9, kotlin.coroutines.d<? super byte[]> r10) {
        /*
            r4 = this;
            boolean r0 = r10 instanceof com.sumsub.nfc.d.C0513d
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.sumsub.nfc.d$d r0 = (com.sumsub.nfc.d.C0513d) r0
            int r1 = r0.f32658e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f32658e = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.nfc.d$d r0 = new com.sumsub.nfc.d$d
            r0.<init>(r4, r10)
        L_0x0018:
            java.lang.Object r10 = r0.f32656c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f32658e
            r3 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            short r6 = r0.f32654a
            java.lang.Object r5 = r0.f32655b
            r7 = r5
            java.lang.String r7 = (java.lang.String) r7
            sk.u.b(r10)     // Catch:{ Exception -> 0x0051 }
            goto L_0x004e
        L_0x0030:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0038:
            sk.u.b(r10)
            com.sumsub.nfc.d$e r10 = new com.sumsub.nfc.d$e     // Catch:{ Exception -> 0x0051 }
            short r2 = (short) r6     // Catch:{ Exception -> 0x0051 }
            r10.<init>(r5, r2)     // Catch:{ Exception -> 0x0051 }
            r0.f32655b = r7     // Catch:{ Exception -> 0x0051 }
            r0.f32654a = r6     // Catch:{ Exception -> 0x0051 }
            r0.f32658e = r3     // Catch:{ Exception -> 0x0051 }
            java.lang.Object r10 = com.sumsub.nfc.e.a(r8, r9, r10, r0)     // Catch:{ Exception -> 0x0051 }
            if (r10 != r1) goto L_0x004e
            return r1
        L_0x004e:
            byte[] r10 = (byte[]) r10     // Catch:{ Exception -> 0x0051 }
            return r10
        L_0x0051:
            r5 = move-exception
            com.sumsub.nfc.b r8 = com.sumsub.nfc.b.f32631a
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "Failed to read file "
            r9.append(r10)
            r9.append(r7)
            java.lang.String r7 = " ("
            r9.append(r7)
            r9.append(r6)
            java.lang.String r6 = ") "
            r9.append(r6)
            java.lang.String r6 = r9.toString()
            java.lang.String r7 = "NfcReader"
            r8.a(r7, r6, r5)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.nfc.d.a(org.jmrtd.PassportService, short, java.lang.String, int, int, kotlin.coroutines.d):java.lang.Object");
    }

    static /* synthetic */ Object a(d dVar, PassportService passportService, short s10, String str, int i10, int i11, kotlin.coroutines.d dVar2, int i12, Object obj) {
        return dVar.a(passportService, s10, str, (i12 & 4) != 0 ? 1 : i10, (i12 & 8) != 0 ? 300 : i11, (kotlin.coroutines.d<? super byte[]>) dVar2);
    }

    private final Object a(kotlin.coroutines.d<? super Unit> dVar) {
        Object a10 = w0.a(50, dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }
}
