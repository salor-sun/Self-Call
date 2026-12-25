package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class F1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f9695d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f9697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G f9698c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public F1(boolean z10, H h10, G g10) {
        p026bb.n.g(h10, "state");
        p026bb.n.g(g10, "store");
        this.f9696a = z10;
        this.f9697b = h10;
        this.f9698c = g10;
    }

    public final Map a() {
        return Na.O.l(Ma.v.a("__typename", "RequestVerifyPurchaseWithIapkitResult"), Ma.v.a("isValid", Boolean.valueOf(this.f9696a)), Ma.v.a("state", this.f9697b.f()), Ma.v.a("store", this.f9698c.g()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F1)) {
            return false;
        }
        F1 f10 = (F1) obj;
        return this.f9696a == f10.f9696a && this.f9697b == f10.f9697b && this.f9698c == f10.f9698c;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f9696a) * 31) + this.f9697b.hashCode()) * 31) + this.f9698c.hashCode();
    }

    public String toString() {
        return "RequestVerifyPurchaseWithIapkitResult(isValid=" + this.f9696a + ", state=" + this.f9697b + ", store=" + this.f9698c + ")";
    }
}
