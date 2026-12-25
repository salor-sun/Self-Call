package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class D1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f9668b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9669a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final D1 a(Map map) {
            p026bb.n.g(map, "json");
            Object obj = map.get("purchaseToken");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                return null;
            }
            return new D1(str);
        }

        private a() {
        }
    }

    public D1(String str) {
        p026bb.n.g(str, "purchaseToken");
        this.f9669a = str;
    }

    public final String a() {
        return this.f9669a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof D1) && p026bb.n.c(this.f9669a, ((D1) obj).f9669a);
    }

    public int hashCode() {
        return this.f9669a.hashCode();
    }

    public String toString() {
        return "RequestVerifyPurchaseWithIapkitGoogleProps(purchaseToken=" + this.f9669a + ")";
    }
}
