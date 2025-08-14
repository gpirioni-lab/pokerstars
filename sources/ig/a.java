package ig;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import qg.x;
import tg.b;

public abstract class a implements f {

    /* renamed from: a  reason: collision with root package name */
    public final List<b> f38734a = new LinkedList();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public Long f38735b;

    @Nullable
    public Long a() {
        return this.f38735b;
    }

    public void b(@NonNull x xVar) {
    }

    @NonNull
    public List<b> c() {
        return new ArrayList(this.f38734a);
    }

    public void d(@NonNull x xVar) {
    }

    @NonNull
    public a f(@Nullable List<b> list) {
        if (list != null) {
            this.f38734a.addAll(list);
        }
        return this;
    }

    @NonNull
    public a g(@Nullable Long l10) {
        this.f38735b = l10;
        return this;
    }
}
