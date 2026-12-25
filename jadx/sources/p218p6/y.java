package p218p6;

import android.view.MotionEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import java.util.Iterator;
import p026bb.AbstractC1945c;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f41183a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f41184b = "target";

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41185a;

        static {
            int[] iArr = new int[x.values().length];
            try {
                iArr[x.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[x.MOVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[x.CANCEL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f41185a = iArr;
        }
    }

    private y() {
    }

    private final WritableMap[] a(v vVar) {
        MotionEvent motionEventA = vVar.A();
        WritableMap[] writableMapArr = new WritableMap[motionEventA.getPointerCount()];
        float x10 = motionEventA.getX() - vVar.C();
        float y10 = motionEventA.getY() - vVar.D();
        int pointerCount = motionEventA.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            n.f(writableMapCreateMap, "createMap(...)");
            J j10 = J.f29976a;
            writableMapCreateMap.putDouble("pageX", j10.e(motionEventA.getX(i10)));
            writableMapCreateMap.putDouble("pageY", j10.e(motionEventA.getY(i10)));
            float x11 = motionEventA.getX(i10) - x10;
            float y11 = motionEventA.getY(i10) - y10;
            writableMapCreateMap.putDouble("locationX", j10.e(x11));
            writableMapCreateMap.putDouble("locationY", j10.e(y11));
            writableMapCreateMap.putInt("targetSurface", vVar.m());
            writableMapCreateMap.putInt(f41184b, vVar.p());
            writableMapCreateMap.putDouble("timestamp", vVar.n());
            writableMapCreateMap.putDouble("identifier", motionEventA.getPointerId(i10));
            writableMapArr[i10] = writableMapCreateMap;
        }
        return writableMapArr;
    }

    private final WritableArray b(boolean z10, WritableMap[] writableMapArr) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        n.f(writableArrayCreateArray, "createArray(...)");
        for (WritableMap writableMapCopy : writableMapArr) {
            if (writableMapCopy != null) {
                if (z10) {
                    writableMapCopy = writableMapCopy.copy();
                }
                writableArrayCreateArray.pushMap(writableMapCopy);
            }
        }
        return writableArrayCreateArray;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a1 A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:3:0x002d, B:11:0x0051, B:31:0x0097, B:32:0x009b, B:34:0x00a1, B:36:0x00a9, B:38:0x00c4, B:14:0x0059, B:15:0x005e, B:16:0x005f, B:17:0x0062, B:19:0x0065, B:21:0x0069, B:23:0x006f, B:25:0x0076, B:26:0x0083, B:28:0x008b, B:30:0x0091), top: B:44:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9 A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:3:0x002d, B:11:0x0051, B:31:0x0097, B:32:0x009b, B:34:0x00a1, B:36:0x00a9, B:38:0x00c4, B:14:0x0059, B:15:0x005e, B:16:0x005f, B:17:0x0062, B:19:0x0065, B:21:0x0069, B:23:0x006f, B:25:0x0076, B:26:0x0083, B:28:0x008b, B:30:0x0091), top: B:44:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c3  */
    public static final void c(RCTModernEventEmitter rCTModernEventEmitter, v vVar) {
        WritableMap[] writableMapArr;
        WritableMap[] writableMapArr2;
        Iterator itA;
        WritableMap writableMap;
        WritableMap writableMap2;
        RCTModernEventEmitter rCTModernEventEmitter2 = rCTModernEventEmitter;
        n.g(rCTModernEventEmitter2, "eventEmitter");
        n.g(vVar, "event");
        E6.a.c(0L, "TouchesHelper.sentTouchEventModern(" + vVar.b() + ")");
        try {
            x xVarB = vVar.B();
            MotionEvent motionEventA = vVar.A();
            WritableMap[] writableMapArrA = f41183a.a(vVar);
            int i10 = a.f41185a[xVarB.ordinal()];
            if (i10 == 1) {
                WritableMap writableMap3 = writableMapArrA[motionEventA.getActionIndex()];
                writableMapArr = new WritableMap[]{writableMap3 != null ? writableMap3.copy() : null};
            } else {
                if (i10 != 2) {
                    if (i10 == 3) {
                        writableMapArr = new WritableMap[writableMapArrA.length];
                        for (int i11 = 0; i11 < writableMapArrA.length; i11++) {
                            WritableMap writableMap4 = writableMapArrA[i11];
                            writableMapArr[i11] = writableMap4 != null ? writableMap4.copy() : null;
                        }
                    } else {
                        if (i10 != 4) {
                            throw new Ma.n();
                        }
                        writableMapArr2 = new WritableMap[0];
                        writableMapArr = writableMapArrA;
                    }
                    itA = AbstractC1945c.a(writableMapArr);
                    while (itA.hasNext()) {
                        writableMap = (WritableMap) itA.next();
                        if (writableMap != null) {
                            WritableMap writableMapCopy = writableMap.copy();
                            y yVar = f41183a;
                            WritableArray writableArrayB = yVar.b(true, writableMapArr);
                            WritableArray writableArrayB2 = yVar.b(true, writableMapArr2);
                            writableMapCopy.putArray("changedTouches", writableArrayB);
                            writableMapCopy.putArray("touches", writableArrayB2);
                            writableMap2 = writableMapCopy;
                        } else {
                            writableMap2 = null;
                        }
                        rCTModernEventEmitter2.receiveEvent(vVar.m(), vVar.p(), vVar.b(), vVar.c(), 0, writableMap2, vVar.k());
                        rCTModernEventEmitter2 = rCTModernEventEmitter;
                    }
                    E6.a.i(0L);
                }
                int actionIndex = motionEventA.getActionIndex();
                WritableMap writableMap5 = writableMapArrA[actionIndex];
                writableMapArrA[actionIndex] = null;
                writableMapArr = new WritableMap[]{writableMap5};
            }
            writableMapArr2 = writableMapArrA;
            itA = AbstractC1945c.a(writableMapArr);
            while (itA.hasNext()) {
                writableMap = (WritableMap) itA.next();
                if (writableMap != null) {
                    WritableMap writableMapCopy2 = writableMap.copy();
                    y yVar2 = f41183a;
                    WritableArray writableArrayB3 = yVar2.b(true, writableMapArr);
                    WritableArray writableArrayB4 = yVar2.b(true, writableMapArr2);
                    writableMapCopy2.putArray("changedTouches", writableArrayB3);
                    writableMapCopy2.putArray("touches", writableArrayB4);
                    writableMap2 = writableMapCopy2;
                } else {
                    writableMap2 = null;
                }
                rCTModernEventEmitter2.receiveEvent(vVar.m(), vVar.p(), vVar.b(), vVar.c(), 0, writableMap2, vVar.k());
                rCTModernEventEmitter2 = rCTModernEventEmitter;
            }
            E6.a.i(0L);
        } catch (Throwable th) {
            E6.a.i(0L);
            throw th;
        }
    }

    public static final void d(RCTEventEmitter rCTEventEmitter, v vVar) {
        n.g(rCTEventEmitter, "rctEventEmitter");
        n.g(vVar, "touchEvent");
        x xVarB = vVar.B();
        y yVar = f41183a;
        WritableArray writableArrayB = yVar.b(false, yVar.a(vVar));
        MotionEvent motionEventA = vVar.A();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        n.f(writableArrayCreateArray, "createArray(...)");
        if (xVarB == x.MOVE || xVarB == x.CANCEL) {
            int pointerCount = motionEventA.getPointerCount();
            for (int i10 = 0; i10 < pointerCount; i10++) {
                writableArrayCreateArray.pushInt(i10);
            }
        } else {
            if (xVarB != x.START && xVarB != x.END) {
                throw new RuntimeException("Unknown touch type: " + xVarB);
            }
            writableArrayCreateArray.pushInt(motionEventA.getActionIndex());
        }
        rCTEventEmitter.receiveTouches(x.f41175r.a(xVarB), writableArrayB, writableArrayCreateArray);
    }
}
