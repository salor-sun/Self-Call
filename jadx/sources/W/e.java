package W;

import kotlin.jvm.functions.Function1;
import p170m0.i;
import p170m0.j;
import p198o0.AbstractC2703k;
import p198o0.E0;
import p198o0.F0;
import p198o0.G0;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(d dVar, long j10) {
        if (!dVar.e0().t1()) {
            return false;
        }
        i iVarV = AbstractC2703k.l(dVar).v();
        if (!iVarV.a()) {
            return false;
        }
        long jE = j.e(iVarV);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jE >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jE & 4294967295L));
        float fT1 = ((int) (dVar.T1() >> 32)) + fIntBitsToFloat;
        float fT2 = ((int) (dVar.T1() & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j10 >> 32));
        if (fIntBitsToFloat <= fIntBitsToFloat3 && fIntBitsToFloat3 <= fT1) {
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j10 & 4294967295L));
            if (fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= fT2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(f fVar, b bVar) {
        fVar.l0(bVar);
        fVar.U(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(F0 f10, Function1 function1) {
        if (function1.c(f10) != E0.ContinueTraversal) {
            return;
        }
        G0.d(f10, function1);
    }
}
