package Ib;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p126ic.H0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t0 {
    public static final C0936h a(C0936h c0936h, Collection collection, boolean z10, boolean z11, boolean z12) {
        EnumC0939k enumC0939kE;
        p026bb.n.g(c0936h, "<this>");
        p026bb.n.g(collection, "superQualifiers");
        Collection collection2 = collection;
        ArrayList arrayList = new ArrayList();
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            EnumC0939k enumC0939kB = b((C0936h) it.next());
            if (enumC0939kB != null) {
                arrayList.add(enumC0939kB);
            }
        }
        EnumC0939k enumC0939kE2 = e(AbstractC1199u.Y0(arrayList), b(c0936h), z10);
        if (enumC0939kE2 == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = collection2.iterator();
            while (it2.hasNext()) {
                EnumC0939k enumC0939kF = ((C0936h) it2.next()).f();
                if (enumC0939kF != null) {
                    arrayList2.add(enumC0939kF);
                }
            }
            enumC0939kE = e(AbstractC1199u.Y0(arrayList2), c0936h.f(), z10);
        } else {
            enumC0939kE = enumC0939kE2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = collection2.iterator();
        while (it3.hasNext()) {
            EnumC0937i enumC0937iE = ((C0936h) it3.next()).e();
            if (enumC0937iE != null) {
                arrayList3.add(enumC0937iE);
            }
        }
        EnumC0937i enumC0937i = (EnumC0937i) f(AbstractC1199u.Y0(arrayList3), EnumC0937i.MUTABLE, EnumC0937i.READ_ONLY, c0936h.e(), z10);
        if (enumC0939kE == null || z12 || (z11 && enumC0939kE == EnumC0939k.NULLABLE)) {
            enumC0939kE = null;
        }
        boolean z13 = false;
        boolean z14 = enumC0939kE != null && enumC0939kE2 == null;
        if (enumC0939kE == EnumC0939k.NOT_NULL) {
            if (d(c0936h, z14)) {
                z13 = true;
                break;
            }
            if (!collection2.isEmpty()) {
                Iterator it4 = collection2.iterator();
                while (it4.hasNext()) {
                    if (d((C0936h) it4.next(), z14)) {
                        z13 = true;
                        break;
                    }
                }
            }
        }
        return new C0936h(enumC0939kE, enumC0937i, z13, z14);
    }

    private static final EnumC0939k b(C0936h c0936h) {
        if (c0936h.g()) {
            return null;
        }
        return c0936h.f();
    }

    public static final boolean c(H0 h10, p182mc.i iVar) {
        p026bb.n.g(h10, "<this>");
        p026bb.n.g(iVar, "type");
        Qb.c cVar = Ab.I.f529v;
        p026bb.n.f(cVar, "ENHANCED_NULLABILITY_ANNOTATION");
        return h10.H0(iVar, cVar);
    }

    private static final boolean d(C0936h c0936h, boolean z10) {
        return c0936h.g() == z10 && c0936h.d();
    }

    private static final EnumC0939k e(Set set, EnumC0939k enumC0939k, boolean z10) {
        EnumC0939k enumC0939k2 = EnumC0939k.FORCE_FLEXIBILITY;
        return enumC0939k == enumC0939k2 ? enumC0939k2 : (EnumC0939k) f(set, EnumC0939k.NOT_NULL, EnumC0939k.NULLABLE, enumC0939k, z10);
    }

    private static final Object f(Set set, Object obj, Object obj2, Object obj3, boolean z10) {
        Set setY0;
        Object obj4;
        if (!z10) {
            if (obj3 != null && (setY0 = AbstractC1199u.Y0(Na.X.k(set, obj3))) != null) {
                set = setY0;
            }
            return AbstractC1199u.J0(set);
        }
        if (set.contains(obj)) {
            obj4 = obj;
        } else {
            obj4 = set.contains(obj2) ? obj2 : null;
        }
        if (p026bb.n.c(obj4, obj) && p026bb.n.c(obj3, obj2)) {
            return null;
        }
        return obj3 == null ? obj4 : obj3;
    }
}
