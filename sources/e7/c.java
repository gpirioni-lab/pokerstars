package e7;

import a7.b;
import java.util.ArrayList;
import jb.l;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import sa.j0;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00040\u0001:\u0001\u0005B\u000f\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H\u0016R&\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Le7/c;", "Ld7/a;", "Ljava/util/ArrayList;", "Le7/a;", "Lkotlin/collections/ArrayList;", "a", "b", "Ljava/util/ArrayList;", "changes", "Lorg/json/JSONObject;", "json", "<init>", "(Lorg/json/JSONObject;)V", "c", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class c extends d7.a<ArrayList<a>> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f18403c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private ArrayList<a> f18404b;

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\r"}, d2 = {"Le7/c$a;", "", "", "b", "Lsa/j0;", "messaging", "Ljb/l;", "a", "MESSAGING_EVENT_NOTIFICATION_TYPE", "Ljava/lang/String;", "TAG", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final l a(@NotNull j0 j0Var) {
            return new l(j0Var);
        }

        @NotNull
        public final String b() {
            return "ms.MessagingEventNotification";
        }
    }

    public c(@NotNull JSONObject jSONObject) {
        super(jSONObject);
        JSONArray jSONArray = jSONObject.getJSONObject("body").getJSONArray("changes");
        this.f18404b = new ArrayList<>(jSONArray.length());
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            try {
                this.f18404b.add(new a(jSONArray.getJSONObject(i10)));
            } catch (b e10) {
                u7.c.f17176a.q("MessagingEventNotification", "Bad message : ", e10);
            }
        }
    }

    @NotNull
    public ArrayList<a> a() {
        return this.f18404b;
    }
}
