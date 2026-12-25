package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class B1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f9660d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f9662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9663c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final B1 a(Map map) {
            p026bb.n.g(map, "json");
            Object obj = map.get("receiptId");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = map.get("sandbox");
            Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
            Object obj3 = map.get("userId");
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            if (str == null) {
                return null;
            }
            return new B1(str, bool, str2);
        }

        private a() {
        }
    }

    public B1(String str, Boolean bool, String str2) {
        p026bb.n.g(str, "receiptId");
        this.f9661a = str;
        this.f9662b = bool;
        this.f9663c = str2;
    }

    public final String a() {
        return this.f9661a;
    }

    public final Boolean b() {
        return this.f9662b;
    }

    public final String c() {
        return this.f9663c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B1)) {
            return false;
        }
        B1 b10 = (B1) obj;
        return p026bb.n.c(this.f9661a, b10.f9661a) && p026bb.n.c(this.f9662b, b10.f9662b) && p026bb.n.c(this.f9663c, b10.f9663c);
    }

    public int hashCode() {
        int iHashCode = this.f9661a.hashCode() * 31;
        Boolean bool = this.f9662b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.f9663c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "RequestVerifyPurchaseWithIapkitAmazonProps(receiptId=" + this.f9661a + ", sandbox=" + this.f9662b + ", userId=" + this.f9663c + ")";
    }
}
