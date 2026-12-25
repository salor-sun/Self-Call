package p070ec;

import Lb.m;
import Lb.n;
import Lb.p;
import Lb.q;
import Na.AbstractC1199u;
import Nb.a;
import Nb.e;
import Qb.b;
import Qb.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p027bc.k;
import p098gc.InterfaceC2455s;
import p098gc.M;
import p251rb.H;
import p251rb.h0;

/* JADX INFO: renamed from: ec.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2378u extends r {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final M f34778A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private n f34779B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private k f34780C;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final a f34781x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final InterfaceC2455s f34782y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final e f34783z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2378u(c cVar, p112hc.n nVar, H h10, n nVar2, a aVar, InterfaceC2455s interfaceC2455s) {
        super(cVar, nVar, h10);
        p026bb.n.g(cVar, "fqName");
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(h10, "module");
        p026bb.n.g(nVar2, "proto");
        p026bb.n.g(aVar, "metadataVersion");
        this.f34781x = aVar;
        this.f34782y = interfaceC2455s;
        q qVarO = nVar2.O();
        p026bb.n.f(qVarO, "getStrings(...)");
        p pVarN = nVar2.N();
        p026bb.n.f(pVarN, "getQualifiedNames(...)");
        e eVar = new e(qVarO, pVarN);
        this.f34783z = eVar;
        this.f34778A = new M(nVar2, eVar, aVar, new C2376s(this));
        this.f34779B = nVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h0 V0(AbstractC2378u abstractC2378u, b bVar) {
        p026bb.n.g(bVar, "it");
        InterfaceC2455s interfaceC2455s = abstractC2378u.f34782y;
        if (interfaceC2455s != null) {
            return interfaceC2455s;
        }
        h0 h0Var = h0.f42540a;
        p026bb.n.f(h0Var, "NO_SOURCE");
        return h0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection X0(AbstractC2378u abstractC2378u) {
        Collection collectionB = abstractC2378u.M0().b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionB) {
            b bVar = (b) obj;
            if (!bVar.j() && !C2370l.f34734c.a().contains(bVar)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((b) it.next()).h());
        }
        return arrayList2;
    }

    @Override // p070ec.r
    public void S0(C2372n c2372n) {
        p026bb.n.g(c2372n, "components");
        n nVar = this.f34779B;
        if (nVar == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.f34779B = null;
        m mVarM = nVar.M();
        p026bb.n.f(mVarM, "getPackage(...)");
        this.f34780C = new M(this, mVarM, this.f34783z, this.f34781x, this.f34782y, c2372n, "scope of " + this, new C2377t(this));
    }

    @Override // p070ec.r
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public M M0() {
        return this.f34778A;
    }

    @Override // p251rb.N
    public k q() {
        k kVar = this.f34780C;
        if (kVar != null) {
            return kVar;
        }
        p026bb.n.t("_memberScope");
        return null;
    }
}
