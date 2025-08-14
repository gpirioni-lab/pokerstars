package ho;

class a {

    /* renamed from: a  reason: collision with root package name */
    private final StringBuilder f41829a = new StringBuilder();

    /* renamed from: b  reason: collision with root package name */
    private int f41830b = 0;

    public void a(CharSequence charSequence) {
        if (this.f41830b != 0) {
            this.f41829a.append(10);
        }
        this.f41829a.append(charSequence);
        this.f41830b++;
    }

    public String b() {
        return this.f41829a.toString();
    }
}
