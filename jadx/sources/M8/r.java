package M8;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f10748e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10749f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f10753d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public r(String str, String str2, String str3, List list) {
        p026bb.n.g(list, "products");
        this.f10750a = str;
        this.f10751b = str2;
        this.f10752c = str3;
        this.f10753d = list;
    }

    public final Map a() {
        Pair pairA = Ma.v.a("__typename", "DeveloperProvidedBillingDetailsAndroid");
        Pair pairA2 = Ma.v.a("externalTransactionToken", this.f10750a);
        Pair pairA3 = Ma.v.a("linkUri", this.f10751b);
        Pair pairA4 = Ma.v.a("originalExternalTransactionId", this.f10752c);
        List list = this.f10753d;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1128s) it.next()).b());
        }
        return Na.O.l(pairA, pairA2, pairA3, pairA4, Ma.v.a("products", arrayList));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return p026bb.n.c(this.f10750a, rVar.f10750a) && p026bb.n.c(this.f10751b, rVar.f10751b) && p026bb.n.c(this.f10752c, rVar.f10752c) && p026bb.n.c(this.f10753d, rVar.f10753d);
    }

    public int hashCode() {
        String str = this.f10750a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f10751b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f10752c;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.f10753d.hashCode();
    }

    public String toString() {
        return "DeveloperProvidedBillingDetailsAndroid(externalTransactionToken=" + this.f10750a + ", linkUri=" + this.f10751b + ", originalExternalTransactionId=" + this.f10752c + ", products=" + this.f10753d + ")";
    }
}
