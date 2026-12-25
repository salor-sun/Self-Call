package androidx.compose.ui.platform;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public interface b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f22370a = a.f22371a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f22371a = new a();

        private a() {
        }

        public final b1 a() {
            return b.f22372b;
        }
    }

    public static final class b implements b1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f22372b = new b();

        static final class a extends p026bb.p implements p012ab.a {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ AbstractC1683a f22373r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ ViewOnAttachStateChangeListenerC0309b f22374s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ p157l1.b f22375t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(AbstractC1683a abstractC1683a, ViewOnAttachStateChangeListenerC0309b viewOnAttachStateChangeListenerC0309b, p157l1.b bVar) {
                super(0);
                this.f22373r = abstractC1683a;
                this.f22374s = viewOnAttachStateChangeListenerC0309b;
                this.f22375t = bVar;
            }

            public final void a() {
                this.f22373r.removeOnAttachStateChangeListener(this.f22374s);
                p157l1.a.g(this.f22373r, this.f22375t);
            }

            @Override // p012ab.a
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Ma.D.f10906a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.b1$b$b, reason: collision with other inner class name */
        public static final class ViewOnAttachStateChangeListenerC0309b implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ AbstractC1683a f22376q;

            ViewOnAttachStateChangeListenerC0309b(AbstractC1683a abstractC1683a) {
                this.f22376q = abstractC1683a;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (p157l1.a.f(this.f22376q)) {
                    return;
                }
                this.f22376q.e();
            }
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(AbstractC1683a abstractC1683a) {
            abstractC1683a.e();
        }

        @Override // androidx.compose.ui.platform.b1
        public p012ab.a a(final AbstractC1683a abstractC1683a) {
            ViewOnAttachStateChangeListenerC0309b viewOnAttachStateChangeListenerC0309b = new ViewOnAttachStateChangeListenerC0309b(abstractC1683a);
            abstractC1683a.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0309b);
            p157l1.b bVar = new p157l1.b() { // from class: androidx.compose.ui.platform.c1
                @Override // p157l1.b
                public final void c() {
                    b1.b.c(abstractC1683a);
                }
            };
            p157l1.a.a(abstractC1683a, bVar);
            return new a(abstractC1683a, viewOnAttachStateChangeListenerC0309b, bVar);
        }
    }

    p012ab.a a(AbstractC1683a abstractC1683a);
}
