package p044d0;

import Ma.n;
import Z.e;
import Z.g;
import Z.i;
import Z.k;
import p001a0.k0;
import p029c0.f;

/* JADX INFO: renamed from: d0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2333e {
    public static final void a(f fVar, C2331c c2331c) {
        c2331c.h(fVar.T0().F(), fVar.T0().H());
    }

    public static final void b(C2331c c2331c, k0 k0Var) {
        if (k0Var instanceof k0.b) {
            k0.b bVar = (k0.b) k0Var;
            long jE = e.e((((long) Float.floatToRawIntBits(bVar.b().e())) << 32) | (((long) Float.floatToRawIntBits(bVar.b().h())) & 4294967295L));
            g gVarB = bVar.b();
            float f10 = gVarB.f() - gVarB.e();
            g gVarB2 = bVar.b();
            c2331c.T(jE, k.d((((long) Float.floatToRawIntBits(gVarB2.c() - gVarB2.h())) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32)));
            return;
        }
        if (k0Var instanceof k0.a) {
            c2331c.Q(((k0.a) k0Var).b());
            return;
        }
        if (!(k0Var instanceof k0.c)) {
            throw new n();
        }
        k0.c cVar = (k0.c) k0Var;
        if (cVar.c() != null) {
            c2331c.Q(cVar.c());
            return;
        }
        i iVarB = cVar.b();
        long jE2 = e.e((((long) Float.floatToRawIntBits(iVarB.e())) << 32) | (((long) Float.floatToRawIntBits(iVarB.g())) & 4294967295L));
        float fJ = iVarB.j();
        c2331c.Y(jE2, k.d((((long) Float.floatToRawIntBits(iVarB.d())) & 4294967295L) | (Float.floatToRawIntBits(fJ) << 32)), Float.intBitsToFloat((int) (iVarB.b() >> 32)));
    }
}
