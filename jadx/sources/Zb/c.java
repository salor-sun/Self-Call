package Zb;

import Db.j;
import Eb.D;
import Hb.g;
import Na.AbstractC1199u;
import p026bb.n;
import p027bc.k;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f19671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bb.j f19672b;

    public c(j jVar, Bb.j jVar2) {
        n.g(jVar, "packageFragmentProvider");
        n.g(jVar2, "javaResolverCache");
        this.f19671a = jVar;
        this.f19672b = jVar2;
    }

    public final j a() {
        return this.f19671a;
    }

    public final InterfaceC2931e b(g gVar) {
        D d10;
        n.g(gVar, "javaClass");
        Qb.c cVarF = gVar.f();
        if (cVarF != null && gVar.O() == Hb.D.SOURCE) {
            return this.f19672b.d(cVarF);
        }
        g gVarP = gVar.p();
        if (gVarP == null) {
            if (cVarF == null || (d10 = (D) AbstractC1199u.l0(this.f19671a.a(cVarF.d()))) == null) {
                return null;
            }
            return d10.U0(gVar);
        }
        InterfaceC2931e interfaceC2931eB = b(gVarP);
        k kVarY = interfaceC2931eB != null ? interfaceC2931eB.Y() : null;
        InterfaceC2934h interfaceC2934hF = kVarY != null ? kVarY.f(gVar.getName(), p363zb.d.FROM_JAVA_LOADER) : null;
        if (interfaceC2934hF instanceof InterfaceC2931e) {
            return (InterfaceC2931e) interfaceC2934hF;
        }
        return null;
    }
}
