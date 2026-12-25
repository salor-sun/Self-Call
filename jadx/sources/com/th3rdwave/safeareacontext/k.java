package com.th3rdwave.safeareacontext;

import Ma.D;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.InterfaceC2111l0;
import com.facebook.react.uimanager.UIManagerModule;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import p026bb.z;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends com.facebook.react.views.view.g implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private o f33870L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private a f33871M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private m f33872N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private View f33873O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private InterfaceC2111l0 f33874P;

    public k(Context context) {
        super(context);
        this.f33870L = o.PADDING;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View N() {
        for (ViewParent parent = getParent(); parent != 0; parent = parent.getParent()) {
            if (parent instanceof f) {
                return (View) parent;
            }
        }
        return this;
    }

    private final boolean O() {
        a aVarE;
        View view = this.f33873O;
        if (view == null || (aVarE = h.e(view)) == null || p026bb.n.c(this.f33871M, aVarE)) {
            return false;
        }
        this.f33871M = aVarE;
        P();
        return true;
    }

    private final void P() {
        a aVar = this.f33871M;
        if (aVar != null) {
            m mVar = this.f33872N;
            if (mVar == null) {
                l lVar = l.ADDITIVE;
                mVar = new m(lVar, lVar, lVar, lVar);
            }
            InterfaceC2111l0 stateWrapper = getStateWrapper();
            if (stateWrapper != null) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                p026bb.n.f(writableMapCreateMap, "createMap(...)");
                writableMapCreateMap.putMap("insets", q.b(aVar));
                stateWrapper.updateState(writableMapCreateMap);
                return;
            }
            n nVar = new n(aVar, this.f33870L, mVar);
            ReactContext reactContextA = r.a(this);
            final UIManagerModule uIManagerModule = (UIManagerModule) reactContextA.getNativeModule(UIManagerModule.class);
            if (uIManagerModule != null) {
                uIManagerModule.setViewLocalData(getId(), nVar);
                reactContextA.runOnNativeModulesQueueThread(new Runnable() { // from class: com.th3rdwave.safeareacontext.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        k.Q(uIManagerModule);
                    }
                });
                R();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(UIManagerModule uIManagerModule) {
        uIManagerModule.getUIImplementation().m(-1);
    }

    private final void R() {
        final z zVar = new z();
        final ReentrantLock reentrantLock = new ReentrantLock();
        final Condition conditionNewCondition = reentrantLock.newCondition();
        long jNanoTime = System.nanoTime();
        r.a(this).runOnNativeModulesQueueThread(new Runnable() { // from class: com.th3rdwave.safeareacontext.j
            @Override // java.lang.Runnable
            public final void run() {
                k.S(reentrantLock, zVar, conditionNewCondition);
            }
        });
        reentrantLock.lock();
        long jNanoTime2 = 0;
        while (!zVar.f27359q && jNanoTime2 < 500000000) {
            try {
                try {
                    conditionNewCondition.awaitNanos(500000000L);
                } catch (InterruptedException unused) {
                    zVar.f27359q = true;
                }
                jNanoTime2 += System.nanoTime() - jNanoTime;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        D d10 = D.f10906a;
        reentrantLock.unlock();
        if (jNanoTime2 >= 500000000) {
            Log.w("SafeAreaView", "Timed out waiting for layout.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(ReentrantLock reentrantLock, z zVar, Condition condition) {
        reentrantLock.lock();
        try {
            if (!zVar.f27359q) {
                zVar.f27359q = true;
                condition.signal();
            }
            D d10 = D.f10906a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final InterfaceC2111l0 getStateWrapper() {
        return this.f33874P;
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onAttachedToWindow();
        View viewN = N();
        this.f33873O = viewN;
        if (viewN != null && (viewTreeObserver = viewN.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnPreDrawListener(this);
        }
        O();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        View view = this.f33873O;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        this.f33873O = null;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        boolean zO = O();
        if (zO) {
            requestLayout();
        }
        return !zO;
    }

    public final void setEdges(m mVar) {
        p026bb.n.g(mVar, "edges");
        this.f33872N = mVar;
        P();
    }

    public final void setMode(o oVar) {
        p026bb.n.g(oVar, "mode");
        this.f33870L = oVar;
        P();
    }

    public final void setStateWrapper(InterfaceC2111l0 interfaceC2111l0) {
        this.f33874P = interfaceC2111l0;
    }
}
