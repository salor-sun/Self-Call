package T8;

import android.os.Bundle;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.Collections;
import java.util.List;
import p067e9.d;

/* JADX INFO: loaded from: classes2.dex */
public class a implements p081f9.a, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ReactContext f16829a;

    public a(ReactContext reactContext) {
        this.f16829a = reactContext;
    }

    @Override // p081f9.a
    public void a(String str, Bundle bundle) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.f16829a.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, Arguments.fromBundle(bundle));
    }

    @Override // p067e9.d
    public List e() {
        return Collections.singletonList(p081f9.a.class);
    }
}
