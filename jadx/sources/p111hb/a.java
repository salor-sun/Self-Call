package p111hb;

/* JADX INFO: loaded from: classes2.dex */
final class a implements b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f37316q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final float f37317r;

    public a(float f10, float f11) {
        this.f37316q = f10;
        this.f37317r = f11;
    }

    @Override // p111hb.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Float a() {
        return Float.valueOf(this.f37317r);
    }

    @Override // p111hb.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Float b() {
        return Float.valueOf(this.f37316q);
    }

    public boolean e() {
        return this.f37316q > this.f37317r;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (e() && ((a) obj).e()) {
            return true;
        }
        a aVar = (a) obj;
        return this.f37316q == aVar.f37316q && this.f37317r == aVar.f37317r;
    }

    public int hashCode() {
        if (e()) {
            return -1;
        }
        return (Float.hashCode(this.f37316q) * 31) + Float.hashCode(this.f37317r);
    }

    public String toString() {
        return this.f37316q + ".." + this.f37317r;
    }
}
