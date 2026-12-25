package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;

/* JADX INFO: loaded from: classes.dex */
public class b extends r implements DialogInterface {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final AlertController f20226v;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AlertController.b f20227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f20228b;

        public a(Context context) {
            this(context, b.k(context, 0));
        }

        public a a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f20227a;
            bVar.f20208w = listAdapter;
            bVar.f20209x = onClickListener;
            return this;
        }

        public a b(View view) {
            this.f20227a.f20192g = view;
            return this;
        }

        public a c(Drawable drawable) {
            this.f20227a.f20189d = drawable;
            return this;
        }

        public b create() {
            b bVar = new b(this.f20227a.f20186a, this.f20228b);
            this.f20227a.a(bVar.f20226v);
            bVar.setCancelable(this.f20227a.f20203r);
            if (this.f20227a.f20203r) {
                bVar.setCanceledOnTouchOutside(true);
            }
            bVar.setOnCancelListener(this.f20227a.f20204s);
            bVar.setOnDismissListener(this.f20227a.f20205t);
            DialogInterface.OnKeyListener onKeyListener = this.f20227a.f20206u;
            if (onKeyListener != null) {
                bVar.setOnKeyListener(onKeyListener);
            }
            return bVar;
        }

        public a d(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f20227a;
            bVar.f20207v = charSequenceArr;
            bVar.f20209x = onClickListener;
            return this;
        }

        public a e(CharSequence charSequence) {
            this.f20227a.f20193h = charSequence;
            return this;
        }

        public a f(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f20227a;
            bVar.f20197l = charSequence;
            bVar.f20199n = onClickListener;
            return this;
        }

        public a g(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f20227a;
            bVar.f20200o = charSequence;
            bVar.f20202q = onClickListener;
            return this;
        }

        public Context getContext() {
            return this.f20227a.f20186a;
        }

        public a h(DialogInterface.OnKeyListener onKeyListener) {
            this.f20227a.f20206u = onKeyListener;
            return this;
        }

        public a i(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f20227a;
            bVar.f20194i = charSequence;
            bVar.f20196k = onClickListener;
            return this;
        }

        public a j(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f20227a;
            bVar.f20208w = listAdapter;
            bVar.f20209x = onClickListener;
            bVar.f20179I = i10;
            bVar.f20178H = true;
            return this;
        }

        public a setNegativeButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f20227a;
            bVar.f20197l = bVar.f20186a.getText(i10);
            this.f20227a.f20199n = onClickListener;
            return this;
        }

        public a setPositiveButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f20227a;
            bVar.f20194i = bVar.f20186a.getText(i10);
            this.f20227a.f20196k = onClickListener;
            return this;
        }

        public a setTitle(CharSequence charSequence) {
            this.f20227a.f20191f = charSequence;
            return this;
        }

        public a setView(View view) {
            AlertController.b bVar = this.f20227a;
            bVar.f20211z = view;
            bVar.f20210y = 0;
            bVar.f20175E = false;
            return this;
        }

        public a(Context context, int i10) {
            this.f20227a = new AlertController.b(new ContextThemeWrapper(context, b.k(context, i10)));
            this.f20228b = i10;
        }
    }

    protected b(Context context, int i10) {
        super(context, k(context, i10));
        this.f20226v = new AlertController(getContext(), this, getWindow());
    }

    static int k(Context context, int i10) {
        if (((i10 >>> 24) & 255) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(p099h.a.f36117l, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView i() {
        return this.f20226v.d();
    }

    @Override // androidx.appcompat.app.r, p028c.r, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f20226v.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f20226v.f(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f20226v.g(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.appcompat.app.r, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f20226v.p(charSequence);
    }
}
