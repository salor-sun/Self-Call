package p218p6;

import E5.j;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final a f41073g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f41074h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f41075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f41076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f41078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f41079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f41080f;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public interface b {
        boolean a(int i10, String str);
    }

    public static final class c implements b {
        c() {
        }

        @Override // p6.d.b
        public boolean a(int i10, String str) {
            n.g(str, "eventNameRhs");
            return d.this.p() == i10 && n.c(d.this.v(), str);
        }
    }

    protected d() {
        int i10 = f41074h;
        f41074h = i10 + 1;
        this.f41079e = i10;
    }

    public abstract String b();

    public boolean c() {
        return true;
    }

    public d d(d dVar) {
        return this.f41078d >= (dVar != null ? dVar.f41078d : 0L) ? this : dVar;
    }

    public void e(RCTEventEmitter rCTEventEmitter) {
        n.g(rCTEventEmitter, "rctEventEmitter");
        rCTEventEmitter.receiveEvent(this.f41077c, v(), l());
    }

    public void f(RCTModernEventEmitter rCTModernEventEmitter) {
        n.g(rCTModernEventEmitter, "rctEventEmitter");
        int i10 = this.f41076b;
        if (i10 != -1) {
            rCTModernEventEmitter.receiveEvent(i10, this.f41077c, v(), c(), i(), l(), k());
        } else {
            e(rCTModernEventEmitter);
        }
    }

    public final void g() {
        this.f41075a = false;
        x();
    }

    protected boolean h() {
        return false;
    }

    public short i() {
        return (short) 0;
    }

    public b j() {
        if (this.f41080f == null) {
            this.f41080f = new c();
        }
        return this.f41080f;
    }

    protected int k() {
        return 2;
    }

    protected WritableMap l() {
        return null;
    }

    public final int m() {
        return this.f41076b;
    }

    public final long n() {
        return this.f41078d;
    }

    public final int o() {
        return this.f41079e;
    }

    public final int p() {
        return this.f41077c;
    }

    protected final void q(int i10, int i11) {
        r(i10, i11, j.c());
    }

    protected final void r(int i10, int i11, long j10) {
        this.f41076b = i10;
        this.f41077c = i11;
        this.f41078d = j10;
        this.f41075a = true;
    }

    public final boolean s() {
        return h();
    }

    public final int t() {
        return k();
    }

    public final WritableMap u() {
        return l();
    }

    public final String v() {
        return b();
    }

    public final boolean w() {
        return this.f41075a;
    }

    protected d(int i10, int i11) {
        int i12 = f41074h;
        f41074h = i12 + 1;
        this.f41079e = i12;
        q(i10, i11);
    }

    public void x() {
    }
}
