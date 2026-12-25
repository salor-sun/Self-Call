package G;

/* JADX INFO: renamed from: G.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0803a0 implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0877z0 f5779a;

    public C0803a0(InterfaceC0877z0 interfaceC0877z0) {
        this.f5779a = interfaceC0877z0;
    }

    @Override // G.h2
    public Object a(R0 r10) {
        return this.f5779a.getValue();
    }

    public final InterfaceC0877z0 b() {
        return this.f5779a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0803a0) && p026bb.n.c(this.f5779a, ((C0803a0) obj).f5779a);
    }

    public int hashCode() {
        return this.f5779a.hashCode();
    }

    public String toString() {
        return "DynamicValueHolder(state=" + this.f5779a + ')';
    }
}
