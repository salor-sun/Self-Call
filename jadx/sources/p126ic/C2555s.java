package p126ic;

import p026bb.E;
import p026bb.n;
import p125ib.d;
import p265sb.h;
import p265sb.j;

/* JADX INFO: renamed from: ic.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2555s extends p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f37909a;

    public C2555s(h hVar) {
        n.g(hVar, "annotations");
        this.f37909a = hVar;
    }

    @Override // p126ic.p0
    public d b() {
        return E.b(C2555s.class);
    }

    @Override // p126ic.p0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C2555s a(C2555s c2555s) {
        return c2555s == null ? this : new C2555s(j.a(this.f37909a, c2555s.f37909a));
    }

    public final h e() {
        return this.f37909a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C2555s) {
            return n.c(((C2555s) obj).f37909a, this.f37909a);
        }
        return false;
    }

    @Override // p126ic.p0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C2555s c(C2555s c2555s) {
        if (n.c(c2555s, this)) {
            return this;
        }
        return null;
    }

    public int hashCode() {
        return this.f37909a.hashCode();
    }
}
