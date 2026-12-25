package D3;

import java.security.MessageDigest;
import p225q.C2856a;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2856a f3446b = new Z3.b();

    private static void f(g gVar, Object obj, MessageDigest messageDigest) {
        gVar.g(obj, messageDigest);
    }

    @Override // D3.f
    public void b(MessageDigest messageDigest) {
        for (int i10 = 0; i10 < this.f3446b.size(); i10++) {
            f((g) this.f3446b.g(i10), this.f3446b.l(i10), messageDigest);
        }
    }

    public Object c(g gVar) {
        return this.f3446b.containsKey(gVar) ? this.f3446b.get(gVar) : gVar.c();
    }

    public void d(h hVar) {
        this.f3446b.h(hVar.f3446b);
    }

    public h e(g gVar, Object obj) {
        this.f3446b.put(gVar, obj);
        return this;
    }

    @Override // D3.f
    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f3446b.equals(((h) obj).f3446b);
        }
        return false;
    }

    @Override // D3.f
    public int hashCode() {
        return this.f3446b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f3446b + '}';
    }
}
