package zo;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class c {

    /* renamed from: d  reason: collision with root package name */
    private static final Pattern f47197d = Pattern.compile("([^:\\s]+)\\s*:\\s*([^:\\s]+)");

    /* renamed from: a  reason: collision with root package name */
    private final String f47198a;

    /* renamed from: b  reason: collision with root package name */
    private final List<b> f47199b;

    /* renamed from: c  reason: collision with root package name */
    private final String f47200c;

    public c(String str, List<b> list, String str2) {
        this.f47198a = str;
        this.f47199b = list;
        this.f47200c = str2;
    }

    public static c c(@Nullable String str) {
        String str2 = null;
        if (str == null || str.trim().isEmpty()) {
            return new c("UNKNOWN", (List<b>) null, str);
        }
        Scanner scanner = new Scanner(new StringReader(str));
        scanner.useDelimiter("\\n");
        String next = scanner.next();
        ArrayList arrayList = new ArrayList();
        while (true) {
            Pattern pattern = f47197d;
            if (!scanner.hasNext(pattern)) {
                break;
            }
            Matcher matcher = pattern.matcher(scanner.next());
            matcher.find();
            arrayList.add(new b(matcher.group(1), matcher.group(2)));
        }
        scanner.skip("\n\n");
        scanner.useDelimiter("\u0000");
        if (scanner.hasNext()) {
            str2 = scanner.next();
        }
        return new c(next, arrayList, str2);
    }

    @NonNull
    public String a(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f47198a);
        sb2.append(10);
        for (b next : this.f47199b) {
            sb2.append(next.a());
            sb2.append(':');
            sb2.append(next.b());
            sb2.append(10);
        }
        sb2.append(10);
        String str = this.f47200c;
        if (str != null) {
            sb2.append(str);
            if (z10) {
                sb2.append("\n\n");
            }
        }
        sb2.append("\u0000");
        return sb2.toString();
    }

    @Nullable
    public String b(String str) {
        List<b> list = this.f47199b;
        if (list == null) {
            return null;
        }
        for (b next : list) {
            if (next.a().equals(str)) {
                return next.b();
            }
        }
        return null;
    }

    public String d() {
        return this.f47200c;
    }

    public String e() {
        return this.f47198a;
    }

    public List<b> f() {
        return this.f47199b;
    }

    public String toString() {
        return "StompMessage{command='" + this.f47198a + '\'' + ", headers=" + this.f47199b + ", payload='" + this.f47200c + '\'' + '}';
    }
}
