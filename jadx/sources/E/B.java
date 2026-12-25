package E;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class B implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f3797a;

    public /* synthetic */ B(float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10);
    }

    @Override // E.a0
    public float a(K0.d dVar, float f10, float f11) {
        p026bb.n.g(dVar, "<this>");
        return f10 + (dVar.S0(this.f3797a) * Math.signum(f11 - f10));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B) && K0.h.m(this.f3797a, ((B) obj).f3797a);
    }

    public int hashCode() {
        return K0.h.n(this.f3797a);
    }

    public String toString() {
        return "FixedThreshold(offset=" + ((Object) K0.h.o(this.f3797a)) + ')';
    }

    private B(float f10) {
        this.f3797a = f10;
    }
}
