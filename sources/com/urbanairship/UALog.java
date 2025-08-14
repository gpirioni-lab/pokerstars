package com.urbanairship;

import androidx.annotation.Keep;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.t;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00042\u0016\u0010#\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010$\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010%J5\u0010 \u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00042\u0016\u0010#\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010$\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010(J\"\u0010 \u001a\u00020!2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010'2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007J-\u0010*\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00042\u0016\u0010#\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010$\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010%J\u0010\u0010*\u001a\u00020!2\u0006\u0010&\u001a\u00020'H\u0007J5\u0010*\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00042\u0016\u0010#\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010$\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010(J\"\u0010*\u001a\u00020!2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010'2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007J3\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010+\u001a\u00020\u00042\u0016\u0010#\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010$\"\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010,J)\u0010-\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00042\u0012\u0010#\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010$\"\u00020\u0001H\u0007¢\u0006\u0002\u0010%J5\u0010-\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00042\u0016\u0010#\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010$\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010(J\"\u0010-\u001a\u00020!2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010'2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007J*\u0010.\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010)\u001a\u0004\u0018\u00010'2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007J\u001a\u0010/\u001a\u00020\u00152\b\u00100\u001a\u0004\u0018\u00010\u00042\u0006\u00101\u001a\u00020\u0015H\u0007J\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0002J(\u00103\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010)\u001a\u0004\u0018\u00010'2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0002J-\u00104\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00042\u0016\u0010#\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010$\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010%J\u0010\u00104\u001a\u00020!2\u0006\u0010&\u001a\u00020'H\u0007J\"\u00104\u001a\u00020!2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010'2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007J-\u00105\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00042\u0016\u0010#\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010$\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010%J\u0010\u00105\u001a\u00020!2\u0006\u0010&\u001a\u00020'H\u0007J5\u00105\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00042\u0016\u0010#\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010$\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010(J\"\u00105\u001a\u00020!2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010'2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00040\u00040\bX\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00048BX\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR&\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0016\u0010\u0002\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001c\u0010\u0002\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001f¨\u00066"}, d2 = {"Lcom/urbanairship/UALog;", "", "()V", "DEFAULT_TAG", "", "EMPTY", "Lkotlin/Function0;", "IGNORED_CALLING_CLASS_NAMES", "", "kotlin.jvm.PlatformType", "callingClassName", "getCallingClassName", "()Ljava/lang/String;", "logHandler", "Lcom/urbanairship/AirshipLogHandler;", "getLogHandler$annotations", "getLogHandler", "()Lcom/urbanairship/AirshipLogHandler;", "setLogHandler", "(Lcom/urbanairship/AirshipLogHandler;)V", "logLevel", "", "getLogLevel$annotations", "getLogLevel", "()I", "setLogLevel", "(I)V", "tag", "getTag$annotations", "getTag", "setTag", "(Ljava/lang/String;)V", "d", "", "message", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "t", "", "(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "throwable", "e", "format", "(Ljava/lang/String;[Ljava/lang/Object;)Lkotlin/jvm/functions/Function0;", "i", "log", "parseLogLevel", "value", "defaultValue", "prependCallingClassName", "sendLog", "v", "w", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class UALog {
    @NotNull
    public static final String DEFAULT_TAG = "UALib";
    @NotNull
    private static final Function0<String> EMPTY = a.f36293l;
    @NotNull
    private static final List<String> IGNORED_CALLING_CLASS_NAMES = q.e(UALog.class.getName());
    @NotNull
    public static final UALog INSTANCE = new UALog();
    private static AirshipLogHandler logHandler = new DefaultLogHandler();
    private static int logLevel = 6;
    @NotNull
    private static String tag = DEFAULT_TAG;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f36293l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "";
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Object[] f36294l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f36295m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Object[] objArr, String str) {
            super(0);
            this.f36294l = objArr;
            this.f36295m = str;
        }

        @NotNull
        public final String invoke() {
            try {
                Object[] objArr = this.f36294l;
                if (objArr.length == 0) {
                    return this.f36295m;
                }
                s0 s0Var = s0.f39155a;
                Locale locale = Locale.ROOT;
                String str = this.f36295m;
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                return String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
            } catch (Exception unused) {
                UALog.e("Unable to format log message: " + this.f36295m, new Object[0]);
                return this.f36295m;
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Function0<String> f36296l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f36297m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(Function0<String> function0, String str) {
            super(0);
            this.f36296l = function0;
            this.f36297m = str;
        }

        @NotNull
        public final String invoke() {
            String invoke = this.f36296l.invoke();
            if (r.R(invoke, this.f36297m, false, 2, (Object) null)) {
                return invoke;
            }
            return this.f36297m + " - " + invoke;
        }
    }

    private UALog() {
    }

    public static final void d(@NotNull String str, @NotNull Object... objArr) {
        UALog uALog = INSTANCE;
        uALog.sendLog(3, (Throwable) null, uALog.format(str, Arrays.copyOf(objArr, objArr.length)));
    }

    public static /* synthetic */ void d$default(Throwable th2, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th2 = null;
        }
        d(th2, (Function0<String>) function0);
    }

    public static final void e(@NotNull String str, @NotNull Object... objArr) {
        UALog uALog = INSTANCE;
        uALog.sendLog(6, (Throwable) null, uALog.format(str, Arrays.copyOf(objArr, objArr.length)));
    }

    public static /* synthetic */ void e$default(Throwable th2, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th2 = null;
        }
        e(th2, (Function0<String>) function0);
    }

    private final Function0<String> format(String str, Object... objArr) {
        return new b(objArr, str);
    }

    private final String getCallingClassName() {
        List list;
        boolean z10;
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int length = stackTrace.length;
        for (int i10 = 1; i10 < length; i10++) {
            String className = stackTrace[i10].getClassName();
            if (!IGNORED_CALLING_CLASS_NAMES.contains(className)) {
                List<String> i11 = new Regex("\\.").i(className, 0);
                if (!i11.isEmpty()) {
                    ListIterator<String> listIterator = i11.listIterator(i11.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            break;
                        }
                        if (listIterator.previous().length() == 0) {
                            z10 = true;
                            continue;
                        } else {
                            z10 = false;
                            continue;
                        }
                        if (!z10) {
                            list = z.M0(i11, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    String[] strArr = (String[]) list.toArray(new String[0]);
                    return new Regex("(\\$.+)+$").replace(strArr[strArr.length - 1], "");
                }
                list = r.j();
                String[] strArr2 = (String[]) list.toArray(new String[0]);
                return new Regex("(\\$.+)+$").replace(strArr2[strArr2.length - 1], "");
            }
        }
        return null;
    }

    public static final AirshipLogHandler getLogHandler() {
        return logHandler;
    }

    public static /* synthetic */ void getLogHandler$annotations() {
    }

    public static final int getLogLevel() {
        return logLevel;
    }

    public static /* synthetic */ void getLogLevel$annotations() {
    }

    @NotNull
    public static final String getTag() {
        return tag;
    }

    public static /* synthetic */ void getTag$annotations() {
    }

    public static final void i(@NotNull String str, @NotNull Object... objArr) {
        UALog uALog = INSTANCE;
        uALog.sendLog(4, (Throwable) null, uALog.format(str, Arrays.copyOf(objArr, objArr.length)));
    }

    public static /* synthetic */ void i$default(Throwable th2, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th2 = null;
        }
        i(th2, (Function0<String>) function0);
    }

    public static final void log(int i10, Throwable th2, @NotNull Function0<String> function0) {
        INSTANCE.sendLog(i10, th2, function0);
    }

    public static /* synthetic */ void log$default(int i10, Throwable th2, Function0 function0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            th2 = null;
        }
        log(i10, th2, function0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0027, code lost:
        if (r2.equals("ASSERT") == false) goto L_0x006a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x005b, code lost:
        if (r2.equals("NONE") == false) goto L_0x006a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005e, code lost:
        return 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        r2 = java.lang.Integer.parseInt(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x006e, code lost:
        if (r2 > 7) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0070, code lost:
        if (r2 < 2) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0072, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0073, code lost:
        w("%s is not a valid log level. Falling back to %s.", java.lang.Integer.valueOf(r2), java.lang.Integer.valueOf(r7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0086, code lost:
        return r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x009d, code lost:
        throw new java.lang.IllegalArgumentException("Invalid log level: " + r6);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int parseLogLevel(java.lang.String r6, int r7) throws java.lang.IllegalArgumentException {
        /*
            r0 = 0
            r1 = 1
            if (r6 == 0) goto L_0x000d
            int r2 = r6.length()
            if (r2 != 0) goto L_0x000b
            goto L_0x000d
        L_0x000b:
            r2 = 0
            goto L_0x000e
        L_0x000d:
            r2 = 1
        L_0x000e:
            if (r2 == 0) goto L_0x0011
            return r7
        L_0x0011:
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r2 = r6.toUpperCase(r2)
            int r3 = r2.hashCode()
            r4 = 7
            r5 = 2
            switch(r3) {
                case 2251950: goto L_0x005f;
                case 2402104: goto L_0x0055;
                case 2656902: goto L_0x004a;
                case 64921139: goto L_0x003f;
                case 66247144: goto L_0x0034;
                case 1069090146: goto L_0x002a;
                case 1940088646: goto L_0x0021;
                default: goto L_0x0020;
            }
        L_0x0020:
            goto L_0x006a
        L_0x0021:
            java.lang.String r3 = "ASSERT"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x005e
            goto L_0x006a
        L_0x002a:
            java.lang.String r3 = "VERBOSE"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0033
            goto L_0x006a
        L_0x0033:
            return r5
        L_0x0034:
            java.lang.String r3 = "ERROR"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x003d
            goto L_0x006a
        L_0x003d:
            r6 = 6
            return r6
        L_0x003f:
            java.lang.String r3 = "DEBUG"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0048
            goto L_0x006a
        L_0x0048:
            r6 = 3
            return r6
        L_0x004a:
            java.lang.String r3 = "WARN"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0053
            goto L_0x006a
        L_0x0053:
            r6 = 5
            return r6
        L_0x0055:
            java.lang.String r3 = "NONE"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x005e
            goto L_0x006a
        L_0x005e:
            return r4
        L_0x005f:
            java.lang.String r3 = "INFO"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0068
            goto L_0x006a
        L_0x0068:
            r6 = 4
            return r6
        L_0x006a:
            int r2 = java.lang.Integer.parseInt(r6)     // Catch:{ NumberFormatException -> 0x0087 }
            if (r2 > r4) goto L_0x0073
            if (r2 < r5) goto L_0x0073
            return r2
        L_0x0073:
            java.lang.String r3 = "%s is not a valid log level. Falling back to %s."
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ NumberFormatException -> 0x0087 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ NumberFormatException -> 0x0087 }
            r4[r0] = r2     // Catch:{ NumberFormatException -> 0x0087 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)     // Catch:{ NumberFormatException -> 0x0087 }
            r4[r1] = r0     // Catch:{ NumberFormatException -> 0x0087 }
            w((java.lang.String) r3, (java.lang.Object[]) r4)     // Catch:{ NumberFormatException -> 0x0087 }
            return r7
        L_0x0087:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Invalid log level: "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.UALog.parseLogLevel(java.lang.String, int):int");
    }

    private final Function0<String> prependCallingClassName(Function0<String> function0) {
        String callingClassName = getCallingClassName();
        if (callingClassName == null) {
            return function0;
        }
        return new c(function0, callingClassName);
    }

    private final void sendLog(int i10, Throwable th2, Function0<String> function0) {
        AirshipLogHandler airshipLogHandler;
        if (logLevel <= i10 && (airshipLogHandler = logHandler) != null) {
            if (i10 == 2 || i10 == 3) {
                function0 = prependCallingClassName(function0);
            }
            airshipLogHandler.log(tag, i10, th2, function0);
        }
    }

    public static final void setLogHandler(AirshipLogHandler airshipLogHandler) {
        logHandler = airshipLogHandler;
    }

    public static final void setLogLevel(int i10) {
        logLevel = i10;
    }

    public static final void setTag(@NotNull String str) {
        tag = str;
    }

    public static final void v(@NotNull Throwable th2) {
        INSTANCE.sendLog(2, th2, EMPTY);
    }

    public static /* synthetic */ void v$default(Throwable th2, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th2 = null;
        }
        v(th2, (Function0<String>) function0);
    }

    public static final void w(@NotNull String str, @NotNull Object... objArr) {
        UALog uALog = INSTANCE;
        uALog.sendLog(5, (Throwable) null, uALog.format(str, Arrays.copyOf(objArr, objArr.length)));
    }

    public static /* synthetic */ void w$default(Throwable th2, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th2 = null;
        }
        w(th2, (Function0<String>) function0);
    }

    public static final void d(@NotNull Throwable th2, @NotNull String str, @NotNull Object... objArr) {
        UALog uALog = INSTANCE;
        uALog.sendLog(3, th2, uALog.format(str, Arrays.copyOf(objArr, objArr.length)));
    }

    public static final void e(@NotNull Throwable th2) {
        INSTANCE.sendLog(6, th2, EMPTY);
    }

    public static final void i(@NotNull Throwable th2, @NotNull String str, @NotNull Object... objArr) {
        UALog uALog = INSTANCE;
        uALog.sendLog(4, th2, uALog.format(str, Arrays.copyOf(objArr, objArr.length)));
    }

    public static final void v(@NotNull String str, @NotNull Object... objArr) {
        UALog uALog = INSTANCE;
        uALog.sendLog(2, (Throwable) null, uALog.format(str, Arrays.copyOf(objArr, objArr.length)));
    }

    public static final void w(@NotNull Throwable th2, @NotNull String str, @NotNull Object... objArr) {
        UALog uALog = INSTANCE;
        uALog.sendLog(5, th2, uALog.format(str, Arrays.copyOf(objArr, objArr.length)));
    }

    public static final void d(Throwable th2, @NotNull Function0<String> function0) {
        INSTANCE.sendLog(3, th2, function0);
    }

    public static final void e(@NotNull Throwable th2, @NotNull String str, @NotNull Object... objArr) {
        UALog uALog = INSTANCE;
        uALog.sendLog(6, th2, uALog.format(str, Arrays.copyOf(objArr, objArr.length)));
    }

    public static final void i(Throwable th2, @NotNull Function0<String> function0) {
        INSTANCE.sendLog(4, th2, function0);
    }

    public static final void v(Throwable th2, @NotNull Function0<String> function0) {
        INSTANCE.sendLog(2, th2, function0);
    }

    public static final void w(@NotNull Throwable th2) {
        INSTANCE.sendLog(5, th2, EMPTY);
    }

    public static final void e(Throwable th2, @NotNull Function0<String> function0) {
        INSTANCE.sendLog(6, th2, function0);
    }

    public static final void w(Throwable th2, @NotNull Function0<String> function0) {
        INSTANCE.sendLog(5, th2, function0);
    }
}
