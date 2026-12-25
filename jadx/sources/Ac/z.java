package Ac;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends Bc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f819a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Qa.e f820b;

    @Override // Bc.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(x xVar) {
        if (this.f819a >= 0) {
            return false;
        }
        this.f819a = xVar.Z();
        return true;
    }

    @Override // Bc.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Qa.e[] b(x xVar) {
        long j10 = this.f819a;
        this.f819a = -1L;
        this.f820b = null;
        return xVar.Y(j10);
    }
}
