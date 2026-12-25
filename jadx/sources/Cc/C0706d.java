package Cc;

/* JADX INFO: renamed from: Cc.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0706d implements p336xc.N {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Qa.i f2620q;

    public C0706d(Qa.i iVar) {
        this.f2620q = iVar;
    }

    @Override // p336xc.N
    public Qa.i getCoroutineContext() {
        return this.f2620q;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + getCoroutineContext() + ')';
    }
}
