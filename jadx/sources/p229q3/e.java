package p229q3;

import p061e3.n;

/* JADX INFO: loaded from: classes.dex */
public final class e implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f41909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f41910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Throwable f41911c;

    public e(n nVar, f fVar, Throwable th) {
        this.f41909a = nVar;
        this.f41910b = fVar;
        this.f41911c = th;
    }

    public n a() {
        return this.f41909a;
    }

    @Override // p229q3.j
    public f b() {
        return this.f41910b;
    }

    public final Throwable c() {
        return this.f41911c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return p026bb.n.c(this.f41909a, eVar.f41909a) && p026bb.n.c(this.f41910b, eVar.f41910b) && p026bb.n.c(this.f41911c, eVar.f41911c);
    }

    public int hashCode() {
        n nVar = this.f41909a;
        return ((((nVar == null ? 0 : nVar.hashCode()) * 31) + this.f41910b.hashCode()) * 31) + this.f41911c.hashCode();
    }

    public String toString() {
        return "ErrorResult(image=" + this.f41909a + ", request=" + this.f41910b + ", throwable=" + this.f41911c + ')';
    }
}
