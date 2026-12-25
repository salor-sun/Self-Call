package M8;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class O1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f9858e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f9859f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f9861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f9862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f9863d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public O1(String str, List list) {
        p026bb.n.g(str, "externalTransactionToken");
        p026bb.n.g(list, "products");
        this.f9860a = str;
        this.f9861b = list;
    }

    public final Map a() {
        ArrayList arrayList;
        Pair pairA = Ma.v.a("__typename", "UserChoiceBillingDetails");
        Pair pairA2 = Ma.v.a("externalTransactionToken", this.f9860a);
        Pair pairA3 = Ma.v.a("originalExternalTransactionId", this.f9863d);
        Pair pairA4 = Ma.v.a("products", this.f9861b);
        List list = this.f9862c;
        if (list != null) {
            arrayList = new ArrayList(AbstractC1199u.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C1128s) it.next()).b());
            }
        } else {
            arrayList = null;
        }
        return Na.O.l(pairA, pairA2, pairA3, pairA4, Ma.v.a("productDetailsAndroid", arrayList));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O1)) {
            return false;
        }
        O1 o10 = (O1) obj;
        return p026bb.n.c(this.f9860a, o10.f9860a) && p026bb.n.c(this.f9861b, o10.f9861b);
    }

    public int hashCode() {
        return (this.f9860a.hashCode() * 31) + this.f9861b.hashCode();
    }

    public String toString() {
        return "UserChoiceBillingDetails(externalTransactionToken=" + this.f9860a + ", products=" + this.f9861b + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public O1(String str, List list, List list2, String str2) {
        this(str, list);
        p026bb.n.g(str, "externalTransactionToken");
        p026bb.n.g(list, "products");
        this.f9862c = list2;
        this.f9863d = str2;
    }
}
