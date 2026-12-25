package p251rb;

import Na.AbstractC1199u;
import Qb.b;
import Qb.f;
import Ub.s;
import java.util.List;
import p026bb.n;
import p026bb.x;
import p294uc.l;
import p363zb.d;

/* JADX INFO: renamed from: rb.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2950y {
    public static final InterfaceC2931e b(H h10, b bVar) {
        n.g(h10, "<this>");
        n.g(bVar, "classId");
        InterfaceC2934h interfaceC2934hC = c(h10, bVar);
        if (interfaceC2934hC instanceof InterfaceC2931e) {
            return (InterfaceC2931e) interfaceC2934hC;
        }
        return null;
    }

    public static final InterfaceC2934h c(H h10, b bVar) {
        n.g(h10, "<this>");
        n.g(bVar, "classId");
        H hA = s.a(h10);
        if (hA == null) {
            V vG = h10.G(bVar.f());
            List listE = bVar.g().e();
            InterfaceC2934h interfaceC2934hF = vG.q().f((f) AbstractC1199u.j0(listE), d.FROM_DESERIALIZATION);
            if (interfaceC2934hF == null) {
                return null;
            }
            for (f fVar : listE.subList(1, listE.size())) {
                if (!(interfaceC2934hF instanceof InterfaceC2931e)) {
                    return null;
                }
                InterfaceC2934h interfaceC2934hF2 = ((InterfaceC2931e) interfaceC2934hF).Y().f(fVar, d.FROM_DESERIALIZATION);
                interfaceC2934hF = interfaceC2934hF2 instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hF2 : null;
                if (interfaceC2934hF == null) {
                    return null;
                }
            }
            return interfaceC2934hF;
        }
        V vG2 = hA.G(bVar.f());
        List listE2 = bVar.g().e();
        InterfaceC2934h interfaceC2934hF3 = vG2.q().f((f) AbstractC1199u.j0(listE2), d.FROM_DESERIALIZATION);
        if (interfaceC2934hF3 == null) {
            interfaceC2934hF3 = null;
            break;
        }
        for (f fVar2 : listE2.subList(1, listE2.size())) {
            if (interfaceC2934hF3 instanceof InterfaceC2931e) {
                InterfaceC2934h interfaceC2934hF4 = ((InterfaceC2931e) interfaceC2934hF3).Y().f(fVar2, d.FROM_DESERIALIZATION);
                interfaceC2934hF3 = interfaceC2934hF4 instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hF4 : null;
                if (interfaceC2934hF3 != null) {
                }
            }
            interfaceC2934hF3 = null;
        }
        if (interfaceC2934hF3 != null) {
            return interfaceC2934hF3;
        }
        V vG3 = h10.G(bVar.f());
        List listE3 = bVar.g().e();
        InterfaceC2934h interfaceC2934hF5 = vG3.q().f((f) AbstractC1199u.j0(listE3), d.FROM_DESERIALIZATION);
        if (interfaceC2934hF5 == null) {
            return null;
        }
        for (f fVar3 : listE3.subList(1, listE3.size())) {
            if (!(interfaceC2934hF5 instanceof InterfaceC2931e)) {
                return null;
            }
            InterfaceC2934h interfaceC2934hF6 = ((InterfaceC2931e) interfaceC2934hF5).Y().f(fVar3, d.FROM_DESERIALIZATION);
            interfaceC2934hF5 = interfaceC2934hF6 instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hF6 : null;
            if (interfaceC2934hF5 == null) {
                return null;
            }
        }
        return interfaceC2934hF5;
    }

    public static final InterfaceC2931e d(H h10, b bVar, M m10) {
        n.g(h10, "<this>");
        n.g(bVar, "classId");
        n.g(m10, "notFoundClasses");
        InterfaceC2931e interfaceC2931eB = b(h10, bVar);
        return interfaceC2931eB != null ? interfaceC2931eB : m10.d(bVar, l.R(l.J(l.o(bVar, new x() { // from class: rb.y.a
            @Override // p026bb.x, p125ib.m
            public Object get(Object obj) {
                return ((b) obj).e();
            }
        }), C2949x.f42578q)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(b bVar) {
        n.g(bVar, "it");
        return 0;
    }

    public static final l0 f(H h10, b bVar) {
        n.g(h10, "<this>");
        n.g(bVar, "classId");
        InterfaceC2934h interfaceC2934hC = c(h10, bVar);
        if (interfaceC2934hC instanceof l0) {
            return (l0) interfaceC2934hC;
        }
        return null;
    }
}
