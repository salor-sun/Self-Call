package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class E1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f9679f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B1 f9680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1 f9682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f9683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final D1 f9684e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final E1 a(Map map) {
            p026bb.n.g(map, "json");
            Object obj = map.get("amazon");
            Map map2 = obj instanceof Map ? (Map) obj : null;
            B1 b1A = map2 != null ? B1.f9660d.a(map2) : null;
            Object obj2 = map.get("apiKey");
            String str = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = map.get("apple");
            Map map3 = obj3 instanceof Map ? (Map) obj3 : null;
            C1 c1A = map3 != null ? C1.f9665b.a(map3) : null;
            Object obj4 = map.get("baseUrl");
            String str2 = obj4 instanceof String ? (String) obj4 : null;
            Object obj5 = map.get("google");
            Map map4 = obj5 instanceof Map ? (Map) obj5 : null;
            return new E1(b1A, str, c1A, str2, map4 != null ? D1.f9668b.a(map4) : null);
        }

        private a() {
        }
    }

    public E1(B1 b10, String str, C1 c10, String str2, D1 d10) {
        this.f9680a = b10;
        this.f9681b = str;
        this.f9682c = c10;
        this.f9683d = str2;
        this.f9684e = d10;
    }

    public final B1 a() {
        return this.f9680a;
    }

    public final String b() {
        return this.f9681b;
    }

    public final C1 c() {
        return this.f9682c;
    }

    public final String d() {
        return this.f9683d;
    }

    public final D1 e() {
        return this.f9684e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E1)) {
            return false;
        }
        E1 e10 = (E1) obj;
        return p026bb.n.c(this.f9680a, e10.f9680a) && p026bb.n.c(this.f9681b, e10.f9681b) && p026bb.n.c(this.f9682c, e10.f9682c) && p026bb.n.c(this.f9683d, e10.f9683d) && p026bb.n.c(this.f9684e, e10.f9684e);
    }

    public int hashCode() {
        B1 b10 = this.f9680a;
        int iHashCode = (b10 == null ? 0 : b10.hashCode()) * 31;
        String str = this.f9681b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C1 c10 = this.f9682c;
        int iHashCode3 = (iHashCode2 + (c10 == null ? 0 : c10.hashCode())) * 31;
        String str2 = this.f9683d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        D1 d10 = this.f9684e;
        return iHashCode4 + (d10 != null ? d10.hashCode() : 0);
    }

    public String toString() {
        return "RequestVerifyPurchaseWithIapkitProps(amazon=" + this.f9680a + ", apiKey=" + this.f9681b + ", apple=" + this.f9682c + ", baseUrl=" + this.f9683d + ", google=" + this.f9684e + ")";
    }
}
