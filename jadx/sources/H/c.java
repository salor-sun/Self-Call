package H;

import G.AbstractC0867w;
import G.C0805b;
import G.D1;
import G.InterfaceC0811d;
import G.InterfaceC0849p1;
import kotlin.jvm.functions.Function2;
import p026bb.J;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class c extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f6467a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f6468b = new i();

    public final void a() {
        this.f6468b.a();
        this.f6467a.a();
    }

    public final void b(p012ab.a aVar, int i10, C0805b c0805b) {
        i iVar = this.f6467a;
        d.o oVar = d.o.f6495c;
        iVar.j(oVar);
        i iVarA = i.b.a(iVar);
        i.b.b(iVarA, d.t.a(0), aVar);
        iVarA.f6513c[iVarA.f6514d - iVarA.f6511a[iVarA.f6512b - 1].d()] = i10;
        i.b.b(iVarA, d.t.a(1), c0805b);
        iVar.c(oVar);
        i iVar2 = this.f6468b;
        d.u uVar = d.u.f6500c;
        iVar2.j(uVar);
        i iVarA2 = i.b.a(iVar2);
        iVarA2.f6513c[iVarA2.f6514d - iVarA2.f6511a[iVarA2.f6512b - 1].d()] = i10;
        i.b.b(iVarA2, d.t.a(0), c0805b);
        iVar2.c(uVar);
    }

    public final void c() {
        if (!this.f6468b.g()) {
            AbstractC0867w.t("Cannot end node insertion, there are no pending operations that can be realized.");
        }
        this.f6468b.h(this.f6467a);
    }

    public final void d(InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
        if (!this.f6468b.f()) {
            AbstractC0867w.t("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        this.f6467a.d(interfaceC0811d, d10, interfaceC0849p1, fVar);
    }

    public final boolean e() {
        return this.f6467a.f();
    }

    public final void f(Object obj, Function2 function2) {
        i iVar = this.f6467a;
        d.G g10 = d.G.f6477c;
        iVar.j(g10);
        i iVarA = i.b.a(iVar);
        i.b.b(iVarA, d.t.a(0), obj);
        int iA = d.t.a(1);
        n.e(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        i.b.b(iVarA, iA, (Function2) J.e(function2, 2));
        iVar.c(g10);
    }
}
