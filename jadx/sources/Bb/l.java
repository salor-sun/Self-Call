package Bb;

import Hb.InterfaceC0913a;
import Ma.v;
import Na.O;
import java.util.Map;
import p026bb.E;
import p026bb.x;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ p125ib.k[] f2164h = {E.j(new x(l.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p112hc.i f2165g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(InterfaceC0913a interfaceC0913a, Db.k kVar) {
        super(kVar, interfaceC0913a, ob.o.a.f40897L);
        p026bb.n.g(interfaceC0913a, "annotation");
        p026bb.n.g(kVar, "c");
        this.f2165g = kVar.e().c(new k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map i(l lVar) {
        Wb.g gVarB = f.f2155a.b(lVar.d());
        Map mapF = gVarB != null ? O.f(v.a(d.f2149a.c(), gVarB)) : null;
        return mapF == null ? O.i() : mapF;
    }

    @Override // Bb.c, p265sb.c
    public Map a() {
        return (Map) p112hc.m.a(this.f2165g, this, f2164h[0]);
    }
}
