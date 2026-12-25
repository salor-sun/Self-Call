package p309w;

import Ac.s;
import Ac.y;
import Ma.D;
import Qa.e;
import Ra.b;
import p364zc.a;

/* JADX INFO: loaded from: classes.dex */
final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f44854a = y.b(0, 16, a.DROP_OLDEST, 1, null);

    @Override // p309w.k
    public Object a(h hVar, e eVar) {
        Object objD = b().d(hVar, eVar);
        return objD == b.e() ? objD : D.f10906a;
    }

    @Override // p309w.k
    public boolean c(h hVar) {
        return b().e(hVar);
    }

    @Override // p309w.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public s b() {
        return this.f44854a;
    }
}
