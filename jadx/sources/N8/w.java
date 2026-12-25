package N8;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f11590b;

    public w(List list, List list2) {
        p026bb.n.g(list, "productDetails");
        p026bb.n.g(list2, "unfetchedProducts");
        this.f11589a = list;
        this.f11590b = list2;
    }

    public final List a() {
        return this.f11589a;
    }

    public final List b() {
        return this.f11590b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return p026bb.n.c(this.f11589a, wVar.f11589a) && p026bb.n.c(this.f11590b, wVar.f11590b);
    }

    public int hashCode() {
        return (this.f11589a.hashCode() * 31) + this.f11590b.hashCode();
    }

    public String toString() {
        return "ProductQueryResult(productDetails=" + this.f11589a + ", unfetchedProducts=" + this.f11590b + ")";
    }
}
