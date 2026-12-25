package Wb;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Qb.b f18254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18255b;

    public f(Qb.b bVar, int i10) {
        p026bb.n.g(bVar, "classId");
        this.f18254a = bVar;
        this.f18255b = i10;
    }

    public final Qb.b a() {
        return this.f18254a;
    }

    public final int b() {
        return this.f18255b;
    }

    public final int c() {
        return this.f18255b;
    }

    public final Qb.b d() {
        return this.f18254a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return p026bb.n.c(this.f18254a, fVar.f18254a) && this.f18255b == fVar.f18255b;
    }

    public int hashCode() {
        return (this.f18254a.hashCode() * 31) + Integer.hashCode(this.f18255b);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f18255b;
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("kotlin/Array<");
        }
        sb2.append(this.f18254a);
        int i12 = this.f18255b;
        for (int i13 = 0; i13 < i12; i13++) {
            sb2.append(">");
        }
        return sb2.toString();
    }
}
