package s9;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.liveperson.infra.i;
import com.liveperson.infra.s;
import com.liveperson.infra.v;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import m7.b;
import u7.c;

public class g0 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f27880a = b.b(s.f10786a);

    /* renamed from: b  reason: collision with root package name */
    private Pattern f27881b = null;

    /* renamed from: c  reason: collision with root package name */
    private final String f27882c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f27883d = b.b(s.enable_real_time_masking);

    /* renamed from: e  reason: collision with root package name */
    private Pattern f27884e = null;

    /* renamed from: f  reason: collision with root package name */
    private final String f27885f;

    /* renamed from: g  reason: collision with root package name */
    private final String f27886g;

    /* renamed from: h  reason: collision with root package name */
    private final String f27887h;

    public g0(boolean z10, String str, String str2) {
        if (z10) {
            this.f27880a = false;
        }
        String h10 = b.h(v.client_only_masking_regex);
        if (!TextUtils.isEmpty(h10)) {
            try {
                this.f27881b = Pattern.compile(h10);
            } catch (PatternSyntaxException e10) {
                c.f17176a.q("MessageValidator", "Client only masking regex is invalid. aborting.", e10);
                this.f27881b = null;
            }
        }
        String h11 = b.h(v.real_time_masking_regex);
        if (!TextUtils.isEmpty(h11)) {
            try {
                this.f27884e = Pattern.compile(h11);
            } catch (PatternSyntaxException e11) {
                c.f17176a.q("MessageValidator", "Real time masking regex is invalid. aborting.", e11);
                this.f27884e = null;
            }
        }
        Context applicationContext = i.instance.getApplicationContext();
        this.f27882c = applicationContext.getString(v.client_only_mask_character);
        this.f27885f = applicationContext.getString(v.real_time_mask_character);
        this.f27887h = str;
        this.f27886g = str2;
    }

    @NonNull
    private f0 a(String str) {
        return new f0(str, str, false, (String) null);
    }

    private f0 b(String str) {
        Pattern pattern;
        if (!this.f27880a || (pattern = this.f27881b) == null || this.f27882c == null) {
            return null;
        }
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        int end = matcher.end();
        StringBuilder sb2 = new StringBuilder();
        for (int start = matcher.start(); start < end; start++) {
            sb2.append(this.f27882c);
        }
        return new f0(matcher.replaceAll(sb2.toString()), str, true, this.f27886g);
    }

    private f0 d(String str) {
        Pattern pattern;
        if (!(!this.f27883d || (pattern = this.f27884e) == null || this.f27885f == null)) {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find()) {
                int end = matcher.end();
                StringBuilder sb2 = new StringBuilder();
                for (int start = matcher.start(); start < end; start++) {
                    sb2.append(this.f27885f);
                }
                String replaceAll = matcher.replaceAll(sb2.toString());
                return new f0(replaceAll, replaceAll, true, this.f27887h);
            }
        }
        return null;
    }

    public f0 c(String str, boolean z10) {
        if ((this.f27880a || this.f27883d) && z10) {
            f0 d10 = d(str);
            if (d10 == null) {
                d10 = b(str);
            }
            if (d10 != null) {
                return d10;
            }
        }
        return a(str);
    }
}
