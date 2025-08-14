package d4;

import android.os.Parcel;
import android.os.Parcelable;
import g4.g;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u0001\u0001\u0006¨\u0006\u0007"}, d2 = {"Ld4/l;", "Landroid/os/Parcelable;", "<init>", "()V", "a", "b", "Ld4/l$b;", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public abstract class l implements Parcelable {

    /* renamed from: a  reason: collision with root package name */
    public static final a f10902a = new a((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ld4/l$a;", "", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001b\u0012\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020!¢\u0006\u0004\b'\u0010(J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010 \u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR#\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Ld4/l$b;", "Ld4/l;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "b", "Ljava/lang/String;", "getBase", "()Ljava/lang/String;", "base", "", "c", "Ljava/util/List;", "getTransformations", "()Ljava/util/List;", "transformations", "Lg4/g;", "d", "Lg4/g;", "a", "()Lg4/g;", "size", "", "e", "Ljava/util/Map;", "getParameters", "()Ljava/util/Map;", "parameters", "<init>", "(Ljava/lang/String;Ljava/util/List;Lg4/g;Ljava/util/Map;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class b extends l {
        public static final Parcelable.Creator CREATOR = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f10903b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final List<String> f10904c;

        /* renamed from: d  reason: collision with root package name */
        private final g f10905d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final Map<String, String> f10906e;

        @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
        public static class a implements Parcelable.Creator {
            @NotNull
            public final Object createFromParcel(@NotNull Parcel parcel) {
                String readString = parcel.readString();
                ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                g gVar = (g) parcel.readParcelable(b.class.getClassLoader());
                int readInt = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(readInt);
                while (readInt != 0) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                    readInt--;
                }
                return new b(readString, createStringArrayList, gVar, linkedHashMap);
            }

            @NotNull
            public final Object[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(@NotNull String str, @NotNull List<String> list, g gVar, @NotNull Map<String, String> map) {
            super((DefaultConstructorMarker) null);
            this.f10903b = str;
            this.f10904c = list;
            this.f10905d = gVar;
            this.f10906e = map;
        }

        public final g a() {
            return this.f10905d;
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f10903b, bVar.f10903b) && Intrinsics.a(this.f10904c, bVar.f10904c) && Intrinsics.a(this.f10905d, bVar.f10905d) && Intrinsics.a(this.f10906e, bVar.f10906e);
        }

        public int hashCode() {
            String str = this.f10903b;
            int i10 = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            List<String> list = this.f10904c;
            int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
            g gVar = this.f10905d;
            int hashCode3 = (hashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            Map<String, String> map = this.f10906e;
            if (map != null) {
                i10 = map.hashCode();
            }
            return hashCode3 + i10;
        }

        @NotNull
        public String toString() {
            return "Complex(base=" + this.f10903b + ", transformations=" + this.f10904c + ", size=" + this.f10905d + ", parameters=" + this.f10906e + ")";
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.f10903b);
            parcel.writeStringList(this.f10904c);
            parcel.writeParcelable(this.f10905d, i10);
            Map<String, String> map = this.f10906e;
            parcel.writeInt(map.size());
            for (Map.Entry<String, String> next : map.entrySet()) {
                parcel.writeString(next.getKey());
                parcel.writeString(next.getValue());
            }
        }
    }

    private l() {
    }

    public /* synthetic */ l(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
