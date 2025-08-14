package u6;

import com.fasterxml.jackson.databind.JsonNode;

public class h extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final g f15622a;

    /* renamed from: b  reason: collision with root package name */
    private final JsonNode f15623b;

    public h(String str, g gVar, JsonNode jsonNode) {
        super(str);
        this.f15622a = gVar;
        this.f15623b = jsonNode;
    }

    public g a() {
        return this.f15622a;
    }
}
