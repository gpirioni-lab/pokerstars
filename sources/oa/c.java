package oa;

import android.graphics.Typeface;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001:\u0001\fR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8gX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8gX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0013\u001a\u00020\b8gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u0014\u0010\u0015\u001a\u00020\b8gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\nR\u0014\u0010\u0017\u001a\u00020\b8gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\nR\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u001c\u0010!\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010 R\u001c\u0010'\u001a\u00020\"8&@&X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010-\u001a\u00020(8&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u00100\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b.\u0010\n\"\u0004\b/\u0010 ¨\u00061"}, d2 = {"Loa/c;", "", "Landroid/graphics/Typeface;", "getFonts", "()Landroid/graphics/Typeface;", "c", "(Landroid/graphics/Typeface;)V", "fonts", "", "o", "()I", "weekColor", "a", "rangeStripColor", "f", "selectedDateCircleColor", "q", "selectedDateColor", "r", "defaultDateColor", "m", "disableDateColor", "g", "rangeDateColor", "", "p", "()F", "textSizeWeek", "l", "textSizeDate", "i", "n", "(I)V", "weekOffset", "", "e", "()Z", "b", "(Z)V", "isEditable", "Loa/c$a;", "j", "()Loa/c$a;", "h", "(Loa/c$a;)V", "dateSelectionMode", "k", "d", "fixedDaysSelectionNumber", "datepicker_release"}, k = 1, mv = {1, 4, 0})
public interface c {

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Loa/c$a;", "", "<init>", "(Ljava/lang/String;I)V", "FREE_RANGE", "SINGLE", "FIXED_RANGE", "datepicker_release"}, k = 1, mv = {1, 4, 0})
    public enum a {
        FREE_RANGE,
        SINGLE,
        FIXED_RANGE
    }

    int a();

    void b(boolean z10);

    void c(Typeface typeface);

    void d(int i10);

    boolean e();

    int f();

    int g();

    Typeface getFonts();

    void h(@NotNull a aVar);

    int i();

    @NotNull
    a j();

    int k();

    float l();

    int m();

    void n(int i10);

    int o();

    float p();

    int q();

    int r();
}
