package Bb;

import Ab.I;
import Eb.C0780j;
import Hb.InterfaceC0913a;
import Hb.InterfaceC0916d;
import Ma.v;
import Na.O;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f2149a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Qb.f f2150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Qb.f f2151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Qb.f f2152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f2153e;

    static {
        Qb.f fVarL = Qb.f.l("message");
        p026bb.n.f(fVarL, "identifier(...)");
        f2150b = fVarL;
        Qb.f fVarL2 = Qb.f.l("allowedTargets");
        p026bb.n.f(fVarL2, "identifier(...)");
        f2151c = fVarL2;
        Qb.f fVarL3 = Qb.f.l("value");
        p026bb.n.f(fVarL3, "identifier(...)");
        f2152d = fVarL3;
        f2153e = O.l(v.a(ob.o.a.f40889H, I.f511d), v.a(ob.o.a.f40897L, I.f513f), v.a(ob.o.a.f40905P, I.f516i));
    }

    private d() {
    }

    public static /* synthetic */ p265sb.c f(d dVar, InterfaceC0913a interfaceC0913a, Db.k kVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return dVar.e(interfaceC0913a, kVar, z10);
    }

    public final p265sb.c a(Qb.c cVar, InterfaceC0916d interfaceC0916d, Db.k kVar) {
        InterfaceC0913a interfaceC0913aH;
        p026bb.n.g(cVar, "kotlinName");
        p026bb.n.g(interfaceC0916d, "annotationOwner");
        p026bb.n.g(kVar, "c");
        if (p026bb.n.c(cVar, ob.o.a.f40971y)) {
            Qb.c cVar2 = I.f515h;
            p026bb.n.f(cVar2, "DEPRECATED_ANNOTATION");
            InterfaceC0913a interfaceC0913aH2 = interfaceC0916d.h(cVar2);
            if (interfaceC0913aH2 != null || interfaceC0916d.G()) {
                return new h(interfaceC0913aH2, kVar);
            }
        }
        Qb.c cVar3 = (Qb.c) f2153e.get(cVar);
        if (cVar3 == null || (interfaceC0913aH = interfaceC0916d.h(cVar3)) == null) {
            return null;
        }
        return f(f2149a, interfaceC0913aH, kVar, false, 4, null);
    }

    public final Qb.f b() {
        return f2150b;
    }

    public final Qb.f c() {
        return f2152d;
    }

    public final Qb.f d() {
        return f2151c;
    }

    public final p265sb.c e(InterfaceC0913a interfaceC0913a, Db.k kVar, boolean z10) {
        p026bb.n.g(interfaceC0913a, "annotation");
        p026bb.n.g(kVar, "c");
        Qb.b bVarO = interfaceC0913a.o();
        Qb.b.a aVar = Qb.b.f13822d;
        Qb.c cVar = I.f511d;
        p026bb.n.f(cVar, "TARGET_ANNOTATION");
        if (p026bb.n.c(bVarO, aVar.c(cVar))) {
            return new n(interfaceC0913a, kVar);
        }
        Qb.c cVar2 = I.f513f;
        p026bb.n.f(cVar2, "RETENTION_ANNOTATION");
        if (p026bb.n.c(bVarO, aVar.c(cVar2))) {
            return new l(interfaceC0913a, kVar);
        }
        Qb.c cVar3 = I.f516i;
        p026bb.n.f(cVar3, "DOCUMENTED_ANNOTATION");
        if (p026bb.n.c(bVarO, aVar.c(cVar3))) {
            return new c(kVar, interfaceC0913a, ob.o.a.f40905P);
        }
        Qb.c cVar4 = I.f515h;
        p026bb.n.f(cVar4, "DEPRECATED_ANNOTATION");
        if (p026bb.n.c(bVarO, aVar.c(cVar4))) {
            return null;
        }
        return new C0780j(kVar, interfaceC0913a, z10);
    }
}
