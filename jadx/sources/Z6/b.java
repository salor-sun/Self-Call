package Z6;

/* JADX INFO: loaded from: classes2.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f19550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f19551b;

    b(g.a aVar, long j10) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f19550a = aVar;
        this.f19551b = j10;
    }

    @Override // Z6.g
    public long b() {
        return this.f19551b;
    }

    @Override // Z6.g
    public g.a c() {
        return this.f19550a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f19550a.equals(gVar.c()) && this.f19551b == gVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f19550a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f19551b;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f19550a + ", nextRequestWaitMillis=" + this.f19551b + "}";
    }
}
