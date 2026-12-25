package p153kb;

import Na.AbstractC1199u;
import java.util.Iterator;
import java.util.List;
import p026bb.E;
import p026bb.n;
import p125ib.d;
import p125ib.e;
import p125ib.o;
import p167lb.U0;
import p167lb.Y0;
import p251rb.EnumC2932f;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final d a(e eVar) {
        Object obj;
        d dVarB;
        n.g(eVar, "<this>");
        if (eVar instanceof d) {
            return (d) eVar;
        }
        if (!(eVar instanceof o)) {
            throw new Y0("Cannot calculate JVM erasure for type: " + eVar);
        }
        List upperBounds = ((o) eVar).getUpperBounds();
        Iterator it = upperBounds.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            p125ib.n nVar = (p125ib.n) next;
            n.e(nVar, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            InterfaceC2934h interfaceC2934hR = ((U0) nVar).E().U0().r();
            InterfaceC2931e interfaceC2931e = interfaceC2934hR instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hR : null;
            if (interfaceC2931e != null && interfaceC2931e.l() != EnumC2932f.INTERFACE && interfaceC2931e.l() != EnumC2932f.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        p125ib.n nVar2 = (p125ib.n) obj;
        if (nVar2 == null) {
            nVar2 = (p125ib.n) AbstractC1199u.l0(upperBounds);
        }
        return (nVar2 == null || (dVarB = b(nVar2)) == null) ? E.b(Object.class) : dVarB;
    }

    public static final d b(p125ib.n nVar) {
        d dVarA;
        n.g(nVar, "<this>");
        e eVarD = nVar.d();
        if (eVarD != null && (dVarA = a(eVarD)) != null) {
            return dVarA;
        }
        throw new Y0("Cannot calculate JVM erasure for type: " + nVar);
    }
}
