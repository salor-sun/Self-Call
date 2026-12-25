package M8;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class C implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9664a;

    public C(List list) {
        this.f9664a = list;
    }

    public final List a() {
        return this.f9664a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C) && p026bb.n.c(this.f9664a, ((C) obj).f9664a);
    }

    public int hashCode() {
        List list = this.f9664a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "FetchProductsResultProducts(value=" + this.f9664a + ")";
    }
}
