package S9;

import android.os.Bundle;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.lang.ref.WeakReference;
import java.util.Map;
import p026bb.n;
import p039ca.M;

/* JADX INFO: loaded from: classes2.dex */
public class h implements b, p081f9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p081f9.a f16244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f16245b;

    private static final class a extends p218p6.d {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String f16246i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final WritableMap f16247j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final Short f16248k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, int i11, String str, WritableMap writableMap, Short sh) {
            super(i10, i11);
            n.g(str, "eventNameInternal");
            this.f16246i = str;
            this.f16247j = writableMap;
            this.f16248k = sh;
        }

        @Override // p218p6.d
        public String b() {
            return j.a(this.f16246i);
        }

        @Override // p218p6.d
        public boolean c() {
            return this.f16248k != null;
        }

        @Override // p218p6.d
        public short i() {
            Short sh = this.f16248k;
            if (sh != null) {
                return sh.shortValue();
            }
            return (short) 0;
        }

        @Override // p218p6.d
        protected WritableMap l() {
            WritableMap writableMap = this.f16247j;
            if (writableMap != null) {
                return writableMap;
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            n.f(writableMapCreateMap, "createMap(...)");
            return writableMapCreateMap;
        }
    }

    public h(p081f9.a aVar, WeakReference weakReference) {
        n.g(aVar, "legacyEventEmitter");
        n.g(weakReference, "reactContextHolder");
        this.f16244a = aVar;
        this.f16245b = weakReference;
    }

    private final DeviceEventManagerModule.RCTDeviceEventEmitter c() {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.f16245b.get();
        if (reactApplicationContext != null) {
            return (DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        }
        return null;
    }

    @Override // p081f9.a
    public void a(String str, Bundle bundle) {
        this.f16244a.a(str, bundle);
    }

    @Override // S9.b
    public void b(String str, Map map) {
        n.g(str, "eventName");
        DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitterC = c();
        if (rCTDeviceEventEmitterC != null) {
            rCTDeviceEventEmitterC.emit(str, M.d(M.f27847a, map, null, 2, null));
        }
    }

    @Override // S9.b
    public void f(View view, String str, WritableMap writableMap, Short sh) {
        n.g(view, "view");
        n.g(str, "eventName");
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.f16245b.get();
        if (reactApplicationContext == null) {
            return;
        }
        a aVar = new a(C2121q0.f(view), view.getId(), str, writableMap, sh);
        EventDispatcher eventDispatcherC = C2121q0.c(reactApplicationContext, view.getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.d(aVar);
        }
    }
}
