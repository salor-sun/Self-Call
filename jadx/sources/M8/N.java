package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class N {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9830c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9832b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public N(int i10, int i11) {
        this.f9831a = i10;
        this.f9832b = i11;
    }

    public final Map a() {
        return Na.O.l(Ma.v.a("__typename", "InstallmentPlanDetailsAndroid"), Ma.v.a("commitmentPaymentsCount", Integer.valueOf(this.f9831a)), Ma.v.a("subsequentCommitmentPaymentsCount", Integer.valueOf(this.f9832b)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n10 = (N) obj;
        return this.f9831a == n10.f9831a && this.f9832b == n10.f9832b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f9831a) * 31) + Integer.hashCode(this.f9832b);
    }

    public String toString() {
        return "InstallmentPlanDetailsAndroid(commitmentPaymentsCount=" + this.f9831a + ", subsequentCommitmentPaymentsCount=" + this.f9832b + ")";
    }
}
