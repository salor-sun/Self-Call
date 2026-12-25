package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.core.view.InterfaceC1777w;
import androidx.fragment.app.j;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.C1811t;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends p028c.j implements U0.b.d {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    boolean f23997O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    boolean f23998P;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    final l f23995M = l.b(new a());

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    final C1811t f23996N = new C1811t(this);

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    boolean f23999Q = true;

    class a extends n implements V0.d, V0.e, U0.r, U0.s, V, p028c.y, p071f.f, W2.i, p283u1.q, InterfaceC1777w {
        public a() {
            super(j.this);
        }

        @Override // androidx.fragment.app.n
        public void A() {
            B();
        }

        public void B() {
            j.this.X();
        }

        @Override // androidx.fragment.app.n
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public j v() {
            return j.this;
        }

        @Override // U0.r
        public void a(p073f1.a aVar) {
            j.this.a(aVar);
        }

        @Override // p283u1.q
        public void b(q qVar, i iVar) {
            j.this.l0(iVar);
        }

        @Override // U0.r
        public void c(p073f1.a aVar) {
            j.this.c(aVar);
        }

        @Override // V0.d
        public void d(p073f1.a aVar) {
            j.this.d(aVar);
        }

        @Override // p071f.f
        public p071f.e e() {
            return j.this.e();
        }

        @Override // androidx.lifecycle.V
        public U g() {
            return j.this.g();
        }

        @Override // V0.e
        public void h(p073f1.a aVar) {
            j.this.h(aVar);
        }

        @Override // V0.e
        public void i(p073f1.a aVar) {
            j.this.i(aVar);
        }

        @Override // W2.i
        public W2.f j() {
            return j.this.j();
        }

        @Override // p283u1.k
        public View k(int i10) {
            return j.this.findViewById(i10);
        }

        @Override // U0.s
        public void l(p073f1.a aVar) {
            j.this.l(aVar);
        }

        @Override // p283u1.k
        public boolean m() {
            Window window = j.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // p028c.y
        public p028c.w n() {
            return j.this.n();
        }

        @Override // androidx.core.view.InterfaceC1777w
        public void o(androidx.core.view.A a10) {
            j.this.o(a10);
        }

        @Override // androidx.fragment.app.n
        public void s(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            j.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // V0.d
        public void t(p073f1.a aVar) {
            j.this.t(aVar);
        }

        @Override // U0.s
        public void u(p073f1.a aVar) {
            j.this.u(aVar);
        }

        @Override // androidx.fragment.app.n
        public LayoutInflater w() {
            return j.this.getLayoutInflater().cloneInContext(j.this);
        }

        @Override // androidx.core.view.InterfaceC1777w
        public void x(androidx.core.view.A a10) {
            j.this.x(a10);
        }

        @Override // androidx.lifecycle.r
        public AbstractC1803k y() {
            return j.this.f23996N;
        }
    }

    public j() {
        i0();
    }

    public static /* synthetic */ Bundle e0(j jVar) {
        jVar.j0();
        jVar.f23996N.i(AbstractC1803k.a.ON_STOP);
        return new Bundle();
    }

    private void i0() {
        j().c("android:support:lifecycle", new W2.f.b() { // from class: u1.g
            @Override // W2.f.b
            public final Bundle a() {
                return j.e0(this.f43415a);
            }
        });
        t(new p073f1.a() { // from class: u1.h
            @Override // p073f1.a
            public final void accept(Object obj) {
                this.f43416a.f23995M.m();
            }
        });
        S(new p073f1.a() { // from class: u1.i
            @Override // p073f1.a
            public final void accept(Object obj) {
                this.f43417a.f23995M.m();
            }
        });
        R(new p057e.b() { // from class: u1.j
            @Override // p057e.b
            public final void a(Context context) {
                this.f43418a.f23995M.a(null);
            }
        });
    }

    private static boolean k0(q qVar, AbstractC1803k.b bVar) {
        boolean zK0 = false;
        for (i iVar : qVar.t0()) {
            if (iVar != null) {
                if (iVar.P() != null) {
                    zK0 |= k0(iVar.G(), bVar);
                }
                B b10 = iVar.f23950k0;
                if (b10 != null && b10.y().b().f(AbstractC1803k.b.STARTED)) {
                    iVar.f23950k0.f(bVar);
                    zK0 = true;
                }
                if (iVar.f23949j0.b().f(AbstractC1803k.b.STARTED)) {
                    iVar.f23949j0.n(bVar);
                    zK0 = true;
                }
            }
        }
        return zK0;
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (z(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.f23997O);
            printWriter.print(" mResumed=");
            printWriter.print(this.f23998P);
            printWriter.print(" mStopped=");
            printWriter.print(this.f23999Q);
            if (getApplication() != null) {
                androidx.loader.app.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.f23995M.l().U(str, fileDescriptor, printWriter, strArr);
        }
    }

    final View g0(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f23995M.n(view, str, context, attributeSet);
    }

    public q h0() {
        return this.f23995M.l();
    }

    void j0() {
        while (k0(h0(), AbstractC1803k.b.CREATED)) {
        }
    }

    public void l0(i iVar) {
    }

    @Override // U0.b.d
    public final void m(int i10) {
    }

    protected void m0() {
        this.f23996N.i(AbstractC1803k.a.ON_RESUME);
        this.f23995M.h();
    }

    @Override // p028c.j, android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        this.f23995M.m();
        super.onActivityResult(i10, i11, intent);
    }

    @Override // p028c.j, U0.j, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f23996N.i(AbstractC1803k.a.ON_CREATE);
        this.f23995M.e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewG0 = g0(view, str, context, attributeSet);
        return viewG0 == null ? super.onCreateView(view, str, context, attributeSet) : viewG0;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f23995M.f();
        this.f23996N.i(AbstractC1803k.a.ON_DESTROY);
    }

    @Override // p028c.j, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.f23995M.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f23998P = false;
        this.f23995M.g();
        this.f23996N.i(AbstractC1803k.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        m0();
    }

    @Override // p028c.j, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        this.f23995M.m();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.f23995M.m();
        super.onResume();
        this.f23998P = true;
        this.f23995M.k();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.f23995M.m();
        super.onStart();
        this.f23999Q = false;
        if (!this.f23997O) {
            this.f23997O = true;
            this.f23995M.c();
        }
        this.f23995M.k();
        this.f23996N.i(AbstractC1803k.a.ON_START);
        this.f23995M.i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f23995M.m();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.f23999Q = true;
        j0();
        this.f23995M.j();
        this.f23996N.i(AbstractC1803k.a.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewG0 = g0(null, str, context, attributeSet);
        return viewG0 == null ? super.onCreateView(str, context, attributeSet) : viewG0;
    }
}
