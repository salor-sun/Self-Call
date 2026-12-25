package p222pa;

import java.io.Serializable;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f41482q;

    public c(List list) {
        n.g(list, "uris");
        this.f41482q = list;
    }

    public final List a() {
        return this.f41482q;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && n.c(this.f41482q, ((c) obj).f41482q);
    }

    public int hashCode() {
        return this.f41482q.hashCode();
    }

    public String toString() {
        return "DeleteContractInput(uris=" + this.f41482q + ")";
    }
}
