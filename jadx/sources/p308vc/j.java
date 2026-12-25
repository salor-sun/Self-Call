package p308vc;

import p026bb.n;
import p111hb.f;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f44838b;

    public j(String str, f fVar) {
        n.g(str, "value");
        n.g(fVar, "range");
        this.f44837a = str;
        this.f44838b = fVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return n.c(this.f44837a, jVar.f44837a) && n.c(this.f44838b, jVar.f44838b);
    }

    public int hashCode() {
        return (this.f44837a.hashCode() * 31) + this.f44838b.hashCode();
    }

    public String toString() {
        return "MatchGroup(value=" + this.f44837a + ", range=" + this.f44838b + ')';
    }
}
