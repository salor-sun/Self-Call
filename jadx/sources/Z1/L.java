package Z1;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.InterfaceC0891m;
import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public interface L {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final D.b f19122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList f19123c;

        /* JADX INFO: renamed from: Z1.L$a$a, reason: collision with other inner class name */
        private static final class C0281a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f19124a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public L f19125b;

            public C0281a(Handler handler, L l10) {
                this.f19124a = handler;
                this.f19125b = l10;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public a A(int i10, D.b bVar) {
            return new a(this.f19123c, i10, bVar);
        }

        public void h(Handler handler, L l10) {
            AbstractC0879a.e(handler);
            AbstractC0879a.e(l10);
            this.f19123c.add(new C0281a(handler, l10));
        }

        public void i(final InterfaceC0891m interfaceC0891m) {
            for (C0281a c0281a : this.f19123c) {
                final L l10 = c0281a.f19125b;
                G1.Y.f1(c0281a.f19124a, new Runnable() { // from class: Z1.K
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC0891m.accept(l10);
                    }
                });
            }
        }

        public void j(int i10, C0739v c0739v, int i11, Object obj, long j10) {
            k(new B(1, i10, c0739v, i11, obj, G1.Y.B1(j10), -9223372036854775807L));
        }

        public void k(final B b10) {
            i(new InterfaceC0891m() { // from class: Z1.E
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    L.a aVar = this.f19099a;
                    ((L) obj).G(aVar.f19121a, aVar.f19122b, b10);
                }
            });
        }

        public void l(C1614y c1614y, int i10) {
            m(c1614y, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void m(C1614y c1614y, int i10, int i11, C0739v c0739v, int i12, Object obj, long j10, long j11) {
            n(c1614y, new B(i10, i11, c0739v, i12, obj, G1.Y.B1(j10), G1.Y.B1(j11)));
        }

        public void n(final C1614y c1614y, final B b10) {
            i(new InterfaceC0891m() { // from class: Z1.I
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    L.a aVar = this.f19113a;
                    ((L) obj).i0(aVar.f19121a, aVar.f19122b, c1614y, b10);
                }
            });
        }

        public void o(C1614y c1614y, int i10) {
            p(c1614y, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void p(C1614y c1614y, int i10, int i11, C0739v c0739v, int i12, Object obj, long j10, long j11) {
            q(c1614y, new B(i10, i11, c0739v, i12, obj, G1.Y.B1(j10), G1.Y.B1(j11)));
        }

        public void q(final C1614y c1614y, final B b10) {
            i(new InterfaceC0891m() { // from class: Z1.G
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    L.a aVar = this.f19105a;
                    ((L) obj).j0(aVar.f19121a, aVar.f19122b, c1614y, b10);
                }
            });
        }

        public void r(C1614y c1614y, int i10, int i11, C0739v c0739v, int i12, Object obj, long j10, long j11, IOException iOException, boolean z10) {
            t(c1614y, new B(i10, i11, c0739v, i12, obj, G1.Y.B1(j10), G1.Y.B1(j11)), iOException, z10);
        }

        public void s(C1614y c1614y, int i10, IOException iOException, boolean z10) {
            r(c1614y, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z10);
        }

        public void t(final C1614y c1614y, final B b10, final IOException iOException, final boolean z10) {
            i(new InterfaceC0891m() { // from class: Z1.H
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    L.a aVar = this.f19108a;
                    ((L) obj).R(aVar.f19121a, aVar.f19122b, c1614y, b10, iOException, z10);
                }
            });
        }

        public void u(C1614y c1614y, int i10, int i11) {
            v(c1614y, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i11);
        }

        public void v(C1614y c1614y, int i10, int i11, C0739v c0739v, int i12, Object obj, long j10, long j11, int i13) {
            w(c1614y, new B(i10, i11, c0739v, i12, obj, G1.Y.B1(j10), G1.Y.B1(j11)), i13);
        }

        public void w(final C1614y c1614y, final B b10, final int i10) {
            i(new InterfaceC0891m() { // from class: Z1.F
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    L.a aVar = this.f19101a;
                    ((L) obj).r0(aVar.f19121a, aVar.f19122b, c1614y, b10, i10);
                }
            });
        }

        public void x(L l10) {
            for (C0281a c0281a : this.f19123c) {
                if (c0281a.f19125b == l10) {
                    this.f19123c.remove(c0281a);
                }
            }
        }

        public void y(int i10, long j10, long j11) {
            z(new B(1, i10, null, 3, null, G1.Y.B1(j10), G1.Y.B1(j11)));
        }

        public void z(final B b10) {
            final D.b bVar = (D.b) AbstractC0879a.e(this.f19122b);
            i(new InterfaceC0891m() { // from class: Z1.J
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    L l10 = (L) obj;
                    l10.h0(this.f19116a.f19121a, bVar, b10);
                }
            });
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i10, D.b bVar) {
            this.f19123c = copyOnWriteArrayList;
            this.f19121a = i10;
            this.f19122b = bVar;
        }
    }

    void G(int i10, D.b bVar, B b10);

    void R(int i10, D.b bVar, C1614y c1614y, B b10, IOException iOException, boolean z10);

    void h0(int i10, D.b bVar, B b10);

    void i0(int i10, D.b bVar, C1614y c1614y, B b10);

    void j0(int i10, D.b bVar, C1614y c1614y, B b10);

    void r0(int i10, D.b bVar, C1614y c1614y, B b10, int i11);
}
