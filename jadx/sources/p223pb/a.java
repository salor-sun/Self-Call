package p223pb;

import Na.AbstractC1199u;
import Na.X;
import Qb.c;
import Qb.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p112hc.n;
import p251rb.H;
import p251rb.InterfaceC2931e;
import p279tb.b;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f41485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f41486b;

    public a(n nVar, H h10) {
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(h10, "module");
        this.f41485a = nVar;
        this.f41486b = h10;
    }

    @Override // p279tb.b
    public boolean a(c cVar, f fVar) {
        p026bb.n.g(cVar, "packageFqName");
        p026bb.n.g(fVar, "name");
        String strF = fVar.f();
        p026bb.n.f(strF, "asString(...)");
        return (q.N(strF, "Function", false, 2, null) || q.N(strF, "KFunction", false, 2, null) || q.N(strF, "SuspendFunction", false, 2, null) || q.N(strF, "KSuspendFunction", false, 2, null)) && g.f41517c.a().c(cVar, strF) != null;
    }

    @Override // p279tb.b
    public InterfaceC2931e b(Qb.b bVar) {
        c cVarF;
        g.b bVarC;
        p026bb.n.g(bVar, "classId");
        if (bVar.i() || bVar.j()) {
            return null;
        }
        String strA = bVar.g().a();
        if (!q.T(strA, "Function", false, 2, null) || (bVarC = g.f41517c.a().c((cVarF = bVar.f()), strA)) == null) {
            return null;
        }
        f fVarA = bVarC.a();
        int iB = bVarC.b();
        List listN0 = this.f41486b.G(cVarF).n0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN0) {
            if (obj instanceof p209ob.c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
        }
        android.support.v4.media.session.b.a(AbstractC1199u.l0(arrayList2));
        return new b(this.f41485a, (p209ob.c) AbstractC1199u.j0(arrayList), fVarA, iB);
    }

    @Override // p279tb.b
    public Collection c(c cVar) {
        p026bb.n.g(cVar, "packageFqName");
        return X.d();
    }
}
