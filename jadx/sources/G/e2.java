package G;

/* JADX INFO: loaded from: classes.dex */
public final class e2 implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5816a;

    public e2(Object obj) {
        this.f5816a = obj;
    }

    @Override // G.h2
    public Object a(R0 r10) {
        return this.f5816a;
    }

    public final Object b() {
        return this.f5816a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e2) && p026bb.n.c(this.f5816a, ((e2) obj).f5816a);
    }

    public int hashCode() {
        Object obj = this.f5816a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "StaticValueHolder(value=" + this.f5816a + ')';
    }
}
