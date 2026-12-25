package p126ic;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p196nc.d;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.h0;
import p251rb.m0;
import p293ub.U;

/* JADX INFO: loaded from: classes2.dex */
public abstract class C {
    private static /* synthetic */ void a(int i10) {
        String str = i10 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 4 ? 3 : 2];
        switch (i10) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i10 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i10 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    public static G0 b(List list, E0 e10, InterfaceC2939m interfaceC2939m, List list2) {
        if (list == null) {
            a(0);
        }
        if (e10 == null) {
            a(1);
        }
        if (interfaceC2939m == null) {
            a(2);
        }
        if (list2 == null) {
            a(3);
        }
        G0 g0C = c(list, e10, interfaceC2939m, list2, null);
        if (g0C != null) {
            return g0C;
        }
        throw new AssertionError("Substitution failed");
    }

    public static G0 c(List list, E0 e10, InterfaceC2939m interfaceC2939m, List list2, boolean[] zArr) {
        if (list == null) {
            a(5);
        }
        if (e10 == null) {
            a(6);
        }
        if (interfaceC2939m == null) {
            a(7);
        }
        if (list2 == null) {
            a(8);
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            m0 m0Var = (m0) it.next();
            U uW0 = U.W0(interfaceC2939m, m0Var.getAnnotations(), m0Var.C(), m0Var.o(), m0Var.getName(), i10, h0.f42540a, m0Var.R());
            map.put(m0Var.n(), new D0(uW0.r()));
            map2.put(m0Var, uW0);
            list2.add(uW0);
            i10++;
        }
        w0 w0VarJ = w0.j(map);
        G0 g0H = G0.h(e10, w0VarJ);
        G0 g0H2 = G0.h(e10.h(), w0VarJ);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            m0 m0Var2 = (m0) it2.next();
            U u10 = (U) map2.get(m0Var2);
            for (S s10 : m0Var2.getUpperBounds()) {
                InterfaceC2934h interfaceC2934hR = s10.U0().r();
                S sP = (((interfaceC2934hR instanceof m0) && d.p((m0) interfaceC2934hR)) ? g0H : g0H2).p(s10, N0.OUT_VARIANCE);
                if (sP == null) {
                    return null;
                }
                if (sP != s10 && zArr != null) {
                    zArr[0] = true;
                }
                u10.T0(sP);
            }
            u10.c1();
        }
        return g0H;
    }
}
