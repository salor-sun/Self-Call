package p321wb;

import Jb.n;
import Jb.w;
import Jb.x;
import Na.AbstractC1199u;
import Qb.b;
import Qb.c;
import Zb.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p027bc.k;
import p293ub.C3025p;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f45071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f45072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentHashMap f45073c;

    public a(n nVar, g gVar) {
        p026bb.n.g(nVar, "resolver");
        p026bb.n.g(gVar, "kotlinClassFinder");
        this.f45071a = nVar;
        this.f45072b = gVar;
        this.f45073c = new ConcurrentHashMap();
    }

    public final k a(f fVar) {
        Collection collectionE;
        p026bb.n.g(fVar, "fileClass");
        ConcurrentHashMap concurrentHashMap = this.f45073c;
        b bVarO = fVar.o();
        Object obj = concurrentHashMap.get(bVarO);
        if (obj == null) {
            c cVarF = fVar.o().f();
            if (fVar.d().c() == Kb.a.EnumC0130a.MULTIFILE_CLASS) {
                List<String> listF = fVar.d().f();
                collectionE = new ArrayList();
                for (String str : listF) {
                    b.a aVar = b.f13822d;
                    c cVarE = d.d(str).e();
                    p026bb.n.f(cVarE, "getFqNameForTopLevelClassMaybeWithDollars(...)");
                    x xVarB = w.b(this.f45072b, aVar.c(cVarE), this.f45071a.f().g().d());
                    if (xVarB != null) {
                        collectionE.add(xVarB);
                    }
                }
            } else {
                collectionE = AbstractC1199u.e(fVar);
            }
            C3025p c3025p = new C3025p(this.f45071a.f().q(), cVarF);
            ArrayList arrayList = new ArrayList();
            Iterator it = collectionE.iterator();
            while (it.hasNext()) {
                k kVarC = this.f45071a.c(c3025p, (x) it.next());
                if (kVarC != null) {
                    arrayList.add(kVarC);
                }
            }
            List listU0 = AbstractC1199u.U0(arrayList);
            k kVarA = p027bc.b.f27360d.a("package " + cVarF + " (" + fVar + ')', listU0);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(bVarO, kVarA);
            obj = objPutIfAbsent == null ? kVarA : objPutIfAbsent;
        }
        p026bb.n.f(obj, "getOrPut(...)");
        return (k) obj;
    }
}
