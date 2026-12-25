package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
class f implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, j.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private e f20595q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private androidx.appcompat.app.b f20596r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    c f20597s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private j.a f20598t;

    public f(e eVar) {
        this.f20595q = eVar;
    }

    public void a() {
        androidx.appcompat.app.b bVar = this.f20596r;
        if (bVar != null) {
            bVar.dismiss();
        }
    }

    public void b(IBinder iBinder) {
        e eVar = this.f20595q;
        androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(eVar.w());
        c cVar = new c(aVar.getContext(), p099h.g.f36251j);
        this.f20597s = cVar;
        cVar.e(this);
        this.f20595q.b(this.f20597s);
        aVar.a(this.f20597s.a(), this);
        View viewA = eVar.A();
        if (viewA != null) {
            aVar.b(viewA);
        } else {
            aVar.c(eVar.y()).setTitle(eVar.z());
        }
        aVar.h(this);
        androidx.appcompat.app.b bVarCreate = aVar.create();
        this.f20596r = bVarCreate;
        bVarCreate.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f20596r.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f20596r.show();
    }

    @Override // androidx.appcompat.view.menu.j.a
    public void c(e eVar, boolean z10) {
        if (z10 || eVar == this.f20595q) {
            a();
        }
        j.a aVar = this.f20598t;
        if (aVar != null) {
            aVar.c(eVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public boolean d(e eVar) {
        j.a aVar = this.f20598t;
        if (aVar != null) {
            return aVar.d(eVar);
        }
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f20595q.O((g) this.f20597s.a().getItem(i10), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f20597s.c(this.f20595q, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f20596r.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f20596r.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f20595q.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f20595q.performShortcut(i10, keyEvent, 0);
    }
}
