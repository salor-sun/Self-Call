package p075f3;

import p061e3.n;

/* JADX INFO: renamed from: f3.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2404k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f35459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f35460b;

    public C2404k(n nVar, boolean z10) {
        this.f35459a = nVar;
        this.f35460b = z10;
    }

    public final n a() {
        return this.f35459a;
    }

    public final boolean b() {
        return this.f35460b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2404k)) {
            return false;
        }
        C2404k c2404k = (C2404k) obj;
        return p026bb.n.c(this.f35459a, c2404k.f35459a) && this.f35460b == c2404k.f35460b;
    }

    public int hashCode() {
        return (this.f35459a.hashCode() * 31) + Boolean.hashCode(this.f35460b);
    }

    public String toString() {
        return "DecodeResult(image=" + this.f35459a + ", isSampled=" + this.f35460b + ')';
    }
}
