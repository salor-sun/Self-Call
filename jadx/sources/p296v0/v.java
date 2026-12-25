package p296v0;

import p198o0.I;
import p225q.AbstractC2869n;
import p225q.L;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f44463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C3036c f44464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC2869n f44465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L f44466d = new L(2);

    public v(I i10, C3036c c3036c, AbstractC2869n abstractC2869n) {
        this.f44463a = i10;
        this.f44464b = c3036c;
        this.f44465c = abstractC2869n;
    }

    public final n a(int i10) {
        return (n) this.f44465c.b(i10);
    }

    public final L b() {
        return this.f44466d;
    }

    public final n c() {
        return this.f44463a;
    }

    public final s d() {
        return new s(this.f44464b, false, this.f44463a, new l());
    }

    public final void e(n nVar, l lVar) {
        L l10 = this.f44466d;
        Object[] objArr = l10.f41685a;
        int i10 = l10.f41686b;
        for (int i11 = 0; i11 < i10; i11++) {
            ((p) objArr[i11]).a(nVar, lVar);
        }
    }
}
