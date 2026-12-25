package Bb;

import Hb.InterfaceC0913a;
import Ma.v;
import Na.O;
import java.util.Map;
import p026bb.E;
import p026bb.x;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ p125ib.k[] f2159h = {E.j(new x(h.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p112hc.i f2160g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(InterfaceC0913a interfaceC0913a, Db.k kVar) {
        super(kVar, interfaceC0913a, ob.o.a.f40971y);
        p026bb.n.g(kVar, "c");
        this.f2160g = kVar.e().c(g.f2158q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map i() {
        return O.f(v.a(d.f2149a.b(), new Wb.x("Deprecated in Java")));
    }

    @Override // Bb.c, p265sb.c
    public Map a() {
        return (Map) p112hc.m.a(this.f2160g, this, f2159h[0]);
    }
}
