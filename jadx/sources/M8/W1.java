package M8;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class W1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f10133d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10134e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f10135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F1 f10136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EnumC1119o1 f10137c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public W1(List list, F1 f10, EnumC1119o1 enumC1119o1) {
        p026bb.n.g(enumC1119o1, "provider");
        this.f10135a = list;
        this.f10136b = f10;
        this.f10137c = enumC1119o1;
    }

    public final Map a() {
        ArrayList arrayList;
        Pair pairA = Ma.v.a("__typename", "VerifyPurchaseWithProviderResult");
        List list = this.f10135a;
        if (list != null) {
            arrayList = new ArrayList(AbstractC1199u.w(list, 10));
            Iterator it = list.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
        } else {
            arrayList = null;
        }
        Pair pairA2 = Ma.v.a("errors", arrayList);
        F1 f10 = this.f10136b;
        return Na.O.l(pairA, pairA2, Ma.v.a("iapkit", f10 != null ? f10.a() : null), Ma.v.a("provider", this.f10137c.f()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W1)) {
            return false;
        }
        W1 w10 = (W1) obj;
        return p026bb.n.c(this.f10135a, w10.f10135a) && p026bb.n.c(this.f10136b, w10.f10136b) && this.f10137c == w10.f10137c;
    }

    public int hashCode() {
        List list = this.f10135a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        F1 f10 = this.f10136b;
        return ((iHashCode + (f10 != null ? f10.hashCode() : 0)) * 31) + this.f10137c.hashCode();
    }

    public String toString() {
        return "VerifyPurchaseWithProviderResult(errors=" + this.f10135a + ", iapkit=" + this.f10136b + ", provider=" + this.f10137c + ")";
    }

    public /* synthetic */ W1(List list, F1 f10, EnumC1119o1 enumC1119o1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : f10, enumC1119o1);
    }
}
