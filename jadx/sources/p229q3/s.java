package p229q3;

import p061e3.n;
import p075f3.EnumC2403j;
import p159l3.d;

/* JADX INFO: loaded from: classes.dex */
public final class s implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f42018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f42019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EnumC2403j f42020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d.b f42021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f42022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f42023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f42024g;

    public s(n nVar, f fVar, EnumC2403j enumC2403j, d.b bVar, String str, boolean z10, boolean z11) {
        this.f42018a = nVar;
        this.f42019b = fVar;
        this.f42020c = enumC2403j;
        this.f42021d = bVar;
        this.f42022e = str;
        this.f42023f = z10;
        this.f42024g = z11;
    }

    public final EnumC2403j a() {
        return this.f42020c;
    }

    @Override // p229q3.j
    public f b() {
        return this.f42019b;
    }

    public n c() {
        return this.f42018a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return p026bb.n.c(this.f42018a, sVar.f42018a) && p026bb.n.c(this.f42019b, sVar.f42019b) && this.f42020c == sVar.f42020c && p026bb.n.c(this.f42021d, sVar.f42021d) && p026bb.n.c(this.f42022e, sVar.f42022e) && this.f42023f == sVar.f42023f && this.f42024g == sVar.f42024g;
    }

    public int hashCode() {
        int iHashCode = ((((this.f42018a.hashCode() * 31) + this.f42019b.hashCode()) * 31) + this.f42020c.hashCode()) * 31;
        d.b bVar = this.f42021d;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str = this.f42022e;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.f42023f)) * 31) + Boolean.hashCode(this.f42024g);
    }

    public String toString() {
        return "SuccessResult(image=" + this.f42018a + ", request=" + this.f42019b + ", dataSource=" + this.f42020c + ", memoryCacheKey=" + this.f42021d + ", diskCacheKey=" + this.f42022e + ", isSampled=" + this.f42023f + ", isPlaceholderCached=" + this.f42024g + ')';
    }
}
