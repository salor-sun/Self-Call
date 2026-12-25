package androidx.fragment.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.W;
import androidx.lifecycle.X;

/* JADX INFO: renamed from: androidx.fragment.app.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC1792h extends i implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private boolean f23893C0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private Dialog f23895E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private boolean f23896F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private boolean f23897G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private boolean f23898H0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private Handler f23900t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Runnable f23901u0 = new a();

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private DialogInterface.OnCancelListener f23902v0 = new b();

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private DialogInterface.OnDismissListener f23903w0 = new c();

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f23904x0 = 0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f23905y0 = 0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private boolean f23906z0 = true;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private boolean f23891A0 = true;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private int f23892B0 = -1;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private androidx.lifecycle.A f23894D0 = new d();

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private boolean f23899I0 = false;

    /* JADX INFO: renamed from: androidx.fragment.app.h$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DialogInterfaceOnCancelListenerC1792h.this.f23903w0.onDismiss(DialogInterfaceOnCancelListenerC1792h.this.f23895E0);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.h$b */
    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC1792h.this.f23895E0 != null) {
                DialogInterfaceOnCancelListenerC1792h dialogInterfaceOnCancelListenerC1792h = DialogInterfaceOnCancelListenerC1792h.this;
                dialogInterfaceOnCancelListenerC1792h.onCancel(dialogInterfaceOnCancelListenerC1792h.f23895E0);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.h$c */
    class c implements DialogInterface.OnDismissListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC1792h.this.f23895E0 != null) {
                DialogInterfaceOnCancelListenerC1792h dialogInterfaceOnCancelListenerC1792h = DialogInterfaceOnCancelListenerC1792h.this;
                dialogInterfaceOnCancelListenerC1792h.onDismiss(dialogInterfaceOnCancelListenerC1792h.f23895E0);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.h$d */
    class d implements androidx.lifecycle.A {
        d() {
        }

        @Override // androidx.lifecycle.A
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(androidx.lifecycle.r rVar) {
            if (rVar == null || !DialogInterfaceOnCancelListenerC1792h.this.f23891A0) {
                return;
            }
            View viewI1 = DialogInterfaceOnCancelListenerC1792h.this.I1();
            if (viewI1.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (DialogInterfaceOnCancelListenerC1792h.this.f23895E0 != null) {
                if (q.H0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + DialogInterfaceOnCancelListenerC1792h.this.f23895E0);
                }
                DialogInterfaceOnCancelListenerC1792h.this.f23895E0.setContentView(viewI1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.h$e */
    class e extends p283u1.k {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p283u1.k f23911q;

        e(p283u1.k kVar) {
            this.f23911q = kVar;
        }

        @Override // p283u1.k
        public View k(int i10) {
            return this.f23911q.m() ? this.f23911q.k(i10) : DialogInterfaceOnCancelListenerC1792h.this.f2(i10);
        }

        @Override // p283u1.k
        public boolean m() {
            return this.f23911q.m() || DialogInterfaceOnCancelListenerC1792h.this.g2();
        }
    }

    private void a2(boolean z10, boolean z11, boolean z12) {
        if (this.f23897G0) {
            return;
        }
        this.f23897G0 = true;
        this.f23898H0 = false;
        Dialog dialog = this.f23895E0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f23895E0.dismiss();
            if (!z11) {
                if (Looper.myLooper() == this.f23900t0.getLooper()) {
                    onDismiss(this.f23895E0);
                } else {
                    this.f23900t0.post(this.f23901u0);
                }
            }
        }
        this.f23896F0 = true;
        if (this.f23892B0 >= 0) {
            if (z12) {
                V().W0(this.f23892B0, 1);
            } else {
                V().U0(this.f23892B0, 1, z10);
            }
            this.f23892B0 = -1;
            return;
        }
        x xVarM = V().m();
        xVarM.s(true);
        xVarM.m(this);
        if (z12) {
            xVarM.i();
        } else if (z10) {
            xVarM.h();
        } else {
            xVarM.g();
        }
    }

    private void h2(Bundle bundle) {
        if (this.f23891A0 && !this.f23899I0) {
            try {
                this.f23893C0 = true;
                Dialog dialogE2 = e2(bundle);
                this.f23895E0 = dialogE2;
                if (this.f23891A0) {
                    l2(dialogE2, this.f23904x0);
                    Context contextH = H();
                    if (contextH instanceof Activity) {
                        this.f23895E0.setOwnerActivity((Activity) contextH);
                    }
                    this.f23895E0.setCancelable(this.f23906z0);
                    this.f23895E0.setOnCancelListener(this.f23902v0);
                    this.f23895E0.setOnDismissListener(this.f23903w0);
                    this.f23899I0 = true;
                } else {
                    this.f23895E0 = null;
                }
            } finally {
                this.f23893C0 = false;
            }
        }
    }

    @Override // androidx.fragment.app.i
    public void B0(Context context) {
        super.B0(context);
        k0().e(this.f23894D0);
        if (this.f23898H0) {
            return;
        }
        this.f23897G0 = false;
    }

    @Override // androidx.fragment.app.i
    public void E0(Bundle bundle) {
        super.E0(bundle);
        this.f23900t0 = new Handler();
        this.f23891A0 = this.f23928O == 0;
        if (bundle != null) {
            this.f23904x0 = bundle.getInt("android:style", 0);
            this.f23905y0 = bundle.getInt("android:theme", 0);
            this.f23906z0 = bundle.getBoolean("android:cancelable", true);
            this.f23891A0 = bundle.getBoolean("android:showsDialog", this.f23891A0);
            this.f23892B0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.i
    public void L0() {
        super.L0();
        Dialog dialog = this.f23895E0;
        if (dialog != null) {
            this.f23896F0 = true;
            dialog.setOnDismissListener(null);
            this.f23895E0.dismiss();
            if (!this.f23897G0) {
                onDismiss(this.f23895E0);
            }
            this.f23895E0 = null;
            this.f23899I0 = false;
        }
    }

    @Override // androidx.fragment.app.i
    public void M0() {
        super.M0();
        if (!this.f23898H0 && !this.f23897G0) {
            this.f23897G0 = true;
        }
        k0().h(this.f23894D0);
    }

    @Override // androidx.fragment.app.i
    public LayoutInflater N0(Bundle bundle) {
        LayoutInflater layoutInflaterN0 = super.N0(bundle);
        if (this.f23891A0 && !this.f23893C0) {
            h2(bundle);
            if (q.H0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f23895E0;
            if (dialog != null) {
                return layoutInflaterN0.cloneInContext(dialog.getContext());
            }
        } else if (q.H0(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.f23891A0) {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
                return layoutInflaterN0;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: " + str);
        }
        return layoutInflaterN0;
    }

    public void Z1() {
        a2(false, false, false);
    }

    @Override // androidx.fragment.app.i
    public void a1(Bundle bundle) {
        super.a1(bundle);
        Dialog dialog = this.f23895E0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i10 = this.f23904x0;
        if (i10 != 0) {
            bundle.putInt("android:style", i10);
        }
        int i11 = this.f23905y0;
        if (i11 != 0) {
            bundle.putInt("android:theme", i11);
        }
        boolean z10 = this.f23906z0;
        if (!z10) {
            bundle.putBoolean("android:cancelable", z10);
        }
        boolean z11 = this.f23891A0;
        if (!z11) {
            bundle.putBoolean("android:showsDialog", z11);
        }
        int i12 = this.f23892B0;
        if (i12 != -1) {
            bundle.putInt("android:backStackId", i12);
        }
    }

    @Override // androidx.fragment.app.i
    public void b1() {
        super.b1();
        Dialog dialog = this.f23895E0;
        if (dialog != null) {
            this.f23896F0 = false;
            dialog.show();
            View decorView = this.f23895E0.getWindow().getDecorView();
            W.b(decorView, this);
            X.b(decorView, this);
            W2.m.b(decorView, this);
        }
    }

    public Dialog b2() {
        return this.f23895E0;
    }

    @Override // androidx.fragment.app.i
    public void c1() {
        super.c1();
        Dialog dialog = this.f23895E0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    public int c2() {
        return this.f23905y0;
    }

    public boolean d2() {
        return this.f23906z0;
    }

    @Override // androidx.fragment.app.i
    public void e1(Bundle bundle) {
        Bundle bundle2;
        super.e1(bundle);
        if (this.f23895E0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f23895E0.onRestoreInstanceState(bundle2);
    }

    public Dialog e2(Bundle bundle) {
        if (q.H0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new p028c.r(H1(), c2());
    }

    View f2(int i10) {
        Dialog dialog = this.f23895E0;
        if (dialog != null) {
            return dialog.findViewById(i10);
        }
        return null;
    }

    boolean g2() {
        return this.f23899I0;
    }

    public final Dialog i2() {
        Dialog dialogB2 = b2();
        if (dialogB2 != null) {
            return dialogB2;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void j2(boolean z10) {
        this.f23906z0 = z10;
        Dialog dialog = this.f23895E0;
        if (dialog != null) {
            dialog.setCancelable(z10);
        }
    }

    public void k2(boolean z10) {
        this.f23891A0 = z10;
    }

    @Override // androidx.fragment.app.i
    void l1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.l1(layoutInflater, viewGroup, bundle);
        if (this.f23938Y != null || this.f23895E0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f23895E0.onRestoreInstanceState(bundle2);
    }

    public void l2(Dialog dialog, int i10) {
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void m2(q qVar, String str) {
        this.f23897G0 = false;
        this.f23898H0 = true;
        x xVarM = qVar.m();
        xVarM.s(true);
        xVarM.e(this, str);
        xVarM.g();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f23896F0) {
            return;
        }
        if (q.H0(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        a2(true, true, false);
    }

    @Override // androidx.fragment.app.i
    p283u1.k w() {
        return new e(super.w());
    }

    @Override // androidx.fragment.app.i
    public void y0(Bundle bundle) {
        super.y0(bundle);
    }
}
