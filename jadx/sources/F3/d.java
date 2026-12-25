package F3;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
final class d implements D3.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D3.f f5189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D3.f f5190c;

    d(D3.f fVar, D3.f fVar2) {
        this.f5189b = fVar;
        this.f5190c = fVar2;
    }

    @Override // D3.f
    public void b(MessageDigest messageDigest) {
        this.f5189b.b(messageDigest);
        this.f5190c.b(messageDigest);
    }

    @Override // D3.f
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f5189b.equals(dVar.f5189b) && this.f5190c.equals(dVar.f5190c)) {
                return true;
            }
        }
        return false;
    }

    @Override // D3.f
    public int hashCode() {
        return (this.f5189b.hashCode() * 31) + this.f5190c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f5189b + ", signature=" + this.f5190c + '}';
    }
}
