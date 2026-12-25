package p321wb;

import Gb.b;
import p026bb.n;
import p251rb.i0;
import p335xb.u;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f45087a = new l();

    public static final class a implements Gb.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u f45088b;

        public a(u uVar) {
            n.g(uVar, "javaElement");
            this.f45088b = uVar;
        }

        @Override // p251rb.h0
        public i0 b() {
            i0 i0Var = i0.f42541a;
            n.f(i0Var, "NO_SOURCE_FILE");
            return i0Var;
        }

        @Override // Gb.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public u c() {
            return this.f45088b;
        }

        public String toString() {
            return a.class.getName() + ": " + c();
        }
    }

    private l() {
    }

    @Override // Gb.b
    public Gb.a a(Hb.l lVar) {
        n.g(lVar, "javaElement");
        return new a((u) lVar);
    }
}
