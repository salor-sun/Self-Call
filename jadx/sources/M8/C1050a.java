package M8;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1050a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0152a f10166n = new C0152a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Boolean f10167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Double f10170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Double f10172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f10173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f10174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f10175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f10176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final double f10177k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f10178l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Boolean f10179m;

    /* JADX INFO: renamed from: M8.a$a, reason: collision with other inner class name */
    public static final class C0152a {
        public /* synthetic */ C0152a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0152a() {
        }
    }

    public C1050a(Boolean bool, String str, String str2, Double d10, String str3, Double d11, boolean z10, String str4, String str5, String str6, AbstractC1125q1 abstractC1125q1, double d12, String str7, Boolean bool2) {
        p026bb.n.g(str4, "productId");
        p026bb.n.g(str7, "transactionId");
        this.f10167a = bool;
        this.f10168b = str;
        this.f10169c = str2;
        this.f10170d = d10;
        this.f10171e = str3;
        this.f10172f = d11;
        this.f10173g = z10;
        this.f10174h = str4;
        this.f10175i = str5;
        this.f10176j = str6;
        this.f10177k = d12;
        this.f10178l = str7;
        this.f10179m = bool2;
    }

    public final Map a() {
        return Na.O.l(Ma.v.a("__typename", "ActiveSubscription"), Ma.v.a("autoRenewingAndroid", this.f10167a), Ma.v.a("basePlanIdAndroid", this.f10168b), Ma.v.a("currentPlanId", this.f10169c), Ma.v.a("daysUntilExpirationIOS", this.f10170d), Ma.v.a("environmentIOS", this.f10171e), Ma.v.a("expirationDateIOS", this.f10172f), Ma.v.a("isActive", Boolean.valueOf(this.f10173g)), Ma.v.a("productId", this.f10174h), Ma.v.a("purchaseToken", this.f10175i), Ma.v.a("purchaseTokenAndroid", this.f10176j), Ma.v.a("renewalInfoIOS", null), Ma.v.a("transactionDate", Double.valueOf(this.f10177k)), Ma.v.a("transactionId", this.f10178l), Ma.v.a("willExpireSoon", this.f10179m));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1050a)) {
            return false;
        }
        C1050a c1050a = (C1050a) obj;
        return p026bb.n.c(this.f10167a, c1050a.f10167a) && p026bb.n.c(this.f10168b, c1050a.f10168b) && p026bb.n.c(this.f10169c, c1050a.f10169c) && p026bb.n.c(this.f10170d, c1050a.f10170d) && p026bb.n.c(this.f10171e, c1050a.f10171e) && p026bb.n.c(this.f10172f, c1050a.f10172f) && this.f10173g == c1050a.f10173g && p026bb.n.c(this.f10174h, c1050a.f10174h) && p026bb.n.c(this.f10175i, c1050a.f10175i) && p026bb.n.c(this.f10176j, c1050a.f10176j) && p026bb.n.c(null, null) && Double.compare(this.f10177k, c1050a.f10177k) == 0 && p026bb.n.c(this.f10178l, c1050a.f10178l) && p026bb.n.c(this.f10179m, c1050a.f10179m);
    }

    public int hashCode() {
        Boolean bool = this.f10167a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.f10168b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f10169c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d10 = this.f10170d;
        int iHashCode4 = (iHashCode3 + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str3 = this.f10171e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d11 = this.f10172f;
        int iHashCode6 = (((((iHashCode5 + (d11 == null ? 0 : d11.hashCode())) * 31) + Boolean.hashCode(this.f10173g)) * 31) + this.f10174h.hashCode()) * 31;
        String str4 = this.f10175i;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f10176j;
        int iHashCode8 = (((((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 961) + Double.hashCode(this.f10177k)) * 31) + this.f10178l.hashCode()) * 31;
        Boolean bool2 = this.f10179m;
        return iHashCode8 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "ActiveSubscription(autoRenewingAndroid=" + this.f10167a + ", basePlanIdAndroid=" + this.f10168b + ", currentPlanId=" + this.f10169c + ", daysUntilExpirationIOS=" + this.f10170d + ", environmentIOS=" + this.f10171e + ", expirationDateIOS=" + this.f10172f + ", isActive=" + this.f10173g + ", productId=" + this.f10174h + ", purchaseToken=" + this.f10175i + ", purchaseTokenAndroid=" + this.f10176j + ", renewalInfoIOS=" + ((Object) null) + ", transactionDate=" + this.f10177k + ", transactionId=" + this.f10178l + ", willExpireSoon=" + this.f10179m + ")";
    }

    public /* synthetic */ C1050a(Boolean bool, String str, String str2, Double d10, String str3, Double d11, boolean z10, String str4, String str5, String str6, AbstractC1125q1 abstractC1125q1, double d12, String str7, Boolean bool2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : d10, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : d11, z10, str4, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? null : str5, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? null : str6, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : abstractC1125q1, d12, str7, (i10 & 8192) != 0 ? null : bool2);
    }
}
