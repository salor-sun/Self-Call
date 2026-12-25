package p154kc;

import Na.AbstractC1199u;
import Wb.g;
import java.util.Collection;
import java.util.List;
import p026bb.n;
import p126ic.G0;
import p126ic.S;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2941o;
import p251rb.InterfaceC2948w;
import p251rb.Z;
import p251rb.a0;
import p251rb.b0;
import p251rb.c0;
import p251rb.h0;
import p265sb.h;
import p293ub.K;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Z {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final /* synthetic */ K f38591q;

    public f() {
        l lVar = l.f38704a;
        K kV0 = K.V0(lVar.h(), h.f43060m.b(), E.OPEN, AbstractC2945t.f42552e, true, Qb.f.o(b.ERROR_PROPERTY.f()), InterfaceC2928b.a.DECLARATION, h0.f42540a, false, false, false, false, false, false);
        kV0.i1(lVar.k(), AbstractC1199u.l(), null, null, AbstractC1199u.l());
        this.f38591q = kV0;
    }

    @Override // p251rb.Z
    public InterfaceC2948w A0() {
        return this.f38591q.A0();
    }

    @Override // p251rb.Z
    public List B() {
        List listB = this.f38591q.B();
        n.f(listB, "getAccessors(...)");
        return listB;
    }

    @Override // p251rb.InterfaceC2927a
    public List B0() {
        List listB0 = this.f38591q.B0();
        n.f(listB0, "getContextReceiverParameters(...)");
        return listB0;
    }

    @Override // p251rb.u0
    public boolean C0() {
        return this.f38591q.C0();
    }

    @Override // p251rb.InterfaceC2927a
    public Object E0(InterfaceC2927a.InterfaceC0567a interfaceC0567a) {
        return this.f38591q.E0(interfaceC0567a);
    }

    @Override // p251rb.v0
    public boolean H() {
        return this.f38591q.H();
    }

    @Override // p251rb.InterfaceC2928b
    public void I0(Collection collection) {
        n.g(collection, "overriddenDescriptors");
        this.f38591q.I0(collection);
    }

    @Override // p251rb.InterfaceC2928b
    public InterfaceC2928b O(InterfaceC2939m interfaceC2939m, E e10, AbstractC2946u abstractC2946u, InterfaceC2928b.a aVar, boolean z10) {
        Z zU0 = this.f38591q.O(interfaceC2939m, e10, abstractC2946u, aVar, z10);
        n.f(zU0, "copy(...)");
        return zU0;
    }

    @Override // p251rb.InterfaceC2927a
    public c0 Q() {
        return this.f38591q.Q();
    }

    @Override // p251rb.u0
    public boolean S() {
        return this.f38591q.S();
    }

    @Override // p251rb.InterfaceC2927a
    public c0 T() {
        return this.f38591q.T();
    }

    @Override // p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        return this.f38591q.U(interfaceC2941o, obj);
    }

    @Override // p251rb.Z
    public InterfaceC2948w V() {
        return this.f38591q.V();
    }

    @Override // p251rb.InterfaceC2939m
    public Z a() {
        Z zA = this.f38591q.a();
        n.f(zA, "getOriginal(...)");
        return zA;
    }

    @Override // p251rb.InterfaceC2940n, p251rb.InterfaceC2939m
    public InterfaceC2939m b() {
        InterfaceC2939m interfaceC2939mB = this.f38591q.b();
        n.f(interfaceC2939mB, "getContainingDeclaration(...)");
        return interfaceC2939mB;
    }

    @Override // p251rb.j0
    public Z c(G0 g10) {
        n.g(g10, "substitutor");
        return this.f38591q.c(g10);
    }

    @Override // p251rb.D
    public boolean c0() {
        return this.f38591q.c0();
    }

    @Override // p251rb.Z, p251rb.InterfaceC2928b, p251rb.InterfaceC2927a
    public Collection d() {
        Collection collectionD = this.f38591q.d();
        n.f(collectionD, "getOverriddenDescriptors(...)");
        return collectionD;
    }

    @Override // p251rb.InterfaceC2927a
    public S e() {
        return this.f38591q.e();
    }

    @Override // p251rb.InterfaceC2943q
    public AbstractC2946u g() {
        AbstractC2946u abstractC2946uG = this.f38591q.g();
        n.f(abstractC2946uG, "getVisibility(...)");
        return abstractC2946uG;
    }

    @Override // p251rb.u0
    public boolean g0() {
        return this.f38591q.g0();
    }

    @Override // p265sb.a
    public h getAnnotations() {
        h annotations = this.f38591q.getAnnotations();
        n.f(annotations, "<get-annotations>(...)");
        return annotations;
    }

    @Override // p251rb.J
    public Qb.f getName() {
        Qb.f name = this.f38591q.getName();
        n.f(name, "getName(...)");
        return name;
    }

    @Override // p251rb.s0
    public S getType() {
        S type = this.f38591q.getType();
        n.f(type, "getType(...)");
        return type;
    }

    @Override // p251rb.InterfaceC2927a
    public List getTypeParameters() {
        List typeParameters = this.f38591q.getTypeParameters();
        n.f(typeParameters, "getTypeParameters(...)");
        return typeParameters;
    }

    @Override // p251rb.Z
    public a0 h() {
        return this.f38591q.h();
    }

    @Override // p251rb.Z
    public b0 j() {
        return this.f38591q.j();
    }

    @Override // p251rb.InterfaceC2927a
    public List k() {
        List listK = this.f38591q.k();
        n.f(listK, "getValueParameters(...)");
        return listK;
    }

    @Override // p251rb.InterfaceC2928b
    public InterfaceC2928b.a l() {
        InterfaceC2928b.a aVarL = this.f38591q.l();
        n.f(aVarL, "getKind(...)");
        return aVarL;
    }

    @Override // p251rb.InterfaceC2927a
    public boolean l0() {
        return this.f38591q.l0();
    }

    @Override // p251rb.InterfaceC2942p
    public h0 m() {
        h0 h0VarM = this.f38591q.m();
        n.f(h0VarM, "getSource(...)");
        return h0VarM;
    }

    @Override // p251rb.D
    public boolean o0() {
        return this.f38591q.o0();
    }

    @Override // p251rb.u0
    public g s0() {
        return this.f38591q.s0();
    }

    @Override // p251rb.D
    public boolean v() {
        return this.f38591q.v();
    }

    @Override // p251rb.D
    public E w() {
        E eW = this.f38591q.w();
        n.f(eW, "getModality(...)");
        return eW;
    }
}
