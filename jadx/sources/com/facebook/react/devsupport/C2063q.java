package com.facebook.react.devsupport;

import android.app.Activity;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.facebook.react.AbstractC2081n;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.devsupport.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2063q implements M5.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f29502d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f29503e = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0 f29504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f29505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PopupWindow f29506c;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.q$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2063q(l0 l0Var) {
        p026bb.n.g(l0Var, "reactInstanceDevHelper");
        this.f29504a = l0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(C2063q c2063q) {
        c2063q.h();
    }

    private final void h() {
        PopupWindow popupWindow = this.f29506c;
        if (popupWindow != null && popupWindow.isShowing()) {
            popupWindow.dismiss();
            this.f29506c = null;
            this.f29505b = null;
        }
    }

    private final void i(String str) {
        PopupWindow popupWindow = this.f29506c;
        if (popupWindow == null || !popupWindow.isShowing()) {
            Activity activityA = this.f29504a.a();
            if (activityA == null) {
                p146k4.a.m("ReactNative", "Unable to display loading message because react activity isn't available");
                return;
            }
            try {
                Rect rect = new Rect();
                activityA.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                int i10 = rect.top;
                Object systemService = activityA.getSystemService("layout_inflater");
                p026bb.n.e(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                View viewInflate = ((LayoutInflater) systemService).inflate(AbstractC2081n.f29779b, (ViewGroup) null);
                p026bb.n.e(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) viewInflate;
                textView.setText(str);
                PopupWindow popupWindow2 = new PopupWindow(textView, -1, -2);
                popupWindow2.setTouchable(false);
                popupWindow2.showAtLocation(activityA.getWindow().getDecorView(), 0, 0, i10);
                this.f29505b = textView;
                this.f29506c = popupWindow2;
            } catch (WindowManager.BadTokenException unused) {
                p146k4.a.m("ReactNative", "Unable to display loading message because react activity isn't active, message: " + str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(C2063q c2063q, String str) {
        c2063q.i(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(Integer num, Integer num2, C2063q c2063q, String str) {
        String str2;
        if (num == null || num2 == null || num2.intValue() <= 0) {
            str2 = "";
        } else {
            p026bb.I i10 = p026bb.I.f27321a;
            str2 = String.format(Locale.getDefault(), " %.1f%%", Arrays.copyOf(new Object[]{Float.valueOf((num.intValue() / num2.intValue()) * 100)}, 1));
            p026bb.n.f(str2, "format(...)");
        }
        TextView textView = c2063q.f29505b;
        if (textView != null) {
            if (str == null) {
                str = "Loading";
            }
            textView.setText(str + str2 + "…");
        }
    }

    @Override // M5.c
    public void a(final String str) {
        p026bb.n.g(str, "message");
        if (f29503e) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.p
                @Override // java.lang.Runnable
                public final void run() {
                    C2063q.j(this.f29487q, str);
                }
            });
        }
    }

    @Override // M5.c
    public void b(final String str, final Integer num, final Integer num2) {
        if (f29503e) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.n
                @Override // java.lang.Runnable
                public final void run() {
                    C2063q.k(num, num2, this, str);
                }
            });
        }
    }

    @Override // M5.c
    public void c() {
        if (f29503e) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.o
                @Override // java.lang.Runnable
                public final void run() {
                    C2063q.g(this.f29485q);
                }
            });
        }
    }
}
