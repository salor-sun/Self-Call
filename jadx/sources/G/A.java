package G;

/* JADX INFO: loaded from: classes.dex */
public final class A implements S.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC0870x f5586q;

    public A(InterfaceC0870x interfaceC0870x) {
        this.f5586q = interfaceC0870x;
    }

    public boolean equals(Object obj) {
        return (obj instanceof A) && p026bb.n.c(this.f5586q, ((A) obj).f5586q);
    }

    public int hashCode() {
        return this.f5586q.hashCode() * 31;
    }
}
