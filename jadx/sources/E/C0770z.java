package E;

/* JADX INFO: renamed from: E.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0770z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p012ab.o f4419b;

    public C0770z(Object obj, p012ab.o oVar) {
        p026bb.n.g(oVar, "transition");
        this.f4418a = obj;
        this.f4419b = oVar;
    }

    public final Object a() {
        return this.f4418a;
    }

    public final p012ab.o b() {
        return this.f4419b;
    }

    public final Object c() {
        return this.f4418a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0770z)) {
            return false;
        }
        C0770z c0770z = (C0770z) obj;
        return p026bb.n.c(this.f4418a, c0770z.f4418a) && p026bb.n.c(this.f4419b, c0770z.f4419b);
    }

    public int hashCode() {
        Object obj = this.f4418a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f4419b.hashCode();
    }

    public String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.f4418a + ", transition=" + this.f4419b + ')';
    }
}
