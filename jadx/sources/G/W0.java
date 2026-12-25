package G;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class W0 extends D {
    public W0(p012ab.a aVar) {
        super(aVar, null);
    }

    private final h2 f(X0 x10) {
        if (!x10.i()) {
            if (x10.c() != null) {
                return new P(x10.c());
            }
            return x10.f() != null ? new C0803a0(x10.f()) : new e2(x10.d());
        }
        InterfaceC0877z0 interfaceC0877z0F = x10.f();
        if (interfaceC0877z0F == null) {
            Object objG = x10.g();
            P1 p1E = x10.e();
            if (p1E == null) {
                p1E = Q1.k();
            }
            interfaceC0877z0F = Q1.e(objG, p1E);
        }
        return new C0803a0(interfaceC0877z0F);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[PHI: r5
      0x0034: PHI (r5v2 G.h2) = (r5v5 G.h2), (r5v6 G.h2) binds: [B:17:0x0044, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // G.D
    public h2 b(X0 x10, h2 h2Var) {
        h2 h2Var2;
        h2 h2Var3 = null;
        h2Var3 = null;
        h2Var3 = null;
        h2Var3 = null;
        h2Var3 = null;
        if (h2Var instanceof C0803a0) {
            if (x10.i()) {
                C0803a0 c0803a0 = (C0803a0) h2Var;
                c0803a0.b().setValue(x10.d());
                h2Var3 = c0803a0;
            }
        } else if (h2Var instanceof e2) {
            if (x10.j()) {
                e2 e2Var = (e2) h2Var;
                boolean zC = p026bb.n.c(x10.d(), e2Var.b());
                h2Var2 = e2Var;
                if (zC) {
                    h2Var3 = h2Var2;
                }
            }
        } else if (h2Var instanceof P) {
            Function1 function1C = x10.c();
            P p10 = (P) h2Var;
            Function1 function1B = p10.b();
            h2Var2 = p10;
            if (function1C == function1B) {
                h2Var3 = h2Var2;
            }
        }
        return h2Var3 == null ? f(x10) : h2Var3;
    }

    public abstract X0 c(Object obj);

    public final X0 d(Object obj) {
        return c(obj);
    }

    public final X0 e(Object obj) {
        return c(obj).h();
    }
}
