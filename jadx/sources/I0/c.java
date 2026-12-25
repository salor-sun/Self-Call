package I0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.P;
import p001a0.Z;

/* JADX INFO: loaded from: classes.dex */
final class c implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f7257b;

    public /* synthetic */ c(long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10);
    }

    @Override // I0.o
    public float a() {
        return Z.n(b());
    }

    @Override // I0.o
    public long b() {
        return this.f7257b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Z.m(this.f7257b, ((c) obj).f7257b);
    }

    public int hashCode() {
        return Z.s(this.f7257b);
    }

    @Override // I0.o
    public P i() {
        return null;
    }

    public String toString() {
        return "ColorStyle(value=" + ((Object) Z.t(this.f7257b)) + ')';
    }

    private c(long j10) {
        this.f7257b = j10;
        if (j10 != 16) {
            return;
        }
        D0.a.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }
}
