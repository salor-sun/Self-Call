package M8;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class D implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9667a;

    public D(List list) {
        this.f9667a = list;
    }

    public final List a() {
        return this.f9667a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof D) && p026bb.n.c(this.f9667a, ((D) obj).f9667a);
    }

    public int hashCode() {
        List list = this.f9667a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "FetchProductsResultSubscriptions(value=" + this.f9667a + ")";
    }
}
