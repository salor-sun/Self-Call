package Bb;

import Hb.InterfaceC0913a;
import Hb.InterfaceC0914b;
import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import java.util.Map;
import p026bb.E;
import p026bb.x;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ p125ib.k[] f2167h = {E.j(new x(n.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p112hc.i f2168g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(InterfaceC0913a interfaceC0913a, Db.k kVar) {
        super(kVar, interfaceC0913a, ob.o.a.f40889H);
        p026bb.n.g(interfaceC0913a, "annotation");
        p026bb.n.g(kVar, "c");
        this.f2168g = kVar.e().c(new m(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map i(n nVar) {
        Wb.g gVarD;
        InterfaceC0914b interfaceC0914bD = nVar.d();
        if (interfaceC0914bD instanceof Hb.e) {
            gVarD = f.f2155a.d(((Hb.e) nVar.d()).c());
        } else {
            gVarD = interfaceC0914bD instanceof Hb.m ? f.f2155a.d(AbstractC1199u.e(nVar.d())) : null;
        }
        Map mapF = gVarD != null ? O.f(v.a(d.f2149a.d(), gVarD)) : null;
        return mapF == null ? O.i() : mapF;
    }

    @Override // Bb.c, p265sb.c
    public Map a() {
        return (Map) p112hc.m.a(this.f2168g, this, f2167h[0]);
    }
}
