package p150k8;

import java.util.Set;
import p178m8.h;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h f38527q = new h(false);

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof i) && ((i) obj).f38527q.equals(this.f38527q);
        }
        return true;
    }

    public int hashCode() {
        return this.f38527q.hashCode();
    }

    public void q(String str, f fVar) {
        h hVar = this.f38527q;
        if (fVar == null) {
            fVar = h.f38526q;
        }
        hVar.put(str, fVar);
    }

    public Set r() {
        return this.f38527q.entrySet();
    }
}
