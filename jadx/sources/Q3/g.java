package Q3;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.k;
import com.bumptech.glide.l;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A3.a f13648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f13649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f13650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final l f13651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final G3.d f13652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f13653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f13655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private k f13656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f13657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f13658k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f13659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f13660m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private D3.l f13661n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f13662o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f13663p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f13664q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f13665r;

    static class a extends W3.a {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final Handler f13666t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final int f13667u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final long f13668v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private Bitmap f13669w;

        a(Handler handler, int i10, long j10) {
            this.f13666t = handler;
            this.f13667u = i10;
            this.f13668v = j10;
        }

        @Override // W3.d
        public void g(Drawable drawable) {
            this.f13669w = null;
        }

        Bitmap i() {
            return this.f13669w;
        }

        @Override // W3.d
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void k(Bitmap bitmap, X3.b bVar) {
            this.f13669w = bitmap;
            this.f13666t.sendMessageAtTime(this.f13666t.obtainMessage(1, this), this.f13668v);
        }
    }

    public interface b {
        void a();
    }

    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                g.this.m((a) message.obj);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            g.this.f13651d.p((a) message.obj);
            return false;
        }
    }

    g(com.bumptech.glide.c cVar, A3.a aVar, int i10, int i11, D3.l lVar, Bitmap bitmap) {
        this(cVar.g(), com.bumptech.glide.c.v(cVar.i()), aVar, null, i(com.bumptech.glide.c.v(cVar.i()), i10, i11), lVar, bitmap);
    }

    private static D3.f g() {
        return new Y3.c(Double.valueOf(Math.random()));
    }

    private static k i(l lVar, int i10, int i11) {
        return lVar.l().c(((V3.f) ((V3.f) V3.f.k0(F3.j.f5272b).i0(true)).d0(true)).U(i10, i11));
    }

    private void l() {
        if (!this.f13653f || this.f13654g) {
            return;
        }
        if (this.f13655h) {
            Z3.k.a(this.f13662o == null, "Pending target must be null when starting from the first frame");
            this.f13648a.h();
            this.f13655h = false;
        }
        a aVar = this.f13662o;
        if (aVar != null) {
            this.f13662o = null;
            m(aVar);
            return;
        }
        this.f13654g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f13648a.g());
        this.f13648a.e();
        this.f13659l = new a(this.f13649b, this.f13648a.i(), jUptimeMillis);
        this.f13656i.c(V3.f.l0(g())).w0(this.f13648a).r0(this.f13659l);
    }

    private void n() {
        Bitmap bitmap = this.f13660m;
        if (bitmap != null) {
            this.f13652e.c(bitmap);
            this.f13660m = null;
        }
    }

    private void p() {
        if (this.f13653f) {
            return;
        }
        this.f13653f = true;
        this.f13658k = false;
        l();
    }

    private void q() {
        this.f13653f = false;
    }

    void a() {
        this.f13650c.clear();
        n();
        q();
        a aVar = this.f13657j;
        if (aVar != null) {
            this.f13651d.p(aVar);
            this.f13657j = null;
        }
        a aVar2 = this.f13659l;
        if (aVar2 != null) {
            this.f13651d.p(aVar2);
            this.f13659l = null;
        }
        a aVar3 = this.f13662o;
        if (aVar3 != null) {
            this.f13651d.p(aVar3);
            this.f13662o = null;
        }
        this.f13648a.clear();
        this.f13658k = true;
    }

    ByteBuffer b() {
        return this.f13648a.c().asReadOnlyBuffer();
    }

    Bitmap c() {
        a aVar = this.f13657j;
        return aVar != null ? aVar.i() : this.f13660m;
    }

    int d() {
        a aVar = this.f13657j;
        if (aVar != null) {
            return aVar.f13667u;
        }
        return -1;
    }

    Bitmap e() {
        return this.f13660m;
    }

    int f() {
        return this.f13648a.a();
    }

    int h() {
        return this.f13665r;
    }

    int j() {
        return this.f13648a.j() + this.f13663p;
    }

    int k() {
        return this.f13664q;
    }

    void m(a aVar) {
        this.f13654g = false;
        if (this.f13658k) {
            this.f13649b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f13653f) {
            if (this.f13655h) {
                this.f13649b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f13662o = aVar;
                return;
            }
        }
        if (aVar.i() != null) {
            n();
            a aVar2 = this.f13657j;
            this.f13657j = aVar;
            for (int size = this.f13650c.size() - 1; size >= 0; size--) {
                ((b) this.f13650c.get(size)).a();
            }
            if (aVar2 != null) {
                this.f13649b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        l();
    }

    void o(D3.l lVar, Bitmap bitmap) {
        this.f13661n = (D3.l) Z3.k.d(lVar);
        this.f13660m = (Bitmap) Z3.k.d(bitmap);
        this.f13656i = this.f13656i.c(new V3.f().e0(lVar));
        this.f13663p = Z3.l.i(bitmap);
        this.f13664q = bitmap.getWidth();
        this.f13665r = bitmap.getHeight();
    }

    void r(b bVar) {
        if (this.f13658k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f13650c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f13650c.isEmpty();
        this.f13650c.add(bVar);
        if (zIsEmpty) {
            p();
        }
    }

    void s(b bVar) {
        this.f13650c.remove(bVar);
        if (this.f13650c.isEmpty()) {
            q();
        }
    }

    g(G3.d dVar, l lVar, A3.a aVar, Handler handler, k kVar, D3.l lVar2, Bitmap bitmap) {
        this.f13650c = new ArrayList();
        this.f13651d = lVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f13652e = dVar;
        this.f13649b = handler;
        this.f13656i = kVar;
        this.f13648a = aVar;
        o(lVar2, bitmap);
    }
}
