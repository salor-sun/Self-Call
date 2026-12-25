package p222pa;

import java.io.Serializable;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f41484q;

    public f(List list) {
        n.g(list, "uris");
        this.f41484q = list;
    }

    public final List a() {
        return this.f41484q;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && n.c(this.f41484q, ((f) obj).f41484q);
    }

    public int hashCode() {
        return this.f41484q.hashCode();
    }

    public String toString() {
        return "WriteContractInput(uris=" + this.f41484q + ")";
    }
}
