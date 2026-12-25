package M8;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class X0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f10141n = new a(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f10142o = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1134u f10143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final P f10146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f10148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f10149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final S0 f10150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f10151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f10152j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f10153k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C1127r1 f10154l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final P1 f10155m;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public X0(C1134u c1134u, String str, String str2, P p10, String str3, List list, String str4, S0 s10, String str5, String str6, String str7, C1127r1 c1127r1, P1 p11) {
        p026bb.n.g(str, "formattedPrice");
        p026bb.n.g(list, "offerTags");
        p026bb.n.g(str4, "offerToken");
        p026bb.n.g(str5, "priceAmountMicros");
        p026bb.n.g(str6, "priceCurrencyCode");
        this.f10143a = c1134u;
        this.f10144b = str;
        this.f10145c = str2;
        this.f10146d = p10;
        this.f10147e = str3;
        this.f10148f = list;
        this.f10149g = str4;
        this.f10150h = s10;
        this.f10151i = str5;
        this.f10152j = str6;
        this.f10153k = str7;
        this.f10154l = c1127r1;
        this.f10155m = p11;
    }

    public final Map a() {
        Pair pairA = Ma.v.a("__typename", "ProductAndroidOneTimePurchaseOfferDetail");
        C1134u c1134u = this.f10143a;
        Pair pairA2 = Ma.v.a("discountDisplayInfo", c1134u != null ? c1134u.a() : null);
        Pair pairA3 = Ma.v.a("formattedPrice", this.f10144b);
        Pair pairA4 = Ma.v.a("fullPriceMicros", this.f10145c);
        P p10 = this.f10146d;
        Pair pairA5 = Ma.v.a("limitedQuantityInfo", p10 != null ? p10.a() : null);
        Pair pairA6 = Ma.v.a("offerId", this.f10147e);
        Pair pairA7 = Ma.v.a("offerTags", this.f10148f);
        Pair pairA8 = Ma.v.a("offerToken", this.f10149g);
        S0 s10 = this.f10150h;
        Pair pairA9 = Ma.v.a("preorderDetailsAndroid", s10 != null ? s10.a() : null);
        Pair pairA10 = Ma.v.a("priceAmountMicros", this.f10151i);
        Pair pairA11 = Ma.v.a("priceCurrencyCode", this.f10152j);
        Pair pairA12 = Ma.v.a("purchaseOptionId", this.f10153k);
        C1127r1 c1127r1 = this.f10154l;
        Pair pairA13 = Ma.v.a("rentalDetailsAndroid", c1127r1 != null ? c1127r1.a() : null);
        P1 p11 = this.f10155m;
        return Na.O.l(pairA, pairA2, pairA3, pairA4, pairA5, pairA6, pairA7, pairA8, pairA9, pairA10, pairA11, pairA12, pairA13, Ma.v.a("validTimeWindow", p11 != null ? p11.a() : null));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X0)) {
            return false;
        }
        X0 x10 = (X0) obj;
        return p026bb.n.c(this.f10143a, x10.f10143a) && p026bb.n.c(this.f10144b, x10.f10144b) && p026bb.n.c(this.f10145c, x10.f10145c) && p026bb.n.c(this.f10146d, x10.f10146d) && p026bb.n.c(this.f10147e, x10.f10147e) && p026bb.n.c(this.f10148f, x10.f10148f) && p026bb.n.c(this.f10149g, x10.f10149g) && p026bb.n.c(this.f10150h, x10.f10150h) && p026bb.n.c(this.f10151i, x10.f10151i) && p026bb.n.c(this.f10152j, x10.f10152j) && p026bb.n.c(this.f10153k, x10.f10153k) && p026bb.n.c(this.f10154l, x10.f10154l) && p026bb.n.c(this.f10155m, x10.f10155m);
    }

    public int hashCode() {
        C1134u c1134u = this.f10143a;
        int iHashCode = (((c1134u == null ? 0 : c1134u.hashCode()) * 31) + this.f10144b.hashCode()) * 31;
        String str = this.f10145c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        P p10 = this.f10146d;
        int iHashCode3 = (iHashCode2 + (p10 == null ? 0 : p10.hashCode())) * 31;
        String str2 = this.f10147e;
        int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f10148f.hashCode()) * 31) + this.f10149g.hashCode()) * 31;
        S0 s10 = this.f10150h;
        int iHashCode5 = (((((iHashCode4 + (s10 == null ? 0 : s10.hashCode())) * 31) + this.f10151i.hashCode()) * 31) + this.f10152j.hashCode()) * 31;
        String str3 = this.f10153k;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1127r1 c1127r1 = this.f10154l;
        int iHashCode7 = (iHashCode6 + (c1127r1 == null ? 0 : c1127r1.hashCode())) * 31;
        P1 p11 = this.f10155m;
        return iHashCode7 + (p11 != null ? p11.hashCode() : 0);
    }

    public String toString() {
        return "ProductAndroidOneTimePurchaseOfferDetail(discountDisplayInfo=" + this.f10143a + ", formattedPrice=" + this.f10144b + ", fullPriceMicros=" + this.f10145c + ", limitedQuantityInfo=" + this.f10146d + ", offerId=" + this.f10147e + ", offerTags=" + this.f10148f + ", offerToken=" + this.f10149g + ", preorderDetailsAndroid=" + this.f10150h + ", priceAmountMicros=" + this.f10151i + ", priceCurrencyCode=" + this.f10152j + ", purchaseOptionId=" + this.f10153k + ", rentalDetailsAndroid=" + this.f10154l + ", validTimeWindow=" + this.f10155m + ")";
    }
}
