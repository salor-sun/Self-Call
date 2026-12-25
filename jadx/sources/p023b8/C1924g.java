package p023b8;

import java.io.Serializable;
import p009a8.e;
import p009a8.i;
import p009a8.l;

/* JADX INFO: renamed from: b8.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1924g extends K implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final e f27229q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final K f27230r;

    C1924g(e eVar, K k10) {
        this.f27229q = (e) l.j(eVar);
        this.f27230r = (K) l.j(k10);
    }

    @Override // p023b8.K, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f27230r.compare(this.f27229q.apply(obj), this.f27229q.apply(obj2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1924g) {
            C1924g c1924g = (C1924g) obj;
            if (this.f27229q.equals(c1924g.f27229q) && this.f27230r.equals(c1924g.f27230r)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return i.b(this.f27229q, this.f27230r);
    }

    public String toString() {
        return this.f27230r + ".onResultOf(" + this.f27229q + ")";
    }
}
