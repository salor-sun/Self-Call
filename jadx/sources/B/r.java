package B;

import B0.AbstractC0689h;
import G.AbstractC0867w;
import G.InterfaceC0838m;
import G.W0;
import Na.AbstractC1199u;
import Q.AbstractC1231l;
import Q.C1223d;
import android.os.Build;
import android.os.Trace;
import androidx.compose.ui.platform.AbstractC1716q0;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p338y0.C3206d;
import p338y0.C3230p;
import p338y0.R0;
import p338y0.S0;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final W0 f918a = G.H.j(new p012ab.a() { // from class: B.q
        @Override // p012ab.a
        public final Object invoke() {
            return r.e();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f919b;

    /* JADX WARN: Code duplicated, block: B:13:0x004f A[Catch: RejectedExecutionException -> 0x00a2, TryCatch #0 {RejectedExecutionException -> 0x00a2, blocks: (B:11:0x0049, B:17:0x0056, B:19:0x006b, B:24:0x0076, B:26:0x0088, B:29:0x009d, B:28:0x0090, B:21:0x0071, B:13:0x004f), top: B:37:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x0090 A[Catch: RejectedExecutionException -> 0x00a2, TryCatch #0 {RejectedExecutionException -> 0x00a2, blocks: (B:11:0x0049, B:17:0x0056, B:19:0x006b, B:24:0x0076, B:26:0x0088, B:29:0x009d, B:28:0x0090, B:21:0x0071, B:13:0x004f), top: B:37:0x0049 }] */
    public static final void c(final C3206d c3206d, final R0 r10, final AbstractC0689h.b bVar, final List list, InterfaceC0838m interfaceC0838m, int i10) {
        boolean z10;
        boolean zE;
        Object objC;
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(-650368117, i10, -1, "androidx.compose.foundation.text.BackgroundTextMeasurement (BasicText.android.kt:102)");
        }
        Executor executor = (Executor) interfaceC0838m.R(f918a);
        if (executor == null || !g(c3206d.length())) {
            interfaceC0838m.X(-517807721);
            interfaceC0838m.P();
        } else {
            interfaceC0838m.X(-518708178);
            final K0.t tVar = (K0.t) interfaceC0838m.R(AbstractC1716q0.h());
            final K0.d dVar = (K0.d) interfaceC0838m.R(AbstractC1716q0.d());
            if (((i10 & 112) ^ 48) > 32) {
                try {
                    if (interfaceC0838m.W(r10)) {
                        z10 = true;
                    } else if ((i10 & 48) == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zE = z10 | interfaceC0838m.e(tVar.ordinal()) | interfaceC0838m.E(list) | ((((i10 & 14) ^ 6) <= 4 && interfaceC0838m.W(c3206d)) || (i10 & 6) == 4) | interfaceC0838m.W(dVar) | interfaceC0838m.E(bVar);
                    objC = interfaceC0838m.C();
                    if (zE || objC == InterfaceC0838m.f5942a.a()) {
                        Object obj = new Runnable() { // from class: B.p
                            @Override // java.lang.Runnable
                            public final void run() {
                                r.d(r10, tVar, list, c3206d, dVar, bVar);
                            }
                        };
                        interfaceC0838m.u(obj);
                        objC = obj;
                    }
                    executor.execute((Runnable) objC);
                } catch (RejectedExecutionException unused) {
                }
                interfaceC0838m.P();
            } else {
                if ((i10 & 48) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zE = z10 | interfaceC0838m.e(tVar.ordinal()) | interfaceC0838m.E(list) | ((((i10 & 14) ^ 6) <= 4 && interfaceC0838m.W(c3206d)) || (i10 & 6) == 4) | interfaceC0838m.W(dVar) | interfaceC0838m.E(bVar);
                objC = interfaceC0838m.C();
                if (zE) {
                    Object obj2 = new Runnable() { // from class: B.p
                        @Override // java.lang.Runnable
                        public final void run() {
                            r.d(r10, tVar, list, c3206d, dVar, bVar);
                        }
                    };
                    interfaceC0838m.u(obj2);
                    objC = obj2;
                } else {
                    Object obj3 = new Runnable() { // from class: B.p
                        @Override // java.lang.Runnable
                        public final void run() {
                            r.d(r10, tVar, list, c3206d, dVar, bVar);
                        }
                    };
                    interfaceC0838m.u(obj3);
                    objC = obj3;
                }
                executor.execute((Runnable) objC);
                interfaceC0838m.P();
            }
        }
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(R0 r10, K0.t tVar, List list, C3206d c3206d, K0.d dVar, AbstractC0689h.b bVar) {
        Trace.beginSection("BackgroundTextMeasurement");
        try {
            C1223d c1223dO = AbstractC1231l.a.o(AbstractC1231l.f13229e, null, null, 3, null);
            try {
                AbstractC1231l abstractC1231lL = c1223dO.l();
                try {
                    R0 r0C = S0.c(r10, tVar);
                    if (list == null) {
                        list = AbstractC1199u.l();
                    }
                    new C3230p(c3206d, r0C, list, dVar, bVar).b();
                    Ma.D d10 = Ma.D.f10906a;
                    c1223dO.s(abstractC1231lL);
                    c1223dO.C().a();
                    c1223dO.d();
                    Trace.endSection();
                } catch (Throwable th) {
                    c1223dO.s(abstractC1231lL);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    c1223dO.d();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Executor e() {
        return null;
    }

    public static final boolean f() {
        if (f919b == null) {
            f919b = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
        }
        Boolean bool = f919b;
        p026bb.n.d(bool);
        return bool.booleanValue();
    }

    public static final boolean g(int i10) {
        return Build.VERSION.SDK_INT >= 28 && i10 >= 8 && i10 < 1000 && f();
    }
}
