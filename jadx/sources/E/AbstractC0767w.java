package E;

import G.InterfaceC0838m;
import G.W0;

/* JADX INFO: renamed from: E.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0767w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final W0 f4406a = G.H.j(b.f4409r);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final W0 f4407b = G.H.h(null, a.f4408r, 1, null);

    /* JADX INFO: renamed from: E.w$a */
    static final class a extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f4408r = new a();

        a() {
            super(0);
        }

        public final float a() {
            return K0.h.j(0);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            return K0.h.f(a());
        }
    }

    /* JADX INFO: renamed from: E.w$b */
    static final class b extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f4409r = new b();

        b() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0766v invoke() {
            return C0759n.f4319a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long b(long j10, float f10, InterfaceC0838m interfaceC0838m, int i10) {
        return p001a0.Z.k(AbstractC0751f.b(j10, interfaceC0838m, i10 & 14), ((((float) Math.log(f10 + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public static final W0 c() {
        return f4407b;
    }

    public static final W0 d() {
        return f4406a;
    }
}
