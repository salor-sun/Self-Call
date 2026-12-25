package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.D0;
import androidx.core.view.H;
import androidx.core.view.d1;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p {

    class a implements H {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ c f32611q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ d f32612r;

        a(c cVar, d dVar) {
            this.f32611q = cVar;
            this.f32612r = dVar;
        }

        @Override // androidx.core.view.H
        public D0 a(View view, D0 d10) {
            return this.f32611q.a(view, d10, new d(this.f32612r));
        }
    }

    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            AbstractC1735a0.j0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public interface c {
        D0 a(View view, D0 d10, d dVar);
    }

    public static void b(View view, c cVar) {
        AbstractC1735a0.A0(view, new a(cVar, new d(AbstractC1735a0.E(view), view.getPaddingTop(), AbstractC1735a0.D(view), view.getPaddingBottom())));
        j(view);
    }

    public static float c(Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    public static Integer d(View view) {
        ColorStateList colorStateListF = com.google.android.material.drawable.d.f(view.getBackground());
        if (colorStateListF != null) {
            return Integer.valueOf(colorStateListF.getDefaultColor());
        }
        return null;
    }

    private static InputMethodManager e(View view) {
        return (InputMethodManager) V0.b.g(view.getContext(), InputMethodManager.class);
    }

    public static float f(View view) {
        float fU = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fU += AbstractC1735a0.u((View) parent);
        }
        return fU;
    }

    public static void g(View view, boolean z10) {
        d1 d1VarJ;
        if (z10 && (d1VarJ = AbstractC1735a0.J(view)) != null) {
            d1VarJ.a(D0.n.c());
            return;
        }
        InputMethodManager inputMethodManagerE = e(view);
        if (inputMethodManagerE != null) {
            inputMethodManagerE.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static boolean h(View view) {
        return AbstractC1735a0.z(view) == 1;
    }

    public static PorterDuff.Mode i(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void j(View view) {
        if (AbstractC1735a0.Q(view)) {
            AbstractC1735a0.j0(view);
        } else {
            view.addOnAttachStateChangeListener(new b());
        }
    }

    public static void k(final View view, final boolean z10) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.google.android.material.internal.o
            @Override // java.lang.Runnable
            public final void run() {
                p.l(view, z10);
            }
        });
    }

    public static void l(View view, boolean z10) {
        d1 d1VarJ;
        if (!z10 || (d1VarJ = AbstractC1735a0.J(view)) == null) {
            e(view).showSoftInput(view, 1);
        } else {
            d1VarJ.f(D0.n.c());
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32615c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32616d;

        public d(int i10, int i11, int i12, int i13) {
            this.f32613a = i10;
            this.f32614b = i11;
            this.f32615c = i12;
            this.f32616d = i13;
        }

        public void a(View view) {
            AbstractC1735a0.B0(view, this.f32613a, this.f32614b, this.f32615c, this.f32616d);
        }

        public d(d dVar) {
            this.f32613a = dVar.f32613a;
            this.f32614b = dVar.f32614b;
            this.f32615c = dVar.f32615c;
            this.f32616d = dVar.f32616d;
        }
    }
}
