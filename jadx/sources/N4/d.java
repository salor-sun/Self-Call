package N4;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f11458b = d.class;

    public d(int i10) {
        this.f11457a = i10;
    }

    @Override // N4.a
    public void a() {
        a.C0163a.c(this);
    }

    @Override // N4.a
    public void b(int i10, int i11, p012ab.a aVar) {
        a.C0163a.d(this, i10, i11, aVar);
    }

    @Override // N4.a
    public void c(b bVar, L4.b bVar2, K4.a aVar, int i10, p012ab.a aVar2) {
        n.g(bVar, "bitmapFramePreparer");
        n.g(bVar2, "bitmapFrameCache");
        n.g(aVar, "animationBackend");
        int i11 = this.f11457a;
        int i12 = 1;
        if (1 <= i11) {
            while (true) {
                int iA = (i10 + i12) % aVar.a();
                if (p146k4.a.w(2)) {
                    p146k4.a.z(this.f11458b, "Preparing frame %d, last drawn: %d", Integer.valueOf(iA), Integer.valueOf(i10));
                }
                if (!bVar.a(bVar2, aVar, iA)) {
                    return;
                }
                if (i12 == i11) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        if (aVar2 != null) {
            aVar2.invoke();
        }
    }

    @Override // N4.a
    public p188n4.a d(int i10, int i11, int i12) {
        return a.C0163a.b(this, i10, i11, i12);
    }

    @Override // N4.a
    public void e() {
        a.C0163a.a(this);
    }
}
