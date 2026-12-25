package com.swmansion.gesturehandler.react;

import A8.AbstractC0627d;
import A8.r;
import android.view.MotionEvent;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactApplicationContext f33358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p360z8.h f33359b;

    public d(ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(reactApplicationContext, "reactApplicationContext");
        this.f33358a = reactApplicationContext;
        this.f33359b = new p360z8.h();
    }

    private final void d(AbstractC0627d abstractC0627d) {
        AbstractC0627d.c cVarA;
        if (abstractC0627d.T() < 0 || abstractC0627d.S() != 4 || (cVarA = e.f33360a.a(abstractC0627d)) == null) {
            return;
        }
        int iF = abstractC0627d.F();
        if (iF == 1) {
            i(c.a.c(c.f33353l, abstractC0627d, cVarA.c(abstractC0627d), false, 4, null));
            return;
        }
        if (iF == 2) {
            h(c.f33353l.b(abstractC0627d, cVarA.c(abstractC0627d), true));
        } else if (iF == 3) {
            g("onGestureHandlerEvent", c.f33353l.a(cVarA.c(abstractC0627d)));
        } else {
            if (iF != 4) {
                return;
            }
            g("onGestureHandlerEvent", c.f33353l.a(cVarA.c(abstractC0627d)));
        }
    }

    private final void e(AbstractC0627d abstractC0627d, int i10, int i11) {
        AbstractC0627d.c cVarA;
        if (abstractC0627d.T() >= 0 && (cVarA = e.f33360a.a(abstractC0627d)) != null) {
            int iF = abstractC0627d.F();
            if (iF == 1) {
                i(m.f33383l.b(abstractC0627d, i10, i11, cVarA.c(abstractC0627d)));
                return;
            }
            if (iF == 2 || iF == 3) {
                g("onGestureHandlerStateChange", m.f33383l.a(cVarA.c(abstractC0627d), i10, i11));
            } else {
                if (iF != 4) {
                    return;
                }
                g("onGestureHandlerStateChange", m.f33383l.a(cVarA.c(abstractC0627d), i10, i11));
            }
        }
    }

    private final void f(AbstractC0627d abstractC0627d) {
        if (abstractC0627d.T() < 0) {
            return;
        }
        if (abstractC0627d.S() == 2 || abstractC0627d.S() == 4 || abstractC0627d.S() == 0 || abstractC0627d.W() != null) {
            int iF = abstractC0627d.F();
            if (iF == 1) {
                i(n.f33388k.b(abstractC0627d));
            } else {
                if (iF != 4) {
                    return;
                }
                g("onGestureHandlerEvent", n.f33388k.a(abstractC0627d));
            }
        }
    }

    private final void g(String str, WritableMap writableMap) {
        a.a(this.f33358a).emit(str, writableMap);
    }

    private final void h(c cVar) {
        p360z8.g.a(this.f33358a, cVar);
    }

    private final void i(p218p6.d dVar) {
        this.f33359b.a(dVar, this.f33358a);
    }

    @Override // A8.r
    public void a(AbstractC0627d abstractC0627d, MotionEvent motionEvent) {
        p026bb.n.g(abstractC0627d, "handler");
        p026bb.n.g(motionEvent, "event");
        d(abstractC0627d);
    }

    @Override // A8.r
    public void b(AbstractC0627d abstractC0627d) {
        p026bb.n.g(abstractC0627d, "handler");
        f(abstractC0627d);
    }

    @Override // A8.r
    public void c(AbstractC0627d abstractC0627d, int i10, int i11) {
        p026bb.n.g(abstractC0627d, "handler");
        e(abstractC0627d, i10, i11);
    }
}
