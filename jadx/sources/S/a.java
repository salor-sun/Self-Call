package S;

import G.AbstractC0824h0;
import G.C0805b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f15616a = new ArrayList();

    private final void a(AbstractC0824h0 abstractC0824h0, Object obj) {
        c cVarB = b(abstractC0824h0, obj);
        if (cVarB != null) {
            this.f15616a.add(cVarB);
        }
    }

    private final c b(AbstractC0824h0 abstractC0824h0, Object obj) {
        String strG = abstractC0824h0.g();
        w wVarE = strG != null ? x.e(strG) : null;
        if (wVarE == null) {
            return null;
        }
        if (obj == null) {
            return new c(wVarE, null);
        }
        ArrayList arrayListE = abstractC0824h0.e();
        if (arrayListE != null) {
            int size = arrayListE.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj2 = arrayListE.get(i10);
                if (p026bb.n.c(obj2, obj)) {
                    break;
                }
                h(obj2);
            }
        }
        return new c(wVarE, 0);
    }

    private final boolean c(AbstractC0824h0 abstractC0824h0, Object obj) {
        ArrayList arrayListE = abstractC0824h0.e();
        boolean z10 = false;
        if (arrayListE == null) {
            if (!abstractC0824h0.b()) {
                a(abstractC0824h0, null);
                return true;
            }
            int iD = abstractC0824h0.d();
            int iC = abstractC0824h0.c();
            if (obj instanceof Integer) {
                Number number = (Number) obj;
                int iIntValue = number.intValue();
                if ((iD <= iIntValue && iIntValue < iC) || (iD == iC && obj != null && iD == number.intValue())) {
                    z10 = true;
                }
                if (z10) {
                    a(abstractC0824h0, null);
                }
            }
            return z10;
        }
        int size = arrayListE.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj2 = arrayListE.get(i10);
            if (obj2 instanceof C0805b) {
                if (p026bb.n.c(obj2, obj)) {
                    a(abstractC0824h0, obj2);
                    return true;
                }
            } else {
                if (!(obj2 instanceof AbstractC0824h0)) {
                    throw new IllegalStateException(("Unexpected child source info " + obj2).toString());
                }
                if (c((AbstractC0824h0) obj2, obj)) {
                    a(abstractC0824h0, obj2);
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean e(AbstractC0824h0 abstractC0824h0) {
        String strG = abstractC0824h0.g();
        return strG != null && p308vc.q.N(strG, "C", false, 2, null);
    }

    private final AbstractC0824h0 h(Object obj) {
        if (obj instanceof C0805b) {
            return g((C0805b) obj);
        }
        if (obj instanceof AbstractC0824h0) {
            return (AbstractC0824h0) obj;
        }
        throw new IllegalStateException(("Unexpected child source info " + obj).toString());
    }

    public abstract int d(C0805b c0805b);

    public abstract AbstractC0824h0 g(C0805b c0805b);

    public final List i() {
        return this.f15616a;
    }

    public final void f(AbstractC0824h0 abstractC0824h0, Object obj) {
    }
}
