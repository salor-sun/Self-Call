package O4;

import Na.AbstractC1199u;
import Na.O;
import java.util.LinkedHashMap;
import java.util.Map;
import p111hb.f;
import p111hb.g;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12263a;

    public c(int i10) {
        this.f12263a = i10;
    }

    public final Map a(int i10, int i11, int i12) {
        float fD = g.d(g.i(g.e(i12, 1), this.f12263a) * b(i10), 0.0f);
        float f10 = i11;
        float fH = f10 / g.h(fD, f10);
        int i13 = 0;
        f fVarQ = g.q(0, i11);
        LinkedHashMap linkedHashMap = new LinkedHashMap(g.e(O.e(AbstractC1199u.w(fVarQ, 10)), 16));
        for (Object obj : fVarQ) {
            int iIntValue = ((Number) obj).intValue();
            if (((int) (iIntValue % fH)) == 0) {
                i13 = iIntValue;
            }
            linkedHashMap.put(obj, Integer.valueOf(i13));
        }
        return linkedHashMap;
    }

    public final float b(int i10) {
        return i10 / 1000.0f;
    }
}
