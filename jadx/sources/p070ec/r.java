package p070ec;

import Qb.c;
import Qb.f;
import p027bc.k;
import p098gc.w;
import p112hc.n;
import p293ub.H;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends H {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final n f34775w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(c cVar, n nVar, p251rb.H h10) {
        super(h10, cVar);
        p026bb.n.g(cVar, "fqName");
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(h10, "module");
        this.f34775w = nVar;
    }

    public abstract InterfaceC2368j M0();

    public boolean R0(f fVar) {
        p026bb.n.g(fVar, "name");
        k kVarQ = q();
        return (kVarQ instanceof w) && ((w) kVarQ).t().contains(fVar);
    }

    public abstract void S0(C2372n c2372n);
}
