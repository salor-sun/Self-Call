package p028c;

import Ma.D;
import Na.C1192m;
import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.InterfaceC1807o;
import androidx.lifecycle.r;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import p026bb.AbstractC1954l;
import p026bb.n;
import p026bb.p;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f27520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p073f1.a f27521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1192m f27522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v f27523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private OnBackInvokedCallback f27524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private OnBackInvokedDispatcher f27525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f27526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f27527h;

    static final class a extends p implements Function1 {
        a() {
            super(1);
        }

        public final void a(C1957b c1957b) {
            n.g(c1957b, "backEvent");
            w.this.m(c1957b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((C1957b) obj);
            return D.f10906a;
        }
    }

    static final class b extends p implements Function1 {
        b() {
            super(1);
        }

        public final void a(C1957b c1957b) {
            n.g(c1957b, "backEvent");
            w.this.l(c1957b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((C1957b) obj);
            return D.f10906a;
        }
    }

    static final class c extends p implements p012ab.a {
        c() {
            super(0);
        }

        public final void a() {
            w.this.k();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    static final class d extends p implements p012ab.a {
        d() {
            super(0);
        }

        public final void a() {
            w.this.j();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    static final class e extends p implements p012ab.a {
        e() {
            super(0);
        }

        public final void a() {
            w.this.k();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f27533a = new f();

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(p012ab.a aVar) {
            aVar.invoke();
        }

        public final OnBackInvokedCallback b(final p012ab.a aVar) {
            n.g(aVar, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: c.x
                public final void onBackInvoked() {
                    w.f.c(aVar);
                }
            };
        }

        public final void d(Object obj, int i10, Object obj2) {
            n.g(obj, "dispatcher");
            n.g(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i10, (OnBackInvokedCallback) obj2);
        }

        public final void e(Object obj, Object obj2) {
            n.g(obj, "dispatcher");
            n.g(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f27534a = new g();

        public static final class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function1 f27535a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function1 f27536b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ p012ab.a f27537c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ p012ab.a f27538d;

            a(Function1 function1, Function1 function2, p012ab.a aVar, p012ab.a aVar2) {
                this.f27535a = function1;
                this.f27536b = function2;
                this.f27537c = aVar;
                this.f27538d = aVar2;
            }

            public void onBackCancelled() {
                this.f27538d.invoke();
            }

            public void onBackInvoked() {
                this.f27537c.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                n.g(backEvent, "backEvent");
                this.f27536b.c(new C1957b(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                n.g(backEvent, "backEvent");
                this.f27535a.c(new C1957b(backEvent));
            }
        }

        private g() {
        }

        public final OnBackInvokedCallback a(Function1 function1, Function1 function2, p012ab.a aVar, p012ab.a aVar2) {
            n.g(function1, "onBackStarted");
            n.g(function2, "onBackProgressed");
            n.g(aVar, "onBackInvoked");
            n.g(aVar2, "onBackCancelled");
            return new a(function1, function2, aVar, aVar2);
        }
    }

    private final class h implements InterfaceC1807o, p028c.c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final AbstractC1803k f27539q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final v f27540r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private p028c.c f27541s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ w f27542t;

        public h(w wVar, AbstractC1803k abstractC1803k, v vVar) {
            n.g(abstractC1803k, "lifecycle");
            n.g(vVar, "onBackPressedCallback");
            this.f27542t = wVar;
            this.f27539q = abstractC1803k;
            this.f27540r = vVar;
            abstractC1803k.a(this);
        }

        @Override // p028c.c
        public void cancel() {
            this.f27539q.d(this);
            this.f27540r.i(this);
            p028c.c cVar = this.f27541s;
            if (cVar != null) {
                cVar.cancel();
            }
            this.f27541s = null;
        }

        @Override // androidx.lifecycle.InterfaceC1807o
        public void j(r rVar, AbstractC1803k.a aVar) {
            n.g(rVar, "source");
            n.g(aVar, "event");
            if (aVar == AbstractC1803k.a.ON_START) {
                this.f27541s = this.f27542t.i(this.f27540r);
                return;
            }
            if (aVar != AbstractC1803k.a.ON_STOP) {
                if (aVar == AbstractC1803k.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                p028c.c cVar = this.f27541s;
                if (cVar != null) {
                    cVar.cancel();
                }
            }
        }
    }

    private final class i implements p028c.c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final v f27543q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ w f27544r;

        public i(w wVar, v vVar) {
            n.g(vVar, "onBackPressedCallback");
            this.f27544r = wVar;
            this.f27543q = vVar;
        }

        @Override // p028c.c
        public void cancel() {
            this.f27544r.f27522c.remove(this.f27543q);
            if (n.c(this.f27544r.f27523d, this.f27543q)) {
                this.f27543q.c();
                this.f27544r.f27523d = null;
            }
            this.f27543q.i(this);
            p012ab.a aVarB = this.f27543q.b();
            if (aVarB != null) {
                aVarB.invoke();
            }
            this.f27543q.k(null);
        }
    }

    /* synthetic */ class j extends AbstractC1954l implements p012ab.a {
        j(Object obj) {
            super(0, obj, w.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        public final void J() {
            ((w) this.f27342r).p();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            J();
            return D.f10906a;
        }
    }

    /* synthetic */ class k extends AbstractC1954l implements p012ab.a {
        k(Object obj) {
            super(0, obj, w.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        public final void J() {
            ((w) this.f27342r).p();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            J();
            return D.f10906a;
        }
    }

    public w(Runnable runnable, p073f1.a aVar) {
        this.f27520a = runnable;
        this.f27521b = aVar;
        this.f27522c = new C1192m();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            this.f27524e = i10 >= 34 ? g.f27534a.a(new a(), new b(), new c(), new d()) : f.f27533a.b(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        Object objPrevious;
        v vVar = this.f27523d;
        if (vVar == null) {
            C1192m c1192m = this.f27522c;
            ListIterator<E> listIterator = c1192m.listIterator(c1192m.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((v) objPrevious).g());
            vVar = (v) objPrevious;
        }
        this.f27523d = null;
        if (vVar != null) {
            vVar.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(C1957b c1957b) {
        Object objPrevious;
        v vVar = this.f27523d;
        if (vVar == null) {
            C1192m c1192m = this.f27522c;
            ListIterator<E> listIterator = c1192m.listIterator(c1192m.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((v) objPrevious).g());
            vVar = (v) objPrevious;
        }
        if (vVar != null) {
            vVar.e(c1957b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(C1957b c1957b) {
        Object objPrevious;
        C1192m c1192m = this.f27522c;
        ListIterator<E> listIterator = c1192m.listIterator(c1192m.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((v) objPrevious).g());
        v vVar = (v) objPrevious;
        if (this.f27523d != null) {
            j();
        }
        this.f27523d = vVar;
        if (vVar != null) {
            vVar.f(c1957b);
        }
    }

    private final void o(boolean z10) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f27525f;
        OnBackInvokedCallback onBackInvokedCallback = this.f27524e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z10 && !this.f27526g) {
            f.f27533a.d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f27526g = true;
        } else {
            if (z10 || !this.f27526g) {
                return;
            }
            f.f27533a.e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f27526g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        boolean z10 = this.f27527h;
        C1192m c1192m = this.f27522c;
        boolean z11 = false;
        if (c1192m == null || !c1192m.isEmpty()) {
            Iterator<E> it = c1192m.iterator();
            while (it.hasNext()) {
                if (((v) it.next()).g()) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f27527h = z11;
        if (z11 != z10) {
            p073f1.a aVar = this.f27521b;
            if (aVar != null) {
                aVar.accept(Boolean.valueOf(z11));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                o(z11);
            }
        }
    }

    public final void h(r rVar, v vVar) {
        n.g(rVar, "owner");
        n.g(vVar, "onBackPressedCallback");
        AbstractC1803k abstractC1803kY = rVar.y();
        if (abstractC1803kY.b() == AbstractC1803k.b.DESTROYED) {
            return;
        }
        vVar.a(new h(this, abstractC1803kY, vVar));
        p();
        vVar.k(new j(this));
    }

    public final p028c.c i(v vVar) {
        n.g(vVar, "onBackPressedCallback");
        this.f27522c.add(vVar);
        i iVar = new i(this, vVar);
        vVar.a(iVar);
        p();
        vVar.k(new k(this));
        return iVar;
    }

    public final void k() {
        Object objPrevious;
        v vVar = this.f27523d;
        if (vVar == null) {
            C1192m c1192m = this.f27522c;
            ListIterator<E> listIterator = c1192m.listIterator(c1192m.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((v) objPrevious).g());
            vVar = (v) objPrevious;
        }
        this.f27523d = null;
        if (vVar != null) {
            vVar.d();
            return;
        }
        Runnable runnable = this.f27520a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        n.g(onBackInvokedDispatcher, "invoker");
        this.f27525f = onBackInvokedDispatcher;
        o(this.f27527h);
    }

    public w(Runnable runnable) {
        this(runnable, null);
    }
}
