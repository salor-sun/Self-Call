package p126ic;

import java.util.List;
import p026bb.n;
import p027bc.k;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O0 extends S {
    public O0() {
        super(null);
    }

    @Override // p126ic.S
    public List S0() {
        return Y0().S0();
    }

    @Override // p126ic.S
    public r0 T0() {
        return Y0().T0();
    }

    @Override // p126ic.S
    public v0 U0() {
        return Y0().U0();
    }

    @Override // p126ic.S
    public boolean V0() {
        return Y0().V0();
    }

    @Override // p126ic.S
    public final M0 X0() {
        S sY0 = Y0();
        while (sY0 instanceof O0) {
            sY0 = ((O0) sY0).Y0();
        }
        n.e(sY0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (M0) sY0;
    }

    protected abstract S Y0();

    public abstract boolean Z0();

    @Override // p126ic.S
    public k q() {
        return Y0().q();
    }

    public String toString() {
        return Z0() ? Y0().toString() : "<Not computed yet>";
    }
}
