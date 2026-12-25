package androidx.media3.exoplayer;

import G1.AbstractC0879a;
import G1.InterfaceC0887i;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f24433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f24434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0887i f24435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final D1.V f24436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f24437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f24438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Looper f24439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f24440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f24441i = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f24442j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f24443k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f24444l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f24445m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f24446n;

    public interface a {
        void i(L0 l10);
    }

    public interface b {
        void v(int i10, Object obj);
    }

    public L0(a aVar, b bVar, D1.V v10, int i10, InterfaceC0887i interfaceC0887i, Looper looper) {
        this.f24434b = aVar;
        this.f24433a = bVar;
        this.f24436d = v10;
        this.f24439g = looper;
        this.f24435c = interfaceC0887i;
        this.f24440h = i10;
    }

    public boolean a() {
        return this.f24442j;
    }

    public Looper b() {
        return this.f24439g;
    }

    public int c() {
        return this.f24440h;
    }

    public Object d() {
        return this.f24438f;
    }

    public long e() {
        return this.f24441i;
    }

    public b f() {
        return this.f24433a;
    }

    public D1.V g() {
        return this.f24436d;
    }

    public int h() {
        return this.f24437e;
    }

    public synchronized boolean i() {
        return this.f24446n;
    }

    public synchronized void j(boolean z10) {
        this.f24444l = z10 | this.f24444l;
        this.f24445m = true;
        notifyAll();
    }

    public L0 k() {
        AbstractC0879a.g(!this.f24443k);
        if (this.f24441i == -9223372036854775807L) {
            AbstractC0879a.a(this.f24442j);
        }
        this.f24443k = true;
        this.f24434b.i(this);
        return this;
    }

    public L0 l(Object obj) {
        AbstractC0879a.g(!this.f24443k);
        this.f24438f = obj;
        return this;
    }

    public L0 m(int i10) {
        AbstractC0879a.g(!this.f24443k);
        this.f24437e = i10;
        return this;
    }
}
