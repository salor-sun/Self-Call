package A;

import K0.h;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f5a;

    public /* synthetic */ d(float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10);
    }

    @Override // A.b
    public float a(long j10, K0.d dVar) {
        return dVar.S0(this.f5a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && h.m(this.f5a, ((d) obj).f5a);
    }

    public int hashCode() {
        return h.n(this.f5a);
    }

    public String toString() {
        return "CornerSize(size = " + this.f5a + ".dp)";
    }

    private d(float f10) {
        this.f5a = f10;
    }
}
