package O8;

import Na.X;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f12282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f12283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set f12285d;

    public d(boolean z10, boolean z11, boolean z12, Set set) {
        p026bb.n.g(set, "purchasing");
        this.f12282a = z10;
        this.f12283b = z11;
        this.f12284c = z12;
        this.f12285d = set;
    }

    public static /* synthetic */ d b(d dVar, boolean z10, boolean z11, boolean z12, Set set, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = dVar.f12282a;
        }
        if ((i10 & 2) != 0) {
            z11 = dVar.f12283b;
        }
        if ((i10 & 4) != 0) {
            z12 = dVar.f12284c;
        }
        if ((i10 & 8) != 0) {
            set = dVar.f12285d;
        }
        return dVar.a(z10, z11, z12, set);
    }

    public final d a(boolean z10, boolean z11, boolean z12, Set set) {
        p026bb.n.g(set, "purchasing");
        return new d(z10, z11, z12, set);
    }

    public final Set c() {
        return this.f12285d;
    }

    public final void d(boolean z10) {
        this.f12283b = z10;
    }

    public final void e(boolean z10) {
        this.f12282a = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f12282a == dVar.f12282a && this.f12283b == dVar.f12283b && this.f12284c == dVar.f12284c && p026bb.n.c(this.f12285d, dVar.f12285d);
    }

    public final void f(boolean z10) {
        this.f12284c = z10;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f12282a) * 31) + Boolean.hashCode(this.f12283b)) * 31) + Boolean.hashCode(this.f12284c)) * 31) + this.f12285d.hashCode();
    }

    public String toString() {
        return "LoadingStates(initConnection=" + this.f12282a + ", fetchProducts=" + this.f12283b + ", restorePurchases=" + this.f12284c + ", purchasing=" + this.f12285d + ")";
    }

    public /* synthetic */ d(boolean z10, boolean z11, boolean z12, Set set, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? X.d() : set);
    }
}
