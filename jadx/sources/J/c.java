package J;

import Na.AbstractC1183d;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface c extends List, b, p040cb.a {

    private static final class a extends AbstractC1183d implements c {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final c f7750r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f7751s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final int f7752t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f7753u;

        public a(c cVar, int i10, int i11) {
            this.f7750r = cVar;
            this.f7751s = i10;
            this.f7752t = i11;
            N.d.c(i10, i11, cVar.size());
            this.f7753u = i11 - i10;
        }

        @Override // Na.AbstractC1181b
        public int b() {
            return this.f7753u;
        }

        @Override // Na.AbstractC1183d, java.util.List
        public Object get(int i10) {
            N.d.a(i10, this.f7753u);
            return this.f7750r.get(this.f7751s + i10);
        }

        @Override // Na.AbstractC1183d, java.util.List, J.c
        public c subList(int i10, int i11) {
            N.d.c(i10, i11, this.f7753u);
            c cVar = this.f7750r;
            int i12 = this.f7751s;
            return new a(cVar, i10 + i12, i12 + i11);
        }
    }

    @Override // java.util.List
    default c subList(int i10, int i11) {
        return new a(this, i10, i11);
    }
}
