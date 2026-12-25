package p350yc;

import Ma.D;
import Qa.i;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p111hb.g;
import p336xc.AbstractC3179z0;
import p336xc.C3134c0;
import p336xc.InterfaceC3136d0;
import p336xc.InterfaceC3153m;
import p336xc.J0;
import p336xc.X;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends f implements X {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Handler f45766s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final String f45767t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f45768u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final e f45769v;

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC3153m f45770q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ e f45771r;

        public a(InterfaceC3153m interfaceC3153m, e eVar) {
            this.f45770q = interfaceC3153m;
            this.f45771r = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f45770q.K(this.f45771r, D.f10906a);
        }
    }

    private e(Handler handler, String str, boolean z10) {
        super(null);
        this.f45766s = handler;
        this.f45767t = str;
        this.f45768u = z10;
        this.f45769v = z10 ? this : new e(handler, str, true);
    }

    private final void e1(i iVar, Runnable runnable) {
        AbstractC3179z0.c(iVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C3134c0.b().V0(iVar, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g1(e eVar, Runnable runnable) {
        eVar.f45766s.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D h1(e eVar, Runnable runnable, Throwable th) {
        eVar.f45766s.removeCallbacks(runnable);
        return D.f10906a;
    }

    @Override // p336xc.X
    public InterfaceC3136d0 B0(long j10, final Runnable runnable, i iVar) {
        if (this.f45766s.postDelayed(runnable, g.j(j10, 4611686018427387903L))) {
            return new InterfaceC3136d0() { // from class: yc.d
                @Override // p336xc.InterfaceC3136d0
                public final void a() {
                    e.g1(this.f45764q, runnable);
                }
            };
        }
        e1(iVar, runnable);
        return J0.f45303q;
    }

    @Override // p336xc.J
    public void V0(i iVar, Runnable runnable) {
        if (this.f45766s.post(runnable)) {
            return;
        }
        e1(iVar, runnable);
    }

    @Override // p336xc.J
    public boolean W0(i iVar) {
        return (this.f45768u && n.c(Looper.myLooper(), this.f45766s.getLooper())) ? false : true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return eVar.f45766s == this.f45766s && eVar.f45768u == this.f45768u;
    }

    @Override // p350yc.f
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public e b1() {
        return this.f45769v;
    }

    public int hashCode() {
        return System.identityHashCode(this.f45766s) ^ (this.f45768u ? 1231 : 1237);
    }

    @Override // p336xc.X
    public void r0(long j10, InterfaceC3153m interfaceC3153m) {
        final a aVar = new a(interfaceC3153m, this);
        if (this.f45766s.postDelayed(aVar, g.j(j10, 4611686018427387903L))) {
            interfaceC3153m.L(new Function1() { // from class: yc.c
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return e.h1(this.f45762q, aVar, (Throwable) obj);
                }
            });
        } else {
            e1(interfaceC3153m.a(), aVar);
        }
    }

    @Override // p336xc.J
    public String toString() {
        String strA1 = a1();
        if (strA1 != null) {
            return strA1;
        }
        String string = this.f45767t;
        if (string == null) {
            string = this.f45766s.toString();
        }
        if (!this.f45768u) {
            return string;
        }
        return string + ".immediate";
    }

    public /* synthetic */ e(Handler handler, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public e(Handler handler, String str) {
        this(handler, str, false);
    }
}
