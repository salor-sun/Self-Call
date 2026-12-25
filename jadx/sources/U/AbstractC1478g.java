package U;

/* JADX INFO: renamed from: U.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1478g {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(p296v0.l lVar) {
        return lVar.y().b(p296v0.k.f44418a.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(p296v0.l lVar) {
        return lVar.y().b(p296v0.x.f44485a.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(p296v0.l lVar) {
        if (lVar.y().b(p296v0.k.f44418a.j())) {
            return true;
        }
        p225q.O oY = lVar.y();
        p296v0.x xVar = p296v0.x.f44485a;
        return oY.b(xVar.e()) || lVar.y().b(xVar.c());
    }
}
