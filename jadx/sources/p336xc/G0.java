package p336xc;

import Cc.AbstractC0714l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class G0 extends J {
    @Override // p336xc.J
    public J X0(int i10, String str) {
        AbstractC0714l.a(i10);
        return AbstractC0714l.b(this, str);
    }

    public abstract G0 Z0();

    protected final String a1() {
        G0 g0Z0;
        G0 g0C = C3134c0.c();
        if (this == g0C) {
            return "Dispatchers.Main";
        }
        try {
            g0Z0 = g0C.Z0();
        } catch (UnsupportedOperationException unused) {
            g0Z0 = null;
        }
        if (this == g0Z0) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}
