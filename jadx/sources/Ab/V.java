package Ab;

import java.util.Iterator;
import p251rb.AbstractC2946u;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2951z;
import p251rb.x0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class V {
    public static final p265sb.c a(Db.k kVar, Hb.C c10) {
        Object next;
        p026bb.n.g(kVar, "c");
        p026bb.n.g(c10, "wildcardType");
        if (c10.y() == null) {
            throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported");
        }
        Iterator it = new Db.g(kVar, c10, false, 4, null).iterator();
        while (it.hasNext()) {
            next = it.next();
            p265sb.c cVar = (p265sb.c) next;
            for (Qb.c cVar2 : B.f()) {
                if (p026bb.n.c(cVar.f(), cVar2)) {
                    return (p265sb.c) next;
                }
            }
        }
        next = null;
        return (p265sb.c) next;
    }

    public static final boolean b(InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "memberDescriptor");
        return (interfaceC2928b instanceof InterfaceC2951z) && p026bb.n.c(interfaceC2928b.E0(Cb.e.f2587X), Boolean.TRUE);
    }

    public static final boolean c(D d10) {
        p026bb.n.g(d10, "javaTypeEnhancementState");
        return d10.c().c(B.e()) == O.STRICT;
    }

    public static final AbstractC2946u d(x0 x0Var) {
        p026bb.n.g(x0Var, "<this>");
        AbstractC2946u abstractC2946uG = y.g(x0Var);
        p026bb.n.f(abstractC2946uG, "toDescriptorVisibility(...)");
        return abstractC2946uG;
    }
}
