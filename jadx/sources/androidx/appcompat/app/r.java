package androidx.appcompat.app;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC1771t;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends p028c.r implements d {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private f f20350t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AbstractC1771t.a f20351u;

    public r(Context context, int i10) {
        super(context, f(context, i10));
        this.f20351u = new AbstractC1771t.a() { // from class: androidx.appcompat.app.q
            @Override // androidx.core.view.AbstractC1771t.a
            public final boolean k(KeyEvent keyEvent) {
                return this.f20349q.g(keyEvent);
            }
        };
        f fVarE = e();
        fVarE.O(f(context, i10));
        fVarE.y(null);
    }

    private static int f(Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(p099h.a.f36129x, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // p028c.r, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        e().e(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        e().z();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return AbstractC1771t.e(this.f20351u, getWindow().getDecorView(), this, keyEvent);
    }

    public f e() {
        if (this.f20350t == null) {
            this.f20350t = f.k(this, this);
        }
        return this.f20350t;
    }

    @Override // android.app.Dialog
    public View findViewById(int i10) {
        return e().l(i10);
    }

    boolean g(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean h(int i10) {
        return e().H(i10);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        e().v();
    }

    @Override // p028c.r, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        e().u();
        super.onCreate(bundle);
        e().y(bundle);
    }

    @Override // p028c.r, android.app.Dialog
    protected void onStop() {
        super.onStop();
        e().E();
    }

    @Override // androidx.appcompat.app.d
    public void p(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.d
    public void q(androidx.appcompat.view.b bVar) {
    }

    @Override // p028c.r, android.app.Dialog
    public void setContentView(int i10) {
        c();
        e().I(i10);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        e().P(charSequence);
    }

    @Override // androidx.appcompat.app.d
    public androidx.appcompat.view.b v(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    @Override // p028c.r, android.app.Dialog
    public void setContentView(View view) {
        c();
        e().J(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i10) {
        super.setTitle(i10);
        e().P(getContext().getString(i10));
    }

    @Override // p028c.r, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        e().K(view, layoutParams);
    }
}
