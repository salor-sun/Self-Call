package Z8;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f19606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f19607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f19608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f19609d;

    public f(List list, boolean z10, boolean z11, int i10) {
        p026bb.n.g(list, "data");
        this.f19606a = list;
        this.f19607b = z10;
        this.f19608c = z11;
        this.f19609d = i10;
    }

    public final List a() {
        return this.f19606a;
    }

    public final boolean b() {
        return this.f19608c;
    }

    public final boolean c() {
        return this.f19607b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return p026bb.n.c(this.f19606a, fVar.f19606a) && this.f19607b == fVar.f19607b && this.f19608c == fVar.f19608c && this.f19609d == fVar.f19609d;
    }

    public int hashCode() {
        return (((((this.f19606a.hashCode() * 31) + Boolean.hashCode(this.f19607b)) * 31) + Boolean.hashCode(this.f19608c)) * 31) + Integer.hashCode(this.f19609d);
    }

    public String toString() {
        return "ContactPage(data=" + this.f19606a + ", hasPreviousPage=" + this.f19607b + ", hasNextPage=" + this.f19608c + ", total=" + this.f19609d + ")";
    }

    public /* synthetic */ f(List list, boolean z10, boolean z11, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? false : z10, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? list.size() : i10);
    }
}
