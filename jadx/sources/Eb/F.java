package Eb;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class F implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final G f4656q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Db.k f4657r;

    public F(G g10, Db.k kVar) {
        this.f4656q = g10;
        this.f4657r = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return G.i0(this.f4656q, this.f4657r, (G.a) obj);
    }
}
