package p344y6;

import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p133j5.C2581t;
import p133j5.y;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f45736a = new b();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p344y6.a f45737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p344y6.a f45738b;

        public a(p344y6.a aVar, p344y6.a aVar2) {
            this.f45737a = aVar;
            this.f45738b = aVar2;
        }
    }

    private b() {
    }

    public static final a a(int i10, int i11, List list) {
        n.g(list, "sources");
        return b(i10, i11, list, 1.0d);
    }

    public static final a b(int i10, int i11, List list, double d10) {
        n.g(list, "sources");
        if (list.isEmpty()) {
            return new a(null, null);
        }
        if (list.size() == 1) {
            return new a((p344y6.a) list.get(0), null);
        }
        if (i10 <= 0 || i11 <= 0) {
            return new a(null, null);
        }
        C2581t c2581tJ = y.l().j();
        n.f(c2581tJ, "getImagePipeline(...)");
        double d11 = ((double) (i10 * i11)) * d10;
        Iterator it = list.iterator();
        double d12 = Double.MAX_VALUE;
        double d13 = Double.MAX_VALUE;
        p344y6.a aVar = null;
        p344y6.a aVar2 = null;
        while (it.hasNext()) {
            p344y6.a aVar3 = (p344y6.a) it.next();
            double dAbs = Math.abs(1.0d - (aVar3.d() / d11));
            if (dAbs < d12) {
                aVar2 = aVar3;
                d12 = dAbs;
            }
            if (dAbs < d13 && aVar3.c() != p050d6.a.RELOAD && (c2581tJ.r(aVar3.f()) || c2581tJ.s(aVar3.f()))) {
                aVar = aVar3;
                d13 = dAbs;
            }
        }
        return new a(aVar2, (aVar == null || aVar2 == null || !n.c(aVar.e(), aVar2.e())) ? aVar : null);
    }
}
