package Bc;

/* JADX INFO: loaded from: classes2.dex */
final class w implements Qa.e, Sa.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Qa.e f2232q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Qa.i f2233r;

    public w(Qa.e eVar, Qa.i iVar) {
        this.f2232q = eVar;
        this.f2233r = iVar;
    }

    @Override // Qa.e
    public void H(Object obj) {
        this.f2232q.H(obj);
    }

    @Override // Qa.e
    public Qa.i a() {
        return this.f2233r;
    }

    @Override // Sa.e
    public Sa.e f() {
        Qa.e eVar = this.f2232q;
        if (eVar instanceof Sa.e) {
            return (Sa.e) eVar;
        }
        return null;
    }
}
