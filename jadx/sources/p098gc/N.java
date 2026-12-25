package p098gc;

import Lb.o;
import Nb.b;
import Nb.d;
import Nb.h;
import Nb.i;
import Qb.f;
import p026bb.n;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2939m;
import p251rb.Z;
import p251rb.h0;
import p293ub.K;

/* JADX INFO: loaded from: classes2.dex */
public final class N extends K implements InterfaceC2439b {

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final o f35974S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final d f35975T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final h f35976U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final i f35977V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final InterfaceC2455s f35978W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(InterfaceC2939m interfaceC2939m, Z z10, p265sb.h hVar, E e10, AbstractC2946u abstractC2946u, boolean z11, f fVar, InterfaceC2928b.a aVar, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, o oVar, d dVar, h hVar2, i iVar, InterfaceC2455s interfaceC2455s) {
        super(interfaceC2939m, z10, hVar, e10, abstractC2946u, z11, fVar, aVar, h0.f42540a, z12, z13, z16, false, z14, z15);
        n.g(interfaceC2939m, "containingDeclaration");
        n.g(hVar, "annotations");
        n.g(e10, "modality");
        n.g(abstractC2946u, "visibility");
        n.g(fVar, "name");
        n.g(aVar, "kind");
        n.g(oVar, "proto");
        n.g(dVar, "nameResolver");
        n.g(hVar2, "typeTable");
        n.g(iVar, "versionRequirementTable");
        this.f35974S = oVar;
        this.f35975T = dVar;
        this.f35976U = hVar2;
        this.f35977V = iVar;
        this.f35978W = interfaceC2455s;
    }

    @Override // p098gc.InterfaceC2456t
    public h K() {
        return this.f35976U;
    }

    @Override // p098gc.InterfaceC2456t
    public d N() {
        return this.f35975T;
    }

    @Override // p098gc.InterfaceC2456t
    public InterfaceC2455s P() {
        return this.f35978W;
    }

    @Override // p293ub.K
    protected K W0(InterfaceC2939m interfaceC2939m, E e10, AbstractC2946u abstractC2946u, Z z10, InterfaceC2928b.a aVar, f fVar, h0 h0Var) {
        n.g(interfaceC2939m, "newOwner");
        n.g(e10, "newModality");
        n.g(abstractC2946u, "newVisibility");
        n.g(aVar, "kind");
        n.g(fVar, "newName");
        n.g(h0Var, "source");
        return new N(interfaceC2939m, z10, getAnnotations(), e10, abstractC2946u, S(), fVar, aVar, C0(), g0(), v(), H(), o0(), k0(), N(), K(), n1(), P());
    }

    @Override // p098gc.InterfaceC2456t
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public o k0() {
        return this.f35974S;
    }

    public i n1() {
        return this.f35977V;
    }

    @Override // p293ub.K, p251rb.D
    public boolean v() {
        Boolean boolD = b.f11694E.d(k0().e0());
        n.f(boolD, "get(...)");
        return boolD.booleanValue();
    }
}
