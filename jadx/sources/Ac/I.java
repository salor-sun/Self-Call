package Ac;

/* JADX INFO: loaded from: classes2.dex */
public abstract class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Cc.D f695a = new Cc.D("NONE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Cc.D f696b = new Cc.D("PENDING");

    public static final t a(Object obj) {
        if (obj == null) {
            obj = Bc.p.f2220a;
        }
        return new H(obj);
    }

    public static final InterfaceC0651c d(G g10, Qa.i iVar, int i10, p364zc.a aVar) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || aVar != p364zc.a.DROP_OLDEST) ? y.e(g10, iVar, i10, aVar) : g10;
    }
}
