package M8;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class U0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f10096b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10097c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f10098a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public U0(List list) {
        p026bb.n.g(list, "pricingPhaseList");
        this.f10098a = list;
    }

    public final Map a() {
        Pair pairA = Ma.v.a("__typename", "PricingPhasesAndroid");
        List list = this.f10098a;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((T0) it.next()).a());
        }
        return Na.O.l(pairA, Ma.v.a("pricingPhaseList", arrayList));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof U0) && p026bb.n.c(this.f10098a, ((U0) obj).f10098a);
    }

    public int hashCode() {
        return this.f10098a.hashCode();
    }

    public String toString() {
        return "PricingPhasesAndroid(pricingPhaseList=" + this.f10098a + ")";
    }
}
