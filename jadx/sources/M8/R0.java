package M8;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class R0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9906c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f9907d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9909b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public R0(List list, String str) {
        p026bb.n.g(list, "products");
        p026bb.n.g(str, "purchaseToken");
        this.f9908a = list;
        this.f9909b = str;
    }

    public final Map a() {
        return Na.O.l(Ma.v.a("__typename", "PendingPurchaseUpdateAndroid"), Ma.v.a("products", this.f9908a), Ma.v.a("purchaseToken", this.f9909b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R0)) {
            return false;
        }
        R0 r10 = (R0) obj;
        return p026bb.n.c(this.f9908a, r10.f9908a) && p026bb.n.c(this.f9909b, r10.f9909b);
    }

    public int hashCode() {
        return (this.f9908a.hashCode() * 31) + this.f9909b.hashCode();
    }

    public String toString() {
        return "PendingPurchaseUpdateAndroid(products=" + this.f9908a + ", purchaseToken=" + this.f9909b + ")";
    }
}
