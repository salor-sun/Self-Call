package p103h3;

import p026bb.n;
import p075f3.EnumC2403j;
import p075f3.w;

/* JADX INFO: loaded from: classes.dex */
public final class o implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f37083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f37084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EnumC2403j f37085c;

    public o(w wVar, String str, EnumC2403j enumC2403j) {
        this.f37083a = wVar;
        this.f37084b = str;
        this.f37085c = enumC2403j;
    }

    public final EnumC2403j a() {
        return this.f37085c;
    }

    public final String b() {
        return this.f37084b;
    }

    public final w c() {
        return this.f37083a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return n.c(this.f37083a, oVar.f37083a) && n.c(this.f37084b, oVar.f37084b) && this.f37085c == oVar.f37085c;
    }

    public int hashCode() {
        int iHashCode = this.f37083a.hashCode() * 31;
        String str = this.f37084b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f37085c.hashCode();
    }

    public String toString() {
        return "SourceFetchResult(source=" + this.f37083a + ", mimeType=" + this.f37084b + ", dataSource=" + this.f37085c + ')';
    }
}
