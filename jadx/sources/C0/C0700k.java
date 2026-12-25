package C0;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;
import kotlin.jvm.functions.Function1;
import p001a0.i0;
import p114i0.InterfaceC2512h;
import p338y0.N0;

/* JADX INFO: renamed from: C0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0700k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2512h f2331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f2332b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private G f2340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private N0 f2341k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Z.g f2343m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Z.g f2344n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f2333c = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Function1 f2342l = a.f2348r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final CursorAnchorInfo.Builder f2345o = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float[] f2346p = i0.c(null, 1, null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Matrix f2347q = new Matrix();

    public C0700k(InterfaceC2512h interfaceC2512h, s sVar) {
        this.f2331a = interfaceC2512h;
        this.f2332b = sVar;
    }

    private final void b() {
        if (this.f2332b.b()) {
            this.f2342l.c(i0.a(this.f2346p));
            this.f2331a.l(this.f2346p);
            p001a0.J.a(this.f2347q, this.f2346p);
            s sVar = this.f2332b;
            CursorAnchorInfo.Builder builder = this.f2345o;
            G g10 = this.f2340j;
            p026bb.n.d(g10);
            p026bb.n.d(null);
            N0 n10 = this.f2341k;
            p026bb.n.d(n10);
            Matrix matrix = this.f2347q;
            Z.g gVar = this.f2343m;
            p026bb.n.d(gVar);
            Z.g gVar2 = this.f2344n;
            p026bb.n.d(gVar2);
            sVar.c(AbstractC0699j.b(builder, g10, null, n10, matrix, gVar, gVar2, this.f2336f, this.f2337g, this.f2338h, this.f2339i));
            this.f2335e = false;
        }
    }

    public final void a(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        synchronized (this.f2333c) {
            try {
                this.f2336f = z12;
                this.f2337g = z13;
                this.f2338h = z14;
                this.f2339i = z15;
                if (z10) {
                    this.f2335e = true;
                    if (this.f2340j != null) {
                        b();
                    }
                }
                this.f2334d = z11;
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: C0.k$a */
    static final class a extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f2348r = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a(((i0) obj).n());
            return Ma.D.f10906a;
        }

        public final void a(float[] fArr) {
        }
    }
}
