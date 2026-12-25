package M8;

import Na.AbstractC1199u;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class W0 implements Y0, V0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f10115q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f10116r = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f10120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f10122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f10123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f10124h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f10125i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final F f10126j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Double f10127k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final EnumC1058c1 f10128l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f10129m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List f10130n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f10131o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final EnumC1070g1 f10132p;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public W0(String str, String str2, String str3, List list, String str4, String str5, String str6, String str7, List list2, F f10, Double d10, EnumC1058c1 enumC1058c1, List list3, List list4, String str8, EnumC1070g1 enumC1070g1) {
        p026bb.n.g(str, "currency");
        p026bb.n.g(str3, "description");
        p026bb.n.g(str5, "displayPrice");
        p026bb.n.g(str6, "id");
        p026bb.n.g(str7, "nameAndroid");
        p026bb.n.g(f10, "platform");
        p026bb.n.g(str8, "title");
        p026bb.n.g(enumC1070g1, "type");
        this.f10117a = str;
        this.f10118b = str2;
        this.f10119c = str3;
        this.f10120d = list;
        this.f10121e = str4;
        this.f10122f = str5;
        this.f10123g = str6;
        this.f10124h = str7;
        this.f10125i = list2;
        this.f10126j = f10;
        this.f10127k = d10;
        this.f10128l = enumC1058c1;
        this.f10129m = list3;
        this.f10130n = list4;
        this.f10131o = str8;
        this.f10132p = enumC1070g1;
    }

    @Override // M8.V0
    public Map a() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Pair pairA = Ma.v.a("__typename", "ProductAndroid");
        Pair pairA2 = Ma.v.a("currency", b());
        Pair pairA3 = Ma.v.a("debugDescription", c());
        Pair pairA4 = Ma.v.a("description", d());
        List list = this.f10120d;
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
        Pair pairA9 = Ma.v.a("nameAndroid", this.f10124h);
        List list2 = this.f10125i;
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
        Pair pairA11 = Ma.v.a("platform", g().f());
        Pair pairA12 = Ma.v.a("price", h());
        EnumC1058c1 enumC1058c1 = this.f10128l;
        Pair pairA13 = Ma.v.a("productStatusAndroid", enumC1058c1 != null ? enumC1058c1.f() : null);
        List list3 = this.f10129m;
        if (list3 != null) {
            arrayList3 = new ArrayList(AbstractC1199u.w(list3, 10));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((C1067f1) it3.next()).a());
            }
        } else {
            arrayList3 = null;
        }
        Pair pairA14 = Ma.v.a("subscriptionOfferDetailsAndroid", arrayList3);
        List list4 = this.f10130n;
        if (list4 != null) {
            arrayList4 = new ArrayList(AbstractC1199u.w(list4, 10));
            Iterator it4 = list4.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((I1) it4.next()).a());
            }
        } else {
            arrayList4 = null;
        }
        return Na.O.l(pairA, pairA2, pairA3, pairA4, pairA5, pairA6, pairA7, pairA8, pairA9, pairA10, pairA11, pairA12, pairA13, pairA14, Ma.v.a("subscriptionOffers", arrayList4), Ma.v.a("title", i()), Ma.v.a("type", j().f()));
    }

    public String b() {
        return this.f10117a;
    }

    public String c() {
        return this.f10118b;
    }

    public String d() {
        return this.f10119c;
    }

    public String e() {
        return this.f10121e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W0)) {
            return false;
        }
        W0 w10 = (W0) obj;
        return p026bb.n.c(this.f10117a, w10.f10117a) && p026bb.n.c(this.f10118b, w10.f10118b) && p026bb.n.c(this.f10119c, w10.f10119c) && p026bb.n.c(this.f10120d, w10.f10120d) && p026bb.n.c(this.f10121e, w10.f10121e) && p026bb.n.c(this.f10122f, w10.f10122f) && p026bb.n.c(this.f10123g, w10.f10123g) && p026bb.n.c(this.f10124h, w10.f10124h) && p026bb.n.c(this.f10125i, w10.f10125i) && this.f10126j == w10.f10126j && p026bb.n.c(this.f10127k, w10.f10127k) && this.f10128l == w10.f10128l && p026bb.n.c(this.f10129m, w10.f10129m) && p026bb.n.c(this.f10130n, w10.f10130n) && p026bb.n.c(this.f10131o, w10.f10131o) && this.f10132p == w10.f10132p;
    }

    public String f() {
        return this.f10122f;
    }

    public F g() {
        return this.f10126j;
    }

    @Override // M8.Y0
    public String getId() {
        return this.f10123g;
    }

    public Double h() {
        return this.f10127k;
    }

    public int hashCode() {
        int iHashCode = this.f10117a.hashCode() * 31;
        String str = this.f10118b;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f10119c.hashCode()) * 31;
        List list = this.f10120d;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.f10121e;
        int iHashCode4 = (((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f10122f.hashCode()) * 31) + this.f10123g.hashCode()) * 31) + this.f10124h.hashCode()) * 31;
        List list2 = this.f10125i;
        int iHashCode5 = (((iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.f10126j.hashCode()) * 31;
        Double d10 = this.f10127k;
        int iHashCode6 = (iHashCode5 + (d10 == null ? 0 : d10.hashCode())) * 31;
        EnumC1058c1 enumC1058c1 = this.f10128l;
        int iHashCode7 = (iHashCode6 + (enumC1058c1 == null ? 0 : enumC1058c1.hashCode())) * 31;
        List list3 = this.f10129m;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List list4 = this.f10130n;
        return ((((iHashCode8 + (list4 != null ? list4.hashCode() : 0)) * 31) + this.f10131o.hashCode()) * 31) + this.f10132p.hashCode();
    }

    public String i() {
        return this.f10131o;
    }

    public EnumC1070g1 j() {
        return this.f10132p;
    }

    public String toString() {
        return "ProductAndroid(currency=" + this.f10117a + ", debugDescription=" + this.f10118b + ", description=" + this.f10119c + ", discountOffers=" + this.f10120d + ", displayName=" + this.f10121e + ", displayPrice=" + this.f10122f + ", id=" + this.f10123g + ", nameAndroid=" + this.f10124h + ", oneTimePurchaseOfferDetailsAndroid=" + this.f10125i + ", platform=" + this.f10126j + ", price=" + this.f10127k + ", productStatusAndroid=" + this.f10128l + ", subscriptionOfferDetailsAndroid=" + this.f10129m + ", subscriptionOffers=" + this.f10130n + ", title=" + this.f10131o + ", type=" + this.f10132p + ")";
    }

    public /* synthetic */ W0(String str, String str2, String str3, List list, String str4, String str5, String str6, String str7, List list2, F f10, Double d10, EnumC1058c1 enumC1058c1, List list3, List list4, String str8, EnumC1070g1 enumC1070g1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, str3, (i10 & 8) != 0 ? null : list, (i10 & 16) != 0 ? null : str4, str5, str6, str7, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? null : list2, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? F.Android : f10, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : d10, (i10 & 2048) != 0 ? null : enumC1058c1, (i10 & 4096) != 0 ? null : list3, (i10 & 8192) != 0 ? null : list4, str8, (i10 & 32768) != 0 ? EnumC1070g1.InApp : enumC1070g1);
    }
}
