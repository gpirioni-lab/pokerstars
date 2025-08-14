package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@SuppressLint({"BanParcelableUsage"})
public final class e implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<e> CREATOR = new b();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final c f464e = new c((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final IntentSender f465a;

    /* renamed from: b  reason: collision with root package name */
    private final Intent f466b;

    /* renamed from: c  reason: collision with root package name */
    private final int f467c;

    /* renamed from: d  reason: collision with root package name */
    private final int f468d;

    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final IntentSender f469a;

        /* renamed from: b  reason: collision with root package name */
        private Intent f470b;

        /* renamed from: c  reason: collision with root package name */
        private int f471c;

        /* renamed from: d  reason: collision with root package name */
        private int f472d;

        public a(@NotNull IntentSender intentSender) {
            this.f469a = intentSender;
        }

        @NotNull
        public final e a() {
            return new e(this.f469a, this.f470b, this.f471c, this.f472d);
        }

        @NotNull
        public final a b(Intent intent) {
            this.f470b = intent;
            return this;
        }

        @NotNull
        public final a c(int i10, int i11) {
            this.f472d = i10;
            this.f471c = i11;
            return this;
        }
    }

    public static final class b implements Parcelable.Creator<e> {
        b() {
        }

        @NotNull
        /* renamed from: a */
        public e createFromParcel(@NotNull Parcel parcel) {
            return new e(parcel);
        }

        @NotNull
        /* renamed from: b */
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public e(@NotNull IntentSender intentSender, Intent intent, int i10, int i11) {
        this.f465a = intentSender;
        this.f466b = intent;
        this.f467c = i10;
        this.f468d = i11;
    }

    public final Intent a() {
        return this.f466b;
    }

    public final int b() {
        return this.f467c;
    }

    public final int c() {
        return this.f468d;
    }

    @NotNull
    public final IntentSender d() {
        return this.f465a;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeParcelable(this.f465a, i10);
        parcel.writeParcelable(this.f466b, i10);
        parcel.writeInt(this.f467c);
        parcel.writeInt(this.f468d);
    }

    public e(@NotNull Parcel parcel) {
        this((IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader()), (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
    }
}
