package p103h3;

import p061e3.n;
import p075f3.EnumC2403j;

/* JADX INFO: loaded from: classes.dex */
public final class l implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f37076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EnumC2403j f37078c;

    public l(n nVar, boolean z10, EnumC2403j enumC2403j) {
        this.f37076a = nVar;
        this.f37077b = z10;
        this.f37078c = enumC2403j;
    }

    public final EnumC2403j a() {
        return this.f37078c;
    }

    public final n b() {
        return this.f37076a;
    }

    public final boolean c() {
        return this.f37077b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return p026bb.n.c(this.f37076a, lVar.f37076a) && this.f37077b == lVar.f37077b && this.f37078c == lVar.f37078c;
    }

    public int hashCode() {
        return (((this.f37076a.hashCode() * 31) + Boolean.hashCode(this.f37077b)) * 31) + this.f37078c.hashCode();
    }

    public String toString() {
        return "ImageFetchResult(image=" + this.f37076a + ", isSampled=" + this.f37077b + ", dataSource=" + this.f37078c + ')';
    }
}
