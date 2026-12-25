package R2;

import G1.AbstractC0879a;
import G1.AbstractC0899v;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: R2.b3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1273b3 implements Handler.Callback {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final R4 f14904q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final V2 f14905r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final U0.q f14906s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Intent f14909v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private W2 f14911x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f14913z;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Handler f14907t = G1.Y.B(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Executor f14908u = new Executor() { // from class: R2.X2
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            G1.Y.f1(this.f14813q.f14907t, runnable);
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Map f14910w = new HashMap();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f14912y = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f14901A = true;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f14902B = 600000;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    int f14903C = 3;

    /* JADX INFO: renamed from: R2.b3$b */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.common.util.concurrent.o f14916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f14917b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14918c;

        public b(com.google.common.util.concurrent.o oVar) {
            this.f14916a = oVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R2.b3$c */
    final class c implements A.c, D1.N.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final R4 f14919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C1281c3 f14920b;

        public c(R4 r10, C1281c3 c1281c3) {
            this.f14919a = r10;
            this.f14920b = c1281c3;
        }

        @Override // R2.A.c
        public void J(A a10, P6 p10) {
            this.f14919a.t(this.f14920b, false);
        }

        @Override // R2.A.c
        public void U(A a10, List list) {
            this.f14919a.t(this.f14920b, false);
        }

        @Override // R2.A.c
        public void i0(A a10) {
            if (this.f14919a.p(this.f14920b)) {
                this.f14919a.v(this.f14920b);
            }
            this.f14919a.t(this.f14920b, false);
        }

        @Override // R2.A.c
        public com.google.common.util.concurrent.o j0(A a10, O6 o10, Bundle bundle) {
            int i10;
            if (o10.f14647b.equals("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY")) {
                C1273b3.this.l(this.f14920b);
                i10 = 0;
            } else {
                i10 = -6;
            }
            return com.google.common.util.concurrent.i.d(new S6(i10));
        }

        public void n0(boolean z10) {
            if (z10) {
                this.f14919a.t(this.f14920b, false);
            }
        }

        @Override // D1.N.d
        public void p0(D1.N n10, D1.N.c cVar) {
            if (cVar.a(4, 5, 14, 0)) {
                this.f14919a.t(this.f14920b, false);
            }
        }
    }

    public C1273b3(R4 r10, W2 w10, V2 v10) {
        this.f14904q = r10;
        this.f14911x = w10;
        this.f14905r = v10;
        this.f14906s = U0.q.b(r10);
        this.f14909v = new Intent(r10, r10.getClass());
    }

    public static /* synthetic */ void b(final C1273b3 c1273b3, C1281c3 c1281c3, final String str, final Bundle bundle, final A a10) {
        if (c1273b3.f14911x.a(c1281c3, str, bundle)) {
            return;
        }
        c1273b3.f14908u.execute(new Runnable() { // from class: R2.a3
            @Override // java.lang.Runnable
            public final void run() {
                this.f14862q.n(a10, str, bundle);
            }
        });
    }

    public static /* synthetic */ void d(C1273b3 c1273b3, com.google.common.util.concurrent.o oVar, c cVar, C1281c3 c1281c3) {
        c1273b3.getClass();
        try {
            A a10 = (A) oVar.get(0L, TimeUnit.MILLISECONDS);
            cVar.n0(c1273b3.p(c1281c3));
            a10.D(cVar);
        } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException unused) {
            c1273b3.f14904q.v(c1281c3);
        }
    }

    private A h(C1281c3 c1281c3) {
        b bVar = (b) this.f14910w.get(c1281c3);
        if (bVar == null || !bVar.f14916a.isDone()) {
            return null;
        }
        try {
            return (A) com.google.common.util.concurrent.i.b(bVar.f14916a);
        } catch (ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    private boolean i(boolean z10) {
        List listM = this.f14904q.m();
        for (int i10 = 0; i10 < listM.size(); i10++) {
            A aH = h((C1281c3) listM.get(i10));
            if (aH != null && ((aH.a0() || z10) && (aH.c() == 3 || aH.c() == 2))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(C1281c3 c1281c3) {
        b bVar = (b) this.f14910w.get(c1281c3);
        if (bVar != null) {
            bVar.f14917b = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(A a10, String str, Bundle bundle) {
        O6 o10;
        p023b8.Y it = a10.U0().f14663a.iterator();
        while (true) {
            if (!it.hasNext()) {
                o10 = null;
                break;
            }
            o10 = (O6) it.next();
            if (o10.f14646a == 0 && o10.f14647b.equals(str)) {
                break;
            }
        }
        if (o10 == null || !a10.U0().c(o10)) {
            return;
        }
        com.google.common.util.concurrent.i.a(a10.d1(new O6(str, bundle), Bundle.EMPTY), new a(str), com.google.common.util.concurrent.r.a());
    }

    private boolean p(C1281c3 c1281c3) {
        A aH = h(c1281c3);
        if (aH == null || aH.S().u()) {
            return false;
        }
        b bVar = (b) AbstractC0879a.e((b) this.f14910w.get(c1281c3));
        if (aH.c() != 1) {
            bVar.f14917b = false;
            bVar.f14918c = true;
            return true;
        }
        int i10 = this.f14903C;
        if (i10 == 1) {
            return !bVar.f14917b;
        }
        if (i10 == 2) {
            return false;
        }
        if (i10 == 3) {
            return !bVar.f14917b && bVar.f14918c;
        }
        throw new IllegalStateException();
    }

    public void f(final C1281c3 c1281c3) {
        if (this.f14910w.containsKey(c1281c3)) {
            return;
        }
        final c cVar = new c(this.f14904q, c1281c3);
        Bundle bundle = new Bundle();
        bundle.putBoolean("androidx.media3.session.MediaNotificationManager", true);
        final com.google.common.util.concurrent.o oVarB = new A.a(this.f14904q, c1281c3.l()).d(bundle).e(cVar).c(Looper.getMainLooper()).b();
        this.f14910w.put(c1281c3, new b(oVarB));
        oVarB.l(new Runnable() { // from class: R2.Y2
            @Override // java.lang.Runnable
            public final void run() {
                C1273b3.d(this.f14826q, oVarB, cVar, c1281c3);
            }
        }, this.f14908u);
    }

    void g() {
        this.f14901A = false;
        if (this.f14907t.hasMessages(1)) {
            this.f14907t.removeMessages(1);
            List listM = this.f14904q.m();
            for (int i10 = 0; i10 < listM.size(); i10++) {
                this.f14904q.t((C1281c3) listM.get(i10), false);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        List listM = this.f14904q.m();
        for (int i10 = 0; i10 < listM.size(); i10++) {
            this.f14904q.t((C1281c3) listM.get(i10), false);
        }
        return true;
    }

    public boolean j() {
        return this.f14912y;
    }

    public void k(final C1281c3 c1281c3, final String str, final Bundle bundle) {
        final A aH = h(c1281c3);
        if (aH == null) {
            return;
        }
        G1.Y.f1(new Handler(c1281c3.j().O0()), new Runnable() { // from class: R2.Z2
            @Override // java.lang.Runnable
            public final void run() {
                C1273b3.b(this.f14840q, c1281c3, str, bundle, aH);
            }
        });
    }

    public void m(C1281c3 c1281c3) {
        b bVar = (b) this.f14910w.remove(c1281c3);
        if (bVar != null) {
            A.b1(bVar.f14916a);
        }
    }

    boolean o(boolean z10) {
        boolean zI = i(z10);
        boolean z11 = this.f14901A && this.f14902B > 0;
        if (this.f14913z && !zI && z11) {
            this.f14907t.sendEmptyMessageDelayed(1, this.f14902B);
        } else if (zI) {
            this.f14907t.removeMessages(1);
        }
        this.f14913z = zI;
        return zI || this.f14907t.hasMessages(1);
    }

    /* JADX INFO: renamed from: R2.b3$a */
    class a implements com.google.common.util.concurrent.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f14914a;

        a(String str) {
            this.f14914a = str;
        }

        @Override // com.google.common.util.concurrent.h
        public void a(Throwable th) {
            AbstractC0899v.j("MediaNtfMng", "custom command " + this.f14914a + " produced an error: " + th.getMessage(), th);
        }

        @Override // com.google.common.util.concurrent.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(S6 s10) {
        }
    }
}
