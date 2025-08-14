package androidx.activity;

import androidx.lifecycle.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class n {

    public static final class a extends l {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Function1<l, Unit> f437d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(boolean z10, Function1<? super l, Unit> function1) {
            super(z10);
            this.f437d = function1;
        }

        public void b() {
            this.f437d.invoke(this);
        }
    }

    @NotNull
    public static final l a(@NotNull OnBackPressedDispatcher onBackPressedDispatcher, v vVar, boolean z10, @NotNull Function1<? super l, Unit> function1) {
        a aVar = new a(z10, function1);
        if (vVar != null) {
            onBackPressedDispatcher.c(vVar, aVar);
        } else {
            onBackPressedDispatcher.b(aVar);
        }
        return aVar;
    }

    public static /* synthetic */ l b(OnBackPressedDispatcher onBackPressedDispatcher, v vVar, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            vVar = null;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return a(onBackPressedDispatcher, vVar, z10, function1);
    }
}
