package H;

import G.A1;
import G.AbstractC0862u0;
import G.AbstractC0873y;
import G.C0804a1;
import G.C0805b;
import G.C0854r1;
import G.C0865v0;
import G.D1;
import G.InterfaceC0811d;
import G.InterfaceC0826i;
import G.InterfaceC0849p1;
import G.InterfaceC0870x;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.J;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f6452a = new i();

    public final void A() {
        this.f6452a.i(d.z.f6505c);
    }

    public final void B(p012ab.a aVar) {
        i iVar = this.f6452a;
        d.A a10 = d.A.f6471c;
        iVar.j(a10);
        i.b.b(i.b.a(iVar), d.t.a(0), aVar);
        iVar.c(a10);
    }

    public final void C() {
        this.f6452a.i(d.B.f6472c);
    }

    public final void D(C0804a1 c0804a1) {
        i iVar = this.f6452a;
        d.C c10 = d.C.f6473c;
        iVar.j(c10);
        i.b.b(i.b.a(iVar), d.t.a(0), c0804a1);
        iVar.c(c10);
    }

    public final void E(int i10) {
        i iVar = this.f6452a;
        d.D d10 = d.D.f6474c;
        iVar.j(d10);
        i iVarA = i.b.a(iVar);
        iVarA.f6513c[iVarA.f6514d - iVarA.f6511a[iVarA.f6512b - 1].d()] = i10;
        iVar.c(d10);
    }

    public final void F(Object obj, C0805b c0805b, int i10) {
        i iVar = this.f6452a;
        d.E e10 = d.E.f6475c;
        iVar.j(e10);
        i iVarA = i.b.a(iVar);
        i.b.c(iVarA, d.t.a(0), obj, d.t.a(1), c0805b);
        iVarA.f6513c[iVarA.f6514d - iVarA.f6511a[iVarA.f6512b - 1].d()] = i10;
        iVar.c(e10);
    }

    public final void G(Object obj) {
        i iVar = this.f6452a;
        d.F f10 = d.F.f6476c;
        iVar.j(f10);
        i.b.b(i.b.a(iVar), d.t.a(0), obj);
        iVar.c(f10);
    }

    public final void H(Object obj, Function2 function2) {
        i iVar = this.f6452a;
        d.G g10 = d.G.f6477c;
        iVar.j(g10);
        i iVarA = i.b.a(iVar);
        int iA = d.t.a(0);
        int iA2 = d.t.a(1);
        n.e(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        i.b.c(iVarA, iA, obj, iA2, (Function2) J.e(function2, 2));
        iVar.c(g10);
    }

    public final void I(Object obj, int i10) {
        i iVar = this.f6452a;
        d.H h10 = d.H.f6478c;
        iVar.j(h10);
        i iVarA = i.b.a(iVar);
        i.b.b(iVarA, d.t.a(0), obj);
        iVarA.f6513c[iVarA.f6514d - iVarA.f6511a[iVarA.f6512b - 1].d()] = i10;
        iVar.c(h10);
    }

    public final void J(int i10) {
        i iVar = this.f6452a;
        d.I i11 = d.I.f6479c;
        iVar.j(i11);
        i iVarA = i.b.a(iVar);
        iVarA.f6513c[iVarA.f6514d - iVarA.f6511a[iVarA.f6512b - 1].d()] = i10;
        iVar.c(i11);
    }

    public final void K(Object obj) {
        if (obj instanceof InterfaceC0826i) {
            this.f6452a.i(d.J.f6480c);
        }
    }

    public final void a() {
        this.f6452a.a();
    }

    public final void b(InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
        this.f6452a.d(interfaceC0811d, d10, interfaceC0849p1, fVar);
    }

    public final boolean c() {
        return this.f6452a.f();
    }

    public final boolean d() {
        return this.f6452a.g();
    }

    public final void e(int i10) {
        i iVar = this.f6452a;
        d.C0904a c0904a = d.C0904a.f6481c;
        iVar.j(c0904a);
        i iVarA = i.b.a(iVar);
        iVarA.f6513c[iVarA.f6514d - iVarA.f6511a[iVarA.f6512b - 1].d()] = i10;
        iVar.c(c0904a);
    }

    public final void f(C0805b c0805b, Object obj) {
        i iVar = this.f6452a;
        d.C0905b c0905b = d.C0905b.f6482c;
        iVar.j(c0905b);
        i.b.c(i.b.a(iVar), d.t.a(0), c0805b, d.t.a(1), obj);
        iVar.c(c0905b);
    }

    public final void g(List list, O.i iVar) {
        if (list.isEmpty()) {
            return;
        }
        i iVar2 = this.f6452a;
        d.C0083d c0083d = d.C0083d.f6484c;
        iVar2.j(c0083d);
        i.b.c(i.b.a(iVar2), d.t.a(1), list, d.t.a(0), iVar);
        iVar2.c(c0083d);
    }

    public final void h(AbstractC0862u0 abstractC0862u0, AbstractC0873y abstractC0873y, C0865v0 c0865v0, C0865v0 c0865v1) {
        i iVar = this.f6452a;
        d.C0907e c0907e = d.C0907e.f6485c;
        iVar.j(c0907e);
        i.b.d(i.b.a(iVar), d.t.a(0), abstractC0862u0, d.t.a(1), abstractC0873y, d.t.a(3), c0865v1, d.t.a(2), c0865v0);
        iVar.c(c0907e);
    }

    public final void i() {
        this.f6452a.i(d.C0908f.f6486c);
    }

    public final void j(O.i iVar, C0805b c0805b) {
        i iVar2 = this.f6452a;
        d.C0909g c0909g = d.C0909g.f6487c;
        iVar2.j(c0909g);
        i.b.c(i.b.a(iVar2), d.t.a(0), iVar, d.t.a(1), c0805b);
        iVar2.c(c0909g);
    }

    public final void k(Object[] objArr) {
        if (objArr.length == 0) {
            return;
        }
        i iVar = this.f6452a;
        d.C0910h c0910h = d.C0910h.f6488c;
        iVar.j(c0910h);
        i.b.b(i.b.a(iVar), d.t.a(0), objArr);
        iVar.c(c0910h);
    }

    public final void l(Function1 function1, InterfaceC0870x interfaceC0870x) {
        i iVar = this.f6452a;
        d.C0911i c0911i = d.C0911i.f6489c;
        iVar.j(c0911i);
        i.b.c(i.b.a(iVar), d.t.a(0), function1, d.t.a(1), interfaceC0870x);
        iVar.c(c0911i);
    }

    public final void m() {
        this.f6452a.i(d.C0912j.f6490c);
    }

    public final void n() {
        this.f6452a.i(d.k.f6491c);
    }

    public final void o(C0804a1 c0804a1) {
        i iVar = this.f6452a;
        d.l lVar = d.l.f6492c;
        iVar.j(lVar);
        i.b.b(i.b.a(iVar), d.t.a(0), c0804a1);
        iVar.c(lVar);
    }

    public final void p(C0805b c0805b) {
        i iVar = this.f6452a;
        d.m mVar = d.m.f6493c;
        iVar.j(mVar);
        i.b.b(i.b.a(iVar), d.t.a(0), c0805b);
        iVar.c(mVar);
    }

    public final void q() {
        this.f6452a.i(d.n.f6494c);
    }

    public final void r(a aVar, O.i iVar) {
        if (aVar.d()) {
            i iVar2 = this.f6452a;
            d.C0906c c0906c = d.C0906c.f6483c;
            iVar2.j(c0906c);
            i.b.c(i.b.a(iVar2), d.t.a(0), aVar, d.t.a(1), iVar);
            iVar2.c(c0906c);
        }
    }

    public final void s(C0805b c0805b, A1 a10) {
        i iVar = this.f6452a;
        d.p pVar = d.p.f6496c;
        iVar.j(pVar);
        i.b.c(i.b.a(iVar), d.t.a(0), c0805b, d.t.a(1), a10);
        iVar.c(pVar);
    }

    public final void t(C0805b c0805b, A1 a10, c cVar) {
        i iVar = this.f6452a;
        d.q qVar = d.q.f6497c;
        iVar.j(qVar);
        i.b.e(i.b.a(iVar), d.t.a(0), c0805b, d.t.a(1), a10, d.t.a(2), cVar);
        iVar.c(qVar);
    }

    public final void u(int i10) {
        i iVar = this.f6452a;
        d.r rVar = d.r.f6498c;
        iVar.j(rVar);
        i iVarA = i.b.a(iVar);
        iVarA.f6513c[iVarA.f6514d - iVarA.f6511a[iVarA.f6512b - 1].d()] = i10;
        iVar.c(rVar);
    }

    public final void v(int i10, int i11, int i12) {
        i iVar = this.f6452a;
        d.s sVar = d.s.f6499c;
        iVar.j(sVar);
        i iVarA = i.b.a(iVar);
        int iD = iVarA.f6514d - iVarA.f6511a[iVarA.f6512b - 1].d();
        int[] iArr = iVarA.f6513c;
        iArr[iD + 1] = i10;
        iArr[iD] = i11;
        iArr[iD + 2] = i12;
        iVar.c(sVar);
    }

    public final void w(C0854r1 c0854r1) {
        i iVar = this.f6452a;
        d.v vVar = d.v.f6501c;
        iVar.j(vVar);
        i.b.b(i.b.a(iVar), d.t.a(0), c0854r1);
        iVar.c(vVar);
    }

    public final void x(C0804a1 c0804a1) {
        i iVar = this.f6452a;
        d.w wVar = d.w.f6502c;
        iVar.j(wVar);
        i.b.b(i.b.a(iVar), d.t.a(0), c0804a1);
        iVar.c(wVar);
    }

    public final void y() {
        this.f6452a.i(d.x.f6503c);
    }

    public final void z(int i10, int i11) {
        i iVar = this.f6452a;
        d.y yVar = d.y.f6504c;
        iVar.j(yVar);
        i iVarA = i.b.a(iVar);
        int iD = iVarA.f6514d - iVarA.f6511a[iVarA.f6512b - 1].d();
        int[] iArr = iVarA.f6513c;
        iArr[iD] = i10;
        iArr[iD + 1] = i11;
        iVar.c(yVar);
    }
}
