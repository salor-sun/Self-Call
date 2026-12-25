package Q1;

import D1.AbstractC0728j;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.C0892n;
import G1.InterfaceC0891m;
import G1.Y;
import M1.K1;
import Z1.C1614y;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: Q1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1251g implements InterfaceC1257m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f13515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f13516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f13517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f13518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f13519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f13520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f13521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap f13522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C0892n f13523i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p046d2.k f13524j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final K1 f13525k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final M f13526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final UUID f13527m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Looper f13528n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final e f13529o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f13530p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f13531q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HandlerThread f13532r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c f13533s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private K1.b f13534t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private InterfaceC1257m.a f13535u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f13536v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f13537w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private A.a f13538x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private A.d f13539y;

    /* JADX INFO: renamed from: Q1.g$a */
    public interface a {
        void a(Exception exc, boolean z10);

        void b();

        void c(C1251g c1251g);
    }

    /* JADX INFO: renamed from: Q1.g$b */
    public interface b {
        void a(C1251g c1251g, int i10);

        void b(C1251g c1251g, int i10);
    }

    /* JADX INFO: renamed from: Q1.g$c */
    private class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f13540a;

        public c(Looper looper) {
            super(looper);
        }

        private boolean a(Message message, N n10) {
            d dVar = (d) message.obj;
            if (!dVar.f13543b) {
                return false;
            }
            int i10 = dVar.f13546e + 1;
            dVar.f13546e = i10;
            if (i10 > C1251g.this.f13524j.b(3)) {
                return false;
            }
            long jA = C1251g.this.f13524j.a(new d2.k.c(new C1614y(dVar.f13542a, n10.f13508q, n10.f13509r, n10.f13510s, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f13544c, n10.f13511t), new Z1.B(3), n10.getCause() instanceof IOException ? (IOException) n10.getCause() : new f(n10.getCause()), dVar.f13546e));
            if (jA == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f13540a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jA);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void b(int i10, Object obj, boolean z10) {
            obtainMessage(i10, new d(C1614y.a(), z10, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        public synchronized void c() {
            removeCallbacksAndMessages(null);
            this.f13540a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objA;
            d dVar = (d) message.obj;
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    objA = C1251g.this.f13526l.a(C1251g.this.f13527m, (A.d) dVar.f13545d);
                } else {
                    if (i10 != 2) {
                        throw new RuntimeException();
                    }
                    objA = C1251g.this.f13526l.b(C1251g.this.f13527m, (A.a) dVar.f13545d);
                }
            } catch (N e10) {
                boolean zA = a(message, e10);
                objA = e10;
                if (zA) {
                    return;
                }
            } catch (Exception e11) {
                AbstractC0899v.j("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e11);
                objA = e11;
            }
            C1251g.this.f13524j.c(dVar.f13542a);
            synchronized (this) {
                try {
                    if (!this.f13540a) {
                        C1251g.this.f13529o.obtainMessage(message.what, Pair.create(dVar.f13545d, objA)).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Q1.g$d */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f13542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f13543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f13544c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f13545d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f13546e;

        public d(long j10, boolean z10, long j11, Object obj) {
            this.f13542a = j10;
            this.f13543b = z10;
            this.f13544c = j11;
            this.f13545d = obj;
        }
    }

    /* JADX INFO: renamed from: Q1.g$e */
    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i10 = message.what;
            if (i10 == 1) {
                C1251g.this.D(obj, obj2);
            } else {
                if (i10 != 2) {
                    return;
                }
                C1251g.this.x(obj, obj2);
            }
        }
    }

    /* JADX INFO: renamed from: Q1.g$f */
    public static final class f extends IOException {
        public f(Throwable th) {
            super(th);
        }
    }

    public C1251g(UUID uuid, A a10, a aVar, b bVar, List list, int i10, boolean z10, boolean z11, byte[] bArr, HashMap map, M m10, Looper looper, p046d2.k kVar, K1 k10) {
        if (i10 == 1 || i10 == 3) {
            AbstractC0879a.e(bArr);
        }
        this.f13527m = uuid;
        this.f13517c = aVar;
        this.f13518d = bVar;
        this.f13516b = a10;
        this.f13519e = i10;
        this.f13520f = z10;
        this.f13521g = z11;
        if (bArr != null) {
            this.f13537w = bArr;
            this.f13515a = null;
        } else {
            this.f13515a = Collections.unmodifiableList((List) AbstractC0879a.e(list));
        }
        this.f13522h = map;
        this.f13526l = m10;
        this.f13523i = new C0892n();
        this.f13524j = kVar;
        this.f13525k = k10;
        this.f13530p = 2;
        this.f13528n = looper;
        this.f13529o = new e(looper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(Object obj, Object obj2) {
        if (obj == this.f13539y) {
            if (this.f13530p == 2 || v()) {
                this.f13539y = null;
                if (obj2 instanceof Exception) {
                    this.f13517c.a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f13516b.g((byte[]) obj2);
                    this.f13517c.b();
                } catch (Exception e10) {
                    this.f13517c.a(e10, true);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    private boolean E() {
        if (v()) {
            return true;
        }
        try {
            byte[] bArrD = this.f13516b.d();
            this.f13536v = bArrD;
            this.f13516b.f(bArrD, this.f13525k);
            this.f13534t = this.f13516b.j(this.f13536v);
            final int i10 = 3;
            this.f13530p = 3;
            r(new InterfaceC0891m() { // from class: Q1.b
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    ((t.a) obj).k(i10);
                }
            });
            AbstractC0879a.e(this.f13536v);
            return true;
        } catch (NotProvisionedException unused) {
            this.f13517c.c(this);
            return false;
        } catch (Exception e10) {
            e = e10;
            if (x.d(e)) {
                this.f13517c.c(this);
                return false;
            }
            w(e, 1);
            return false;
        } catch (NoSuchMethodError e11) {
            e = e11;
            if (x.d(e)) {
                this.f13517c.c(this);
                return false;
            }
            w(e, 1);
            return false;
        }
    }

    private void F(byte[] bArr, int i10, boolean z10) {
        try {
            this.f13538x = this.f13516b.n(bArr, this.f13515a, i10, this.f13522h);
            ((c) Y.l(this.f13533s)).b(2, AbstractC0879a.e(this.f13538x), z10);
        } catch (Exception | NoSuchMethodError e10) {
            y(e10, true);
        }
    }

    private boolean H() {
        try {
            this.f13516b.e(this.f13536v, this.f13537w);
            return true;
        } catch (Exception | NoSuchMethodError e10) {
            w(e10, 1);
            return false;
        }
    }

    private void I() {
        if (Thread.currentThread() != this.f13528n.getThread()) {
            AbstractC0899v.j("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f13528n.getThread().getName(), new IllegalStateException());
        }
    }

    private void r(InterfaceC0891m interfaceC0891m) {
        Iterator it = this.f13523i.A().iterator();
        while (it.hasNext()) {
            interfaceC0891m.accept((t.a) it.next());
        }
    }

    private void s(boolean z10) {
        if (this.f13521g) {
            return;
        }
        byte[] bArr = (byte[]) Y.l(this.f13536v);
        int i10 = this.f13519e;
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2) {
                if (this.f13537w == null || H()) {
                    F(bArr, 2, z10);
                    return;
                }
                return;
            }
            if (i10 != 3) {
                return;
            }
            AbstractC0879a.e(this.f13537w);
            AbstractC0879a.e(this.f13536v);
            F(this.f13537w, 3, z10);
            return;
        }
        if (this.f13537w == null) {
            F(bArr, 1, z10);
            return;
        }
        if (this.f13530p == 4 || H()) {
            long jT = t();
            if (this.f13519e != 0 || jT > 60) {
                if (jT <= 0) {
                    w(new L(), 2);
                    return;
                } else {
                    this.f13530p = 4;
                    r(new InterfaceC0891m() { // from class: Q1.f
                        @Override // G1.InterfaceC0891m
                        public final void accept(Object obj) {
                            ((t.a) obj).j();
                        }
                    });
                    return;
                }
            }
            AbstractC0899v.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jT);
            F(bArr, 2, z10);
        }
    }

    private long t() {
        if (!AbstractC0728j.f3239d.equals(this.f13527m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) AbstractC0879a.e(P.b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    private boolean v() {
        int i10 = this.f13530p;
        return i10 == 3 || i10 == 4;
    }

    private void w(final Throwable th, int i10) {
        this.f13535u = new InterfaceC1257m.a(th, x.b(th, i10));
        AbstractC0899v.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            r(new InterfaceC0891m() { // from class: Q1.e
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    ((t.a) obj).l((Exception) th);
                }
            });
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!x.e(th) && !x.d(th)) {
                throw ((Error) th);
            }
        }
        if (this.f13530p != 4) {
            this.f13530p = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(Object obj, Object obj2) {
        if (obj == this.f13538x && v()) {
            this.f13538x = null;
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                y((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f13519e == 3) {
                    this.f13516b.m((byte[]) Y.l(this.f13537w), bArr);
                    r(new InterfaceC0891m() { // from class: Q1.c
                        @Override // G1.InterfaceC0891m
                        public final void accept(Object obj3) {
                            ((t.a) obj3).i();
                        }
                    });
                    return;
                }
                byte[] bArrM = this.f13516b.m(this.f13536v, bArr);
                int i10 = this.f13519e;
                if ((i10 == 2 || (i10 == 0 && this.f13537w != null)) && bArrM != null && bArrM.length != 0) {
                    this.f13537w = bArrM;
                }
                this.f13530p = 4;
                r(new InterfaceC0891m() { // from class: Q1.d
                    @Override // G1.InterfaceC0891m
                    public final void accept(Object obj3) {
                        ((t.a) obj3).h();
                    }
                });
            } catch (Exception e10) {
                e = e10;
                y(e, true);
            } catch (NoSuchMethodError e11) {
                e = e11;
                y(e, true);
            }
        }
    }

    private void y(Throwable th, boolean z10) {
        if ((th instanceof NotProvisionedException) || x.d(th)) {
            this.f13517c.c(this);
        } else {
            w(th, z10 ? 1 : 2);
        }
    }

    private void z() {
        if (this.f13519e == 0 && this.f13530p == 4) {
            Y.l(this.f13536v);
            s(false);
        }
    }

    void A(int i10) {
        if (i10 != 2) {
            return;
        }
        z();
    }

    void B() {
        if (E()) {
            s(true);
        }
    }

    void C(Exception exc, boolean z10) {
        w(exc, z10 ? 1 : 3);
    }

    void G() {
        this.f13539y = this.f13516b.c();
        ((c) Y.l(this.f13533s)).b(1, AbstractC0879a.e(this.f13539y), true);
    }

    @Override // Q1.InterfaceC1257m
    public void a(t.a aVar) {
        I();
        int i10 = this.f13531q;
        if (i10 <= 0) {
            AbstractC0899v.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i11 = i10 - 1;
        this.f13531q = i11;
        if (i11 == 0) {
            this.f13530p = 0;
            ((e) Y.l(this.f13529o)).removeCallbacksAndMessages(null);
            ((c) Y.l(this.f13533s)).c();
            this.f13533s = null;
            ((HandlerThread) Y.l(this.f13532r)).quit();
            this.f13532r = null;
            this.f13534t = null;
            this.f13535u = null;
            this.f13538x = null;
            this.f13539y = null;
            byte[] bArr = this.f13536v;
            if (bArr != null) {
                this.f13516b.l(bArr);
                this.f13536v = null;
            }
        }
        if (aVar != null) {
            this.f13523i.f(aVar);
            if (this.f13523i.b(aVar) == 0) {
                aVar.m();
            }
        }
        this.f13518d.b(this, this.f13531q);
    }

    @Override // Q1.InterfaceC1257m
    public final UUID b() {
        I();
        return this.f13527m;
    }

    @Override // Q1.InterfaceC1257m
    public void d(t.a aVar) {
        I();
        if (this.f13531q < 0) {
            AbstractC0899v.d("DefaultDrmSession", "Session reference count less than zero: " + this.f13531q);
            this.f13531q = 0;
        }
        if (aVar != null) {
            this.f13523i.a(aVar);
        }
        int i10 = this.f13531q + 1;
        this.f13531q = i10;
        if (i10 == 1) {
            AbstractC0879a.g(this.f13530p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f13532r = handlerThread;
            handlerThread.start();
            this.f13533s = new c(this.f13532r.getLooper());
            if (E()) {
                s(true);
            }
        } else if (aVar != null && v() && this.f13523i.b(aVar) == 1) {
            aVar.k(this.f13530p);
        }
        this.f13518d.a(this, this.f13531q);
    }

    @Override // Q1.InterfaceC1257m
    public boolean e() {
        I();
        return this.f13520f;
    }

    @Override // Q1.InterfaceC1257m
    public final InterfaceC1257m.a f() {
        I();
        if (this.f13530p == 1) {
            return this.f13535u;
        }
        return null;
    }

    @Override // Q1.InterfaceC1257m
    public final K1.b g() {
        I();
        return this.f13534t;
    }

    @Override // Q1.InterfaceC1257m
    public final int getState() {
        I();
        return this.f13530p;
    }

    @Override // Q1.InterfaceC1257m
    public Map h() {
        I();
        byte[] bArr = this.f13536v;
        if (bArr == null) {
            return null;
        }
        return this.f13516b.b(bArr);
    }

    @Override // Q1.InterfaceC1257m
    public boolean i(String str) {
        I();
        return this.f13516b.k((byte[]) AbstractC0879a.i(this.f13536v), str);
    }

    public boolean u(byte[] bArr) {
        I();
        return Arrays.equals(this.f13536v, bArr);
    }
}
