package p064e6;

import Ma.D;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.net.SocketTimeoutException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f34605a = new l();

    private l() {
    }

    public static final void a(ReactApplicationContext reactApplicationContext, int i10, WritableMap writableMap) {
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushInt(i10);
            writableArrayCreateArray.pushMap(writableMap);
            D d10 = D.f10906a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkData", writableArrayCreateArray);
        }
    }

    public static final void b(ReactApplicationContext reactApplicationContext, int i10, String str) {
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            n.f(writableArrayCreateArray, "createArray(...)");
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i10);
            readableArrayBuilder.add(str);
            D d10 = D.f10906a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkData", writableArrayCreateArray);
        }
    }

    public static final void c(ReactApplicationContext reactApplicationContext, int i10, long j10, long j11) {
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            n.f(writableArrayCreateArray, "createArray(...)");
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i10);
            readableArrayBuilder.add((int) j10);
            readableArrayBuilder.add((int) j11);
            D d10 = D.f10906a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkDataProgress", writableArrayCreateArray);
        }
    }

    public static final void d(ReactApplicationContext reactApplicationContext, int i10, long j10, long j11) {
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            n.f(writableArrayCreateArray, "createArray(...)");
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i10);
            readableArrayBuilder.add((int) j10);
            readableArrayBuilder.add((int) j11);
            D d10 = D.f10906a;
            reactApplicationContext.emitDeviceEvent("didSendNetworkData", writableArrayCreateArray);
        }
    }

    public static final void e(ReactApplicationContext reactApplicationContext, int i10, String str, long j10, long j11) {
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            n.f(writableArrayCreateArray, "createArray(...)");
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i10);
            readableArrayBuilder.add(str);
            readableArrayBuilder.add((int) j10);
            readableArrayBuilder.add((int) j11);
            D d10 = D.f10906a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkIncrementalData", writableArrayCreateArray);
        }
    }

    public static final void f(ReactApplicationContext reactApplicationContext, int i10, String str, Throwable th) {
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            n.f(writableArrayCreateArray, "createArray(...)");
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i10);
            readableArrayBuilder.add(str);
            if (n.c(th != null ? th.getClass() : null, SocketTimeoutException.class)) {
                readableArrayBuilder.add(true);
            }
            D d10 = D.f10906a;
            reactApplicationContext.emitDeviceEvent("didCompleteNetworkResponse", writableArrayCreateArray);
        }
    }

    public static final void g(ReactApplicationContext reactApplicationContext, int i10) {
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            n.f(writableArrayCreateArray, "createArray(...)");
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i10);
            readableArrayBuilder.addNull();
            D d10 = D.f10906a;
            reactApplicationContext.emitDeviceEvent("didCompleteNetworkResponse", writableArrayCreateArray);
        }
    }

    public static final void h(ReactApplicationContext reactApplicationContext, int i10, int i11, WritableMap writableMap, String str) {
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushInt(i10);
            writableArrayCreateArray.pushInt(i11);
            writableArrayCreateArray.pushMap(writableMap);
            writableArrayCreateArray.pushString(str);
            D d10 = D.f10906a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkResponse", writableArrayCreateArray);
        }
    }
}
