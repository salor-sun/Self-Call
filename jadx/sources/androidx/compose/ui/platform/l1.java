package androidx.compose.ui.platform;

import G.C0831j1;
import android.view.View;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;
import p336xc.AbstractC3149k;
import p336xc.C3160p0;
import p336xc.InterfaceC3173w0;

/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l1 f22436a = new l1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReference f22437b = new AtomicReference(k1.f22430a.c());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f22438c = 8;

    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC3173w0 f22439q;

        a(InterfaceC3173w0 interfaceC3173w0) {
            this.f22439q = interfaceC3173w0;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            InterfaceC3173w0.a.a(this.f22439q, null, 1, null);
        }
    }

    static final class b extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f22440u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C0831j1 f22441v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ View f22442w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C0831j1 c0831j1, View view, Qa.e eVar) {
            super(2, eVar);
            this.f22441v = c0831j1;
            this.f22442w = view;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new b(this.f22441v, this.f22442w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f22440u;
            try {
                if (i10 == 0) {
                    Ma.r.b(obj);
                    C0831j1 c0831j1 = this.f22441v;
                    this.f22440u = 1;
                    if (c0831j1.t0(this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ma.r.b(obj);
                }
                if (m1.f(this.f22442w) == this.f22441v) {
                    m1.i(this.f22442w, null);
                }
                return Ma.D.f10906a;
            } catch (Throwable th) {
                if (m1.f(this.f22442w) == this.f22441v) {
                    m1.i(this.f22442w, null);
                }
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((b) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    private l1() {
    }

    public final C0831j1 a(View view) {
        C0831j1 c0831j1A = ((k1) f22437b.get()).a(view);
        m1.i(view, c0831j1A);
        view.addOnAttachStateChangeListener(new a(AbstractC3149k.d(C3160p0.f45382q, p350yc.g.b(view.getHandler(), "windowRecomposer cleanup").b1(), null, new b(c0831j1A, view, null), 2, null)));
        return c0831j1A;
    }
}
