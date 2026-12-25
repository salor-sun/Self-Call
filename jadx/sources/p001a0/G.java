package p001a0;

import Ma.D;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p044d0.C2331c;
import p044d0.C2334f;
import p044d0.I;
import p044d0.InterfaceC2332d;
import p044d0.J;

/* JADX INFO: loaded from: classes.dex */
final class G implements f0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f19705f = new c(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f19706g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f19707a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.compose.ui.graphics.layer.view.a f19709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f19710d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f19708b = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ComponentCallbacks2 f19711e = new a();

    public static final class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            G.this.i(view.getContext());
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            G.this.j(view.getContext());
            G.this.f();
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f19714a = new d();

        private d() {
        }

        public static final long a(View view) {
            return view.getUniqueDrawingId();
        }
    }

    public G(ViewGroup viewGroup) {
        this.f19707a = viewGroup;
        if (viewGroup.isAttachedToWindow()) {
            i(viewGroup.getContext());
        }
        viewGroup.addOnAttachStateChangeListener(new b());
    }

    private final long g(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return d.a(view);
        }
        return -1L;
    }

    private final androidx.compose.ui.graphics.layer.view.a h(ViewGroup viewGroup) {
        androidx.compose.ui.graphics.layer.view.a aVar = this.f19709c;
        if (aVar != null) {
            return aVar;
        }
        androidx.compose.ui.graphics.layer.view.b bVar = new androidx.compose.ui.graphics.layer.view.b(viewGroup.getContext());
        viewGroup.addView(bVar);
        this.f19709c = bVar;
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(Context context) {
        if (this.f19710d) {
            return;
        }
        context.getApplicationContext().registerComponentCallbacks(this.f19711e);
        this.f19710d = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(Context context) {
        if (this.f19710d) {
            context.getApplicationContext().unregisterComponentCallbacks(this.f19711e);
            this.f19710d = false;
        }
    }

    @Override // p001a0.f0
    public void a(C2331c c2331c) {
        synchronized (this.f19708b) {
            c2331c.H();
            D d10 = D.f10906a;
        }
    }

    @Override // p001a0.f0
    public C2331c b() {
        InterfaceC2332d j10;
        C2331c c2331c;
        synchronized (this.f19708b) {
            try {
                long jG = g(this.f19707a);
                if (Build.VERSION.SDK_INT >= 29) {
                    j10 = new I(jG, null, null, 6, null);
                } else if (f19706g) {
                    try {
                        j10 = new C2334f(this.f19707a, jG, null, null, 12, null);
                    } catch (Throwable unused) {
                        f19706g = false;
                        j10 = new J(h(this.f19707a), jG, null, null, 12, null);
                    }
                } else {
                    j10 = new J(h(this.f19707a), jG, null, null, 12, null);
                }
                c2331c = new C2331c(j10);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2331c;
    }

    public static final class a implements ComponentCallbacks2 {
        a() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
            if (i10 >= 40) {
                G.this.f();
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
    }
}
