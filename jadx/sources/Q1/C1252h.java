package Q1;

import D1.AbstractC0728j;
import D1.C0734p;
import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.Y;
import M1.K1;
import android.media.ResourceBusyException;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import p023b8.AbstractC1937u;
import p023b8.AbstractC1939w;
import p023b8.U;

/* JADX INFO: renamed from: Q1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1252h implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UUID f13548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A.c f13549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final M f13550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap f13551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f13552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f13553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f13554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g f13555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p046d2.k f13556j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0194h f13557k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f13558l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f13559m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Set f13560n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set f13561o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f13562p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private A f13563q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private C1251g f13564r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private C1251g f13565s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Looper f13566t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Handler f13567u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f13568v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f13569w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private K1 f13570x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    volatile d f13571y;

    /* JADX INFO: renamed from: Q1.h$b */
    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f13575d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f13572a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private UUID f13573b = AbstractC0728j.f3239d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A.c f13574c = J.f13500d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f13576e = new int[0];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f13577f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private p046d2.k f13578g = new p046d2.j();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f13579h = 300000;

        public C1252h a(M m10) {
            return new C1252h(this.f13573b, this.f13574c, m10, this.f13572a, this.f13575d, this.f13576e, this.f13577f, this.f13578g, this.f13579h);
        }

        public b b(p046d2.k kVar) {
            this.f13578g = (p046d2.k) AbstractC0879a.e(kVar);
            return this;
        }

        public b c(boolean z10) {
            this.f13575d = z10;
            return this;
        }

        public b d(boolean z10) {
            this.f13577f = z10;
            return this;
        }

        public b e(int... iArr) {
            for (int i10 : iArr) {
                boolean z10 = true;
                if (i10 != 2 && i10 != 1) {
                    z10 = false;
                }
                AbstractC0879a.a(z10);
            }
            this.f13576e = (int[]) iArr.clone();
            return this;
        }

        public b f(UUID uuid, A.c cVar) {
            this.f13573b = (UUID) AbstractC0879a.e(uuid);
            this.f13574c = (A.c) AbstractC0879a.e(cVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: Q1.h$c */
    private class c implements A.b {
        private c() {
        }

        @Override // Q1.A.b
        public void a(A a10, byte[] bArr, int i10, int i11, byte[] bArr2) {
            ((d) AbstractC0879a.e(C1252h.this.f13571y)).obtainMessage(i10, bArr).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: Q1.h$d */
    private class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (C1251g c1251g : C1252h.this.f13559m) {
                if (c1251g.u(bArr)) {
                    c1251g.A(message.what);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Q1.h$e */
    public static final class e extends Exception {
        private e(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q1.h$f */
    class f implements u.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t.a f13582b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private InterfaceC1257m f13583c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f13584d;

        public f(t.a aVar) {
            this.f13582b = aVar;
        }

        public static /* synthetic */ void c(f fVar, C0739v c0739v) {
            if (C1252h.this.f13562p == 0 || fVar.f13584d) {
                return;
            }
            C1252h c1252h = C1252h.this;
            fVar.f13583c = c1252h.u((Looper) AbstractC0879a.e(c1252h.f13566t), fVar.f13582b, c0739v, false);
            C1252h.this.f13560n.add(fVar);
        }

        public static /* synthetic */ void d(f fVar) {
            if (fVar.f13584d) {
                return;
            }
            InterfaceC1257m interfaceC1257m = fVar.f13583c;
            if (interfaceC1257m != null) {
                interfaceC1257m.a(fVar.f13582b);
            }
            C1252h.this.f13560n.remove(fVar);
            fVar.f13584d = true;
        }

        @Override // Q1.u.b
        public void a() {
            Y.f1((Handler) AbstractC0879a.e(C1252h.this.f13567u), new Runnable() { // from class: Q1.j
                @Override // java.lang.Runnable
                public final void run() {
                    C1252h.f.d(this.f13592q);
                }
            });
        }

        public void e(final C0739v c0739v) {
            ((Handler) AbstractC0879a.e(C1252h.this.f13567u)).post(new Runnable() { // from class: Q1.i
                @Override // java.lang.Runnable
                public final void run() {
                    C1252h.f.c(this.f13590q, c0739v);
                }
            });
        }
    }

    /* JADX INFO: renamed from: Q1.h$g */
    private class g implements C1251g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f13586a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C1251g f13587b;

        public g() {
        }

        @Override // Q1.C1251g.a
        public void a(Exception exc, boolean z10) {
            this.f13587b = null;
            AbstractC1937u abstractC1937uZ = AbstractC1937u.z(this.f13586a);
            this.f13586a.clear();
            p023b8.Y it = abstractC1937uZ.iterator();
            while (it.hasNext()) {
                ((C1251g) it.next()).C(exc, z10);
            }
        }

        @Override // Q1.C1251g.a
        public void b() {
            this.f13587b = null;
            AbstractC1937u abstractC1937uZ = AbstractC1937u.z(this.f13586a);
            this.f13586a.clear();
            p023b8.Y it = abstractC1937uZ.iterator();
            while (it.hasNext()) {
                ((C1251g) it.next()).B();
            }
        }

        @Override // Q1.C1251g.a
        public void c(C1251g c1251g) {
            this.f13586a.add(c1251g);
            if (this.f13587b != null) {
                return;
            }
            this.f13587b = c1251g;
            c1251g.G();
        }

        public void d(C1251g c1251g) {
            this.f13586a.remove(c1251g);
            if (this.f13587b == c1251g) {
                this.f13587b = null;
                if (this.f13586a.isEmpty()) {
                    return;
                }
                C1251g c1251g2 = (C1251g) this.f13586a.iterator().next();
                this.f13587b = c1251g2;
                c1251g2.G();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q1.h$h, reason: collision with other inner class name */
    class C0194h implements C1251g.b {
        private C0194h() {
        }

        @Override // Q1.C1251g.b
        public void a(C1251g c1251g, int i10) {
            if (C1252h.this.f13558l != -9223372036854775807L) {
                C1252h.this.f13561o.remove(c1251g);
                ((Handler) AbstractC0879a.e(C1252h.this.f13567u)).removeCallbacksAndMessages(c1251g);
            }
        }

        @Override // Q1.C1251g.b
        public void b(final C1251g c1251g, int i10) {
            if (i10 == 1 && C1252h.this.f13562p > 0 && C1252h.this.f13558l != -9223372036854775807L) {
                C1252h.this.f13561o.add(c1251g);
                ((Handler) AbstractC0879a.e(C1252h.this.f13567u)).postAtTime(new Runnable() { // from class: Q1.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        c1251g.a(null);
                    }
                }, c1251g, SystemClock.uptimeMillis() + C1252h.this.f13558l);
            } else if (i10 == 0) {
                C1252h.this.f13559m.remove(c1251g);
                if (C1252h.this.f13564r == c1251g) {
                    C1252h.this.f13564r = null;
                }
                if (C1252h.this.f13565s == c1251g) {
                    C1252h.this.f13565s = null;
                }
                C1252h.this.f13555i.d(c1251g);
                if (C1252h.this.f13558l != -9223372036854775807L) {
                    ((Handler) AbstractC0879a.e(C1252h.this.f13567u)).removeCallbacksAndMessages(c1251g);
                    C1252h.this.f13561o.remove(c1251g);
                }
            }
            C1252h.this.D();
        }
    }

    private synchronized void A(Looper looper) {
        try {
            Looper looper2 = this.f13566t;
            if (looper2 == null) {
                this.f13566t = looper;
                this.f13567u = new Handler(looper);
            } else {
                AbstractC0879a.g(looper2 == looper);
                AbstractC0879a.e(this.f13567u);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private InterfaceC1257m B(int i10, boolean z10) {
        A a10 = (A) AbstractC0879a.e(this.f13563q);
        if ((a10.h() == 2 && B.f13494d) || Y.Q0(this.f13553g, i10) == -1 || a10.h() == 1) {
            return null;
        }
        C1251g c1251g = this.f13564r;
        if (c1251g == null) {
            C1251g c1251gY = y(AbstractC1937u.F(), true, null, z10);
            this.f13559m.add(c1251gY);
            this.f13564r = c1251gY;
        } else {
            c1251g.d(null);
        }
        return this.f13564r;
    }

    private void C(Looper looper) {
        if (this.f13571y == null) {
            this.f13571y = new d(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        if (this.f13563q != null && this.f13562p == 0 && this.f13559m.isEmpty() && this.f13560n.isEmpty()) {
            ((A) AbstractC0879a.e(this.f13563q)).a();
            this.f13563q = null;
        }
    }

    private void E() {
        p023b8.Y it = AbstractC1939w.y(this.f13561o).iterator();
        while (it.hasNext()) {
            ((InterfaceC1257m) it.next()).a(null);
        }
    }

    private void F() {
        p023b8.Y it = AbstractC1939w.y(this.f13560n).iterator();
        while (it.hasNext()) {
            ((f) it.next()).a();
        }
    }

    private void H(InterfaceC1257m interfaceC1257m, t.a aVar) {
        interfaceC1257m.a(aVar);
        if (this.f13558l != -9223372036854775807L) {
            interfaceC1257m.a(null);
        }
    }

    private void I(boolean z10) {
        if (z10 && this.f13566t == null) {
            AbstractC0899v.j("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) AbstractC0879a.e(this.f13566t)).getThread()) {
            AbstractC0899v.j("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f13566t.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public InterfaceC1257m u(Looper looper, t.a aVar, C0739v c0739v, boolean z10) {
        List listZ;
        C(looper);
        C0734p c0734p = c0739v.f3361s;
        if (c0734p == null) {
            return B(D1.I.k(c0739v.f3357o), z10);
        }
        C1251g c1251g = null;
        Object[] objArr = 0;
        if (this.f13569w == null) {
            listZ = z((C0734p) AbstractC0879a.e(c0734p), this.f13548b, false);
            if (listZ.isEmpty()) {
                e eVar = new e(this.f13548b);
                AbstractC0899v.e("DefaultDrmSessionMgr", "DRM error", eVar);
                if (aVar != null) {
                    aVar.l(eVar);
                }
                return new z(new InterfaceC1257m.a(eVar, 6003));
            }
        } else {
            listZ = null;
        }
        if (this.f13552f) {
            for (C1251g c1251g2 : this.f13559m) {
                if (Objects.equals(c1251g2.f13515a, listZ)) {
                    c1251g = c1251g2;
                    break;
                }
            }
        } else {
            c1251g = this.f13565s;
        }
        if (c1251g != null) {
            c1251g.d(aVar);
            return c1251g;
        }
        C1251g c1251gY = y(listZ, false, aVar, z10);
        if (!this.f13552f) {
            this.f13565s = c1251gY;
        }
        this.f13559m.add(c1251gY);
        return c1251gY;
    }

    private static boolean v(InterfaceC1257m interfaceC1257m) {
        if (interfaceC1257m.getState() != 1) {
            return false;
        }
        Throwable cause = ((InterfaceC1257m.a) AbstractC0879a.e(interfaceC1257m.f())).getCause();
        return (cause instanceof ResourceBusyException) || x.e(cause);
    }

    private boolean w(C0734p c0734p) {
        if (this.f13569w != null) {
            return true;
        }
        if (z(c0734p, this.f13548b, true).isEmpty()) {
            if (c0734p.f3279t != 1 || !c0734p.e(0).d(AbstractC0728j.f3237b)) {
                return false;
            }
            AbstractC0899v.i("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f13548b);
        }
        String str = c0734p.f3278s;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        if ("cbcs".equals(str)) {
            return Build.VERSION.SDK_INT >= 25;
        }
        return ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    private C1251g x(List list, boolean z10, t.a aVar) {
        AbstractC0879a.e(this.f13563q);
        C1251g c1251g = new C1251g(this.f13548b, this.f13563q, this.f13555i, this.f13557k, list, this.f13568v, this.f13554h | z10, z10, this.f13569w, this.f13551e, this.f13550d, (Looper) AbstractC0879a.e(this.f13566t), this.f13556j, (K1) AbstractC0879a.e(this.f13570x));
        c1251g.d(aVar);
        if (this.f13558l != -9223372036854775807L) {
            c1251g.d(null);
        }
        return c1251g;
    }

    private C1251g y(List list, boolean z10, t.a aVar, boolean z11) {
        C1251g c1251gX = x(list, z10, aVar);
        if (v(c1251gX) && !this.f13561o.isEmpty()) {
            E();
            H(c1251gX, aVar);
            c1251gX = x(list, z10, aVar);
        }
        if (!v(c1251gX) || !z11 || this.f13560n.isEmpty()) {
            return c1251gX;
        }
        F();
        if (!this.f13561o.isEmpty()) {
            E();
        }
        H(c1251gX, aVar);
        return x(list, z10, aVar);
    }

    private static List z(C0734p c0734p, UUID uuid, boolean z10) {
        ArrayList arrayList = new ArrayList(c0734p.f3279t);
        for (int i10 = 0; i10 < c0734p.f3279t; i10++) {
            C0734p.b bVarE = c0734p.e(i10);
            if ((bVarE.d(uuid) || (AbstractC0728j.f3238c.equals(uuid) && bVarE.d(AbstractC0728j.f3237b))) && (bVarE.f3284u != null || z10)) {
                arrayList.add(bVarE);
            }
        }
        return arrayList;
    }

    public void G(int i10, byte[] bArr) {
        AbstractC0879a.g(this.f13559m.isEmpty());
        if (i10 == 1 || i10 == 3) {
            AbstractC0879a.e(bArr);
        }
        this.f13568v = i10;
        this.f13569w = bArr;
    }

    @Override // Q1.u
    public final void a() {
        I(true);
        int i10 = this.f13562p - 1;
        this.f13562p = i10;
        if (i10 != 0) {
            return;
        }
        if (this.f13558l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f13559m);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((C1251g) arrayList.get(i11)).a(null);
            }
        }
        F();
        D();
    }

    @Override // Q1.u
    public int b(C0739v c0739v) {
        I(false);
        int iH = ((A) AbstractC0879a.e(this.f13563q)).h();
        C0734p c0734p = c0739v.f3361s;
        if (c0734p == null) {
            if (Y.Q0(this.f13553g, D1.I.k(c0739v.f3357o)) == -1) {
                return 0;
            }
        } else if (!w(c0734p)) {
            return 1;
        }
        return iH;
    }

    @Override // Q1.u
    public u.b c(t.a aVar, C0739v c0739v) {
        AbstractC0879a.g(this.f13562p > 0);
        AbstractC0879a.i(this.f13566t);
        f fVar = new f(aVar);
        fVar.e(c0739v);
        return fVar;
    }

    @Override // Q1.u
    public void d(Looper looper, K1 k10) {
        A(looper);
        this.f13570x = k10;
    }

    @Override // Q1.u
    public InterfaceC1257m e(t.a aVar, C0739v c0739v) {
        I(false);
        AbstractC0879a.g(this.f13562p > 0);
        AbstractC0879a.i(this.f13566t);
        return u(this.f13566t, aVar, c0739v, true);
    }

    @Override // Q1.u
    public final void g() {
        I(true);
        int i10 = this.f13562p;
        this.f13562p = i10 + 1;
        if (i10 != 0) {
            return;
        }
        if (this.f13563q == null) {
            A a10 = this.f13549c.a(this.f13548b);
            this.f13563q = a10;
            a10.i(new c());
        } else if (this.f13558l != -9223372036854775807L) {
            for (int i11 = 0; i11 < this.f13559m.size(); i11++) {
                ((C1251g) this.f13559m.get(i11)).d(null);
            }
        }
    }

    private C1252h(UUID uuid, A.c cVar, M m10, HashMap map, boolean z10, int[] iArr, boolean z11, p046d2.k kVar, long j10) {
        AbstractC0879a.e(uuid);
        AbstractC0879a.b(!AbstractC0728j.f3237b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f13548b = uuid;
        this.f13549c = cVar;
        this.f13550d = m10;
        this.f13551e = map;
        this.f13552f = z10;
        this.f13553g = iArr;
        this.f13554h = z11;
        this.f13556j = kVar;
        this.f13555i = new g();
        this.f13557k = new C0194h();
        this.f13568v = 0;
        this.f13559m = new ArrayList();
        this.f13560n = U.h();
        this.f13561o = U.h();
        this.f13558l = j10;
    }
}
