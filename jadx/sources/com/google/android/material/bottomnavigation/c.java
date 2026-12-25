package com.google.android.material.bottomnavigation;

import B7.j;
import B7.k;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.h0;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.D0;
import com.google.android.material.internal.m;
import com.google.android.material.internal.p;
import com.google.android.material.navigation.d;
import com.google.android.material.navigation.f;

/* JADX INFO: loaded from: classes2.dex */
public class c extends f {

    class a implements p.c {
        a() {
        }

        @Override // com.google.android.material.internal.p.c
        public D0 a(View view, D0 d10, p.d dVar) {
            dVar.f32616d += d10.j();
            boolean z10 = AbstractC1735a0.z(view) == 1;
            int iK = d10.k();
            int iL = d10.l();
            dVar.f32613a += z10 ? iL : iK;
            int i10 = dVar.f32615c;
            if (!z10) {
                iK = iL;
            }
            dVar.f32615c = i10 + iK;
            dVar.a(view);
            return d10;
        }
    }

    public interface b extends f.b {
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomnavigation.c$c, reason: collision with other inner class name */
    public interface InterfaceC0421c extends f.c {
    }

    public c(Context context) {
        this(context, null);
    }

    private void g(Context context) {
        View view = new View(context);
        view.setBackgroundColor(V0.b.b(context, B7.b.f1349a));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(B7.c.f1394g)));
        addView(view);
    }

    private void h() {
        p.b(this, new a());
    }

    private int i(int i10) {
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i10) == 1073741824 || suggestedMinimumHeight <= 0) {
            return i10;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), suggestedMinimumHeight + getPaddingTop() + getPaddingBottom()), 1073741824);
    }

    private boolean j() {
        return false;
    }

    @Override // com.google.android.material.navigation.f
    protected d c(Context context) {
        return new com.google.android.material.bottomnavigation.b(context);
    }

    @Override // com.google.android.material.navigation.f
    public int getMaxItemCount() {
        return 5;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i(i11));
    }

    public void setItemHorizontalTranslationEnabled(boolean z10) {
        com.google.android.material.bottomnavigation.b bVar = (com.google.android.material.bottomnavigation.b) getMenuView();
        if (bVar.r() != z10) {
            bVar.setItemHorizontalTranslationEnabled(z10);
            getPresenter().i(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(b bVar) {
        setOnItemReselectedListener(bVar);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(InterfaceC0421c interfaceC0421c) {
        setOnItemSelectedListener(interfaceC0421c);
    }

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, B7.a.f1320d);
    }

    public c(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, j.f1577i);
    }

    public c(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        Context context2 = getContext();
        h0 h0VarJ = m.j(context2, attributeSet, k.f1918j0, i10, i11, new int[0]);
        setItemHorizontalTranslationEnabled(h0VarJ.a(k.f1945m0, true));
        if (h0VarJ.s(k.f1927k0)) {
            setMinimumHeight(h0VarJ.f(k.f1927k0, 0));
        }
        if (h0VarJ.a(k.f1936l0, true) && j()) {
            g(context2);
        }
        h0VarJ.x();
        h();
    }
}
