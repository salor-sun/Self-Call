package com.swmansion.gesturehandler.react;

import A8.AbstractC0627d;
import android.util.SparseArray;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements A8.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray f33368a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f33369b = new SparseArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f33370c = new SparseArray();

    private final synchronized void d(final AbstractC0627d abstractC0627d) {
        try {
            Integer num = (Integer) this.f33369b.get(abstractC0627d.T());
            if (num != null) {
                this.f33369b.remove(abstractC0627d.T());
                ArrayList arrayList = (ArrayList) this.f33370c.get(num.intValue());
                if (arrayList != null) {
                    synchronized (arrayList) {
                        arrayList.remove(abstractC0627d);
                    }
                    if (arrayList.size() == 0) {
                        this.f33370c.remove(num.intValue());
                    }
                }
            }
            if (abstractC0627d.W() != null) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.gesturehandler.react.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        i.e(abstractC0627d);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(AbstractC0627d abstractC0627d) {
        abstractC0627d.q();
    }

    private final synchronized void k(int i10, AbstractC0627d abstractC0627d) {
        try {
            if (this.f33369b.get(abstractC0627d.T()) != null) {
                throw new IllegalStateException(("Handler " + abstractC0627d + " already attached").toString());
            }
            this.f33369b.put(abstractC0627d.T(), Integer.valueOf(i10));
            Object obj = this.f33370c.get(i10);
            if (obj == null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(abstractC0627d);
                this.f33370c.put(i10, arrayList);
            } else {
                synchronized (obj) {
                    ((ArrayList) obj).add(abstractC0627d);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // A8.j
    public synchronized ArrayList a(View view) {
        p026bb.n.g(view, "view");
        return i(view.getId());
    }

    public final synchronized boolean c(int i10, int i11, int i12) {
        boolean z10;
        AbstractC0627d abstractC0627d = (AbstractC0627d) this.f33368a.get(i10);
        if (abstractC0627d != null) {
            d(abstractC0627d);
            abstractC0627d.u0(i12);
            k(i11, abstractC0627d);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10;
    }

    public final synchronized void f() {
        this.f33368a.clear();
        this.f33369b.clear();
        this.f33370c.clear();
    }

    public final synchronized void g(int i10) {
        AbstractC0627d abstractC0627d = (AbstractC0627d) this.f33368a.get(i10);
        if (abstractC0627d != null) {
            d(abstractC0627d);
            this.f33368a.remove(i10);
        }
    }

    public final synchronized AbstractC0627d h(int i10) {
        return (AbstractC0627d) this.f33368a.get(i10);
    }

    public final synchronized ArrayList i(int i10) {
        return (ArrayList) this.f33370c.get(i10);
    }

    public final synchronized void j(AbstractC0627d abstractC0627d) {
        p026bb.n.g(abstractC0627d, "handler");
        this.f33368a.put(abstractC0627d.T(), abstractC0627d);
    }
}
