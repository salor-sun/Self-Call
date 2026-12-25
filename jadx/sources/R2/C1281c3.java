package R2;

import D1.C0720b;
import D1.C0733o;
import G1.AbstractC0879a;
import G1.InterfaceC0885g;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p023b8.AbstractC1937u;

/* JADX INFO: renamed from: R2.c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1281c3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f14937b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashMap f14938c = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D3 f14939a;

    /* JADX INFO: renamed from: R2.c3$b */
    public static final class b extends c {

        /* JADX INFO: renamed from: R2.c3$b$a */
        class a implements d {
            a() {
            }
        }

        public b(Context context, D1.N n10) {
            super(context, n10, new a());
        }

        public C1281c3 b() {
            if (this.f14947h == null) {
                this.f14947h = new C1261a(new I1.j(this.f14940a));
            }
            return new C1281c3(this.f14940a, this.f14942c, this.f14941b, this.f14944e, this.f14949j, this.f14950k, this.f14951l, this.f14943d, this.f14945f, this.f14946g, (InterfaceC0885g) AbstractC0879a.e(this.f14947h), this.f14948i, this.f14952m, 0);
        }

        public b c(d dVar) {
            return (b) super.a(dVar);
        }
    }

    /* JADX INFO: renamed from: R2.c3$c */
    static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f14940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final D1.N f14941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f14942c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        d f14943d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        PendingIntent f14944e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Bundle f14945f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Bundle f14946g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        InterfaceC0885g f14947h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f14948i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        AbstractC1937u f14949j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        AbstractC1937u f14950k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        AbstractC1937u f14951l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f14952m;

        public c(Context context, D1.N n10, d dVar) {
            this.f14940a = (Context) AbstractC0879a.e(context);
            this.f14941b = (D1.N) AbstractC0879a.e(n10);
            AbstractC0879a.a(n10.L0());
            this.f14942c = "";
            this.f14943d = dVar;
            this.f14945f = new Bundle();
            this.f14946g = new Bundle();
            this.f14949j = AbstractC1937u.F();
            this.f14950k = AbstractC1937u.F();
            this.f14948i = true;
            this.f14952m = true;
            this.f14951l = AbstractC1937u.F();
        }

        c a(d dVar) {
            this.f14943d = (d) AbstractC0879a.e(dVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: R2.c3$e */
    public static final class e {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final P6 f14953h = new P6.b().c().e();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final P6 f14954i = new P6.b().b().c().e();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final D1.N.b f14955j = new D1.N.b.a().d().f();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f14956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final P6 f14957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final D1.N.b f14958c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AbstractC1937u f14959d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AbstractC1937u f14960e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Bundle f14961f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final PendingIntent f14962g;

        /* JADX INFO: renamed from: R2.c3$e$a */
        public static class a {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private AbstractC1937u f14965c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private AbstractC1937u f14966d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Bundle f14967e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private PendingIntent f14968f;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private D1.N.b f14964b = e.f14955j;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private P6 f14963a = e.f14953h;

            public a(C1281c3 c1281c3) {
            }

            public e a() {
                return new e(true, this.f14963a, this.f14964b, this.f14965c, this.f14966d, this.f14967e, this.f14968f);
            }

            public a b(D1.N.b bVar) {
                this.f14964b = (D1.N.b) AbstractC0879a.e(bVar);
                return this;
            }

            public a c(P6 p10) {
                this.f14963a = (P6) AbstractC0879a.e(p10);
                return this;
            }

            public a d(List list) {
                this.f14965c = list == null ? null : AbstractC1937u.z(list);
                return this;
            }

            public a e(List list) {
                this.f14966d = list == null ? null : AbstractC1937u.z(list);
                return this;
            }
        }

        public static e a(P6 p10, D1.N.b bVar) {
            return new e(true, p10, bVar, null, null, null, null);
        }

        public static e b() {
            return new e(false, P6.f14661b, D1.N.b.f2945b, AbstractC1937u.F(), AbstractC1937u.F(), Bundle.EMPTY, null);
        }

        private e(boolean z10, P6 p10, D1.N.b bVar, AbstractC1937u abstractC1937u, AbstractC1937u abstractC1937u2, Bundle bundle, PendingIntent pendingIntent) {
            this.f14956a = z10;
            this.f14957b = p10;
            this.f14958c = bVar;
            this.f14959d = abstractC1937u;
            this.f14960e = abstractC1937u2;
            this.f14961f = bundle;
            this.f14962g = pendingIntent;
        }
    }

    /* JADX INFO: renamed from: R2.c3$g */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final S2.q.b f14969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f14970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f14971c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f14972d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final f f14973e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Bundle f14974f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f14975g;

        g(S2.q.b bVar, int i10, int i11, boolean z10, f fVar, Bundle bundle, int i12) {
            this.f14969a = bVar;
            this.f14970b = i10;
            this.f14971c = i11;
            this.f14972d = z10;
            this.f14973e = fVar;
            this.f14974f = bundle;
            this.f14975g = i12;
        }

        static g a() {
            return new g(new S2.q.b("android.media.session.MediaController", -1, -1), 0, 0, false, null, Bundle.EMPTY, 0);
        }

        public Bundle b() {
            return new Bundle(this.f14974f);
        }

        f c() {
            return this.f14973e;
        }

        public int d() {
            return this.f14970b;
        }

        public int e() {
            return this.f14971c;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof g)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            g gVar = (g) obj;
            f fVar = this.f14973e;
            return (fVar == null && gVar.f14973e == null) ? this.f14969a.equals(gVar.f14969a) : Objects.equals(fVar, gVar.f14973e);
        }

        public String f() {
            return this.f14969a.a();
        }

        S2.q.b g() {
            return this.f14969a;
        }

        public boolean h() {
            return this.f14972d;
        }

        public int hashCode() {
            return Objects.hash(this.f14973e, this.f14969a);
        }

        public String toString() {
            return "ControllerInfo {pkg=" + this.f14969a.a() + ", uid=" + this.f14969a.c() + "}";
        }
    }

    /* JADX INFO: renamed from: R2.c3$h */
    interface h {
        void a(C1281c3 c1281c3);

        boolean b(C1281c3 c1281c3);
    }

    /* JADX INFO: renamed from: R2.c3$i */
    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC1937u f14976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f14977b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f14978c;

        public i(List list, int i10, long j10) {
            this.f14976a = AbstractC1937u.z(list);
            this.f14977b = i10;
            this.f14978c = j10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return this.f14976a.equals(iVar.f14976a) && this.f14977b == iVar.f14977b && this.f14978c == iVar.f14978c;
        }

        public int hashCode() {
            return (((this.f14976a.hashCode() * 31) + this.f14977b) * 31) + p066e8.h.c(this.f14978c);
        }
    }

    C1281c3(Context context, String str, D1.N n10, PendingIntent pendingIntent, AbstractC1937u abstractC1937u, AbstractC1937u abstractC1937u2, AbstractC1937u abstractC1937u3, d dVar, Bundle bundle, Bundle bundle2, InterfaceC0885g interfaceC0885g, boolean z10, boolean z11, int i10) {
        synchronized (f14937b) {
            HashMap map = f14938c;
            if (map.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=" + str);
            }
            map.put(str, this);
        }
        this.f14939a = b(context, str, n10, pendingIntent, abstractC1937u, abstractC1937u2, abstractC1937u3, dVar, bundle, bundle2, interfaceC0885g, z10, z11, i10);
    }

    static C1281c3 k(Uri uri) {
        synchronized (f14937b) {
            try {
                for (C1281c3 c1281c3 : f14938c.values()) {
                    if (Objects.equals(c1281c3.m(), uri)) {
                        return c1281c3;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void a() {
        this.f14939a.M();
    }

    D3 b(Context context, String str, D1.N n10, PendingIntent pendingIntent, AbstractC1937u abstractC1937u, AbstractC1937u abstractC1937u2, AbstractC1937u abstractC1937u3, d dVar, Bundle bundle, Bundle bundle2, InterfaceC0885g interfaceC0885g, boolean z10, boolean z11, int i10) {
        return new D3(this, context, str, n10, pendingIntent, abstractC1937u, abstractC1937u2, abstractC1937u3, dVar, bundle, bundle2, interfaceC0885g, z10, z11);
    }

    public AbstractC1937u c() {
        return this.f14939a.b0();
    }

    public final String d() {
        return this.f14939a.c0();
    }

    D3 e() {
        return this.f14939a;
    }

    final IBinder f() {
        return this.f14939a.d0();
    }

    public AbstractC1937u g() {
        return this.f14939a.e0();
    }

    public g h() {
        return this.f14939a.f0();
    }

    public final MediaSession.Token i() {
        return this.f14939a.g0();
    }

    public final D1.N j() {
        return this.f14939a.j0().R0();
    }

    public final T6 l() {
        return this.f14939a.m0();
    }

    final Uri m() {
        return this.f14939a.n0();
    }

    final void n(InterfaceC1389q interfaceC1389q, g gVar) {
        this.f14939a.N(interfaceC1389q, gVar);
    }

    final boolean o() {
        return this.f14939a.t0();
    }

    public final void p() {
        try {
            synchronized (f14937b) {
                f14938c.remove(this.f14939a.c0());
            }
            this.f14939a.L0();
        } catch (Exception unused) {
        }
    }

    public final void q(List list) {
        AbstractC0879a.f(list, "layout must not be null");
        this.f14939a.P0(AbstractC1937u.z(list));
    }

    final void r(h hVar) {
        this.f14939a.Q0(hVar);
    }

    /* JADX INFO: renamed from: R2.c3$f */
    interface f {
        default void f(int i10) {
        }

        default void u(int i10) {
        }

        default void A(int i10, C0720b c0720b) {
        }

        default void B(int i10, float f10) {
        }

        default void C(int i10, D1.a0 a0Var) {
        }

        default void D(int i10, int i11) {
        }

        default void F(int i10, D1.e0 e0Var) {
        }

        default void G(int i10, boolean z10) {
        }

        default void a(int i10, D1.L l10) {
        }

        default void b(int i10, D1.G g10) {
        }

        default void c(int i10, long j10) {
        }

        default void e(int i10, int i11) {
        }

        default void g(int i10, D1.i0 i0Var) {
        }

        default void i(int i10, S6 s10) {
        }

        default void k(int i10, List list) {
        }

        default void m(int i10, C0733o c0733o) {
        }

        default void q(int i10, C1436w c1436w) {
        }

        default void r(int i10, D1.N.b bVar) {
        }

        default void s(int i10, boolean z10) {
        }

        default void t(int i10, D1.M m10) {
        }

        default void w(int i10, boolean z10) {
        }

        default void x(int i10, long j10) {
        }

        default void z(int i10, D1.G g10) {
        }

        default void d(int i10, O6 o10, Bundle bundle) {
        }

        default void j(int i10, D1.A a10, int i11) {
        }

        default void l(int i10, D1.V v10, int i11) {
        }

        default void n(int i10, boolean z10, int i11) {
        }

        default void o(int i10, int i11, D1.L l10) {
        }

        default void p(int i10, int i11, boolean z10) {
        }

        default void y(int i10, I6 i11, I6 i12) {
        }

        default void E(int i10, D1.N.e eVar, D1.N.e eVar2, int i11) {
        }

        default void h(int i10, H6 h10, D1.N.b bVar, boolean z10, boolean z11) {
        }

        default void v(int i10, R6 r10, boolean z10, boolean z11, int i11) {
        }
    }

    /* JADX INFO: renamed from: R2.c3$d */
    public interface d {
        default e a(C1281c3 c1281c3, g gVar) {
            return new e.a(c1281c3).a();
        }

        default com.google.common.util.concurrent.o b(C1281c3 c1281c3, g gVar, String str, D1.O o10) {
            return com.google.common.util.concurrent.i.d(new S6(-6));
        }

        default com.google.common.util.concurrent.o d(C1281c3 c1281c3, g gVar, List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((D1.A) it.next()).f2669b == null) {
                    return com.google.common.util.concurrent.i.c(new UnsupportedOperationException());
                }
            }
            return com.google.common.util.concurrent.i.d(list);
        }

        default com.google.common.util.concurrent.o e(C1281c3 c1281c3, g gVar) {
            return com.google.common.util.concurrent.i.c(new UnsupportedOperationException());
        }

        default com.google.common.util.concurrent.o f(C1281c3 c1281c3, g gVar, O6 o10, Bundle bundle) {
            return com.google.common.util.concurrent.i.d(new S6(-6));
        }

        default com.google.common.util.concurrent.o g(C1281c3 c1281c3, g gVar, List list, final int i10, final long j10) {
            return G1.Y.A1(d(c1281c3, gVar, list), new com.google.common.util.concurrent.c() { // from class: R2.d3
                @Override // com.google.common.util.concurrent.c
                public final com.google.common.util.concurrent.o apply(Object obj) {
                    return com.google.common.util.concurrent.i.d(new C1281c3.i((List) obj, i10, j10));
                }
            });
        }

        default com.google.common.util.concurrent.o i(C1281c3 c1281c3, g gVar, D1.O o10) {
            return com.google.common.util.concurrent.i.d(new S6(-6));
        }

        default boolean l(C1281c3 c1281c3, g gVar, Intent intent) {
            return false;
        }

        default int m(C1281c3 c1281c3, g gVar, int i10) {
            return 0;
        }

        default void h(C1281c3 c1281c3, g gVar) {
        }

        default void k(C1281c3 c1281c3, g gVar) {
        }

        default void c(C1281c3 c1281c3, g gVar, D1.N.b bVar) {
        }
    }
}
