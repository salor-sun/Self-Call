package com.facebook.react.devsupport;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.facebook.react.AbstractC2078k;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.AbstractC2081n;
import com.facebook.react.AbstractC2083p;
import com.facebook.react.bridge.UiThreadUtil;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements M5.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p073f1.i f29467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Dialog f29468b;

    public j0(p073f1.i iVar) {
        p026bb.n.g(iVar, "contextSupplier");
        this.f29467a = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(j0 j0Var) {
        Dialog dialog = j0Var.f29468b;
        if (dialog != null) {
            dialog.dismiss();
        }
        j0Var.f29468b = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(j0 j0Var, String str, final M5.e.a aVar) {
        Dialog dialog = j0Var.f29468b;
        if (dialog != null) {
            dialog.dismiss();
        }
        Context context = (Context) j0Var.f29467a.get();
        if (context == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(AbstractC2081n.f29781d, (ViewGroup) null);
        p026bb.n.f(viewInflate, "inflate(...)");
        viewInflate.findViewById(AbstractC2079l.f29603m).setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j0.g(aVar, view);
            }
        });
        ((TextView) viewInflate.findViewById(AbstractC2079l.f29604n)).setText(str);
        Dialog dialog2 = new Dialog(context, AbstractC2083p.f29828a);
        dialog2.setContentView(viewInflate);
        dialog2.setCancelable(false);
        j0Var.f29468b = dialog2;
        Window window = dialog2.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            p026bb.n.f(attributes, "getAttributes(...)");
            attributes.dimAmount = 0.2f;
            window.setAttributes(attributes);
            window.addFlags(2);
            window.setGravity(48);
            window.setElevation(0.0f);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setBackgroundDrawableResource(AbstractC2078k.f29582a);
        }
        Dialog dialog3 = j0Var.f29468b;
        if (dialog3 != null) {
            dialog3.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(M5.e.a aVar, View view) {
        aVar.b();
    }

    @Override // M5.h
    public void f() {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.h0
            @Override // java.lang.Runnable
            public final void run() {
                j0.d(this.f29463q);
            }
        });
    }

    @Override // M5.h
    public void h(final String str, final M5.e.a aVar) {
        p026bb.n.g(str, "message");
        p026bb.n.g(aVar, "listener");
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.g0
            @Override // java.lang.Runnable
            public final void run() {
                j0.e(this.f29458q, str, aVar);
            }
        });
    }
}
