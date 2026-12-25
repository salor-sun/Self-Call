package X6;

/* JADX INFO: loaded from: classes2.dex */
final class h extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18540a;

    h(long j10) {
        this.f18540a = j10;
    }

    @Override // X6.n
    public long c() {
        return this.f18540a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof n) && this.f18540a == ((n) obj).c();
    }

    public int hashCode() {
        long j10 = this.f18540a;
        return ((int) (j10 ^ (j10 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f18540a + "}";
    }
}
