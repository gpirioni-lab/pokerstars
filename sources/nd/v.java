package nd;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import cf.o;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.pokerstars.mf.w1;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ze.i;

public class v extends RecyclerView.h<o> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Fragment f27439f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final ArrayList<a> f27440g = new ArrayList<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public JsonArray f27441h = new JsonArray(0);

    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f27442a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f27443b;

        public a(@NotNull String str, @NotNull String str2) {
            this.f27442a = str;
            this.f27443b = str2;
        }

        @NotNull
        public final String a() {
            return this.f27443b;
        }

        @NotNull
        public final String b() {
            return this.f27442a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f27442a, aVar.f27442a) && Intrinsics.a(this.f27443b, aVar.f27443b);
        }

        public int hashCode() {
            return (this.f27442a.hashCode() * 31) + this.f27443b.hashCode();
        }

        @NotNull
        public String toString() {
            String str = this.f27442a;
            String str2 = this.f27443b;
            return "Type(uuid=" + str + ", style=" + str2 + ")";
        }
    }

    public static final class b extends h.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v f27444a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JsonArray f27445b;

        b(v vVar, JsonArray jsonArray) {
            this.f27444a = vVar;
            this.f27445b = jsonArray;
        }

        public boolean areContentsTheSame(int i10, int i11) {
            JsonElement jsonElement = this.f27444a.f27441h.get(i10);
            JsonElement jsonElement2 = this.f27445b.get(i11);
            if (Intrinsics.a(w1.z(jsonElement2, "uuid"), "tournament-buyin-widget") || !Intrinsics.a(jsonElement, jsonElement2)) {
                return false;
            }
            return true;
        }

        public boolean areItemsTheSame(int i10, int i11) {
            return areContentsTheSame(i10, i11);
        }

        public int getNewListSize() {
            return this.f27445b.size();
        }

        public int getOldListSize() {
            return this.f27444a.f27441h.size();
        }
    }

    public v(@NotNull Fragment fragment) {
        this.f27439f = fragment;
    }

    /* renamed from: F */
    public void onBindViewHolder(@NotNull o oVar, int i10) {
        oVar.m(w1.L(this.f27441h.get(i10)), i10);
    }

    @NotNull
    /* renamed from: G */
    public o onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        a aVar = this.f27440g.get(i10);
        return i.f40865a.d(aVar.b(), aVar.a(), viewGroup, this.f27439f);
    }

    public final void H(@NotNull JsonArray jsonArray) {
        h.b(new b(this, jsonArray)).c(this);
        this.f27441h = jsonArray;
    }

    public int getItemCount() {
        return this.f27441h.size();
    }

    public int getItemViewType(int i10) {
        JsonElement jsonElement = this.f27441h.get(i10);
        String z10 = w1.z(jsonElement, "uuid");
        String str = "";
        if (z10 == null) {
            z10 = str;
        }
        String z11 = w1.z(jsonElement, TtmlNode.TAG_STYLE);
        if (z11 != null) {
            str = z11;
        }
        a aVar = new a(z10, str);
        if (!this.f27440g.contains(aVar)) {
            this.f27440g.add(aVar);
        }
        return this.f27440g.indexOf(aVar);
    }
}
