package p064e6;

import Hc.m;
import Hc.n;
import Hc.t;
import Hc.u;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n f34601c;

    @Override // p064e6.a
    public void a() {
        this.f34601c = null;
    }

    @Override // Hc.n
    public List b(u uVar) {
        p026bb.n.g(uVar, "url");
        n nVar = this.f34601c;
        if (nVar == null) {
            return AbstractC1199u.l();
        }
        List<m> listB = nVar.b(uVar);
        ArrayList arrayList = new ArrayList();
        for (m mVar : listB) {
            try {
                new t.a().a(mVar.a(), mVar.b());
                arrayList.add(mVar);
            } catch (IllegalArgumentException unused) {
            }
        }
        return arrayList;
    }

    @Override // Hc.n
    public void c(u uVar, List list) {
        p026bb.n.g(uVar, "url");
        p026bb.n.g(list, "cookies");
        n nVar = this.f34601c;
        if (nVar != null) {
            nVar.c(uVar, list);
        }
    }

    @Override // p064e6.a
    public void d(n nVar) {
        p026bb.n.g(nVar, "cookieJar");
        this.f34601c = nVar;
    }
}
