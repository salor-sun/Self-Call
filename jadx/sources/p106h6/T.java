package p106h6;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.devsupport.l0;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.runtime.ReactHostImpl;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class T implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactHostImpl f37219a;

    public T(ReactHostImpl reactHostImpl) {
        n.g(reactHostImpl, "delegate");
        this.f37219a = reactHostImpl;
    }

    @Override // com.facebook.react.devsupport.l0
    public Activity a() {
        return this.f37219a.B0();
    }

    @Override // com.facebook.react.devsupport.l0
    public View b(String str) {
        n.g(str, "appKey");
        Activity activityA = a();
        if (activityA == null || this.f37219a.m1(str)) {
            return null;
        }
        a0 a0VarD = a0.f37231e.d(activityA, str, new Bundle());
        a0VarD.c(this.f37219a);
        a0VarD.start();
        return a0VarD.a();
    }

    @Override // com.facebook.react.devsupport.l0
    public JavaScriptExecutorFactory c() {
        throw new IllegalStateException("Not implemented for bridgeless mode");
    }

    @Override // com.facebook.react.devsupport.l0
    public void d(String str) {
        n.g(str, "reason");
        this.f37219a.d(str);
    }

    @Override // com.facebook.react.devsupport.l0
    public void e(View view) {
        n.g(view, "rootView");
    }

    @Override // com.facebook.react.devsupport.l0
    public void g() {
        DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter;
        ReactContext reactContextI = this.f37219a.i();
        if (reactContextI == null || (rCTDeviceEventEmitter = (DeviceEventManagerModule.RCTDeviceEventEmitter) reactContextI.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)) == null) {
            return;
        }
        rCTDeviceEventEmitter.emit("toggleElementInspector", null);
    }
}
