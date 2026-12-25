package I0;

import p001a0.P;
import p001a0.Z;
import p001a0.v0;

/* JADX INFO: loaded from: classes.dex */
final class b implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v0 f7255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f7256c;

    public b(v0 v0Var, float f10) {
        this.f7255b = v0Var;
        this.f7256c = f10;
    }

    @Override // I0.o
    public float a() {
        return this.f7256c;
    }

    @Override // I0.o
    public long b() {
        return Z.f19739b.e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return p026bb.n.c(this.f7255b, bVar.f7255b) && Float.compare(this.f7256c, bVar.f7256c) == 0;
    }

    public int hashCode() {
        return (this.f7255b.hashCode() * 31) + Float.hashCode(this.f7256c);
    }

    @Override // I0.o
    public P i() {
        return this.f7255b;
    }

    public final v0 j() {
        return this.f7255b;
    }

    public String toString() {
        return "BrushStyle(value=" + this.f7255b + ", alpha=" + this.f7256c + ')';
    }
}
