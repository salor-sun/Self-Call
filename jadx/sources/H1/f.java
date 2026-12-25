package H1;

import D1.H;
import G1.AbstractC0879a;

/* JADX INFO: loaded from: classes.dex */
public final class f implements H.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6542b;

    public f(float f10, float f11) {
        AbstractC0879a.b(f10 >= -90.0f && f10 <= 90.0f && f11 >= -180.0f && f11 <= 180.0f, "Invalid latitude or longitude");
        this.f6541a = f10;
        this.f6542b = f11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (this.f6541a == fVar.f6541a && this.f6542b == fVar.f6542b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + p066e8.c.a(this.f6541a)) * 31) + p066e8.c.a(this.f6542b);
    }

    public String toString() {
        return "xyz: latitude=" + this.f6541a + ", longitude=" + this.f6542b;
    }
}
