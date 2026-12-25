package com.github.penfeizhou.animation.decode;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.github.penfeizhou.animation.io.Reader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f31201u = "b";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Rect f31202v = new Rect();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f31203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final S6.b f31204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f31205c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f31208f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set f31210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f31211i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f31212j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f31213k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Set f31214l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f31215m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected Map f31216n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected ByteBuffer f31217o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected volatile Rect f31218p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.github.penfeizhou.animation.io.e f31219q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Reader f31220r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f31221s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile k f31222t;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected List f31206d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f31207e = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f31209g = null;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f31211i.get()) {
                return;
            }
            if (!b.this.q()) {
                b.this.U();
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jT = b.this.T();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            b.this.f31205c.removeCallbacks(b.this.f31212j);
            b.this.f31205c.postDelayed(this, Math.max(0L, jT - jCurrentTimeMillis2));
            for (j jVar : b.this.f31210h) {
                ByteBuffer byteBuffer = b.this.f31217o;
                if (byteBuffer != null) {
                    jVar.a(byteBuffer);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.github.penfeizhou.animation.decode.b$b, reason: collision with other inner class name */
    class RunnableC0419b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j f31224q;

        RunnableC0419b(j jVar) {
            this.f31224q = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f31210h.add(this.f31224q);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j f31226q;

        c(j jVar) {
            this.f31226q = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f31210h.remove(this.f31226q);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f31210h.size() == 0) {
                b.this.U();
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Thread f31229q;

        e(Thread thread) {
            this.f31229q = thread;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (b.this.f31218p == null) {
                        if (b.this.f31220r == null) {
                            b bVar = b.this;
                            bVar.f31220r = bVar.A(bVar.f31204b.a());
                        } else {
                            b.this.f31220r.reset();
                        }
                        b bVar2 = b.this;
                        bVar2.D(bVar2.K(bVar2.f31220r));
                    }
                } finally {
                    LockSupport.unpark(this.f31229q);
                }
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
                b.this.f31218p = b.f31202v;
            } catch (OutOfMemoryError e11) {
                e = e11;
                e.printStackTrace();
                b.this.f31218p = b.f31202v;
            }
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.E();
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.F();
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f31208f = 0;
            b bVar = b.this;
            bVar.f31207e = -1;
            bVar.f31221s = false;
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f31234q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f31235r;

        i(int i10, boolean z10) {
            this.f31234q = i10;
            this.f31235r = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.F();
            try {
                b bVar = b.this;
                bVar.f31213k = this.f31234q;
                bVar.D(bVar.K(bVar.A(bVar.f31204b.a())));
                if (this.f31235r) {
                    b.this.E();
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    public interface j {
        void a(ByteBuffer byteBuffer);

        void b();

        void c();
    }

    private enum k {
        IDLE,
        RUNNING,
        INITIALIZING,
        FINISHING
    }

    public b(S6.b bVar, j jVar) {
        HashSet hashSet = new HashSet();
        this.f31210h = hashSet;
        this.f31211i = new AtomicBoolean(true);
        this.f31212j = new a();
        this.f31213k = 1;
        this.f31214l = new HashSet();
        this.f31215m = new Object();
        this.f31216n = new WeakHashMap();
        this.f31219q = C();
        this.f31220r = null;
        this.f31221s = false;
        this.f31222t = k.IDLE;
        this.f31204b = bVar;
        if (jVar != null) {
            hashSet.add(jVar);
        }
        int iA = N6.a.b().a();
        this.f31203a = iA;
        this.f31205c = new Handler(N6.a.b().c(iA));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(Rect rect) {
        this.f31218p = rect;
        long jWidth = ((long) rect.width()) * ((long) rect.height());
        int i10 = this.f31213k;
        long j10 = ((jWidth / (((long) i10) * ((long) i10))) + 1) * 4;
        try {
            this.f31217o = ByteBuffer.allocate((int) j10);
            if (this.f31219q == null) {
                this.f31219q = C();
            }
        } catch (OutOfMemoryError e10) {
            Log.e(f31201u, String.format("OutOfMemoryError in FrameSeqDecoder: Buffer needed: %.2fMB (%,d bytes)", Double.valueOf(j10 / 1048576.0d), Long.valueOf(j10)));
            this.f31217o = null;
            this.f31218p = f31202v;
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        this.f31211i.compareAndSet(true, false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (w() == 0) {
                try {
                    Reader reader = this.f31220r;
                    if (reader == null) {
                        this.f31220r = A(this.f31204b.a());
                    } else {
                        reader.reset();
                    }
                    D(K(this.f31220r));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            String str = f31201u;
            Log.i(str, r() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
            this.f31222t = k.RUNNING;
            if (z() != 0 && this.f31221s) {
                Log.i(str, r() + " No need to started");
                return;
            }
            this.f31207e = -1;
            this.f31205c.removeCallbacks(this.f31212j);
            this.f31212j.run();
            Iterator it = this.f31210h.iterator();
            while (it.hasNext()) {
                ((j) it.next()).c();
            }
        } catch (Throwable th2) {
            Log.i(f31201u, r() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
            this.f31222t = k.RUNNING;
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        this.f31205c.removeCallbacks(this.f31212j);
        this.f31206d.clear();
        synchronized (this.f31215m) {
            try {
                for (Bitmap bitmap : this.f31214l) {
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
                this.f31214l.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f31217o != null) {
            this.f31217o = null;
        }
        this.f31216n.clear();
        try {
            Reader reader = this.f31220r;
            if (reader != null) {
                reader.close();
                this.f31220r = null;
            }
            com.github.penfeizhou.animation.io.e eVar = this.f31219q;
            if (eVar != null) {
                eVar.close();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        M();
        this.f31222t = k.IDLE;
        Iterator it = this.f31210h.iterator();
        while (it.hasNext()) {
            ((j) it.next()).b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long T() {
        int i10 = this.f31207e + 1;
        this.f31207e = i10;
        if (i10 >= w()) {
            this.f31207e = 0;
            this.f31208f++;
        }
        com.github.penfeizhou.animation.decode.a aVarU = u(this.f31207e);
        if (aVarU == null) {
            return 0L;
        }
        O(aVarU);
        return aVarU.frameDuration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q() {
        if (!H() || w() == 0) {
            return false;
        }
        if (z() <= 0 || this.f31208f < z() - 1) {
            return true;
        }
        if (this.f31208f == z() - 1 && this.f31207e < w() - 1) {
            return true;
        }
        this.f31221s = true;
        return false;
    }

    private String r() {
        return "";
    }

    private int z() {
        Integer num = this.f31209g;
        return num != null ? num.intValue() : x();
    }

    protected abstract Reader A(Reader reader);

    public int B() {
        return this.f31213k;
    }

    protected abstract com.github.penfeizhou.animation.io.e C();

    public boolean G() {
        return this.f31211i.get();
    }

    public boolean H() {
        return this.f31222t == k.RUNNING || this.f31222t == k.INITIALIZING;
    }

    protected Bitmap I(int i10, int i11) {
        synchronized (this.f31215m) {
            try {
                Iterator it = this.f31214l.iterator();
                Bitmap bitmapCreateBitmap = null;
                while (it.hasNext()) {
                    int i12 = i10 * i11 * 4;
                    Bitmap bitmap = (Bitmap) it.next();
                    if (bitmap != null && bitmap.getAllocationByteCount() >= i12) {
                        it.remove();
                        if (bitmap.getWidth() != i10 || bitmap.getHeight() != i11) {
                            if (i10 > 0 && i11 > 0) {
                                bitmap.reconfigure(i10, i11, Bitmap.Config.ARGB_8888);
                            }
                        }
                        bitmap.eraseColor(0);
                        return bitmap;
                    }
                    bitmapCreateBitmap = bitmap;
                }
                if (i10 <= 0 || i11 <= 0) {
                    return null;
                }
                try {
                    try {
                        bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                } catch (OutOfMemoryError e11) {
                    e11.printStackTrace();
                }
                return bitmapCreateBitmap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void J() {
        this.f31205c.removeCallbacks(this.f31212j);
        this.f31211i.compareAndSet(false, true);
    }

    protected abstract Rect K(Reader reader);

    protected void L(Bitmap bitmap) {
        synchronized (this.f31215m) {
            if (bitmap != null) {
                try {
                    this.f31214l.add(bitmap);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    protected abstract void M();

    public void N(j jVar) {
        this.f31205c.post(new c(jVar));
    }

    protected abstract void O(com.github.penfeizhou.animation.decode.a aVar);

    public void P() {
        this.f31205c.post(new h());
    }

    public void Q() {
        this.f31211i.compareAndSet(true, false);
        this.f31205c.removeCallbacks(this.f31212j);
        this.f31205c.post(this.f31212j);
    }

    public int R(int i10, int i11) {
        int iT = t(i10, i11);
        if (iT != B()) {
            boolean zH = H();
            this.f31205c.removeCallbacks(this.f31212j);
            this.f31205c.post(new i(iT, zH));
        }
        return iT;
    }

    public void S() {
        if (this.f31218p == f31202v) {
            return;
        }
        if (this.f31222t != k.RUNNING) {
            k kVar = this.f31222t;
            k kVar2 = k.INITIALIZING;
            if (kVar != kVar2) {
                if (this.f31222t == k.FINISHING) {
                    Log.e(f31201u, r() + " Processing,wait for finish at " + this.f31222t);
                }
                this.f31222t = kVar2;
                if (Looper.myLooper() == this.f31205c.getLooper()) {
                    E();
                    return;
                } else {
                    this.f31205c.post(new f());
                    return;
                }
            }
        }
        Log.i(f31201u, r() + " Already started");
    }

    public void U() {
        if (this.f31218p == f31202v) {
            return;
        }
        k kVar = this.f31222t;
        k kVar2 = k.FINISHING;
        if (kVar == kVar2 || this.f31222t == k.IDLE) {
            Log.i(f31201u, r() + "No need to stop");
            return;
        }
        if (this.f31222t == k.INITIALIZING) {
            Log.e(f31201u, r() + "Processing,wait for finish at " + this.f31222t);
        }
        this.f31222t = kVar2;
        if (Looper.myLooper() == this.f31205c.getLooper()) {
            F();
        } else {
            this.f31205c.post(new g());
        }
    }

    public void V() {
        this.f31205c.post(new d());
    }

    public void p(j jVar) {
        this.f31205c.post(new RunnableC0419b(jVar));
    }

    public Rect s() {
        if (this.f31218p == null) {
            if (this.f31222t == k.FINISHING) {
                Log.e(f31201u, "In finishing,do not interrupt");
            }
            Thread threadCurrentThread = Thread.currentThread();
            this.f31205c.post(new e(threadCurrentThread));
            LockSupport.park(threadCurrentThread);
        }
        return this.f31218p == null ? f31202v : this.f31218p;
    }

    protected int t(int i10, int i11) {
        int i12 = 1;
        if (i10 != 0 && i11 != 0) {
            int iMin = Math.min(s().width() / i10, s().height() / i11);
            while (true) {
                int i13 = i12 * 2;
                if (i13 > iMin) {
                    break;
                }
                i12 = i13;
            }
        }
        return i12;
    }

    public com.github.penfeizhou.animation.decode.a u(int i10) {
        if (i10 < 0 || i10 >= this.f31206d.size()) {
            return null;
        }
        return (com.github.penfeizhou.animation.decode.a) this.f31206d.get(i10);
    }

    public Bitmap v(int i10) {
        if (this.f31222t != k.IDLE) {
            Log.e(f31201u, r() + ",stop first");
            return null;
        }
        this.f31222t = k.RUNNING;
        this.f31211i.compareAndSet(true, false);
        if (this.f31206d.size() == 0) {
            Reader reader = this.f31220r;
            if (reader == null) {
                this.f31220r = A(this.f31204b.a());
            } else {
                reader.reset();
            }
            D(K(this.f31220r));
        }
        if (i10 < 0) {
            i10 += this.f31206d.size();
        }
        int i11 = i10 >= 0 ? i10 : 0;
        this.f31207e = -1;
        while (this.f31207e < i11 && q()) {
            T();
        }
        this.f31217o.rewind();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(s().width() / B(), s().height() / B(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(this.f31217o);
        F();
        return bitmapCreateBitmap;
    }

    public int w() {
        return this.f31206d.size();
    }

    protected abstract int x();

    public int y() {
        int iCapacity;
        synchronized (this.f31215m) {
            try {
                iCapacity = 0;
                for (Bitmap bitmap : this.f31214l) {
                    if (!bitmap.isRecycled()) {
                        iCapacity += bitmap.getAllocationByteCount();
                    }
                }
                ByteBuffer byteBuffer = this.f31217o;
                if (byteBuffer != null) {
                    iCapacity += byteBuffer.capacity();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iCapacity;
    }
}
