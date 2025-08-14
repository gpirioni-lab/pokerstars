package u9;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba.c;
import ca.b;
import ea.e;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u001d"}, d2 = {"Lu9/a;", "", "Landroidx/constraintlayout/widget/ConstraintLayout;", "structuredContentContainer", "", "c", "Lorg/json/JSONObject;", "structuredContentData", "b", "jsonObject", "", "a", "(Lorg/json/JSONObject;)Ljava/lang/Boolean;", "Lba/c;", "structuredContentLog", "d", "Lu9/l;", "Lu9/l;", "structuredContentHandler", "Landroid/content/Context;", "context", "Lca/a;", "structuredContentActionClickListener", "Lca/b;", "quickRepliesActionClickListener", "Lea/e;", "structuredContentContainerOperations", "<init>", "(Landroid/content/Context;Lca/a;Lca/b;Lea/e;)V", "lp_structured_content_release"}, k = 1, mv = {1, 4, 0})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final l f28414a;

    public a(@NotNull Context context, ca.a aVar, b bVar, e eVar) {
        this.f28414a = new l(context, aVar, bVar, eVar);
    }

    public final Boolean a(JSONObject jSONObject) {
        return Boolean.valueOf(this.f28414a.c(jSONObject));
    }

    public final void b(JSONObject jSONObject) {
        this.f28414a.d(jSONObject);
    }

    public final void c(ConstraintLayout constraintLayout) {
        this.f28414a.e(constraintLayout);
    }

    public final void d(@NotNull c cVar) {
        this.f28414a.f(cVar);
    }
}
