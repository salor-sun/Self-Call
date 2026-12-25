package com.facebook.react.uimanager;

import android.view.Choreographer;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactContext;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r implements Choreographer.FrameCallback {
    private final JSExceptionHandler exceptionHandler;

    protected r(JSExceptionHandler jSExceptionHandler) {
        p026bb.n.g(jSExceptionHandler, "exceptionHandler");
        this.exceptionHandler = jSExceptionHandler;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        try {
            doFrameGuarded(j10);
        } catch (RuntimeException e10) {
            this.exceptionHandler.handleException(e10);
        }
    }

    protected abstract void doFrameGuarded(long j10);

    /* JADX WARN: Illegal instructions before constructor call */
    protected r(ReactContext reactContext) {
        p026bb.n.g(reactContext, "reactContext");
        JSExceptionHandler exceptionHandler = reactContext.getExceptionHandler();
        p026bb.n.f(exceptionHandler, "getExceptionHandler(...)");
        this(exceptionHandler);
    }
}
