package S;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f15617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f15618b;

    public c(w wVar, Integer num) {
        this.f15617a = wVar;
        this.f15618b = num;
    }

    public static /* synthetic */ c b(c cVar, w wVar, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            wVar = cVar.f15617a;
        }
        if ((i10 & 2) != 0) {
            num = cVar.f15618b;
        }
        return cVar.a(wVar, num);
    }

    public final c a(w wVar, Integer num) {
        return new c(wVar, num);
    }

    public final Integer c() {
        return this.f15618b;
    }

    public final w d() {
        return this.f15617a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return p026bb.n.c(this.f15617a, cVar.f15617a) && p026bb.n.c(this.f15618b, cVar.f15618b);
    }

    public int hashCode() {
        int iHashCode = this.f15617a.hashCode() * 31;
        Integer num = this.f15618b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "ComposeStackTraceFrame(sourceInfo=" + this.f15617a + ", groupOffset=" + this.f15618b + ')';
    }
}
