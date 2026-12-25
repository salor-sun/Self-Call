package W6;

/* JADX INFO: loaded from: classes2.dex */
final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f18213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f18214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f18215c;

    a(Integer num, Object obj, d dVar) {
        this.f18213a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f18214b = obj;
        if (dVar == null) {
            throw new NullPointerException("Null priority");
        }
        this.f18215c = dVar;
    }

    @Override // W6.c
    public Integer a() {
        return this.f18213a;
    }

    @Override // W6.c
    public Object b() {
        return this.f18214b;
    }

    @Override // W6.c
    public d c() {
        return this.f18215c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            Integer num = this.f18213a;
            if (num != null ? num.equals(cVar.a()) : cVar.a() == null) {
                if (this.f18214b.equals(cVar.b()) && this.f18215c.equals(cVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f18213a;
        return (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f18214b.hashCode()) * 1000003) ^ this.f18215c.hashCode();
    }

    public String toString() {
        return "Event{code=" + this.f18213a + ", payload=" + this.f18214b + ", priority=" + this.f18215c + "}";
    }
}
