package M8;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class x1 implements InterfaceC1142w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f10865a;

    public x1(List list) {
        this.f10865a = list;
    }

    public final List a() {
        return this.f10865a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x1) && p026bb.n.c(this.f10865a, ((x1) obj).f10865a);
    }

    public int hashCode() {
        List list = this.f10865a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "RequestPurchaseResultPurchases(value=" + this.f10865a + ")";
    }
}
