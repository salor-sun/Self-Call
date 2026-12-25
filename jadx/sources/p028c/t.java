package p028c;

import Ma.D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p012ab.a;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f27509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f27510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f27511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f27513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f27514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f27515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f27516h;

    public t(Executor executor, a aVar) {
        n.g(executor, "executor");
        n.g(aVar, "reportFullyDrawn");
        this.f27509a = executor;
        this.f27510b = aVar;
        this.f27511c = new Object();
        this.f27515g = new ArrayList();
        this.f27516h = new Runnable() { // from class: c.s
            @Override // java.lang.Runnable
            public final void run() {
                t.d(this.f27508q);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(t tVar) {
        synchronized (tVar.f27511c) {
            try {
                tVar.f27513e = false;
                if (tVar.f27512d == 0 && !tVar.f27514f) {
                    tVar.f27510b.invoke();
                    tVar.b();
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f27511c) {
            try {
                this.f27514f = true;
                Iterator it = this.f27515g.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).invoke();
                }
                this.f27515g.clear();
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z10;
        synchronized (this.f27511c) {
            z10 = this.f27514f;
        }
        return z10;
    }
}
