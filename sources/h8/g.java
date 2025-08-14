package h8;

import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import r7.a;
import u7.c;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u001e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J&\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J.\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004R\u001a\u0010\u0014\u001a\u00020\u00068\u0006XD¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u00068\u0006XD¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0019"}, d2 = {"Lh8/g;", "", "", "dateInSecond", "Ljava/util/Locale;", "locale", "", "d", "dateFormat", "c", "startInSecond", "endInSecond", "b", "startTime", "endTime", "timeFormat", "a", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "getDEFAULT_DATE_FORMAT_SINGLE", "DEFAULT_DATE_FORMAT_SINGLE", "<init>", "()V", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final g f18521a = new g();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f18522b = "MessagingUI.StringUtils";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f18523c = "MMMM dd, yyyy";

    private g() {
    }

    @NotNull
    public final String a(long j10, long j11, @NotNull String str, @NotNull String str2, @NotNull Locale locale) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(new SimpleDateFormat(str, locale).format(new Date(j10)));
        sb2.append("\n");
        sb2.append(new SimpleDateFormat(str2, locale).format(new Date(j10)));
        if (j11 > 0) {
            sb2.append(" - ");
            sb2.append(new SimpleDateFormat(str2, locale).format(new Date(j11)));
        }
        return sb2.toString();
    }

    @NotNull
    public final String b(long j10, long j11, @NotNull String str, @NotNull Locale locale) {
        s0 s0Var = s0.f39155a;
        return String.format("%1$s - %2$s", Arrays.copyOf(new Object[]{c(j10, str, locale), c(j11, str, locale)}, 2));
    }

    @NotNull
    public final String c(long j10, @NotNull String str, @NotNull Locale locale) {
        SimpleDateFormat simpleDateFormat;
        if (TextUtils.isEmpty(str)) {
            return d(j10, locale);
        }
        Date date = new Date(j10 * 1000);
        try {
            simpleDateFormat = new SimpleDateFormat(str, locale);
        } catch (Exception e10) {
            c.f17176a.e(f18522b, a.ERR_00000160, String.valueOf(e10.getMessage()), e10);
            simpleDateFormat = new SimpleDateFormat(f18523c, locale);
        }
        return simpleDateFormat.format(date);
    }

    @NotNull
    public final String d(long j10, @NotNull Locale locale) {
        return new SimpleDateFormat(f18523c, locale).format(new Date(j10 * 1000));
    }
}
