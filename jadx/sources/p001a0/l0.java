package p001a0;

import Ma.n;
import Z.a;
import Z.e;
import Z.i;
import Z.k;
import p029c0.f;
import p029c0.g;
import p029c0.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class l0 {
    public static final void a(f fVar, k0 k0Var, P p10, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10) {
        if (k0Var instanceof k0.b) {
            Z.g gVarB = ((k0.b) k0Var).b();
            fVar.w0(p10, g(gVarB), e(gVarB), f10, gVar, abstractC1627a0, i10);
            return;
        }
        if (!(k0Var instanceof k0.c)) {
            if (!(k0Var instanceof k0.a)) {
                throw new n();
            }
            fVar.W0(((k0.a) k0Var).b(), p10, f10, gVar, abstractC1627a0, i10);
            return;
        }
        k0.c cVar = (k0.c) k0Var;
        o0 o0VarC = cVar.c();
        if (o0VarC != null) {
            fVar.W0(o0VarC, p10, f10, gVar, abstractC1627a0, i10);
            return;
        }
        i iVarB = cVar.b();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (iVarB.b() >> 32));
        fVar.W(p10, h(iVarB), f(iVarB), a.b((((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), f10, gVar, abstractC1627a0, i10);
    }

    public static /* synthetic */ void b(f fVar, k0 k0Var, P p10, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i11 & 8) != 0) {
            gVar = j.f27566a;
        }
        g gVar2 = gVar;
        if ((i11 & 16) != 0) {
            abstractC1627a0 = null;
        }
        AbstractC1627a0 abstractC1627a1 = abstractC1627a0;
        if ((i11 & 32) != 0) {
            i10 = f.f27561h.a();
        }
        a(fVar, k0Var, p10, f11, gVar2, abstractC1627a1, i10);
    }

    public static final void c(f fVar, k0 k0Var, long j10, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10) {
        if (k0Var instanceof k0.b) {
            Z.g gVarB = ((k0.b) k0Var).b();
            fVar.R0(j10, g(gVarB), e(gVarB), f10, gVar, abstractC1627a0, i10);
            return;
        }
        if (!(k0Var instanceof k0.c)) {
            if (!(k0Var instanceof k0.a)) {
                throw new n();
            }
            fVar.i1(((k0.a) k0Var).b(), j10, f10, gVar, abstractC1627a0, i10);
            return;
        }
        k0.c cVar = (k0.c) k0Var;
        o0 o0VarC = cVar.c();
        if (o0VarC != null) {
            fVar.i1(o0VarC, j10, f10, gVar, abstractC1627a0, i10);
            return;
        }
        i iVarB = cVar.b();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (iVarB.b() >> 32));
        fVar.U0(j10, h(iVarB), f(iVarB), a.b((((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), gVar, f10, abstractC1627a0, i10);
    }

    public static /* synthetic */ void d(f fVar, k0 k0Var, long j10, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i11 & 8) != 0) {
            gVar = j.f27566a;
        }
        g gVar2 = gVar;
        if ((i11 & 16) != 0) {
            abstractC1627a0 = null;
        }
        c(fVar, k0Var, j10, f11, gVar2, abstractC1627a0, (i11 & 32) != 0 ? f.f27561h.a() : i10);
    }

    private static final long e(Z.g gVar) {
        float f10 = gVar.f() - gVar.e();
        return k.d((((long) Float.floatToRawIntBits(gVar.c() - gVar.h())) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }

    private static final long f(i iVar) {
        float fJ = iVar.j();
        float fD = iVar.d();
        return k.d((((long) Float.floatToRawIntBits(fJ)) << 32) | (((long) Float.floatToRawIntBits(fD)) & 4294967295L));
    }

    private static final long g(Z.g gVar) {
        float fE = gVar.e();
        float fH = gVar.h();
        return e.e((((long) Float.floatToRawIntBits(fE)) << 32) | (((long) Float.floatToRawIntBits(fH)) & 4294967295L));
    }

    private static final long h(i iVar) {
        float fE = iVar.e();
        float fG = iVar.g();
        return e.e((((long) Float.floatToRawIntBits(fE)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L));
    }
}
