package E;

import G.InterfaceC0838m;

/* JADX INFO: renamed from: E.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0753h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0753h f4292a = new C0753h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static p012ab.o f4293b = O.g.c(-985536016, false, a.f4294r);

    /* JADX INFO: renamed from: E.h$a */
    static final class a extends p026bb.p implements p012ab.o {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f4294r = new a();

        a() {
            super(3);
        }

        public final void a(N n10, InterfaceC0838m interfaceC0838m, int i10) {
            int i11;
            p026bb.n.g(n10, "it");
            if ((i10 & 14) == 0) {
                i11 = i10 | (interfaceC0838m.W(n10) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if (((i11 & 91) ^ 18) == 0 && interfaceC0838m.k()) {
                interfaceC0838m.M();
            } else {
                S.d(n10, null, false, null, 0L, 0L, 0L, 0.0f, interfaceC0838m, i11 & 14, 254);
            }
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            android.support.v4.media.session.b.a(obj);
            a(null, (InterfaceC0838m) obj2, ((Number) obj3).intValue());
            return Ma.D.f10906a;
        }
    }

    public final p012ab.o a() {
        return f4293b;
    }
}
