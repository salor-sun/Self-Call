package N;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11064a;

    public b(int i10) {
        this.f11064a = i10;
    }

    public final int a() {
        return this.f11064a;
    }

    public final void b(int i10) {
        this.f11064a += i10;
    }

    public final void c(int i10) {
        this.f11064a = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f11064a == ((b) obj).f11064a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f11064a);
    }

    public String toString() {
        return "DeltaCounter(count=" + this.f11064a + ')';
    }

    public /* synthetic */ b(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
