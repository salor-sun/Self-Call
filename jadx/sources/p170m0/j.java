package p170m0;

import Z.e;
import Z.g;
import p198o0.AbstractC2691d0;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final g a(i iVar) {
        g gVarB0;
        i iVarX = iVar.X();
        return (iVarX == null || (gVarB0 = i.b0(iVarX, iVar, false, 2, null)) == null) ? new g(0.0f, 0.0f, (int) (iVar.g() >> 32), (int) (iVar.g() & 4294967295L)) : gVarB0;
    }

    public static final g b(i iVar) {
        return i.b0(d(iVar), iVar, false, 2, null);
    }

    public static final g c(i iVar) {
        i iVarD = d(iVar);
        float fG = (int) (iVarD.g() >> 32);
        float fG2 = (int) (iVarD.g() & 4294967295L);
        g gVarB0 = i.b0(iVarD, iVar, false, 2, null);
        float fE = gVarB0.e();
        if (fE < 0.0f) {
            fE = 0.0f;
        }
        if (fE > fG) {
            fE = fG;
        }
        float fH = gVarB0.h();
        if (fH < 0.0f) {
            fH = 0.0f;
        }
        if (fH > fG2) {
            fH = fG2;
        }
        float f10 = gVarB0.f();
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 <= fG) {
            fG = f10;
        }
        float fC = gVarB0.c();
        float f11 = fC >= 0.0f ? fC : 0.0f;
        if (f11 <= fG2) {
            fG2 = f11;
        }
        if (fE == fG || fH == fG2) {
            return g.f19054e.a();
        }
        long jQ = iVarD.Q(e.e((((long) Float.floatToRawIntBits(fE)) << 32) | (((long) Float.floatToRawIntBits(fH)) & 4294967295L)));
        long jQ2 = iVarD.Q(e.e((((long) Float.floatToRawIntBits(fH)) & 4294967295L) | (((long) Float.floatToRawIntBits(fG)) << 32)));
        long jQ3 = iVarD.Q(e.e((((long) Float.floatToRawIntBits(fG)) << 32) | (((long) Float.floatToRawIntBits(fG2)) & 4294967295L)));
        long jQ4 = iVarD.Q(e.e((((long) Float.floatToRawIntBits(fG2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fE)) << 32)));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jQ >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jQ2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jQ4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jQ3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jQ & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jQ2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jQ4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jQ3 & 4294967295L));
        return new g(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static final i d(i iVar) {
        i iVar2;
        i iVarX = iVar.X();
        while (true) {
            i iVar3 = iVarX;
            iVar2 = iVar;
            iVar = iVar3;
            if (iVar == null) {
                break;
            }
            iVarX = iVar.X();
        }
        AbstractC2691d0 abstractC2691d0 = iVar2 instanceof AbstractC2691d0 ? (AbstractC2691d0) iVar2 : null;
        if (abstractC2691d0 == null) {
            return iVar2;
        }
        AbstractC2691d0 abstractC2691d0T2 = abstractC2691d0.t2();
        while (true) {
            AbstractC2691d0 abstractC2691d1 = abstractC2691d0T2;
            AbstractC2691d0 abstractC2691d2 = abstractC2691d0;
            abstractC2691d0 = abstractC2691d1;
            if (abstractC2691d0 == null) {
                return abstractC2691d2;
            }
            abstractC2691d0T2 = abstractC2691d0.t2();
        }
    }

    public static final long e(i iVar) {
        return iVar.d0(e.f19049b.c());
    }

    public static final long f(i iVar) {
        return iVar.z(e.f19049b.c());
    }
}
