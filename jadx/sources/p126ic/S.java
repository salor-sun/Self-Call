package p126ic;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p027bc.k;
import p140jc.g;
import p140jc.t;
import p182mc.i;
import p265sb.a;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class S implements a, i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f37832q;

    public /* synthetic */ S(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final int R0() {
        return W.a(this) ? super.hashCode() : (((U0().hashCode() * 31) + S0().hashCode()) * 31) + (V0() ? 1 : 0);
    }

    public abstract List S0();

    public abstract r0 T0();

    public abstract v0 U0();

    public abstract boolean V0();

    public abstract S W0(g gVar);

    public abstract M0 X0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s10 = (S) obj;
        return V0() == s10.V0() && t.f38435a.a(X0(), s10.X0());
    }

    @Override // p265sb.a
    public h getAnnotations() {
        return AbstractC2556t.a(T0());
    }

    public final int hashCode() {
        int i10 = this.f37832q;
        if (i10 != 0) {
            return i10;
        }
        int iR0 = R0();
        this.f37832q = iR0;
        return iR0;
    }

    public abstract k q();

    private S() {
    }
}
