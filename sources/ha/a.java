package ha;

import androidx.recyclerview.widget.h;
import ka.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lha/a;", "Landroidx/recyclerview/widget/h$f;", "Lka/c;", "oldItem", "newItem", "", "b", "a", "<init>", "()V", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
public final class a extends h.f<c> {
    /* renamed from: a */
    public boolean areContentsTheSame(@NotNull c cVar, @NotNull c cVar2) {
        return Intrinsics.a(cVar, cVar2);
    }

    /* renamed from: b */
    public boolean areItemsTheSame(@NotNull c cVar, @NotNull c cVar2) {
        return Intrinsics.a(cVar.c(), cVar2.c());
    }
}
