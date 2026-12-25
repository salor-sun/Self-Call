package M8;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1101i1 implements InterfaceC1104j1, InterfaceC1073h1 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f10626w = new a(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f10627x = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Boolean f10628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f10633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Boolean f10634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f10635h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Boolean f10636i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f10637j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f10638k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f10639l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final R0 f10640m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final F f10641n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f10642o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final EnumC1113m1 f10643p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f10644q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f10645r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f10646s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final G f10647t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final double f10648u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f10649v;

    /* JADX INFO: renamed from: M8.i1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1101i1(Boolean bool, String str, String str2, String str3, String str4, List list, Boolean bool2, boolean z10, Boolean bool3, String str5, String str6, String str7, R0 r10, F f10, String str8, EnumC1113m1 enumC1113m1, String str9, int i10, String str10, G g10, double d10, String str11) {
        p026bb.n.g(str4, "id");
        p026bb.n.g(f10, "platform");
        p026bb.n.g(str8, "productId");
        p026bb.n.g(enumC1113m1, "purchaseState");
        p026bb.n.g(g10, "store");
        this.f10628a = bool;
        this.f10629b = str;
        this.f10630c = str2;
        this.f10631d = str3;
        this.f10632e = str4;
        this.f10633f = list;
        this.f10634g = bool2;
        this.f10635h = z10;
        this.f10636i = bool3;
        this.f10637j = str5;
        this.f10638k = str6;
        this.f10639l = str7;
        this.f10640m = r10;
        this.f10641n = f10;
        this.f10642o = str8;
        this.f10643p = enumC1113m1;
        this.f10644q = str9;
        this.f10645r = i10;
        this.f10646s = str10;
        this.f10647t = g10;
        this.f10648u = d10;
        this.f10649v = str11;
    }

    public static /* synthetic */ C1101i1 e(C1101i1 c1101i1, Boolean bool, String str, String str2, String str3, String str4, List list, Boolean bool2, boolean z10, Boolean bool3, String str5, String str6, String str7, R0 r10, F f10, String str8, EnumC1113m1 enumC1113m1, String str9, int i10, String str10, G g10, double d10, String str11, int i11, Object obj) {
        String str12;
        double d11;
        Boolean bool4 = (i11 & 1) != 0 ? c1101i1.f10628a : bool;
        String str13 = (i11 & 2) != 0 ? c1101i1.f10629b : str;
        String str14 = (i11 & 4) != 0 ? c1101i1.f10630c : str2;
        String str15 = (i11 & 8) != 0 ? c1101i1.f10631d : str3;
        String str16 = (i11 & 16) != 0 ? c1101i1.f10632e : str4;
        List list2 = (i11 & 32) != 0 ? c1101i1.f10633f : list;
        Boolean bool5 = (i11 & 64) != 0 ? c1101i1.f10634g : bool2;
        boolean z11 = (i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? c1101i1.f10635h : z10;
        Boolean bool6 = (i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? c1101i1.f10636i : bool3;
        String str17 = (i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? c1101i1.f10637j : str5;
        String str18 = (i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? c1101i1.f10638k : str6;
        String str19 = (i11 & 2048) != 0 ? c1101i1.f10639l : str7;
        R0 r11 = (i11 & 4096) != 0 ? c1101i1.f10640m : r10;
        F f11 = (i11 & 8192) != 0 ? c1101i1.f10641n : f10;
        Boolean bool7 = bool4;
        String str20 = (i11 & 16384) != 0 ? c1101i1.f10642o : str8;
        EnumC1113m1 enumC1113m2 = (i11 & 32768) != 0 ? c1101i1.f10643p : enumC1113m1;
        String str21 = (i11 & 65536) != 0 ? c1101i1.f10644q : str9;
        int i12 = (i11 & 131072) != 0 ? c1101i1.f10645r : i10;
        String str22 = (i11 & 262144) != 0 ? c1101i1.f10646s : str10;
        G g11 = (i11 & 524288) != 0 ? c1101i1.f10647t : g10;
        String str23 = str20;
        double d12 = (i11 & 1048576) != 0 ? c1101i1.f10648u : d10;
        if ((i11 & 2097152) != 0) {
            d11 = d12;
            str12 = c1101i1.f10649v;
        } else {
            str12 = str11;
            d11 = d12;
        }
        return c1101i1.d(bool7, str13, str14, str15, str16, list2, bool5, z11, bool6, str17, str18, str19, r11, f11, str23, enumC1113m2, str21, i12, str22, g11, d11, str12);
    }

    @Override // M8.InterfaceC1073h1
    public Map a() {
        Pair pairA = Ma.v.a("__typename", "PurchaseAndroid");
        Pair pairA2 = Ma.v.a("autoRenewingAndroid", this.f10628a);
        Pair pairA3 = Ma.v.a("currentPlanId", g());
        Pair pairA4 = Ma.v.a("dataAndroid", this.f10630c);
        Pair pairA5 = Ma.v.a("developerPayloadAndroid", this.f10631d);
        Pair pairA6 = Ma.v.a("id", getId());
        Pair pairA7 = Ma.v.a("ids", h());
        Pair pairA8 = Ma.v.a("isAcknowledgedAndroid", this.f10634g);
        Pair pairA9 = Ma.v.a("isAutoRenewing", Boolean.valueOf(n()));
        Pair pairA10 = Ma.v.a("isSuspendedAndroid", this.f10636i);
        Pair pairA11 = Ma.v.a("obfuscatedAccountIdAndroid", this.f10637j);
        Pair pairA12 = Ma.v.a("obfuscatedProfileIdAndroid", this.f10638k);
        Pair pairA13 = Ma.v.a("packageNameAndroid", this.f10639l);
        R0 r10 = this.f10640m;
        return Na.O.l(pairA, pairA2, pairA3, pairA4, pairA5, pairA6, pairA7, pairA8, pairA9, pairA10, pairA11, pairA12, pairA13, Ma.v.a("pendingPurchaseUpdateAndroid", r10 != null ? r10.a() : null), Ma.v.a("platform", i().f()), Ma.v.a("productId", b()), Ma.v.a("purchaseState", j().f()), Ma.v.a("purchaseToken", c()), Ma.v.a("quantity", Integer.valueOf(k())), Ma.v.a("signatureAndroid", this.f10646s), Ma.v.a("store", l().g()), Ma.v.a("transactionDate", Double.valueOf(m())), Ma.v.a("transactionId", this.f10649v));
    }

    @Override // M8.InterfaceC1104j1
    public String b() {
        return this.f10642o;
    }

    @Override // M8.InterfaceC1104j1
    public String c() {
        return this.f10644q;
    }

    public final C1101i1 d(Boolean bool, String str, String str2, String str3, String str4, List list, Boolean bool2, boolean z10, Boolean bool3, String str5, String str6, String str7, R0 r10, F f10, String str8, EnumC1113m1 enumC1113m1, String str9, int i10, String str10, G g10, double d10, String str11) {
        p026bb.n.g(str4, "id");
        p026bb.n.g(f10, "platform");
        p026bb.n.g(str8, "productId");
        p026bb.n.g(enumC1113m1, "purchaseState");
        p026bb.n.g(g10, "store");
        return new C1101i1(bool, str, str2, str3, str4, list, bool2, z10, bool3, str5, str6, str7, r10, f10, str8, enumC1113m1, str9, i10, str10, g10, d10, str11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1101i1)) {
            return false;
        }
        C1101i1 c1101i1 = (C1101i1) obj;
        return p026bb.n.c(this.f10628a, c1101i1.f10628a) && p026bb.n.c(this.f10629b, c1101i1.f10629b) && p026bb.n.c(this.f10630c, c1101i1.f10630c) && p026bb.n.c(this.f10631d, c1101i1.f10631d) && p026bb.n.c(this.f10632e, c1101i1.f10632e) && p026bb.n.c(this.f10633f, c1101i1.f10633f) && p026bb.n.c(this.f10634g, c1101i1.f10634g) && this.f10635h == c1101i1.f10635h && p026bb.n.c(this.f10636i, c1101i1.f10636i) && p026bb.n.c(this.f10637j, c1101i1.f10637j) && p026bb.n.c(this.f10638k, c1101i1.f10638k) && p026bb.n.c(this.f10639l, c1101i1.f10639l) && p026bb.n.c(this.f10640m, c1101i1.f10640m) && this.f10641n == c1101i1.f10641n && p026bb.n.c(this.f10642o, c1101i1.f10642o) && this.f10643p == c1101i1.f10643p && p026bb.n.c(this.f10644q, c1101i1.f10644q) && this.f10645r == c1101i1.f10645r && p026bb.n.c(this.f10646s, c1101i1.f10646s) && this.f10647t == c1101i1.f10647t && Double.compare(this.f10648u, c1101i1.f10648u) == 0 && p026bb.n.c(this.f10649v, c1101i1.f10649v);
    }

    public final Boolean f() {
        return this.f10628a;
    }

    public String g() {
        return this.f10629b;
    }

    @Override // M8.InterfaceC1104j1
    public String getId() {
        return this.f10632e;
    }

    public List h() {
        return this.f10633f;
    }

    public int hashCode() {
        Boolean bool = this.f10628a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.f10629b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f10630c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f10631d;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f10632e.hashCode()) * 31;
        List list = this.f10633f;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool2 = this.f10634g;
        int iHashCode6 = (((iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + Boolean.hashCode(this.f10635h)) * 31;
        Boolean bool3 = this.f10636i;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str4 = this.f10637j;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f10638k;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f10639l;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        R0 r10 = this.f10640m;
        int iHashCode11 = (((((((iHashCode10 + (r10 == null ? 0 : r10.hashCode())) * 31) + this.f10641n.hashCode()) * 31) + this.f10642o.hashCode()) * 31) + this.f10643p.hashCode()) * 31;
        String str7 = this.f10644q;
        int iHashCode12 = (((iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31) + Integer.hashCode(this.f10645r)) * 31;
        String str8 = this.f10646s;
        int iHashCode13 = (((((iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.f10647t.hashCode()) * 31) + Double.hashCode(this.f10648u)) * 31;
        String str9 = this.f10649v;
        return iHashCode13 + (str9 != null ? str9.hashCode() : 0);
    }

    public F i() {
        return this.f10641n;
    }

    public EnumC1113m1 j() {
        return this.f10643p;
    }

    public int k() {
        return this.f10645r;
    }

    public G l() {
        return this.f10647t;
    }

    public double m() {
        return this.f10648u;
    }

    public boolean n() {
        return this.f10635h;
    }

    public final Boolean o() {
        return this.f10636i;
    }

    public String toString() {
        return "PurchaseAndroid(autoRenewingAndroid=" + this.f10628a + ", currentPlanId=" + this.f10629b + ", dataAndroid=" + this.f10630c + ", developerPayloadAndroid=" + this.f10631d + ", id=" + this.f10632e + ", ids=" + this.f10633f + ", isAcknowledgedAndroid=" + this.f10634g + ", isAutoRenewing=" + this.f10635h + ", isSuspendedAndroid=" + this.f10636i + ", obfuscatedAccountIdAndroid=" + this.f10637j + ", obfuscatedProfileIdAndroid=" + this.f10638k + ", packageNameAndroid=" + this.f10639l + ", pendingPurchaseUpdateAndroid=" + this.f10640m + ", platform=" + this.f10641n + ", productId=" + this.f10642o + ", purchaseState=" + this.f10643p + ", purchaseToken=" + this.f10644q + ", quantity=" + this.f10645r + ", signatureAndroid=" + this.f10646s + ", store=" + this.f10647t + ", transactionDate=" + this.f10648u + ", transactionId=" + this.f10649v + ")";
    }
}
