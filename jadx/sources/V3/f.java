package V3;

import F3.j;

/* JADX INFO: loaded from: classes.dex */
public class f extends a {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static f f17657Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static f f17658R;

    public static f j0(Class cls) {
        return (f) new f().g(cls);
    }

    public static f k0(j jVar) {
        return (f) new f().h(jVar);
    }

    public static f l0(D3.f fVar) {
        return (f) new f().b0(fVar);
    }

    public static f m0(boolean z10) {
        if (z10) {
            if (f17657Q == null) {
                f17657Q = (f) ((f) new f().d0(true)).d();
            }
            return f17657Q;
        }
        if (f17658R == null) {
            f17658R = (f) ((f) new f().d0(false)).d();
        }
        return f17658R;
    }

    @Override // V3.a
    public boolean equals(Object obj) {
        return (obj instanceof f) && super.equals(obj);
    }

    @Override // V3.a
    public int hashCode() {
        return super.hashCode();
    }
}
