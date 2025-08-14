package com.pokerstars.mf;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class m1 implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<m1> CREATOR = new a();
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final b f31356i = new b((DefaultConstructorMarker) null);

    /* renamed from: j  reason: collision with root package name */
    private static long f31357j;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private JsonObject f31358a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f31359b;

    /* renamed from: c  reason: collision with root package name */
    private int f31360c;

    /* renamed from: d  reason: collision with root package name */
    private JsonObject f31361d;

    /* renamed from: e  reason: collision with root package name */
    private JsonObject f31362e;

    /* renamed from: f  reason: collision with root package name */
    private long f31363f;

    /* renamed from: g  reason: collision with root package name */
    private a1 f31364g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f31365h;

    public static final class a implements Parcelable.Creator<m1> {
        a() {
        }

        /* renamed from: a */
        public m1 createFromParcel(@NotNull Parcel parcel) {
            return new m1(parcel, (DefaultConstructorMarker) null);
        }

        @NotNull
        /* renamed from: b */
        public m1[] newArray(int i10) {
            return new m1[i10];
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ m1(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    public m1(@NotNull JsonObject jsonObject, @NotNull String str, int i10, a1 a1Var) {
        this.f31363f = q();
        this.f31358a = jsonObject;
        this.f31359b = str;
        this.f31360c = i10;
        this.f31364g = a1Var;
    }

    public final a1 a() {
        return this.f31364g;
    }

    public final JsonObject b() {
        return this.f31362e;
    }

    @NotNull
    public final JsonObject c() {
        return this.f31358a;
    }

    public final String d() {
        return w1.z(this.f31358a, "ttRName");
    }

    public int describeContents() {
        return 0;
    }

    public final JsonObject e() {
        JsonElement jsonElement;
        JsonObject jsonObject = null;
        try {
            JsonObject jsonObject2 = this.f31361d;
            if (jsonObject2 != null) {
                jsonElement = jsonObject2.get("data");
            } else {
                jsonElement = null;
            }
            if (jsonElement == null) {
                jsonElement = new JsonObject();
            }
            JsonArray H = w1.H(jsonElement);
            if (H.size() > 0) {
                jsonObject = H.get(0).getAsJsonObject();
            }
        } catch (Throwable unused) {
        }
        if (jsonObject == null) {
            return this.f31361d;
        }
        return jsonObject;
    }

    public final boolean f() {
        return this.f31365h;
    }

    public final int g() {
        return this.f31360c;
    }

    @NotNull
    public final String h() {
        return this.f31359b;
    }

    public final int i() {
        int i10 = this.f31360c;
        if (i10 != 0) {
            return i10 != 1 ? 0 : 3;
        }
        return 0;
    }

    public final long j() {
        return this.f31363f;
    }

    public final void k(@NotNull JsonObject jsonObject) {
        this.f31362e = jsonObject;
    }

    public final void l(@NotNull JsonObject jsonObject) {
        this.f31358a = jsonObject;
    }

    public final void m(@NotNull JsonObject jsonObject) {
        this.f31361d = jsonObject;
    }

    public final void n(boolean z10) {
        this.f31365h = z10;
    }

    public final void o(int i10) {
        this.f31360c = i10;
    }

    public final void p(@NotNull String str) {
        this.f31359b = str;
    }

    public final long q() {
        long j10 = f31357j + 1;
        f31357j = j10;
        this.f31363f = j10;
        return j10;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(w1.L(this.f31358a).toString());
        parcel.writeString(p1.C(this.f31359b));
        parcel.writeInt(this.f31360c);
        parcel.writeString(w1.L(this.f31362e).toString());
        parcel.writeString(w1.L(this.f31361d).toString());
        parcel.writeLong(this.f31363f);
    }

    private m1(Parcel parcel) {
        this.f31363f = q();
        String readString = parcel.readString();
        String str = "";
        this.f31358a = w1.G(readString == null ? str : readString);
        String readString2 = parcel.readString();
        this.f31359b = readString2 == null ? str : readString2;
        this.f31360c = parcel.readInt();
        String readString3 = parcel.readString();
        this.f31362e = w1.G(readString3 == null ? str : readString3);
        String readString4 = parcel.readString();
        this.f31361d = w1.G(readString4 != null ? readString4 : str);
        this.f31363f = parcel.readLong();
    }
}
