package Db;

import Ab.E;
import Hb.z;
import kotlin.Lazy;
import p251rb.InterfaceC2933g;
import p251rb.InterfaceC2939m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final k c(k kVar, p pVar) {
        p026bb.n.g(kVar, "<this>");
        p026bb.n.g(pVar, "typeParameterResolver");
        return new k(kVar.a(), pVar, kVar.c());
    }

    private static final k d(k kVar, InterfaceC2939m interfaceC2939m, z zVar, int i10, Lazy lazy) {
        return new k(kVar.a(), zVar != null ? new m(kVar, interfaceC2939m, zVar, i10) : kVar.f(), lazy);
    }

    public static final k e(k kVar, InterfaceC2933g interfaceC2933g, z zVar, int i10) {
        p026bb.n.g(kVar, "<this>");
        p026bb.n.g(interfaceC2933g, "containingDeclaration");
        return d(kVar, interfaceC2933g, zVar, i10, Ma.j.a(Ma.m.NONE, new a(kVar, interfaceC2933g)));
    }

    public static /* synthetic */ k f(k kVar, InterfaceC2933g interfaceC2933g, z zVar, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            zVar = null;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return e(kVar, interfaceC2933g, zVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E g(k kVar, InterfaceC2933g interfaceC2933g) {
        return j(kVar, interfaceC2933g.getAnnotations());
    }

    public static final k h(k kVar, InterfaceC2939m interfaceC2939m, z zVar, int i10) {
        p026bb.n.g(kVar, "<this>");
        p026bb.n.g(interfaceC2939m, "containingDeclaration");
        p026bb.n.g(zVar, "typeParameterOwner");
        return d(kVar, interfaceC2939m, zVar, i10, kVar.c());
    }

    public static /* synthetic */ k i(k kVar, InterfaceC2939m interfaceC2939m, z zVar, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return h(kVar, interfaceC2939m, zVar, i10);
    }

    public static final E j(k kVar, p265sb.h hVar) {
        p026bb.n.g(kVar, "<this>");
        p026bb.n.g(hVar, "additionalAnnotations");
        return kVar.a().a().d(kVar.b(), hVar);
    }

    public static final k k(k kVar, p265sb.h hVar) {
        p026bb.n.g(kVar, "<this>");
        p026bb.n.g(hVar, "additionalAnnotations");
        return hVar.isEmpty() ? kVar : new k(kVar.a(), kVar.f(), Ma.j.a(Ma.m.NONE, new b(kVar, hVar)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E l(k kVar, p265sb.h hVar) {
        return j(kVar, hVar);
    }

    public static final k m(k kVar, d dVar) {
        p026bb.n.g(kVar, "<this>");
        p026bb.n.g(dVar, "components");
        return new k(dVar, kVar.f(), kVar.c());
    }
}
