package M8;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1067f1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f10251g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f10252h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N f10254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f10256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final U0 f10258f;

    /* JADX INFO: renamed from: M8.f1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1067f1(String str, N n10, String str2, List list, String str3, U0 u10) {
        p026bb.n.g(str, "basePlanId");
        p026bb.n.g(list, "offerTags");
        p026bb.n.g(str3, "offerToken");
        p026bb.n.g(u10, "pricingPhases");
        this.f10253a = str;
        this.f10254b = n10;
        this.f10255c = str2;
        this.f10256d = list;
        this.f10257e = str3;
        this.f10258f = u10;
    }

    public final Map a() {
        Pair pairA = Ma.v.a("__typename", "ProductSubscriptionAndroidOfferDetails");
        Pair pairA2 = Ma.v.a("basePlanId", this.f10253a);
        N n10 = this.f10254b;
        return Na.O.l(pairA, pairA2, Ma.v.a("installmentPlanDetails", n10 != null ? n10.a() : null), Ma.v.a("offerId", this.f10255c), Ma.v.a("offerTags", this.f10256d), Ma.v.a("offerToken", this.f10257e), Ma.v.a("pricingPhases", this.f10258f.a()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1067f1)) {
            return false;
        }
        C1067f1 c1067f1 = (C1067f1) obj;
        return p026bb.n.c(this.f10253a, c1067f1.f10253a) && p026bb.n.c(this.f10254b, c1067f1.f10254b) && p026bb.n.c(this.f10255c, c1067f1.f10255c) && p026bb.n.c(this.f10256d, c1067f1.f10256d) && p026bb.n.c(this.f10257e, c1067f1.f10257e) && p026bb.n.c(this.f10258f, c1067f1.f10258f);
    }

    public int hashCode() {
        int iHashCode = this.f10253a.hashCode() * 31;
        N n10 = this.f10254b;
        int iHashCode2 = (iHashCode + (n10 == null ? 0 : n10.hashCode())) * 31;
        String str = this.f10255c;
        return ((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.f10256d.hashCode()) * 31) + this.f10257e.hashCode()) * 31) + this.f10258f.hashCode();
    }

    public String toString() {
        return "ProductSubscriptionAndroidOfferDetails(basePlanId=" + this.f10253a + ", installmentPlanDetails=" + this.f10254b + ", offerId=" + this.f10255c + ", offerTags=" + this.f10256d + ", offerToken=" + this.f10257e + ", pricingPhases=" + this.f10258f + ")";
    }
}
