package q6;

import com.fasterxml.jackson.core.h;

public class b {

    /* renamed from: a  reason: collision with root package name */
    public Object f13968a;

    /* renamed from: b  reason: collision with root package name */
    public Class<?> f13969b;

    /* renamed from: c  reason: collision with root package name */
    public Object f13970c;

    /* renamed from: d  reason: collision with root package name */
    public String f13971d;

    /* renamed from: e  reason: collision with root package name */
    public a f13972e;

    /* renamed from: f  reason: collision with root package name */
    public h f13973f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f13974g;

    public enum a {
        WRAPPER_ARRAY,
        WRAPPER_OBJECT,
        METADATA_PROPERTY,
        PAYLOAD_PROPERTY,
        PARENT_PROPERTY;

        public boolean requiresObjectContext() {
            return this == METADATA_PROPERTY || this == PAYLOAD_PROPERTY;
        }
    }

    public b(Object obj, h hVar) {
        this(obj, hVar, (Object) null);
    }

    public b(Object obj, h hVar, Object obj2) {
        this.f13968a = obj;
        this.f13970c = obj2;
        this.f13973f = hVar;
    }
}
