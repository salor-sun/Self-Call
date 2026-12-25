package M8;

import Na.AbstractC1199u;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1064e1 implements Y0, InterfaceC1061d1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f10226q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f10227r = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f10231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f10233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f10234g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f10235h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f10236i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final F f10237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Double f10238k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final EnumC1058c1 f10239l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f10240m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List f10241n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f10242o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final EnumC1070g1 f10243p;

    /* JADX INFO: renamed from: M8.e1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1064e1(String str, String str2, String str3, List list, String str4, String str5, String str6, String str7, List list2, F f10, Double d10, EnumC1058c1 enumC1058c1, List list3, List list4, String str8, EnumC1070g1 enumC1070g1) {
        p026bb.n.g(str, "currency");
        p026bb.n.g(str3, "description");
        p026bb.n.g(str5, "displayPrice");
        p026bb.n.g(str6, "id");
        p026bb.n.g(str7, "nameAndroid");
        p026bb.n.g(f10, "platform");
        p026bb.n.g(list3, "subscriptionOfferDetailsAndroid");
        p026bb.n.g(list4, "subscriptionOffers");
        p026bb.n.g(str8, "title");
        p026bb.n.g(enumC1070g1, "type");
        this.f10228a = str;
        this.f10229b = str2;
        this.f10230c = str3;
        this.f10231d = list;
        this.f10232e = str4;
        this.f10233f = str5;
        this.f10234g = str6;
        this.f10235h = str7;
        this.f10236i = list2;
        this.f10237j = f10;
        this.f10238k = d10;
        this.f10239l = enumC1058c1;
        this.f10240m = list3;
        this.f10241n = list4;
        this.f10242o = str8;
        this.f10243p = enumC1070g1;
    }

    @Override // M8.InterfaceC1061d1
    public Map a() {
        ArrayList arrayList;
        ArrayList arrayList2;
        Pair pairA = Ma.v.a("__typename", "ProductSubscriptionAndroid");
        Pair pairA2 = Ma.v.a("currency", b());
        Pair pairA3 = Ma.v.a("debugDescription", c());
        Pair pairA4 = Ma.v.a("description", d());
        List list = this.f10231d;
        if (list != null) {
            arrayList = new ArrayList(AbstractC1199u.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C1137v) it.next()).a());
            }
        } else {
            arrayList = null;
        }
        Pair pairA5 = Ma.v.a("discountOffers", arrayList);
        Pair pairA6 = Ma.v.a("displayName", e());
        Pair pairA7 = Ma.v.a("displayPrice", f());
        Pair pairA8 = Ma.v.a("id", getId());
        Pair pairA9 = Ma.v.a("nameAndroid", this.f10235h);
        List list2 = this.f10236i;
        if (list2 != null) {
            arrayList2 = new ArrayList(AbstractC1199u.w(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((X0) it2.next()).a());
            }
        } else {
            arrayList2 = null;
        }
        Pair pairA10 = Ma.v.a("oneTimePurchaseOfferDetailsAndroid", arrayList2);
        Pair pairA11 = Ma.v.a("platform", i().f());
        Pair pairA12 = Ma.v.a("price", j());
        EnumC1058c1 enumC1058c1 = this.f10239l;
        Pair pairA13 = Ma.v.a("productStatusAndroid", enumC1058c1 != null ? enumC1058c1.f() : null);
        List list3 = this.f10240m;
        ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(list3, 10));
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((C1067f1) it3.next()).a());
        }
        Pair pairA14 = Ma.v.a("subscriptionOfferDetailsAndroid", arrayList3);
        List list4 = this.f10241n;
        ArrayList arrayList4 = new ArrayList(AbstractC1199u.w(list4, 10));
        Iterator it4 = list4.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((I1) it4.next()).a());
        }
        return Na.O.l(pairA, pairA2, pairA3, pairA4, pairA5, pairA6, pairA7, pairA8, pairA9, pairA10, pairA11, pairA12, pairA13, pairA14, Ma.v.a("subscriptionOffers", arrayList4), Ma.v.a("title", l()), Ma.v.a("type", m().f()));
    }

    public String b() {
        return this.f10228a;
    }

    public String c() {
        return this.f10229b;
    }

    public String d() {
        return this.f10230c;
    }

    public String e() {
        return this.f10232e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1064e1)) {
            return false;
        }
        C1064e1 c1064e1 = (C1064e1) obj;
        return p026bb.n.c(this.f10228a, c1064e1.f10228a) && p026bb.n.c(this.f10229b, c1064e1.f10229b) && p026bb.n.c(this.f10230c, c1064e1.f10230c) && p026bb.n.c(this.f10231d, c1064e1.f10231d) && p026bb.n.c(this.f10232e, c1064e1.f10232e) && p026bb.n.c(this.f10233f, c1064e1.f10233f) && p026bb.n.c(this.f10234g, c1064e1.f10234g) && p026bb.n.c(this.f10235h, c1064e1.f10235h) && p026bb.n.c(this.f10236i, c1064e1.f10236i) && this.f10237j == c1064e1.f10237j && p026bb.n.c(this.f10238k, c1064e1.f10238k) && this.f10239l == c1064e1.f10239l && p026bb.n.c(this.f10240m, c1064e1.f10240m) && p026bb.n.c(this.f10241n, c1064e1.f10241n) && p026bb.n.c(this.f10242o, c1064e1.f10242o) && this.f10243p == c1064e1.f10243p;
    }

    public String f() {
        return this.f10233f;
    }

    public final String g() {
        return this.f10235h;
    }

    @Override // M8.Y0
    public String getId() {
        return this.f10234g;
    }

    public final List h() {
        return this.f10236i;
    }

    public int hashCode() {
        int iHashCode = this.f10228a.hashCode() * 31;
        String str = this.f10229b;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f10230c.hashCode()) * 31;
        List list = this.f10231d;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.f10232e;
        int iHashCode4 = (((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f10233f.hashCode()) * 31) + this.f10234g.hashCode()) * 31) + this.f10235h.hashCode()) * 31;
        List list2 = this.f10236i;
        int iHashCode5 = (((iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.f10237j.hashCode()) * 31;
        Double d10 = this.f10238k;
        int iHashCode6 = (iHashCode5 + (d10 == null ? 0 : d10.hashCode())) * 31;
        EnumC1058c1 enumC1058c1 = this.f10239l;
        return ((((((((iHashCode6 + (enumC1058c1 != null ? enumC1058c1.hashCode() : 0)) * 31) + this.f10240m.hashCode()) * 31) + this.f10241n.hashCode()) * 31) + this.f10242o.hashCode()) * 31) + this.f10243p.hashCode();
    }

    public F i() {
        return this.f10237j;
    }

    public Double j() {
        return this.f10238k;
    }

    public final List k() {
        return this.f10240m;
    }

    public String l() {
        return this.f10242o;
    }

    public EnumC1070g1 m() {
        return this.f10243p;
    }

    public String toString() {
        return "ProductSubscriptionAndroid(currency=" + this.f10228a + ", debugDescription=" + this.f10229b + ", description=" + this.f10230c + ", discountOffers=" + this.f10231d + ", displayName=" + this.f10232e + ", displayPrice=" + this.f10233f + ", id=" + this.f10234g + ", nameAndroid=" + this.f10235h + ", oneTimePurchaseOfferDetailsAndroid=" + this.f10236i + ", platform=" + this.f10237j + ", price=" + this.f10238k + ", productStatusAndroid=" + this.f10239l + ", subscriptionOfferDetailsAndroid=" + this.f10240m + ", subscriptionOffers=" + this.f10241n + ", title=" + this.f10242o + ", type=" + this.f10243p + ")";
    }

    public /* synthetic */ C1064e1(String str, String str2, String str3, List list, String str4, String str5, String str6, String str7, List list2, F f10, Double d10, EnumC1058c1 enumC1058c1, List list3, List list4, String str8, EnumC1070g1 enumC1070g1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, str3, (i10 & 8) != 0 ? null : list, (i10 & 16) != 0 ? null : str4, str5, str6, str7, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? null : list2, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? F.Android : f10, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : d10, (i10 & 2048) != 0 ? null : enumC1058c1, list3, list4, str8, (i10 & 32768) != 0 ? EnumC1070g1.Subs : enumC1070g1);
    }
}
