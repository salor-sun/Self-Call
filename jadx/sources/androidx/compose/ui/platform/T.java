package androidx.compose.ui.platform;

import G.InterfaceC0853r0;
import android.view.Choreographer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p336xc.C3157o;
import p336xc.InterfaceC3153m;

/* JADX INFO: loaded from: classes.dex */
public final class T implements InterfaceC0853r0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Choreographer f22338q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Q f22339r;

    static final class a extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Q f22340r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Choreographer.FrameCallback f22341s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Q q10, Choreographer.FrameCallback frameCallback) {
            super(1);
            this.f22340r = q10;
            this.f22341s = frameCallback;
        }

        public final void a(Throwable th) {
            this.f22340r.n1(this.f22341s);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((Throwable) obj);
            return Ma.D.f10906a;
        }
    }

    static final class b extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Choreographer.FrameCallback f22343s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Choreographer.FrameCallback frameCallback) {
            super(1);
            this.f22343s = frameCallback;
        }

        public final void a(Throwable th) {
            T.this.a().removeFrameCallback(this.f22343s);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((Throwable) obj);
            return Ma.D.f10906a;
        }
    }

    static final class c implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC3153m f22344q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ T f22345r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function1 f22346s;

        c(InterfaceC3153m interfaceC3153m, T t10, Function1 function1) {
            this.f22344q = interfaceC3153m;
            this.f22345r = t10;
            this.f22346s = function1;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            Object objB;
            InterfaceC3153m interfaceC3153m = this.f22344q;
            Function1 function1 = this.f22346s;
            try {
                Ma.q.a aVar = Ma.q.f10928r;
                objB = Ma.q.b(function1.c(Long.valueOf(j10)));
            } catch (Throwable th) {
                Ma.q.a aVar2 = Ma.q.f10928r;
                objB = Ma.q.b(Ma.r.a(th));
            }
            interfaceC3153m.H(objB);
        }
    }

    public T(Choreographer choreographer, Q q10) {
        this.f22338q = choreographer;
        this.f22339r = q10;
    }

    @Override // Qa.i
    public Object M0(Object obj, Function2 function2) {
        return InterfaceC0853r0.a.a(this, obj, function2);
    }

    @Override // Qa.i
    public Qa.i R0(Qa.i iVar) {
        return InterfaceC0853r0.a.d(this, iVar);
    }

    public final Choreographer a() {
        return this.f22338q;
    }

    @Override // Qa.i.b, Qa.i
    public Qa.i.b m(Qa.i.c cVar) {
        return InterfaceC0853r0.a.b(this, cVar);
    }

    @Override // Qa.i
    public Qa.i p0(Qa.i.c cVar) {
        return InterfaceC0853r0.a.c(this, cVar);
    }

    @Override // G.InterfaceC0853r0
    public Object z(Function1 function1, Qa.e eVar) {
        Q q10 = this.f22339r;
        if (q10 == null) {
            Qa.i.b bVarM = eVar.a().m(Qa.f.f13808c);
            q10 = bVarM instanceof Q ? (Q) bVarM : null;
        }
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        c cVar = new c(c3157o, this, function1);
        if (q10 == null || !p026bb.n.c(q10.h1(), a())) {
            a().postFrameCallback(cVar);
            c3157o.L(new b(cVar));
        } else {
            q10.m1(cVar);
            c3157o.L(new a(q10, cVar));
        }
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            Sa.h.c(eVar);
        }
        return objW;
    }
}
