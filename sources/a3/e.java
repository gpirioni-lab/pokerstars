package a3;

import android.annotation.SuppressLint;
import androidx.annotation.VisibleForTesting;
import androidx.room.n;
import c3.j;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0005\t\u000e\u0013\u0017\u001bBC\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00118\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014¨\u0006\u001c"}, d2 = {"La3/e;", "", "other", "", "equals", "", "hashCode", "", "toString", "a", "Ljava/lang/String;", "name", "", "La3/e$a;", "b", "Ljava/util/Map;", "columns", "", "La3/e$c;", "c", "Ljava/util/Set;", "foreignKeys", "La3/e$e;", "d", "indices", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V", "e", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final b f262e = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f263a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Map<String, a> f264b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Set<c> f265c;

    /* renamed from: d  reason: collision with root package name */
    public final Set<C0006e> f266d;

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0005B9\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u001a\u0010\u001b\u001a\u00020\u00048\u0006X\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u0012\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, d2 = {"La3/e$a;", "", "", "type", "", "a", "other", "", "equals", "hashCode", "toString", "Ljava/lang/String;", "name", "b", "c", "Z", "notNull", "d", "I", "primaryKeyPosition", "e", "defaultValue", "f", "createdFrom", "g", "getAffinity$annotations", "()V", "affinity", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V", "h", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        public static final C0005a f267h = new C0005a((DefaultConstructorMarker) null);
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final String f268a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public final String f269b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f270c;

        /* renamed from: d  reason: collision with root package name */
        public final int f271d;

        /* renamed from: e  reason: collision with root package name */
        public final String f272e;

        /* renamed from: f  reason: collision with root package name */
        public final int f273f;

        /* renamed from: g  reason: collision with root package name */
        public final int f274g;

        @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\n"}, d2 = {"La3/e$a$a;", "", "", "current", "", "a", "other", "b", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: a3.e$a$a  reason: collision with other inner class name */
        public static final class C0005a {
            private C0005a() {
            }

            public /* synthetic */ C0005a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final boolean a(String str) {
                boolean z10;
                if (str.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    return false;
                }
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                while (i10 < str.length()) {
                    char charAt = str.charAt(i10);
                    int i13 = i12 + 1;
                    if (i12 == 0 && charAt != '(') {
                        return false;
                    }
                    if (charAt == '(') {
                        i11++;
                    } else if (charAt == ')' && i11 - 1 == 0 && i12 != str.length() - 1) {
                        return false;
                    }
                    i10++;
                    i12 = i13;
                }
                if (i11 == 0) {
                    return true;
                }
                return false;
            }

            @VisibleForTesting
            @SuppressLint({"SyntheticAccessor"})
            public final boolean b(@NotNull String str, String str2) {
                if (Intrinsics.a(str, str2)) {
                    return true;
                }
                if (a(str)) {
                    return Intrinsics.a(s.n1(str.substring(1, str.length() - 1)).toString(), str2);
                }
                return false;
            }
        }

        public a(@NotNull String str, @NotNull String str2, boolean z10, int i10, String str3, int i11) {
            this.f268a = str;
            this.f269b = str2;
            this.f270c = z10;
            this.f271d = i10;
            this.f272e = str3;
            this.f273f = i11;
            this.f274g = a(str2);
        }

        private final int a(String str) {
            if (str == null) {
                return 5;
            }
            String upperCase = str.toUpperCase(Locale.US);
            if (s.W(upperCase, "INT", false, 2, (Object) null)) {
                return 3;
            }
            if (s.W(upperCase, "CHAR", false, 2, (Object) null) || s.W(upperCase, "CLOB", false, 2, (Object) null) || s.W(upperCase, "TEXT", false, 2, (Object) null)) {
                return 2;
            }
            if (s.W(upperCase, "BLOB", false, 2, (Object) null)) {
                return 5;
            }
            if (s.W(upperCase, "REAL", false, 2, (Object) null) || s.W(upperCase, "FLOA", false, 2, (Object) null) || s.W(upperCase, "DOUB", false, 2, (Object) null)) {
                return 4;
            }
            return 1;
        }

        public boolean equals(Object obj) {
            String str;
            boolean z10;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a) || this.f271d != ((a) obj).f271d) {
                return false;
            }
            a aVar = (a) obj;
            if (!Intrinsics.a(this.f268a, aVar.f268a) || this.f270c != aVar.f270c) {
                return false;
            }
            if (this.f273f == 1 && aVar.f273f == 2 && (str3 = this.f272e) != null && !f267h.b(str3, aVar.f272e)) {
                return false;
            }
            if (this.f273f == 2 && aVar.f273f == 1 && (str2 = aVar.f272e) != null && !f267h.b(str2, this.f272e)) {
                return false;
            }
            int i10 = this.f273f;
            if (i10 != 0 && i10 == aVar.f273f) {
                if ((str = this.f272e) == null ? aVar.f272e == null : f267h.b(str, aVar.f272e)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    return false;
                }
            }
            if (this.f274g == aVar.f274g) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i10;
            int hashCode = ((this.f268a.hashCode() * 31) + this.f274g) * 31;
            if (this.f270c) {
                i10 = 1231;
            } else {
                i10 = 1237;
            }
            return ((hashCode + i10) * 31) + this.f271d;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Column{name='");
            sb2.append(this.f268a);
            sb2.append("', type='");
            sb2.append(this.f269b);
            sb2.append("', affinity='");
            sb2.append(this.f274g);
            sb2.append("', notNull=");
            sb2.append(this.f270c);
            sb2.append(", primaryKeyPosition=");
            sb2.append(this.f271d);
            sb2.append(", defaultValue='");
            String str = this.f272e;
            if (str == null) {
                str = AdError.UNDEFINED_DOMAIN;
            }
            sb2.append(str);
            sb2.append("'}");
            return sb2.toString();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\u000f"}, d2 = {"La3/e$b;", "", "Lc3/j;", "database", "", "tableName", "La3/e;", "a", "", "CREATED_FROM_DATABASE", "I", "CREATED_FROM_ENTITY", "CREATED_FROM_UNKNOWN", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e a(@NotNull j jVar, @NotNull String str) {
            return f.f(jVar, str);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0018"}, d2 = {"La3/e$c;", "", "other", "", "equals", "", "hashCode", "", "toString", "a", "Ljava/lang/String;", "referenceTable", "b", "onDelete", "c", "onUpdate", "", "d", "Ljava/util/List;", "columnNames", "e", "referenceColumnNames", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final String f275a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public final String f276b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public final String f277c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public final List<String> f278d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public final List<String> f279e;

        public c(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<String> list, @NotNull List<String> list2) {
            this.f275a = str;
            this.f276b = str2;
            this.f277c = str3;
            this.f278d = list;
            this.f279e = list2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.a(this.f275a, cVar.f275a) && Intrinsics.a(this.f276b, cVar.f276b) && Intrinsics.a(this.f277c, cVar.f277c) && Intrinsics.a(this.f278d, cVar.f278d)) {
                return Intrinsics.a(this.f279e, cVar.f279e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.f275a.hashCode() * 31) + this.f276b.hashCode()) * 31) + this.f277c.hashCode()) * 31) + this.f278d.hashCode()) * 31) + this.f279e.hashCode();
        }

        @NotNull
        public String toString() {
            return "ForeignKey{referenceTable='" + this.f275a + "', onDelete='" + this.f276b + " +', onUpdate='" + this.f277c + "', columnNames=" + this.f278d + ", referenceColumnNames=" + this.f279e + '}';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H\u0002R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\n\u0010\u0007R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0015"}, d2 = {"La3/e$d;", "", "other", "", "a", "I", "d", "()I", "id", "b", "getSequence", "sequence", "", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "from", "g", "to", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements Comparable<d> {

        /* renamed from: a  reason: collision with root package name */
        private final int f280a;

        /* renamed from: b  reason: collision with root package name */
        private final int f281b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final String f282c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final String f283d;

        public d(int i10, int i11, @NotNull String str, @NotNull String str2) {
            this.f280a = i10;
            this.f281b = i11;
            this.f282c = str;
            this.f283d = str2;
        }

        /* renamed from: a */
        public int compareTo(@NotNull d dVar) {
            int i10 = this.f280a - dVar.f280a;
            if (i10 == 0) {
                return this.f281b - dVar.f281b;
            }
            return i10;
        }

        @NotNull
        public final String c() {
            return this.f282c;
        }

        public final int d() {
            return this.f280a;
        }

        @NotNull
        public final String g() {
            return this.f283d;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\t\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\tB3\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0018"}, d2 = {"La3/e$e;", "", "other", "", "equals", "", "hashCode", "", "toString", "a", "Ljava/lang/String;", "name", "b", "Z", "unique", "", "c", "Ljava/util/List;", "columns", "d", "orders", "<init>", "(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V", "e", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: a3.e$e  reason: collision with other inner class name */
    public static final class C0006e {
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final a f284e = new a((DefaultConstructorMarker) null);
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final String f285a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f286b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public final List<String> f287c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public List<String> f288d;

        @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"La3/e$e$a;", "", "", "DEFAULT_PREFIX", "Ljava/lang/String;", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: a3.e$e$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public C0006e(@NotNull String str, boolean z10, @NotNull List<String> list, @NotNull List<String> list2) {
            this.f285a = str;
            this.f286b = z10;
            this.f287c = list;
            this.f288d = list2;
            boolean isEmpty = list2.isEmpty();
            ArrayList arrayList = list2;
            if (isEmpty) {
                int size = list.size();
                ArrayList arrayList2 = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList2.add(n.ASC.name());
                }
                arrayList = arrayList2;
            }
            this.f288d = arrayList;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0006e)) {
                return false;
            }
            C0006e eVar = (C0006e) obj;
            if (this.f286b != eVar.f286b || !Intrinsics.a(this.f287c, eVar.f287c) || !Intrinsics.a(this.f288d, eVar.f288d)) {
                return false;
            }
            if (r.R(this.f285a, "index_", false, 2, (Object) null)) {
                return r.R(eVar.f285a, "index_", false, 2, (Object) null);
            }
            return Intrinsics.a(this.f285a, eVar.f285a);
        }

        public int hashCode() {
            int i10;
            if (r.R(this.f285a, "index_", false, 2, (Object) null)) {
                i10 = -1184239155;
            } else {
                i10 = this.f285a.hashCode();
            }
            return (((((i10 * 31) + (this.f286b ? 1 : 0)) * 31) + this.f287c.hashCode()) * 31) + this.f288d.hashCode();
        }

        @NotNull
        public String toString() {
            return "Index{name='" + this.f285a + "', unique=" + this.f286b + ", columns=" + this.f287c + ", orders=" + this.f288d + "'}";
        }
    }

    public e(@NotNull String str, @NotNull Map<String, a> map, @NotNull Set<c> set, Set<C0006e> set2) {
        this.f263a = str;
        this.f264b = map;
        this.f265c = set;
        this.f266d = set2;
    }

    @NotNull
    public static final e a(@NotNull j jVar, @NotNull String str) {
        return f262e.a(jVar, str);
    }

    public boolean equals(Object obj) {
        Set<C0006e> set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!Intrinsics.a(this.f263a, eVar.f263a) || !Intrinsics.a(this.f264b, eVar.f264b) || !Intrinsics.a(this.f265c, eVar.f265c)) {
            return false;
        }
        Set<C0006e> set2 = this.f266d;
        if (set2 == null || (set = eVar.f266d) == null) {
            return true;
        }
        return Intrinsics.a(set2, set);
    }

    public int hashCode() {
        return (((this.f263a.hashCode() * 31) + this.f264b.hashCode()) * 31) + this.f265c.hashCode();
    }

    @NotNull
    public String toString() {
        return "TableInfo{name='" + this.f263a + "', columns=" + this.f264b + ", foreignKeys=" + this.f265c + ", indices=" + this.f266d + '}';
    }
}
