package p210oc;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f41000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f41001b;

    public a(Object obj, Object obj2) {
        this.f41000a = obj;
        this.f41001b = obj2;
    }

    public final Object a() {
        return this.f41000a;
    }

    public final Object b() {
        return this.f41001b;
    }

    public final Object c() {
        return this.f41000a;
    }

    public final Object d() {
        return this.f41001b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.c(this.f41000a, aVar.f41000a) && n.c(this.f41001b, aVar.f41001b);
    }

    public int hashCode() {
        Object obj = this.f41000a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f41001b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "ApproximationBounds(lower=" + this.f41000a + ", upper=" + this.f41001b + ')';
    }
}
