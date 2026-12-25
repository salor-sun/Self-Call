package Ca;

import java.io.Serializable;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f2578q;

    public b(List list) {
        n.g(list, "uris");
        this.f2578q = list;
    }

    public final List a() {
        return this.f2578q;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && n.c(this.f2578q, ((b) obj).f2578q);
    }

    public int hashCode() {
        return this.f2578q.hashCode();
    }

    public String toString() {
        return "DeleteContractInput(uris=" + this.f2578q + ")";
    }
}
