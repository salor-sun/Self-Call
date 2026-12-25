package S;

import G.A1;
import G.AbstractC0867w;
import G.AbstractC0873y;
import G.C0805b;
import G.C0855s;
import G.C0878z1;
import G.D1;
import Ma.D;
import Na.AbstractC1199u;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.B;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final List a(C0878z1 c0878z1) {
        if (c0878z1.i() || c0878z1.x() == 0) {
            return AbstractC1199u.l();
        }
        u uVar = new u(c0878z1);
        int iU = c0878z1.u();
        Object objValueOf = Integer.valueOf(c0878z1.y());
        while (iU >= 0) {
            uVar.f(c0878z1.z().O(iU), objValueOf);
            objValueOf = c0878z1.a(iU);
            iU = c0878z1.Q(iU);
        }
        return uVar.i();
    }

    public static final List b(D1 d10, Object obj, int i10, Integer num) {
        int iC0;
        if (d10.Y() || d10.b0() == 0) {
            return AbstractC1199u.l();
        }
        y yVar = new y(d10);
        if (num != null) {
            iC0 = num.intValue();
        } else {
            iC0 = d10.a0() < 0 ? d10.C0(i10) : d10.a0();
        }
        if (obj == null) {
            obj = Integer.valueOf(d10.i0(i10));
        }
        while (i10 >= 0) {
            yVar.f(d10.b1(i10), obj);
            obj = d10.B(i10);
            if (iC0 >= 0) {
                int i11 = iC0;
                iC0 = d10.C0(iC0);
                i10 = i11;
            } else {
                i10 = iC0;
            }
        }
        return yVar.i();
    }

    public static /* synthetic */ List c(D1 d10, Object obj, int i10, Integer num, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = null;
        }
        if ((i11 & 2) != 0) {
            i10 = d10.Z();
        }
        if ((i11 & 4) != 0) {
            num = null;
        }
        return b(d10, obj, i10, num);
    }

    public static final q d(A1 a10, Function1 function1) {
        C0878z1 c0878z1J = a10.J();
        try {
            B b10 = new B();
            while (b10.f27315q < a10.z()) {
                if (c0878z1J.K(b10.f27315q) && ((Boolean) function1.c(c0878z1J.M(b10.f27315q))).booleanValue()) {
                    q qVar = new q(b10.f27315q, null);
                    c0878z1J.d();
                    return qVar;
                }
                int iV = c0878z1J.V(b10.f27315q);
                for (int i10 = 0; i10 < iV; i10++) {
                    if (((Boolean) function1.c(c0878z1J.C(b10.f27315q, i10))).booleanValue()) {
                        q qVar2 = new q(b10.f27315q, Integer.valueOf(i10));
                        c0878z1J.d();
                        return qVar2;
                    }
                }
                b10.f27315q++;
            }
            D d10 = D.f10906a;
            c0878z1J.d();
            return null;
        } catch (Throwable th) {
            c0878z1J.d();
            throw th;
        }
    }

    public static final Integer e(A1 a10, AbstractC0873y abstractC0873y) {
        C0878z1 c0878z1J = a10.J();
        try {
            return f(c0878z1J, abstractC0873y, 0, c0878z1J.x());
        } finally {
            c0878z1J.d();
        }
    }

    private static final Integer f(C0878z1 c0878z1, AbstractC0873y abstractC0873y, int i10, int i11) {
        Integer numF;
        while (true) {
            if (i10 >= i11) {
                return null;
            }
            int iF = c0878z1.F(i10) + i10;
            if (c0878z1.G(i10) && c0878z1.D(i10) == 206 && p026bb.n.c(c0878z1.E(i10), AbstractC0867w.H())) {
                Object objC = c0878z1.C(i10, 0);
                C0855s.a aVar = objC instanceof C0855s.a ? (C0855s.a) objC : null;
                if (aVar != null && p026bb.n.c(aVar.b(), abstractC0873y)) {
                    return Integer.valueOf(i10);
                }
            }
            if (c0878z1.e(i10) && (numF = f(c0878z1, abstractC0873y, i10 + 1, iF)) != null) {
                return Integer.valueOf(numF.intValue());
            }
            i10 = iF;
        }
    }

    public static final List g(C0878z1 c0878z1, int i10, Object obj) {
        u uVar = new u(c0878z1);
        i10 = c0878z1.Q(i10);
        C0805b c0805bA = c0878z1.a(i10);
        while (i10 >= 0) {
            uVar.f(c0878z1.z().O(i10), obj);
            if (i10 >= 0) {
                C0805b c0805b = c0805bA;
                c0805bA = c0878z1.a(i10);
                i10 = c0878z1.Q(i10);
                obj = c0805b;
            } else {
                obj = c0805bA;
            }
        }
        return uVar.i();
    }
}
