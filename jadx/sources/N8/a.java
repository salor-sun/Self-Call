package N8;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f11478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f11479b;

    public a(Object obj, long j10) {
        this.f11478a = obj;
        this.f11479b = j10;
    }

    public final Object a() {
        return this.f11478a;
    }

    public final long b() {
        return this.f11479b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return p026bb.n.c(this.f11478a, aVar.f11478a) && this.f11479b == aVar.f11479b;
    }

    public int hashCode() {
        Object obj = this.f11478a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + Long.hashCode(this.f11479b);
    }

    public String toString() {
        return "ActiveStoreConnection(client=" + this.f11478a + ", generation=" + this.f11479b + ")";
    }
}
