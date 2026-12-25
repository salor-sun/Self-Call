package com.facebook.react.uimanager;

import android.view.MotionEvent;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: renamed from: com.facebook.react.uimanager.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2127w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f30335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f30337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f30338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f30339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p218p6.w f30340f;

    public C2127w(ViewGroup viewGroup) {
        p026bb.n.g(viewGroup, "viewGroup");
        this.f30335a = viewGroup;
        this.f30336b = -1;
        this.f30337c = new float[2];
        this.f30339e = Long.MIN_VALUE;
        this.f30340f = new p218p6.w();
    }

    private final void a(MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (this.f30336b == -1) {
            p146k4.a.I("ReactNative", "Can't cancel already finished gesture. Is a child View trying to start a gesture from an UP/CANCEL event?");
            return;
        }
        A5.a.b(!this.f30338d, "Expected to not have already sent a cancel for this gesture");
        EventDispatcher eventDispatcher2 = (EventDispatcher) A5.a.c(eventDispatcher);
        p6.v.a aVar = p218p6.v.f41165n;
        int iF = C2121q0.f(this.f30335a);
        int i10 = this.f30336b;
        p218p6.x xVar = p218p6.x.CANCEL;
        long j10 = this.f30339e;
        float[] fArr = this.f30337c;
        eventDispatcher2.d(aVar.a(iF, i10, xVar, motionEvent, j10, fArr[0], fArr[1], this.f30340f));
    }

    private final int b(MotionEvent motionEvent) {
        return C2115n0.c(motionEvent.getX(), motionEvent.getY(), this.f30335a, this.f30337c, null);
    }

    private final void d(int i10, int i11, ReactContext reactContext) {
        UIManager uIManagerG;
        if (reactContext == null || (uIManagerG = C2121q0.g(reactContext, 2)) == null) {
            return;
        }
        uIManagerG.markActiveTouchForTag(i10, i11);
    }

    private final void g(int i10, int i11, ReactContext reactContext) {
        UIManager uIManagerG;
        if (reactContext == null || (uIManagerG = C2121q0.g(reactContext, 2)) == null) {
            return;
        }
        uIManagerG.sweepActiveTouchForTag(i10, i11);
    }

    public final void c(MotionEvent motionEvent, EventDispatcher eventDispatcher, ReactContext reactContext) {
        p026bb.n.g(motionEvent, "ev");
        p026bb.n.g(eventDispatcher, "eventDispatcher");
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            if (this.f30336b != -1) {
                p146k4.a.m("ReactNative", "Got DOWN touch before receiving UP or CANCEL from last gesture");
            }
            this.f30338d = false;
            this.f30339e = motionEvent.getEventTime();
            this.f30336b = b(motionEvent);
            d(C2121q0.f(this.f30335a), this.f30336b, reactContext);
            p6.v.a aVar = p218p6.v.f41165n;
            int iF = C2121q0.f(this.f30335a);
            int i10 = this.f30336b;
            p218p6.x xVar = p218p6.x.START;
            long j10 = this.f30339e;
            float[] fArr = this.f30337c;
            eventDispatcher.d(aVar.a(iF, i10, xVar, motionEvent, j10, fArr[0], fArr[1], this.f30340f));
            return;
        }
        if (this.f30338d) {
            return;
        }
        int i11 = this.f30336b;
        if (i11 == -1) {
            p146k4.a.m("ReactNative", "Unexpected state: received touch event but didn't get starting ACTION_DOWN for this gesture before");
            return;
        }
        if (action == 1) {
            b(motionEvent);
            int iF2 = C2121q0.f(this.f30335a);
            p6.v.a aVar2 = p218p6.v.f41165n;
            int i12 = this.f30336b;
            p218p6.x xVar2 = p218p6.x.END;
            long j11 = this.f30339e;
            float[] fArr2 = this.f30337c;
            eventDispatcher.d(aVar2.a(iF2, i12, xVar2, motionEvent, j11, fArr2[0], fArr2[1], this.f30340f));
            g(iF2, this.f30336b, reactContext);
            this.f30336b = -1;
            this.f30339e = Long.MIN_VALUE;
            return;
        }
        if (action == 2) {
            b(motionEvent);
            p6.v.a aVar3 = p218p6.v.f41165n;
            int iF3 = C2121q0.f(this.f30335a);
            int i13 = this.f30336b;
            p218p6.x xVar3 = p218p6.x.MOVE;
            long j12 = this.f30339e;
            float[] fArr3 = this.f30337c;
            eventDispatcher.d(aVar3.a(iF3, i13, xVar3, motionEvent, j12, fArr3[0], fArr3[1], this.f30340f));
            return;
        }
        if (action == 5) {
            p6.v.a aVar4 = p218p6.v.f41165n;
            int iF4 = C2121q0.f(this.f30335a);
            int i14 = this.f30336b;
            p218p6.x xVar4 = p218p6.x.START;
            long j13 = this.f30339e;
            float[] fArr4 = this.f30337c;
            eventDispatcher.d(aVar4.a(iF4, i14, xVar4, motionEvent, j13, fArr4[0], fArr4[1], this.f30340f));
            return;
        }
        if (action == 6) {
            p6.v.a aVar5 = p218p6.v.f41165n;
            int iF5 = C2121q0.f(this.f30335a);
            int i15 = this.f30336b;
            p218p6.x xVar5 = p218p6.x.END;
            long j14 = this.f30339e;
            float[] fArr5 = this.f30337c;
            eventDispatcher.d(aVar5.a(iF5, i15, xVar5, motionEvent, j14, fArr5[0], fArr5[1], this.f30340f));
            return;
        }
        if (action == 3) {
            if (this.f30340f.c(motionEvent.getDownTime())) {
                a(motionEvent, eventDispatcher);
            } else {
                p146k4.a.m("ReactNative", "Received an ACTION_CANCEL touch event for which we have no corresponding ACTION_DOWN");
            }
            g(C2121q0.f(this.f30335a), this.f30336b, reactContext);
            this.f30336b = -1;
            this.f30339e = Long.MIN_VALUE;
            return;
        }
        p146k4.a.I("ReactNative", "Warning : touch event was ignored. Action=" + action + " Target=" + i11);
    }

    public final void e(MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        p026bb.n.g(motionEvent, "androidEvent");
        p026bb.n.g(eventDispatcher, "eventDispatcher");
        this.f30338d = false;
    }

    public final void f(MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        p026bb.n.g(motionEvent, "androidEvent");
        p026bb.n.g(eventDispatcher, "eventDispatcher");
        if (this.f30338d) {
            return;
        }
        a(motionEvent, eventDispatcher);
        this.f30338d = true;
        this.f30336b = -1;
    }
}
