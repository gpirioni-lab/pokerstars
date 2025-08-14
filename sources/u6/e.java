package u6;

public class e extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    i f15611a;

    /* renamed from: b  reason: collision with root package name */
    g f15612b;

    public e(String str, i iVar, g gVar) {
        super(str);
        this.f15611a = iVar;
        this.f15612b = gVar;
    }

    public String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        if (this.f15611a != null) {
            sb2.append('[');
            sb2.append(this.f15611a);
            sb2.append(" Operation] ");
        }
        sb2.append(getMessage());
        if (this.f15612b != null) {
            sb2.append(" at ");
            if (this.f15612b.d()) {
                obj = "root";
            } else {
                obj = this.f15612b;
            }
            sb2.append(obj);
        }
        return sb2.toString();
    }
}
