package q9;

import android.text.util.Linkify;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s9.d;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u000b"}, d2 = {"Lq9/b;", "Landroid/text/util/Linkify$MatchFilter;", "", "s", "", "start", "end", "", "acceptMatch", "<init>", "()V", "ui_release"}, k = 1, mv = {1, 6, 0})
public final class b implements Linkify.MatchFilter {
    public boolean acceptMatch(@NotNull CharSequence charSequence, int i10, int i11) {
        return d.b(charSequence, i10 - 1) && d.b(charSequence, i11);
    }
}
