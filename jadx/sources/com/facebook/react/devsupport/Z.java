package com.facebook.react.devsupport;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.D0;
import com.facebook.react.AbstractC2083p;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends Dialog {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f29419q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(Activity activity, View view) {
        super(activity, AbstractC2083p.f29829b);
        p026bb.n.g(activity, "context");
        this.f29419q = view;
        requestWindowFeature(1);
        if (view != null) {
            setContentView(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D0 c(int i10, View view, D0 d10) {
        p026bb.n.g(view, "view");
        p026bb.n.g(d10, "windowInsets");
        X0.b bVarF = d10.f(i10);
        p026bb.n.f(bVarF, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        p026bb.n.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).setMargins(bVarF.f18409a, bVarF.f18410b, bVarF.f18411c, bVarF.f18412d);
        return D0.f23353b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D0 d(Function2 function2, View view, D0 d10) {
        p026bb.n.g(view, "p0");
        p026bb.n.g(d10, "p1");
        return (D0) function2.w(view, d10);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(-16777216));
        }
        View view = this.f29419q;
        if (view != null) {
            final int iH = D0.n.h() | D0.n.b();
            final Function2 function2 = new Function2() { // from class: com.facebook.react.devsupport.X
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return Z.c(iH, (View) obj, (D0) obj2);
                }
            };
            AbstractC1735a0.A0(view, new androidx.core.view.H() { // from class: com.facebook.react.devsupport.Y
                @Override // androidx.core.view.H
                public final D0 a(View view2, D0 d10) {
                    return Z.d(function2, view2, d10);
                }
            });
        }
    }
}
