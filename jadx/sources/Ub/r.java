package Ub;

import Ma.D;
import Na.AbstractC1199u;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.jvm.functions.Function1;
import p251rb.InterfaceC2927a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r {
    public static final Collection b(Collection collection, Function1 function1) {
        p026bb.n.g(collection, "<this>");
        p026bb.n.g(function1, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        p266sc.k kVarA = p266sc.k.f43166s.a();
        while (!linkedList.isEmpty()) {
            Object objJ0 = AbstractC1199u.j0(linkedList);
            p266sc.k kVarA2 = p266sc.k.f43166s.a();
            Collection collectionP = o.p(objJ0, linkedList, function1, new q(kVarA2));
            p026bb.n.f(collectionP, "extractMembersOverridableInBothWays(...)");
            if (collectionP.size() == 1 && kVarA2.isEmpty()) {
                Object objH0 = AbstractC1199u.H0(collectionP);
                p026bb.n.f(objH0, "single(...)");
                kVarA.add(objH0);
            } else {
                Object objL = o.L(collectionP, function1);
                InterfaceC2927a interfaceC2927a = (InterfaceC2927a) function1.c(objL);
                for (Object obj : collectionP) {
                    p026bb.n.d(obj);
                    if (!o.B(interfaceC2927a, (InterfaceC2927a) function1.c(obj))) {
                        kVarA2.add(obj);
                    }
                }
                if (!kVarA2.isEmpty()) {
                    kVarA.addAll(kVarA2);
                }
                kVarA.add(objL);
            }
        }
        return kVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D c(p266sc.k kVar, Object obj) {
        p026bb.n.d(obj);
        kVar.add(obj);
        return D.f10906a;
    }
}
