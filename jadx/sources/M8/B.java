package M8;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class B implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9658a;

    public B(List list) {
        this.f9658a = list;
    }

    public final List a() {
        return this.f9658a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B) && p026bb.n.c(this.f9658a, ((B) obj).f9658a);
    }

    public int hashCode() {
        List list = this.f9658a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "FetchProductsResultAll(value=" + this.f9658a + ")";
    }
}
