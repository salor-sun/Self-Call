package androidx.compose.ui.focus;

import K0.t;
import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final Z.g a(View view, View view2) {
        c.a aVar = c.f21762a;
        view.getLocationInWindow(aVar.a());
        int i10 = aVar.a()[0];
        int i11 = aVar.a()[1];
        view2.getLocationInWindow(aVar.a());
        float f10 = i10 - aVar.a()[0];
        float f11 = i11 - aVar.a()[1];
        return new Z.g(f10, f11, view.getWidth() + f10, view.getHeight() + f11);
    }

    public static final boolean b(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !viewGroup.hasFocus()) {
            return viewGroup.requestFocus(num.intValue(), rect);
        }
        if (view instanceof AndroidComposeView) {
            return ((AndroidComposeView) view).requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : viewGroup.requestFocus(num.intValue(), rect);
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, viewGroup.hasFocus() ? viewGroup.findFocus() : null, num.intValue());
        return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    public static final Integer c(int i10) {
        b.a aVar = b.f21752b;
        if (b.l(i10, aVar.h())) {
            return 33;
        }
        if (b.l(i10, aVar.a())) {
            return 130;
        }
        if (b.l(i10, aVar.d())) {
            return 17;
        }
        if (b.l(i10, aVar.g())) {
            return 66;
        }
        if (b.l(i10, aVar.e())) {
            return 2;
        }
        return b.l(i10, aVar.f()) ? 1 : null;
    }

    public static final b d(int i10) {
        if (i10 == 1) {
            return b.i(b.f21752b.f());
        }
        if (i10 == 2) {
            return b.i(b.f21752b.e());
        }
        if (i10 == 17) {
            return b.i(b.f21752b.d());
        }
        if (i10 == 33) {
            return b.i(b.f21752b.h());
        }
        if (i10 == 66) {
            return b.i(b.f21752b.g());
        }
        if (i10 != 130) {
            return null;
        }
        return b.i(b.f21752b.a());
    }

    public static final b e(KeyEvent keyEvent) {
        long jA = p100h0.d.a(keyEvent);
        p100h0.a.C0476a c0476a = p100h0.a.f36664a;
        if (p100h0.a.q(jA, c0476a.j())) {
            return b.i(b.f21752b.f());
        }
        if (p100h0.a.q(jA, c0476a.i())) {
            return b.i(b.f21752b.e());
        }
        if (p100h0.a.q(jA, c0476a.o())) {
            return b.i(p100h0.d.c(keyEvent) ? b.f21752b.f() : b.f21752b.e());
        }
        if (p100h0.a.q(jA, c0476a.e())) {
            return b.i(b.f21752b.g());
        }
        if (p100h0.a.q(jA, c0476a.d())) {
            return b.i(b.f21752b.d());
        }
        if (p100h0.a.q(jA, c0476a.f()) || p100h0.a.q(jA, c0476a.m())) {
            return b.i(b.f21752b.h());
        }
        if (p100h0.a.q(jA, c0476a.c()) || p100h0.a.q(jA, c0476a.l())) {
            return b.i(b.f21752b.a());
        }
        if (p100h0.a.q(jA, c0476a.b()) || p100h0.a.q(jA, c0476a.g()) || p100h0.a.q(jA, c0476a.k())) {
            return b.i(b.f21752b.b());
        }
        if (p100h0.a.q(jA, c0476a.a()) || p100h0.a.q(jA, c0476a.h())) {
            return b.i(b.f21752b.c());
        }
        return null;
    }

    public static final t f(int i10) {
        if (i10 == 0) {
            return t.Ltr;
        }
        if (i10 != 1) {
            return null;
        }
        return t.Rtl;
    }
}
