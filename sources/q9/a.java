package q9;

import android.text.util.Linkify;
import java.util.regex.Matcher;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\t"}, d2 = {"Lq9/a;", "Landroid/text/util/Linkify$TransformFilter;", "Ljava/util/regex/Matcher;", "match", "", "url", "transformUrl", "<init>", "()V", "ui_release"}, k = 1, mv = {1, 6, 0})
public final class a implements Linkify.TransformFilter {
    @NotNull
    public String transformUrl(@NotNull Matcher matcher, String str) {
        return matcher.group();
    }
}
