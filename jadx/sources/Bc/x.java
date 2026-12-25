package Bc;

import Ac.G;

/* JADX INFO: loaded from: classes2.dex */
final class x extends Ac.x implements G {
    public x(int i10) {
        super(1, Integer.MAX_VALUE, p364zc.a.DROP_OLDEST);
        e(Integer.valueOf(i10));
    }

    @Override // Ac.G
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(((Number) N()).intValue());
        }
        return numValueOf;
    }

    public final boolean b0(int i10) {
        boolean zE;
        synchronized (this) {
            zE = e(Integer.valueOf(((Number) N()).intValue() + i10));
        }
        return zE;
    }
}
