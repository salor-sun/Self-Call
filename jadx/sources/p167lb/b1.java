package p167lb;

import java.util.Collections;
import java.util.List;
import p026bb.AbstractC1946d;
import p026bb.AbstractC1953k;
import p026bb.F;
import p026bb.InterfaceC1947e;
import p026bb.InterfaceC1952j;
import p026bb.p;
import p026bb.q;
import p026bb.u;
import p026bb.w;
import p125ib.d;
import p125ib.e;
import p125ib.f;
import p125ib.g;
import p125ib.i;
import p125ib.l;
import p125ib.m;
import p125ib.n;

/* JADX INFO: loaded from: classes2.dex */
public class b1 extends F {
    private static AbstractC2614d0 j(AbstractC1946d abstractC1946d) {
        f fVarF = abstractC1946d.F();
        return fVarF instanceof AbstractC2614d0 ? (AbstractC2614d0) fVarF : C2627k.f39078t;
    }

    @Override // p026bb.F
    public g a(AbstractC1953k abstractC1953k) {
        return new C2624i0(j(abstractC1953k), abstractC1953k.getName(), abstractC1953k.H(), abstractC1953k.E());
    }

    @Override // p026bb.F
    public d b(Class cls) {
        return AbstractC2621h.m(cls);
    }

    @Override // p026bb.F
    public f c(Class cls, String str) {
        return AbstractC2621h.n(cls);
    }

    @Override // p026bb.F
    public i d(q qVar) {
        return new C2632m0(j(qVar), qVar.getName(), qVar.H(), qVar.E());
    }

    @Override // p026bb.F
    public l e(u uVar) {
        return new B0(j(uVar), uVar.getName(), uVar.H(), uVar.E());
    }

    @Override // p026bb.F
    public m f(w wVar) {
        return new E0(j(wVar), wVar.getName(), wVar.H(), wVar.E());
    }

    @Override // p026bb.F
    public String g(InterfaceC1952j interfaceC1952j) {
        C2624i0 c2624i0C;
        g gVarA = p153kb.d.a(interfaceC1952j);
        return (gVarA == null || (c2624i0C = j1.c(gVarA)) == null) ? super.g(interfaceC1952j) : e1.f39048a.h(c2624i0C.j0());
    }

    @Override // p026bb.F
    public String h(p pVar) {
        return g(pVar);
    }

    @Override // p026bb.F
    public n i(e eVar, List list, boolean z10) {
        return eVar instanceof InterfaceC1947e ? AbstractC2621h.k(((InterfaceC1947e) eVar).c(), list, z10) : p139jb.d.b(eVar, list, z10, Collections.EMPTY_LIST);
    }
}
