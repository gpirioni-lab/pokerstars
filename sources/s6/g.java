package s6;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import java.util.Collection;
import java.util.Iterator;

public abstract class g extends f {

    /* renamed from: e  reason: collision with root package name */
    protected final Class<?> f14919e;

    /* renamed from: f  reason: collision with root package name */
    protected final String f14920f;

    /* renamed from: g  reason: collision with root package name */
    protected final Collection<Object> f14921g;

    /* renamed from: h  reason: collision with root package name */
    protected transient String f14922h;

    protected g(JsonParser jsonParser, String str, JsonLocation jsonLocation, Class<?> cls, String str2, Collection<Object> collection) {
        super(jsonParser, str, jsonLocation);
        this.f14919e = cls;
        this.f14920f = str2;
        this.f14921g = collection;
    }

    public String b() {
        String str = this.f14922h;
        if (str != null || this.f14921g == null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(100);
        int size = this.f14921g.size();
        if (size != 1) {
            sb2.append(" (");
            sb2.append(size);
            sb2.append(" known properties: ");
            Iterator<Object> it = this.f14921g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                sb2.append('\"');
                sb2.append(String.valueOf(it.next()));
                sb2.append('\"');
                if (sb2.length() > 1000) {
                    sb2.append(" [truncated]");
                    break;
                } else if (it.hasNext()) {
                    sb2.append(", ");
                }
            }
        } else {
            sb2.append(" (one known property: \"");
            sb2.append(String.valueOf(this.f14921g.iterator().next()));
            sb2.append('\"');
        }
        sb2.append("])");
        String sb3 = sb2.toString();
        this.f14922h = sb3;
        return sb3;
    }
}
