package p139jb;

import Na.O;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p125ib.d;
import p125ib.g;
import p125ib.j;
import p125ib.m;
import p167lb.A;
import p167lb.C2624i0;
import p167lb.X;
import p251rb.InterfaceC2938l;
import p251rb.InterfaceC2951z;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final Object a(d dVar) {
        n.g(dVar, "<this>");
        Iterator it = dVar.i().iterator();
        Object obj = null;
        boolean z10 = false;
        Object obj2 = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z10) {
                    break;
                }
                obj = obj2;
                break;
            }
            Object next = it.next();
            List listB = ((g) next).b();
            if (listB == null || !listB.isEmpty()) {
                Iterator it2 = listB.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!((j) it2.next()).C()) {
                        }
                    }
                }
            }
            if (z10) {
                break;
            }
            z10 = true;
            obj2 = next;
        }
        g gVar = (g) obj;
        if (gVar != null) {
            return gVar.u(O.i());
        }
        throw new IllegalArgumentException("Class should have a single no-arg constructor: " + dVar);
    }

    public static final Collection b(d dVar) {
        n.g(dVar, "<this>");
        Collection collectionL = ((X.a) ((X) dVar).f0().getValue()).L();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionL) {
            A a10 = (A) obj;
            if (f(a10) && (a10 instanceof m)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final Collection c(d dVar) {
        n.g(dVar, "<this>");
        Collection collectionH = ((X.a) ((X) dVar).f0().getValue()).H();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionH) {
            A a10 = (A) obj;
            if (f(a10) && (a10 instanceof m)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final g d(d dVar) {
        Object next;
        n.g(dVar, "<this>");
        Iterator it = ((X) dVar).i().iterator();
        while (it.hasNext()) {
            next = it.next();
            g gVar = (g) next;
            n.e(gVar, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl");
            InterfaceC2951z interfaceC2951zJ0 = ((C2624i0) gVar).j0();
            n.e(interfaceC2951zJ0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ConstructorDescriptor");
            if (((InterfaceC2938l) interfaceC2951zJ0).h0()) {
                return (g) next;
            }
        }
        next = null;
        return (g) next;
    }

    private static final boolean e(A a10) {
        return a10.j0().T() != null;
    }

    private static final boolean f(A a10) {
        return !e(a10);
    }
}
