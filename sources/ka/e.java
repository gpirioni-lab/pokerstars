package ka;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ga.c;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010#\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 h2\u00020\u0001:\u0001\u0017B!\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010d\u001a\u00020c\u0012\u0006\u0010K\u001a\u00020G¢\u0006\u0004\be\u0010fB\u0011\b\u0012\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\be\u0010gJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002J \u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002J\"\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0013J\u0006\u0010\u0017\u001a\u00020\u0004J\u000e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018J\u000e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u0018J\u001a\u0010 \u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010!\u001a\u00020\u001eH\u0016R\u0014\u0010#\u001a\u00020\u00118\u0002XD¢\u0006\u0006\n\u0004\b\u0014\u0010\"R\u0014\u0010$\u001a\u00020\u00118\u0002XD¢\u0006\u0006\n\u0004\b\u0017\u0010\"R\u0014\u0010%\u001a\u00020\u00118\u0002XD¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010'\u001a\u00020\u00118\u0002XD¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010)\u001a\u00020\u00118\u0002XD¢\u0006\u0006\n\u0004\b(\u0010\"R\u0014\u0010+\u001a\u00020\u00118\u0002XD¢\u0006\u0006\n\u0004\b*\u0010\"R\u0014\u0010-\u001a\u00020\u00118\u0002XD¢\u0006\u0006\n\u0004\b,\u0010\"R\u0014\u0010/\u001a\u00020\u00118\u0002XD¢\u0006\u0006\n\u0004\b.\u0010\"R\u0014\u00101\u001a\u00020\u00118\u0002XD¢\u0006\u0006\n\u0004\b0\u0010\"R\u0014\u00103\u001a\u00020\u00118\u0002XD¢\u0006\u0006\n\u0004\b2\u0010\"R\u0016\u00105\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u00104R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0018068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u00107R\u0016\u00109\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u00104R\u0016\u0010:\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u00104R\u0016\u0010<\u001a\u00020\n8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001c\u0010;R\u0016\u0010>\u001a\u00020\n8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b=\u0010;R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010\"R$\u0010F\u001a\u00020\u00112\u0006\u0010C\u001a\u00020\u00118\u0006@BX\u000e¢\u0006\f\n\u0004\bD\u0010\"\u001a\u0004\b0\u0010ER$\u0010K\u001a\u00020G2\u0006\u0010C\u001a\u00020G8\u0006@BX.¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\b&\u0010JR4\u0010Q\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\b(\u0010N\"\u0004\bO\u0010PR(\u0010U\u001a\u0004\u0018\u00010\u00132\b\u0010C\u001a\u0004\u0018\u00010\u00138\u0006@BX\u000e¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\b*\u0010TRD\u0010\\\u001a\u0012\u0012\u0004\u0012\u00020W0Vj\b\u0012\u0004\u0012\u00020W`X2\u0016\u0010C\u001a\u0012\u0012\u0004\u0012\u00020W0Vj\b\u0012\u0004\u0012\u00020W`X8\u0006@BX\u000e¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b2\u0010[R$\u0010`\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u001b8\u0006@BX\u000e¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b,\u0010_R$\u0010b\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u001b8\u0006@BX\u000e¢\u0006\f\n\u0004\ba\u0010^\u001a\u0004\b.\u0010_¨\u0006i"}, d2 = {"Lka/e;", "Landroid/os/Parcelable;", "", "startTime", "", "c", "endTime", "l", "Landroid/content/Context;", "context", "Ljava/util/Calendar;", "startDate", "endDate", "m", "Landroid/os/Parcel;", "parcel", "", "", "", "Lka/c;", "a", "slot", "k", "b", "Lga/c;", "subscription", "n", "", "o", "dest", "", "flags", "writeToParcel", "describeContents", "Ljava/lang/String;", "TAG", "KEY_TITLE", "KEY_FIRST_DAY_OF_WEEK", "d", "KEY_SLOTS", "e", "KEY_TYPE", "f", "KEY_ID", "g", "KEY_START_TIME", "h", "KEY_END_TIME", "i", "KEY_DESCRIPTION", "j", "KEY_IMAGE_URL", "J", "currentSystemTime", "", "Ljava/util/Set;", "appointmentSelectionSubscriptions", "minStartTime", "maxStartTime", "Ljava/util/Calendar;", "calendarStartTime", "p", "calendarEndTime", "q", "Landroid/content/Context;", "r", "firstDayOfTheWeek", "<set-?>", "s", "()Ljava/lang/String;", "title", "Lga/b;", "t", "Lga/b;", "()Lga/b;", "appointmentSchedulerOperations", "u", "Ljava/util/Map;", "()Ljava/util/Map;", "setAppointmentSlots", "(Ljava/util/Map;)V", "appointmentSlots", "v", "Lka/c;", "()Lka/c;", "selectedAppointmentSlot", "Ljava/util/ArrayList;", "Lka/f;", "Lkotlin/collections/ArrayList;", "w", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "visibleWeeks", "x", "Z", "()Z", "shouldHideImages", "y", "shouldHideText", "Lorg/json/JSONObject;", "appointmentListJSON", "<init>", "(Landroid/content/Context;Lorg/json/JSONObject;Lga/b;)V", "(Landroid/os/Parcel;)V", "CREATOR", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
public final class e implements Parcelable {
    public static final b CREATOR = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f26429a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26430b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26431c;

    /* renamed from: d  reason: collision with root package name */
    private final String f26432d;

    /* renamed from: e  reason: collision with root package name */
    private final String f26433e;

    /* renamed from: f  reason: collision with root package name */
    private final String f26434f;

    /* renamed from: g  reason: collision with root package name */
    private final String f26435g;

    /* renamed from: h  reason: collision with root package name */
    private final String f26436h;

    /* renamed from: i  reason: collision with root package name */
    private final String f26437i;

    /* renamed from: j  reason: collision with root package name */
    private final String f26438j;

    /* renamed from: k  reason: collision with root package name */
    private long f26439k;

    /* renamed from: l  reason: collision with root package name */
    private final Set<c> f26440l;

    /* renamed from: m  reason: collision with root package name */
    private long f26441m;

    /* renamed from: n  reason: collision with root package name */
    private long f26442n;

    /* renamed from: o  reason: collision with root package name */
    private Calendar f26443o;

    /* renamed from: p  reason: collision with root package name */
    private Calendar f26444p;

    /* renamed from: q  reason: collision with root package name */
    private Context f26445q;

    /* renamed from: r  reason: collision with root package name */
    private String f26446r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private String f26447s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private ga.b f26448t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private Map<String, List<c>> f26449u;

    /* renamed from: v  reason: collision with root package name */
    private c f26450v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private ArrayList<f> f26451w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f26452x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f26453y;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    public static final class a<T> implements Comparator<T> {
        public final int compare(T t10, T t11) {
            return b.a(Long.valueOf(((c) t10).e()), Long.valueOf(((c) t11).e()));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lka/e$b;", "Landroid/os/Parcelable$Creator;", "Lka/e;", "Landroid/os/Parcel;", "parcel", "a", "", "size", "", "b", "(I)[Lka/e;", "<init>", "()V", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements Parcelable.Creator<e> {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public e createFromParcel(@NotNull Parcel parcel) {
            return new e(parcel, (DefaultConstructorMarker) null);
        }

        @NotNull
        /* renamed from: b */
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public /* synthetic */ e(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    private final Map<String, List<c>> a(Parcel parcel) {
        int readInt = parcel.readInt();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i10 = 1;
        if (1 <= readInt) {
            while (true) {
                String str = parcel.readString().toString();
                ArrayList arrayList = new ArrayList();
                parcel.readList(arrayList, c.class.getClassLoader());
                linkedHashMap.put(str, arrayList);
                if (i10 == readInt) {
                    break;
                }
                i10++;
            }
        }
        return linkedHashMap;
    }

    private final void c(long j10) {
        long j11 = this.f26441m;
        if (j11 == -1) {
            this.f26441m = j10;
        } else if (j10 < j11) {
            this.f26441m = j10;
        }
        if (j10 > this.f26442n) {
            this.f26442n = j10;
        }
    }

    private final void l(long j10, long j11) {
        long j12 = this.f26439k;
        if (j10 <= j12) {
            j10 = j12;
        }
        la.a aVar = la.a.f26490b;
        this.f26443o = aVar.b(j10);
        this.f26444p = aVar.b(j11);
    }

    private final void m(Context context, Calendar calendar, Calendar calendar2) {
        ja.b bVar = ja.b.f26250b;
        bVar.b(this.f26429a, "setVisibleWeeks: Calculating weeks to show");
        this.f26451w = la.a.f26490b.a(context, calendar, calendar2, this.f26446r, this.f26449u);
        String str = this.f26429a;
        bVar.b(str, "setVisibleWeeks: Total visible weeks to display: " + this.f26451w.size());
    }

    public final void b() {
        this.f26450v = null;
    }

    @NotNull
    public final ga.b d() {
        return this.f26448t;
    }

    public int describeContents() {
        return 0;
    }

    @NotNull
    public final Map<String, List<c>> e() {
        return this.f26449u;
    }

    public final c f() {
        return this.f26450v;
    }

    public final boolean g() {
        return this.f26452x;
    }

    public final boolean h() {
        return this.f26453y;
    }

    @NotNull
    public final String i() {
        return this.f26447s;
    }

    @NotNull
    public final ArrayList<f> j() {
        return this.f26451w;
    }

    public final void k(@NotNull c cVar) {
        ja.b bVar = ja.b.f26250b;
        String str = this.f26429a;
        bVar.b(str, "notifyAppointmentSelected: " + cVar);
        this.f26450v = cVar;
        for (c a10 : this.f26440l) {
            a10.a(cVar);
        }
    }

    public final void n(@NotNull c cVar) {
        synchronized (this) {
            this.f26440l.add(cVar);
        }
    }

    public final boolean o(@NotNull c cVar) {
        boolean remove;
        synchronized (this) {
            remove = this.f26440l.remove(cVar);
        }
        return remove;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        if (parcel != null) {
            parcel.writeString(this.f26447s);
        }
        if (parcel != null) {
            parcel.writeString(this.f26446r);
        }
        if (parcel != null) {
            parcel.writeList(this.f26451w);
        }
        if (parcel != null) {
            parcel.writeMap(this.f26449u);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0140, code lost:
        if ((r20.length() > 0) == false) goto L_0x0142;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x014b, code lost:
        if ((r21.length() > 0) != false) goto L_0x014d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x014d, code lost:
        r1.f26453y = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0152, code lost:
        if (r1.f26452x == false) goto L_0x0162;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0158, code lost:
        if (r22.length() <= 0) goto L_0x015c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x015a, code lost:
        r6 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x015c, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x015d, code lost:
        if (r6 == false) goto L_0x0162;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x015f, code lost:
        r1.f26452x = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0162, code lost:
        r6 = la.a.f26490b;
        r6 = r6.c(r6.b(r12), r24.getResources().getString(ga.j.lp_appointment_available_date_format), r0);
        r7 = r1.f26449u;
        r9 = r7.get(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x017c, code lost:
        if (r9 != null) goto L_0x0186;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x017e, code lost:
        r9 = new java.util.ArrayList<>();
        r7.put(r6, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0186, code lost:
        r10 = r12;
        r9.add(new ka.c(r14, r15, r10, r18, r20, r21, r22));
        c(r10);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e(@org.jetbrains.annotations.NotNull android.content.Context r24, @org.jetbrains.annotations.NotNull org.json.JSONObject r25, @org.jetbrains.annotations.NotNull ga.b r26) {
        /*
            r23 = this;
            r1 = r23
            r0 = r24
            r2 = r25
            r23.<init>()
            java.lang.String r3 = "LPAppointmentInfo"
            r1.f26429a = r3
            java.lang.String r4 = "title"
            r1.f26430b = r4
            java.lang.String r4 = "firstDayOfTheWeek"
            r1.f26431c = r4
            java.lang.String r4 = "slots"
            r1.f26432d = r4
            java.lang.String r5 = "type"
            r1.f26433e = r5
            java.lang.String r5 = "id"
            r1.f26434f = r5
            java.lang.String r5 = "start"
            r1.f26435g = r5
            java.lang.String r5 = "end"
            r1.f26436h = r5
            java.lang.String r5 = "description"
            r1.f26437i = r5
            java.lang.String r5 = "imageUrl"
            r1.f26438j = r5
            r5 = -1
            r1.f26439k = r5
            java.util.HashSet r7 = new java.util.HashSet
            r7.<init>()
            r1.f26440l = r7
            r1.f26441m = r5
            r1.f26442n = r5
            java.lang.String r5 = "mon"
            r1.f26446r = r5
            java.lang.String r5 = ""
            r1.f26447s = r5
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            r1.f26449u = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r1.f26451w = r6
            r6 = 1
            r1.f26452x = r6
            r1.f26453y = r6
            r1.f26445q = r0     // Catch:{ Exception -> 0x023f }
            r7 = r26
            r1.f26448t = r7     // Catch:{ Exception -> 0x023f }
            long r7 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x023f }
            r1.f26439k = r7     // Catch:{ Exception -> 0x023f }
            org.json.JSONArray r4 = r2.getJSONArray(r4)     // Catch:{ Exception -> 0x023f }
            ja.b r7 = ja.b.f26250b     // Catch:{ Exception -> 0x023f }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x023f }
            r8.<init>()     // Catch:{ Exception -> 0x023f }
            java.lang.String r9 = "Total appointment slots received: "
            r8.append(r9)     // Catch:{ Exception -> 0x023f }
            int r9 = r4.length()     // Catch:{ Exception -> 0x023f }
            r8.append(r9)     // Catch:{ Exception -> 0x023f }
            java.lang.String r8 = r8.toString()     // Catch:{ Exception -> 0x023f }
            r7.d(r3, r8)     // Catch:{ Exception -> 0x023f }
            int r3 = r4.length()     // Catch:{ Exception -> 0x023f }
            r8 = 0
        L_0x008a:
            if (r8 >= r3) goto L_0x01b3
            org.json.JSONObject r9 = r4.getJSONObject(r8)     // Catch:{ Exception -> 0x023f }
            java.lang.String r12 = r1.f26433e     // Catch:{ Exception -> 0x023f }
            boolean r12 = r9.has(r12)     // Catch:{ Exception -> 0x023f }
            if (r12 == 0) goto L_0x00a0
            java.lang.String r12 = r1.f26433e     // Catch:{ Exception -> 0x023f }
            java.lang.String r12 = r9.getString(r12)     // Catch:{ Exception -> 0x023f }
            r14 = r12
            goto L_0x00a1
        L_0x00a0:
            r14 = r5
        L_0x00a1:
            java.lang.String r12 = r1.f26434f     // Catch:{ Exception -> 0x023f }
            boolean r12 = r9.has(r12)     // Catch:{ Exception -> 0x023f }
            if (r12 == 0) goto L_0x00b1
            java.lang.String r12 = r1.f26434f     // Catch:{ Exception -> 0x023f }
            java.lang.String r12 = r9.getString(r12)     // Catch:{ Exception -> 0x023f }
            r15 = r12
            goto L_0x00b2
        L_0x00b1:
            r15 = r5
        L_0x00b2:
            java.lang.String r12 = r1.f26435g     // Catch:{ Exception -> 0x023f }
            boolean r12 = r9.has(r12)     // Catch:{ Exception -> 0x023f }
            if (r12 == 0) goto L_0x019c
            java.lang.String r12 = r1.f26435g     // Catch:{ Exception -> 0x023f }
            long r12 = r9.getLong(r12)     // Catch:{ Exception -> 0x023f }
            r10 = 1000(0x3e8, float:1.401E-42)
            long r10 = (long) r10     // Catch:{ Exception -> 0x023f }
            long r12 = r12 * r10
            long r6 = r1.f26439k     // Catch:{ Exception -> 0x023f }
            int r18 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r18 >= 0) goto L_0x00e5
            ja.b r6 = ja.b.f26250b     // Catch:{ Exception -> 0x023f }
            java.lang.String r7 = r1.f26429a     // Catch:{ Exception -> 0x023f }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x023f }
            r9.<init>()     // Catch:{ Exception -> 0x023f }
            java.lang.String r10 = "Found appointment start time in the past. Do not add it in the list. Id: "
            r9.append(r10)     // Catch:{ Exception -> 0x023f }
            r9.append(r15)     // Catch:{ Exception -> 0x023f }
            java.lang.String r9 = r9.toString()     // Catch:{ Exception -> 0x023f }
            r6.f(r7, r9)     // Catch:{ Exception -> 0x023f }
            goto L_0x0197
        L_0x00e5:
            java.lang.String r6 = r1.f26436h     // Catch:{ Exception -> 0x023f }
            boolean r6 = r9.has(r6)     // Catch:{ Exception -> 0x023f }
            if (r6 == 0) goto L_0x00f8
            java.lang.String r6 = r1.f26436h     // Catch:{ Exception -> 0x023f }
            long r6 = r9.getLong(r6)     // Catch:{ Exception -> 0x023f }
            long r10 = r10 * r6
            r18 = r10
            goto L_0x00fa
        L_0x00f8:
            r18 = 0
        L_0x00fa:
            java.lang.String r6 = r1.f26430b     // Catch:{ Exception -> 0x023f }
            boolean r6 = r9.has(r6)     // Catch:{ Exception -> 0x023f }
            if (r6 == 0) goto L_0x010b
            java.lang.String r6 = r1.f26430b     // Catch:{ Exception -> 0x023f }
            java.lang.String r6 = r9.getString(r6)     // Catch:{ Exception -> 0x023f }
            r20 = r6
            goto L_0x010d
        L_0x010b:
            r20 = r5
        L_0x010d:
            java.lang.String r6 = r1.f26437i     // Catch:{ Exception -> 0x023f }
            boolean r6 = r9.has(r6)     // Catch:{ Exception -> 0x023f }
            if (r6 == 0) goto L_0x011e
            java.lang.String r6 = r1.f26437i     // Catch:{ Exception -> 0x023f }
            java.lang.String r6 = r9.getString(r6)     // Catch:{ Exception -> 0x023f }
            r21 = r6
            goto L_0x0120
        L_0x011e:
            r21 = r5
        L_0x0120:
            java.lang.String r6 = r1.f26438j     // Catch:{ Exception -> 0x023f }
            boolean r6 = r9.has(r6)     // Catch:{ Exception -> 0x023f }
            if (r6 == 0) goto L_0x0131
            java.lang.String r6 = r1.f26438j     // Catch:{ Exception -> 0x023f }
            java.lang.String r6 = r9.getString(r6)     // Catch:{ Exception -> 0x023f }
            r22 = r6
            goto L_0x0133
        L_0x0131:
            r22 = r5
        L_0x0133:
            boolean r6 = r1.f26453y     // Catch:{ Exception -> 0x023f }
            if (r6 == 0) goto L_0x0142
            int r6 = r20.length()     // Catch:{ Exception -> 0x023f }
            if (r6 <= 0) goto L_0x013f
            r6 = 1
            goto L_0x0140
        L_0x013f:
            r6 = 0
        L_0x0140:
            if (r6 != 0) goto L_0x014d
        L_0x0142:
            int r6 = r21.length()     // Catch:{ Exception -> 0x023f }
            if (r6 <= 0) goto L_0x014a
            r6 = 1
            goto L_0x014b
        L_0x014a:
            r6 = 0
        L_0x014b:
            if (r6 == 0) goto L_0x0150
        L_0x014d:
            r6 = 0
            r1.f26453y = r6     // Catch:{ Exception -> 0x023f }
        L_0x0150:
            boolean r6 = r1.f26452x     // Catch:{ Exception -> 0x023f }
            if (r6 == 0) goto L_0x0162
            int r6 = r22.length()     // Catch:{ Exception -> 0x023f }
            if (r6 <= 0) goto L_0x015c
            r6 = 1
            goto L_0x015d
        L_0x015c:
            r6 = 0
        L_0x015d:
            if (r6 == 0) goto L_0x0162
            r6 = 0
            r1.f26452x = r6     // Catch:{ Exception -> 0x023f }
        L_0x0162:
            la.a r6 = la.a.f26490b     // Catch:{ Exception -> 0x023f }
            java.util.Calendar r7 = r6.b(r12)     // Catch:{ Exception -> 0x023f }
            android.content.res.Resources r9 = r24.getResources()     // Catch:{ Exception -> 0x023f }
            int r10 = ga.j.lp_appointment_available_date_format     // Catch:{ Exception -> 0x023f }
            java.lang.String r9 = r9.getString(r10)     // Catch:{ Exception -> 0x023f }
            java.lang.String r6 = r6.c(r7, r9, r0)     // Catch:{ Exception -> 0x023f }
            java.util.Map<java.lang.String, java.util.List<ka.c>> r7 = r1.f26449u     // Catch:{ Exception -> 0x023f }
            java.lang.Object r9 = r7.get(r6)     // Catch:{ Exception -> 0x023f }
            if (r9 != 0) goto L_0x0186
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ Exception -> 0x023f }
            r9.<init>()     // Catch:{ Exception -> 0x023f }
            r7.put(r6, r9)     // Catch:{ Exception -> 0x023f }
        L_0x0186:
            java.util.List r9 = (java.util.List) r9     // Catch:{ Exception -> 0x023f }
            ka.c r6 = new ka.c     // Catch:{ Exception -> 0x023f }
            r10 = r12
            r13 = r6
            r16 = r10
            r13.<init>(r14, r15, r16, r18, r20, r21, r22)     // Catch:{ Exception -> 0x023f }
            r9.add(r6)     // Catch:{ Exception -> 0x023f }
            r1.c(r10)     // Catch:{ Exception -> 0x023f }
        L_0x0197:
            int r8 = r8 + 1
            r6 = 1
            goto L_0x008a
        L_0x019c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x023f }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x023f }
            r2.<init>()     // Catch:{ Exception -> 0x023f }
            java.lang.String r3 = "Missing start time of an appointment. Id: "
            r2.append(r3)     // Catch:{ Exception -> 0x023f }
            r2.append(r15)     // Catch:{ Exception -> 0x023f }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x023f }
            r0.<init>(r2)     // Catch:{ Exception -> 0x023f }
            throw r0     // Catch:{ Exception -> 0x023f }
        L_0x01b3:
            java.util.Map<java.lang.String, java.util.List<ka.c>> r3 = r1.f26449u     // Catch:{ Exception -> 0x023f }
            java.util.Set r3 = r3.entrySet()     // Catch:{ Exception -> 0x023f }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ Exception -> 0x023f }
        L_0x01bd:
            boolean r4 = r3.hasNext()     // Catch:{ Exception -> 0x023f }
            if (r4 == 0) goto L_0x01df
            java.lang.Object r4 = r3.next()     // Catch:{ Exception -> 0x023f }
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch:{ Exception -> 0x023f }
            java.lang.Object r4 = r4.getValue()     // Catch:{ Exception -> 0x023f }
            java.util.List r4 = (java.util.List) r4     // Catch:{ Exception -> 0x023f }
            int r5 = r4.size()     // Catch:{ Exception -> 0x023f }
            r6 = 1
            if (r5 <= r6) goto L_0x01bd
            ka.e$a r5 = new ka.e$a     // Catch:{ Exception -> 0x023f }
            r5.<init>()     // Catch:{ Exception -> 0x023f }
            kotlin.collections.v.y(r4, r5)     // Catch:{ Exception -> 0x023f }
            goto L_0x01bd
        L_0x01df:
            java.lang.String r3 = r1.f26430b     // Catch:{ Exception -> 0x023f }
            boolean r3 = r2.has(r3)     // Catch:{ Exception -> 0x023f }
            if (r3 == 0) goto L_0x01ef
            java.lang.String r3 = r1.f26430b     // Catch:{ Exception -> 0x023f }
            java.lang.String r3 = r2.getString(r3)     // Catch:{ Exception -> 0x023f }
            r1.f26447s = r3     // Catch:{ Exception -> 0x023f }
        L_0x01ef:
            java.lang.String r3 = r1.f26431c     // Catch:{ Exception -> 0x023f }
            boolean r3 = r2.has(r3)     // Catch:{ Exception -> 0x023f }
            if (r3 == 0) goto L_0x01ff
            java.lang.String r3 = r1.f26431c     // Catch:{ Exception -> 0x023f }
            java.lang.String r2 = r2.getString(r3)     // Catch:{ Exception -> 0x023f }
            r1.f26446r = r2     // Catch:{ Exception -> 0x023f }
        L_0x01ff:
            java.lang.String r2 = r1.f26446r     // Catch:{ Exception -> 0x023f }
            java.lang.String r3 = "sun"
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r2, r3)     // Catch:{ Exception -> 0x023f }
            if (r2 == 0) goto L_0x0210
            la.a r2 = la.a.f26490b     // Catch:{ Exception -> 0x023f }
            r3 = 0
            r2.l(r3)     // Catch:{ Exception -> 0x023f }
            goto L_0x0216
        L_0x0210:
            la.a r2 = la.a.f26490b     // Catch:{ Exception -> 0x023f }
            r3 = 1
            r2.l(r3)     // Catch:{ Exception -> 0x023f }
        L_0x0216:
            ja.b r2 = ja.b.f26250b     // Catch:{ Exception -> 0x023f }
            java.lang.String r3 = r1.f26429a     // Catch:{ Exception -> 0x023f }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x023f }
            r4.<init>()     // Catch:{ Exception -> 0x023f }
            java.lang.String r5 = "First day of week is "
            r4.append(r5)     // Catch:{ Exception -> 0x023f }
            java.lang.String r5 = r1.f26446r     // Catch:{ Exception -> 0x023f }
            r4.append(r5)     // Catch:{ Exception -> 0x023f }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x023f }
            r2.d(r3, r4)     // Catch:{ Exception -> 0x023f }
            long r2 = r1.f26441m     // Catch:{ Exception -> 0x023f }
            long r4 = r1.f26442n     // Catch:{ Exception -> 0x023f }
            r1.l(r2, r4)     // Catch:{ Exception -> 0x023f }
            java.util.Calendar r2 = r1.f26443o     // Catch:{ Exception -> 0x023f }
            java.util.Calendar r3 = r1.f26444p     // Catch:{ Exception -> 0x023f }
            r1.m(r0, r2, r3)     // Catch:{ Exception -> 0x023f }
            return
        L_0x023f:
            r0 = move-exception
            ja.b r2 = ja.b.f26250b
            java.lang.String r3 = r1.f26429a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "LPAppointmentInfo(): Failed to parse appointment data. "
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            r2.c(r3, r4)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ka.e.<init>(android.content.Context, org.json.JSONObject, ga.b):void");
    }

    private e(Parcel parcel) {
        this.f26429a = "LPAppointmentInfo";
        this.f26430b = "title";
        this.f26431c = "firstDayOfTheWeek";
        this.f26432d = "slots";
        this.f26433e = SessionDescription.ATTR_TYPE;
        this.f26434f = TtmlNode.ATTR_ID;
        this.f26435g = TtmlNode.START;
        this.f26436h = TtmlNode.END;
        this.f26437i = OTUXParamsKeys.OT_UX_DESCRIPTION;
        this.f26438j = "imageUrl";
        this.f26439k = -1;
        this.f26440l = new HashSet();
        this.f26441m = -1;
        this.f26442n = -1;
        this.f26446r = "mon";
        String str = "";
        this.f26447s = str;
        this.f26449u = new LinkedHashMap();
        this.f26451w = new ArrayList<>();
        this.f26452x = true;
        this.f26453y = true;
        String readString = parcel.readString();
        this.f26447s = readString == null ? str : readString;
        String readString2 = parcel.readString();
        this.f26446r = readString2 != null ? readString2 : str;
        parcel.readList(new ArrayList(), f.class.getClassLoader());
        this.f26449u = a(parcel);
    }
}
