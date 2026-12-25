package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.core.view.AbstractC1769s;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f20633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f20634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f20635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f20636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f20637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f20638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f20639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j.a f20640i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private h f20641j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f20642k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f20643l;

    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            i.this.e();
        }
    }

    public i(Context context, e eVar, View view, boolean z10, int i10) {
        this(context, eVar, view, z10, i10, 0);
    }

    private h a() {
        Display defaultDisplay = ((WindowManager) this.f20632a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        h bVar = Math.min(point.x, point.y) >= this.f20632a.getResources().getDimensionPixelSize(p099h.d.f36141a) ? new b(this.f20632a, this.f20637f, this.f20635d, this.f20636e, this.f20634c) : new l(this.f20632a, this.f20633b, this.f20637f, this.f20635d, this.f20636e, this.f20634c);
        bVar.m(this.f20633b);
        bVar.w(this.f20643l);
        bVar.r(this.f20637f);
        bVar.e(this.f20640i);
        bVar.t(this.f20639h);
        bVar.u(this.f20638g);
        return bVar;
    }

    private void l(int i10, int i11, boolean z10, boolean z11) {
        h hVarC = c();
        hVarC.x(z11);
        if (z10) {
            if ((AbstractC1769s.b(this.f20638g, this.f20637f.getLayoutDirection()) & 7) == 5) {
                i10 -= this.f20637f.getWidth();
            }
            hVarC.v(i10);
            hVarC.y(i11);
            int i12 = (int) ((this.f20632a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            hVarC.s(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        hVarC.b();
    }

    public void b() {
        if (d()) {
            this.f20641j.dismiss();
        }
    }

    public h c() {
        if (this.f20641j == null) {
            this.f20641j = a();
        }
        return this.f20641j;
    }

    public boolean d() {
        h hVar = this.f20641j;
        return hVar != null && hVar.a();
    }

    protected void e() {
        this.f20641j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f20642k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f20637f = view;
    }

    public void g(boolean z10) {
        this.f20639h = z10;
        h hVar = this.f20641j;
        if (hVar != null) {
            hVar.t(z10);
        }
    }

    public void h(int i10) {
        this.f20638g = i10;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f20642k = onDismissListener;
    }

    public void j(j.a aVar) {
        this.f20640i = aVar;
        h hVar = this.f20641j;
        if (hVar != null) {
            hVar.e(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f20637f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i10, int i11) {
        if (d()) {
            return true;
        }
        if (this.f20637f == null) {
            return false;
        }
        l(i10, i11, true, true);
        return true;
    }

    public i(Context context, e eVar, View view, boolean z10, int i10, int i11) {
        this.f20638g = 8388611;
        this.f20643l = new a();
        this.f20632a = context;
        this.f20633b = eVar;
        this.f20637f = view;
        this.f20634c = z10;
        this.f20635d = i10;
        this.f20636e = i11;
    }
}
