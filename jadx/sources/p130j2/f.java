package p130j2;

import G1.H;
import p023b8.AbstractC1937u;
import p023b8.Y;

/* JADX INFO: loaded from: classes.dex */
final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1937u f38020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f38021b;

    private f(int i10, AbstractC1937u abstractC1937u) {
        this.f38021b = i10;
        this.f38020a = abstractC1937u;
    }

    private static a a(int i10, int i11, H h10) {
        switch (i10) {
            case 1718776947:
                return g.d(i11, h10);
            case 1751742049:
                return c.b(h10);
            case 1752331379:
                return d.c(h10);
            case 1852994675:
                return h.a(h10);
            default:
                return null;
        }
    }

    public static f c(int i10, H h10) {
        AbstractC1937u.a aVar = new AbstractC1937u.a();
        int iJ = h10.j();
        int iB = -2;
        while (h10.a() > 8) {
            int iZ = h10.z();
            int iG = h10.g() + h10.z();
            h10.a0(iG);
            a aVarC = iZ == 1414744396 ? c(h10.z(), h10) : a(iZ, iB, h10);
            if (aVarC != null) {
                if (aVarC.getType() == 1752331379) {
                    iB = ((d) aVarC).b();
                }
                aVar.a(aVarC);
            }
            h10.b0(iG);
            h10.a0(iJ);
        }
        return new f(i10, aVar.k());
    }

    public a b(Class cls) {
        Y it = this.f38020a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.getClass() == cls) {
                return aVar;
            }
        }
        return null;
    }

    @Override // p130j2.a
    public int getType() {
        return this.f38021b;
    }
}
