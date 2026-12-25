package p338y0;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H0 f45560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H0 f45561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H0 f45562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final H0 f45563d;

    public O0(H0 h10, H0 h11, H0 h12, H0 h13) {
        this.f45560a = h10;
        this.f45561b = h11;
        this.f45562c = h12;
        this.f45563d = h13;
    }

    public final H0 a() {
        return this.f45561b;
    }

    public final H0 b() {
        return this.f45562c;
    }

    public final H0 c() {
        return this.f45563d;
    }

    public final H0 d() {
        return this.f45560a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof O0)) {
            return false;
        }
        O0 o10 = (O0) obj;
        return n.c(this.f45560a, o10.f45560a) && n.c(this.f45561b, o10.f45561b) && n.c(this.f45562c, o10.f45562c) && n.c(this.f45563d, o10.f45563d);
    }

    public int hashCode() {
        H0 h10 = this.f45560a;
        int iHashCode = (h10 != null ? h10.hashCode() : 0) * 31;
        H0 h11 = this.f45561b;
        int iHashCode2 = (iHashCode + (h11 != null ? h11.hashCode() : 0)) * 31;
        H0 h12 = this.f45562c;
        int iHashCode3 = (iHashCode2 + (h12 != null ? h12.hashCode() : 0)) * 31;
        H0 h13 = this.f45563d;
        return iHashCode3 + (h13 != null ? h13.hashCode() : 0);
    }
}
