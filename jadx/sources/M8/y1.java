package M8;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class y1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f10877k = new a(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f10878l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1120p f10879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f10880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f10884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Integer f10885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f10886h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f10887i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final L1 f10888j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public y1(C1120p c1120p, Boolean bool, String str, String str2, String str3, String str4, Integer num, List list, List list2, L1 l10) {
        p026bb.n.g(list, "skus");
        this.f10879a = c1120p;
        this.f10880b = bool;
        this.f10881c = str;
        this.f10882d = str2;
        this.f10883e = str3;
        this.f10884f = str4;
        this.f10885g = num;
        this.f10886h = list;
        this.f10887i = list2;
        this.f10888j = l10;
    }

    public final C1120p a() {
        return this.f10879a;
    }

    public final String b() {
        return this.f10881c;
    }

    public final String c() {
        return this.f10882d;
    }

    public final String d() {
        return this.f10883e;
    }

    public final String e() {
        return this.f10884f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        return p026bb.n.c(this.f10879a, y1Var.f10879a) && p026bb.n.c(this.f10880b, y1Var.f10880b) && p026bb.n.c(this.f10881c, y1Var.f10881c) && p026bb.n.c(this.f10882d, y1Var.f10882d) && p026bb.n.c(this.f10883e, y1Var.f10883e) && p026bb.n.c(this.f10884f, y1Var.f10884f) && p026bb.n.c(this.f10885g, y1Var.f10885g) && p026bb.n.c(this.f10886h, y1Var.f10886h) && p026bb.n.c(this.f10887i, y1Var.f10887i) && p026bb.n.c(this.f10888j, y1Var.f10888j);
    }

    public final Integer f() {
        return this.f10885g;
    }

    public final List g() {
        return this.f10886h;
    }

    public final List h() {
        return this.f10887i;
    }

    public int hashCode() {
        C1120p c1120p = this.f10879a;
        int iHashCode = (c1120p == null ? 0 : c1120p.hashCode()) * 31;
        Boolean bool = this.f10880b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.f10881c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f10882d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f10883e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f10884f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f10885g;
        int iHashCode7 = (((iHashCode6 + (num == null ? 0 : num.hashCode())) * 31) + this.f10886h.hashCode()) * 31;
        List list = this.f10887i;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        L1 l10 = this.f10888j;
        return iHashCode8 + (l10 != null ? l10.hashCode() : 0);
    }

    public final L1 i() {
        return this.f10888j;
    }

    public final Boolean j() {
        return this.f10880b;
    }

    public String toString() {
        return "RequestSubscriptionAndroidProps(developerBillingOption=" + this.f10879a + ", isOfferPersonalized=" + this.f10880b + ", obfuscatedAccountId=" + this.f10881c + ", obfuscatedProfileId=" + this.f10882d + ", originalExternalTransactionId=" + this.f10883e + ", purchaseToken=" + this.f10884f + ", replacementMode=" + this.f10885g + ", skus=" + this.f10886h + ", subscriptionOffers=" + this.f10887i + ", subscriptionProductReplacementParams=" + this.f10888j + ")";
    }
}
