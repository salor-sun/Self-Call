package M8;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class I1 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f9753t = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f9754u = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f9758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final N f9759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f9760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f9761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f9762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Integer f9763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f9764j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f9765k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Q0 f9766l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final J1 f9767m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Integer f9768n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final double f9769o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final U0 f9770p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f9771q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Double f9772r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final EnumC1140w f9773s;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public I1(String str, String str2, String str3, String str4, N n10, String str5, String str6, String str7, Integer num, List list, String str8, Q0 q10, J1 j10, Integer num2, double d10, U0 u10, String str9, Double d11, EnumC1140w enumC1140w) {
        p026bb.n.g(str3, "displayPrice");
        p026bb.n.g(str4, "id");
        p026bb.n.g(enumC1140w, "type");
        this.f9755a = str;
        this.f9756b = str2;
        this.f9757c = str3;
        this.f9758d = str4;
        this.f9759e = n10;
        this.f9760f = str5;
        this.f9761g = str6;
        this.f9762h = str7;
        this.f9763i = num;
        this.f9764j = list;
        this.f9765k = str8;
        this.f9766l = q10;
        this.f9767m = j10;
        this.f9768n = num2;
        this.f9769o = d10;
        this.f9770p = u10;
        this.f9771q = str9;
        this.f9772r = d11;
        this.f9773s = enumC1140w;
    }

    public final Map a() {
        Pair pairA = Ma.v.a("__typename", "SubscriptionOffer");
        Pair pairA2 = Ma.v.a("basePlanIdAndroid", this.f9755a);
        Pair pairA3 = Ma.v.a("currency", this.f9756b);
        Pair pairA4 = Ma.v.a("displayPrice", this.f9757c);
        Pair pairA5 = Ma.v.a("id", this.f9758d);
        N n10 = this.f9759e;
        Pair pairA6 = Ma.v.a("installmentPlanDetailsAndroid", n10 != null ? n10.a() : null);
        Pair pairA7 = Ma.v.a("keyIdentifierIOS", this.f9760f);
        Pair pairA8 = Ma.v.a("localizedPriceIOS", this.f9761g);
        Pair pairA9 = Ma.v.a("nonceIOS", this.f9762h);
        Pair pairA10 = Ma.v.a("numberOfPeriodsIOS", this.f9763i);
        Pair pairA11 = Ma.v.a("offerTagsAndroid", this.f9764j);
        Pair pairA12 = Ma.v.a("offerTokenAndroid", this.f9765k);
        Q0 q10 = this.f9766l;
        Pair pairA13 = Ma.v.a("paymentMode", q10 != null ? q10.f() : null);
        J1 j10 = this.f9767m;
        Pair pairA14 = Ma.v.a("period", j10 != null ? j10.a() : null);
        Pair pairA15 = Ma.v.a("periodCount", this.f9768n);
        Pair pairA16 = Ma.v.a("price", Double.valueOf(this.f9769o));
        U0 u10 = this.f9770p;
        return Na.O.l(pairA, pairA2, pairA3, pairA4, pairA5, pairA6, pairA7, pairA8, pairA9, pairA10, pairA11, pairA12, pairA13, pairA14, pairA15, pairA16, Ma.v.a("pricingPhasesAndroid", u10 != null ? u10.a() : null), Ma.v.a("signatureIOS", this.f9771q), Ma.v.a("timestampIOS", this.f9772r), Ma.v.a("type", this.f9773s.f()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I1)) {
            return false;
        }
        I1 i10 = (I1) obj;
        return p026bb.n.c(this.f9755a, i10.f9755a) && p026bb.n.c(this.f9756b, i10.f9756b) && p026bb.n.c(this.f9757c, i10.f9757c) && p026bb.n.c(this.f9758d, i10.f9758d) && p026bb.n.c(this.f9759e, i10.f9759e) && p026bb.n.c(this.f9760f, i10.f9760f) && p026bb.n.c(this.f9761g, i10.f9761g) && p026bb.n.c(this.f9762h, i10.f9762h) && p026bb.n.c(this.f9763i, i10.f9763i) && p026bb.n.c(this.f9764j, i10.f9764j) && p026bb.n.c(this.f9765k, i10.f9765k) && this.f9766l == i10.f9766l && p026bb.n.c(this.f9767m, i10.f9767m) && p026bb.n.c(this.f9768n, i10.f9768n) && Double.compare(this.f9769o, i10.f9769o) == 0 && p026bb.n.c(this.f9770p, i10.f9770p) && p026bb.n.c(this.f9771q, i10.f9771q) && p026bb.n.c(this.f9772r, i10.f9772r) && this.f9773s == i10.f9773s;
    }

    public int hashCode() {
        String str = this.f9755a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f9756b;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f9757c.hashCode()) * 31) + this.f9758d.hashCode()) * 31;
        N n10 = this.f9759e;
        int iHashCode3 = (iHashCode2 + (n10 == null ? 0 : n10.hashCode())) * 31;
        String str3 = this.f9760f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f9761g;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f9762h;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.f9763i;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        List list = this.f9764j;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.f9765k;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Q0 q10 = this.f9766l;
        int iHashCode10 = (iHashCode9 + (q10 == null ? 0 : q10.hashCode())) * 31;
        J1 j10 = this.f9767m;
        int iHashCode11 = (iHashCode10 + (j10 == null ? 0 : j10.hashCode())) * 31;
        Integer num2 = this.f9768n;
        int iHashCode12 = (((iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31) + Double.hashCode(this.f9769o)) * 31;
        U0 u10 = this.f9770p;
        int iHashCode13 = (iHashCode12 + (u10 == null ? 0 : u10.hashCode())) * 31;
        String str7 = this.f9771q;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Double d10 = this.f9772r;
        return ((iHashCode14 + (d10 != null ? d10.hashCode() : 0)) * 31) + this.f9773s.hashCode();
    }

    public String toString() {
        return "SubscriptionOffer(basePlanIdAndroid=" + this.f9755a + ", currency=" + this.f9756b + ", displayPrice=" + this.f9757c + ", id=" + this.f9758d + ", installmentPlanDetailsAndroid=" + this.f9759e + ", keyIdentifierIOS=" + this.f9760f + ", localizedPriceIOS=" + this.f9761g + ", nonceIOS=" + this.f9762h + ", numberOfPeriodsIOS=" + this.f9763i + ", offerTagsAndroid=" + this.f9764j + ", offerTokenAndroid=" + this.f9765k + ", paymentMode=" + this.f9766l + ", period=" + this.f9767m + ", periodCount=" + this.f9768n + ", price=" + this.f9769o + ", pricingPhasesAndroid=" + this.f9770p + ", signatureIOS=" + this.f9771q + ", timestampIOS=" + this.f9772r + ", type=" + this.f9773s + ")";
    }

    public /* synthetic */ I1(String str, String str2, String str3, String str4, N n10, String str5, String str6, String str7, Integer num, List list, String str8, Q0 q10, J1 j10, Integer num2, double d10, U0 u10, String str9, Double d11, EnumC1140w enumC1140w, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, str3, str4, (i10 & 16) != 0 ? null : n10, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? null : str7, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? null : num, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? null : list, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : str8, (i10 & 2048) != 0 ? null : q10, (i10 & 4096) != 0 ? null : j10, (i10 & 8192) != 0 ? null : num2, d10, (32768 & i10) != 0 ? null : u10, (65536 & i10) != 0 ? null : str9, (i10 & 131072) != 0 ? null : d11, enumC1140w);
    }
}
