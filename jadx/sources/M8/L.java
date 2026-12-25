package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class L {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9802c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K f9804b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public L(String str, K k10) {
        p026bb.n.g(k10, "responseCode");
        this.f9803a = str;
        this.f9804b = k10;
    }

    public final Map a() {
        return Na.O.l(Ma.v.a("__typename", "InAppMessageResultAndroid"), Ma.v.a("purchaseToken", this.f9803a), Ma.v.a("responseCode", this.f9804b.f()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l10 = (L) obj;
        return p026bb.n.c(this.f9803a, l10.f9803a) && this.f9804b == l10.f9804b;
    }

    public int hashCode() {
        String str = this.f9803a;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.f9804b.hashCode();
    }

    public String toString() {
        return "InAppMessageResultAndroid(purchaseToken=" + this.f9803a + ", responseCode=" + this.f9804b + ")";
    }
}
