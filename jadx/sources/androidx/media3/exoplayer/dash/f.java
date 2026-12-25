package androidx.media3.exoplayer.dash;

import D1.C0739v;
import D1.H;
import D1.InterfaceC0730l;
import D1.J;
import G1.Y;
import L1.F;
import Z1.b0;
import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import p102h2.O;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Handler.Callback {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p046d2.b f24729q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final b f24730r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private P1.c f24734v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f24735w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f24736x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f24737y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f24738z;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final TreeMap f24733u = new TreeMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Handler f24732t = Y.D(this);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p256s2.b f24731s = new p256s2.b();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f24739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f24740b;

        public a(long j10, long j11) {
            this.f24739a = j10;
            this.f24740b = j11;
        }
    }

    public interface b {
        void a(long j10);

        void b();
    }

    public final class c implements O {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b0 f24741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final F f24742b = new F();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p228q2.b f24743c = new p228q2.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f24744d = -9223372036854775807L;

        c(p046d2.b bVar) {
            this.f24741a = b0.m(bVar);
        }

        private p228q2.b h() {
            this.f24743c.l();
            if (this.f24741a.U(this.f24742b, this.f24743c, 0, false) != -4) {
                return null;
            }
            this.f24743c.z();
            return this.f24743c;
        }

        private void l(long j10, long j11) {
            f.this.f24732t.sendMessage(f.this.f24732t.obtainMessage(1, new a(j10, j11)));
        }

        private void m() {
            while (this.f24741a.N(false)) {
                p228q2.b bVarH = h();
                if (bVarH != null) {
                    long j10 = bVarH.f8133v;
                    H hA = f.this.f24731s.a(bVarH);
                    if (hA != null) {
                        p256s2.a aVar = (p256s2.a) hA.d(0);
                        if (f.h(aVar.f42807a, aVar.f42808b)) {
                            n(j10, aVar);
                        }
                    }
                }
            }
            this.f24741a.t();
        }

        private void n(long j10, p256s2.a aVar) {
            long jF = f.f(aVar);
            if (jF == -9223372036854775807L) {
                return;
            }
            l(j10, jF);
        }

        @Override // p102h2.O
        public void a(long j10, int i10, int i11, int i12, O.a aVar) {
            this.f24741a.a(j10, i10, i11, i12, aVar);
            m();
        }

        @Override // p102h2.O
        public int d(InterfaceC0730l interfaceC0730l, int i10, boolean z10, int i11) {
            return this.f24741a.b(interfaceC0730l, i10, z10);
        }

        @Override // p102h2.O
        public void e(C0739v c0739v) {
            this.f24741a.e(c0739v);
        }

        @Override // p102h2.O
        public void g(G1.H h10, int i10, int i11) {
            this.f24741a.c(h10, i10);
        }

        public boolean i(long j10) {
            return f.this.j(j10);
        }

        public void j(p003a2.e eVar) {
            long j10 = this.f24744d;
            if (j10 == -9223372036854775807L || eVar.f19837h > j10) {
                this.f24744d = eVar.f19837h;
            }
            f.this.m(eVar);
        }

        public boolean k(p003a2.e eVar) {
            long j10 = this.f24744d;
            return f.this.n(j10 != -9223372036854775807L && j10 < eVar.f19836g);
        }

        public void o() {
            this.f24741a.V();
        }
    }

    public f(P1.c cVar, b bVar, p046d2.b bVar2) {
        this.f24734v = cVar;
        this.f24730r = bVar;
        this.f24729q = bVar2;
    }

    private Map.Entry e(long j10) {
        return this.f24733u.ceilingEntry(Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long f(p256s2.a aVar) {
        try {
            return Y.c1(Y.K(aVar.f42811e));
        } catch (J unused) {
            return -9223372036854775807L;
        }
    }

    private void g(long j10, long j11) {
        Long l10 = (Long) this.f24733u.get(Long.valueOf(j11));
        if (l10 == null) {
            this.f24733u.put(Long.valueOf(j11), Long.valueOf(j10));
        } else if (l10.longValue() > j10) {
            this.f24733u.put(Long.valueOf(j11), Long.valueOf(j10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(String str, String str2) {
        if ("urn:mpeg:dash:event:2012".equals(str)) {
            return "1".equals(str2) || "2".equals(str2) || "3".equals(str2);
        }
        return false;
    }

    private void i() {
        if (this.f24736x) {
            this.f24737y = true;
            this.f24736x = false;
            this.f24730r.b();
        }
    }

    private void l() {
        this.f24730r.a(this.f24735w);
    }

    private void p() {
        Iterator it = this.f24733u.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < this.f24734v.f12654h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f24738z) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        a aVar = (a) message.obj;
        g(aVar.f24739a, aVar.f24740b);
        return true;
    }

    boolean j(long j10) {
        P1.c cVar = this.f24734v;
        boolean z10 = false;
        if (!cVar.f12650d) {
            return false;
        }
        if (this.f24737y) {
            return true;
        }
        Map.Entry entryE = e(cVar.f12654h);
        if (entryE != null && ((Long) entryE.getValue()).longValue() < j10) {
            this.f24735w = ((Long) entryE.getKey()).longValue();
            l();
            z10 = true;
        }
        if (z10) {
            i();
        }
        return z10;
    }

    public c k() {
        return new c(this.f24729q);
    }

    void m(p003a2.e eVar) {
        this.f24736x = true;
    }

    boolean n(boolean z10) {
        if (!this.f24734v.f12650d) {
            return false;
        }
        if (this.f24737y) {
            return true;
        }
        if (!z10) {
            return false;
        }
        i();
        return true;
    }

    public void o() {
        this.f24738z = true;
        this.f24732t.removeCallbacksAndMessages(null);
    }

    public void q(P1.c cVar) {
        this.f24737y = false;
        this.f24735w = -9223372036854775807L;
        this.f24734v = cVar;
        p();
    }
}
