package V;

/* JADX INFO: loaded from: classes.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f17572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p240r0.f f17573d;

    public m(int i10, long j10, n nVar, p240r0.f fVar) {
        this.f17570a = i10;
        this.f17571b = j10;
        this.f17572c = nVar;
        this.f17573d = fVar;
    }

    public final int a() {
        return this.f17570a;
    }

    public final p240r0.f b() {
        return this.f17573d;
    }

    public final n c() {
        return this.f17572c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f17570a == mVar.f17570a && this.f17571b == mVar.f17571b && this.f17572c == mVar.f17572c && p026bb.n.c(this.f17573d, mVar.f17573d);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f17570a) * 31) + Long.hashCode(this.f17571b)) * 31) + this.f17572c.hashCode()) * 31;
        p240r0.f fVar = this.f17573d;
        return iHashCode + (fVar == null ? 0 : fVar.hashCode());
    }

    public String toString() {
        return "ContentCaptureEvent(id=" + this.f17570a + ", timestamp=" + this.f17571b + ", type=" + this.f17572c + ", structureCompat=" + this.f17573d + ')';
    }
}
