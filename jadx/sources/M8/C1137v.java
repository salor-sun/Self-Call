package M8;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1137v {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f10789q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f10790r = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f10796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final P f10797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f10798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f10799i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Integer f10800j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final S0 f10801k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final double f10802l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f10803m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final C1127r1 f10804n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final EnumC1140w f10805o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final P1 f10806p;

    /* JADX INFO: renamed from: M8.v$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1137v(String str, String str2, String str3, String str4, String str5, String str6, P p10, List list, String str7, Integer num, S0 s10, double d10, String str8, C1127r1 c1127r1, EnumC1140w enumC1140w, P1 p11) {
        p026bb.n.g(str, "currency");
        p026bb.n.g(str3, "displayPrice");
        p026bb.n.g(enumC1140w, "type");
        this.f10791a = str;
        this.f10792b = str2;
        this.f10793c = str3;
        this.f10794d = str4;
        this.f10795e = str5;
        this.f10796f = str6;
        this.f10797g = p10;
        this.f10798h = list;
        this.f10799i = str7;
        this.f10800j = num;
        this.f10801k = s10;
        this.f10802l = d10;
        this.f10803m = str8;
        this.f10804n = c1127r1;
        this.f10805o = enumC1140w;
        this.f10806p = p11;
    }

    public final Map a() {
        Pair pairA = Ma.v.a("__typename", "DiscountOffer");
        Pair pairA2 = Ma.v.a("currency", this.f10791a);
        Pair pairA3 = Ma.v.a("discountAmountMicrosAndroid", this.f10792b);
        Pair pairA4 = Ma.v.a("displayPrice", this.f10793c);
        Pair pairA5 = Ma.v.a("formattedDiscountAmountAndroid", this.f10794d);
        Pair pairA6 = Ma.v.a("fullPriceMicrosAndroid", this.f10795e);
        Pair pairA7 = Ma.v.a("id", this.f10796f);
        P p10 = this.f10797g;
        Pair pairA8 = Ma.v.a("limitedQuantityInfoAndroid", p10 != null ? p10.a() : null);
        Pair pairA9 = Ma.v.a("offerTagsAndroid", this.f10798h);
        Pair pairA10 = Ma.v.a("offerTokenAndroid", this.f10799i);
        Pair pairA11 = Ma.v.a("percentageDiscountAndroid", this.f10800j);
        S0 s10 = this.f10801k;
        Pair pairA12 = Ma.v.a("preorderDetailsAndroid", s10 != null ? s10.a() : null);
        Pair pairA13 = Ma.v.a("price", Double.valueOf(this.f10802l));
        Pair pairA14 = Ma.v.a("purchaseOptionIdAndroid", this.f10803m);
        C1127r1 c1127r1 = this.f10804n;
        Pair pairA15 = Ma.v.a("rentalDetailsAndroid", c1127r1 != null ? c1127r1.a() : null);
        Pair pairA16 = Ma.v.a("type", this.f10805o.f());
        P1 p11 = this.f10806p;
        return Na.O.l(pairA, pairA2, pairA3, pairA4, pairA5, pairA6, pairA7, pairA8, pairA9, pairA10, pairA11, pairA12, pairA13, pairA14, pairA15, pairA16, Ma.v.a("validTimeWindowAndroid", p11 != null ? p11.a() : null));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1137v)) {
            return false;
        }
        C1137v c1137v = (C1137v) obj;
        return p026bb.n.c(this.f10791a, c1137v.f10791a) && p026bb.n.c(this.f10792b, c1137v.f10792b) && p026bb.n.c(this.f10793c, c1137v.f10793c) && p026bb.n.c(this.f10794d, c1137v.f10794d) && p026bb.n.c(this.f10795e, c1137v.f10795e) && p026bb.n.c(this.f10796f, c1137v.f10796f) && p026bb.n.c(this.f10797g, c1137v.f10797g) && p026bb.n.c(this.f10798h, c1137v.f10798h) && p026bb.n.c(this.f10799i, c1137v.f10799i) && p026bb.n.c(this.f10800j, c1137v.f10800j) && p026bb.n.c(this.f10801k, c1137v.f10801k) && Double.compare(this.f10802l, c1137v.f10802l) == 0 && p026bb.n.c(this.f10803m, c1137v.f10803m) && p026bb.n.c(this.f10804n, c1137v.f10804n) && this.f10805o == c1137v.f10805o && p026bb.n.c(this.f10806p, c1137v.f10806p);
    }

    public int hashCode() {
        int iHashCode = this.f10791a.hashCode() * 31;
        String str = this.f10792b;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f10793c.hashCode()) * 31;
        String str2 = this.f10794d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f10795e;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f10796f;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        P p10 = this.f10797g;
        int iHashCode6 = (iHashCode5 + (p10 == null ? 0 : p10.hashCode())) * 31;
        List list = this.f10798h;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.f10799i;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.f10800j;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        S0 s10 = this.f10801k;
        int iHashCode10 = (((iHashCode9 + (s10 == null ? 0 : s10.hashCode())) * 31) + Double.hashCode(this.f10802l)) * 31;
        String str6 = this.f10803m;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        C1127r1 c1127r1 = this.f10804n;
        int iHashCode12 = (((iHashCode11 + (c1127r1 == null ? 0 : c1127r1.hashCode())) * 31) + this.f10805o.hashCode()) * 31;
        P1 p11 = this.f10806p;
        return iHashCode12 + (p11 != null ? p11.hashCode() : 0);
    }

    public String toString() {
        return "DiscountOffer(currency=" + this.f10791a + ", discountAmountMicrosAndroid=" + this.f10792b + ", displayPrice=" + this.f10793c + ", formattedDiscountAmountAndroid=" + this.f10794d + ", fullPriceMicrosAndroid=" + this.f10795e + ", id=" + this.f10796f + ", limitedQuantityInfoAndroid=" + this.f10797g + ", offerTagsAndroid=" + this.f10798h + ", offerTokenAndroid=" + this.f10799i + ", percentageDiscountAndroid=" + this.f10800j + ", preorderDetailsAndroid=" + this.f10801k + ", price=" + this.f10802l + ", purchaseOptionIdAndroid=" + this.f10803m + ", rentalDetailsAndroid=" + this.f10804n + ", type=" + this.f10805o + ", validTimeWindowAndroid=" + this.f10806p + ")";
    }
}
