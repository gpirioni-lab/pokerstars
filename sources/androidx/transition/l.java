package androidx.transition;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class l {

    /* renamed from: a  reason: collision with root package name */
    private ViewGroup f6972a;

    /* renamed from: b  reason: collision with root package name */
    private Runnable f6973b;

    @Nullable
    public static l b(@NonNull ViewGroup viewGroup) {
        return (l) viewGroup.getTag(j.f6969b);
    }

    static void c(@NonNull ViewGroup viewGroup, @Nullable l lVar) {
        viewGroup.setTag(j.f6969b, lVar);
    }

    public void a() {
        Runnable runnable;
        if (b(this.f6972a) == this && (runnable = this.f6973b) != null) {
            runnable.run();
        }
    }
}
