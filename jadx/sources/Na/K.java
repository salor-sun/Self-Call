package Na;

/* JADX INFO: loaded from: classes2.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f11650b;

    public K(int i10, Object obj) {
        this.f11649a = i10;
        this.f11650b = obj;
    }

    public final int a() {
        return this.f11649a;
    }

    public final Object b() {
        return this.f11650b;
    }

    public final int c() {
        return this.f11649a;
    }

    public final Object d() {
        return this.f11650b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k10 = (K) obj;
        return this.f11649a == k10.f11649a && p026bb.n.c(this.f11650b, k10.f11650b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f11649a) * 31;
        Object obj = this.f11650b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "IndexedValue(index=" + this.f11649a + ", value=" + this.f11650b + ')';
    }
}
