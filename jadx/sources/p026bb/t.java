package p026bb;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements InterfaceC1947e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Class f27356q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f27357r;

    public t(Class cls, String str) {
        n.g(cls, "jClass");
        n.g(str, "moduleName");
        this.f27356q = cls;
        this.f27357r = str;
    }

    @Override // p026bb.InterfaceC1947e
    public Class c() {
        return this.f27356q;
    }

    public boolean equals(Object obj) {
        return (obj instanceof t) && n.c(c(), ((t) obj).c());
    }

    public int hashCode() {
        return c().hashCode();
    }

    public String toString() {
        return c() + " (Kotlin reflection is not available)";
    }
}
