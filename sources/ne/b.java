package ne;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import ne.a;
import org.jetbrains.annotations.NotNull;

public final class b implements a {
    @SerializedName("Id")
    @NotNull
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private String f27461a = "";
    @SerializedName("Type")
    @NotNull
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private String f27462b = "";
    @SerializedName("Text")
    @NotNull
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private final String f27463c = "";
    @SerializedName("Highlight")
    @NotNull
    @Expose

    /* renamed from: d  reason: collision with root package name */
    private final String f27464d = "";
    @SerializedName("Description")
    @NotNull
    @Expose

    /* renamed from: e  reason: collision with root package name */
    private final String f27465e = "";

    private b() {
    }

    @NotNull
    public String a() {
        return this.f27461a;
    }

    @NotNull
    public final String b() {
        return this.f27463c;
    }

    public boolean c() {
        return a.C0404a.a(this);
    }

    public boolean d() {
        return a.C0404a.b(this);
    }

    @NotNull
    public String getType() {
        return this.f27462b;
    }
}
