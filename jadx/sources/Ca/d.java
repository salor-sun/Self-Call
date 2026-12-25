package Ca;

import java.io.Serializable;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f2580q;

    public d(List list) {
        n.g(list, "uris");
        this.f2580q = list;
    }

    public final List a() {
        return this.f2580q;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && n.c(this.f2580q, ((d) obj).f2580q);
    }

    public int hashCode() {
        return this.f2580q.hashCode();
    }

    public String toString() {
        return "WriteContractInput(uris=" + this.f2580q + ")";
    }
}
