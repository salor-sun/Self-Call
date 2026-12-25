package p260s6;

import com.facebook.react.uimanager.A;
import com.facebook.react.uimanager.J;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f42910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f42911b;

    public l(float f10, float f11) {
        this.f42910a = f10;
        this.f42911b = f11;
    }

    public final float a() {
        return this.f42910a;
    }

    public final float b() {
        return this.f42911b;
    }

    public final l c() {
        return new l(J.i(this.f42910a), J.i(this.f42911b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Float.compare(this.f42910a, lVar.f42910a) == 0 && Float.compare(this.f42911b, lVar.f42911b) == 0;
    }

    public int hashCode() {
        return (Float.hashCode(this.f42910a) * 31) + Float.hashCode(this.f42911b);
    }

    public String toString() {
        return "CornerRadii(horizontal=" + this.f42910a + ", vertical=" + this.f42911b + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(A a10, float f10, float f11) {
        this(a10.b(f10), a10.b(f11));
        n.g(a10, "length");
    }
}
