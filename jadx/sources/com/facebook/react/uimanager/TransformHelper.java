package com.facebook.react.uimanager;

import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJA\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010\u001c\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ:\u0010\u001f\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001eH\u0083 ¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"¨\u0006$"}, d2 = {"Lcom/facebook/react/uimanager/TransformHelper;", "", "<init>", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "transformMap", "", "key", "", "a", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)D", "Lcom/facebook/react/bridge/ReadableArray;", "transforms", "", "result", "", "viewWidth", "viewHeight", "transformOrigin", "", "allowPercentageResolution", "LMa/D;", "d", "(Lcom/facebook/react/bridge/ReadableArray;[DFFLcom/facebook/react/bridge/ReadableArray;Z)V", "stringValue", "dimension", "c", "(Ljava/lang/String;D)D", "b", "(FFLcom/facebook/react/bridge/ReadableArray;Z)[D", "Lcom/facebook/react/bridge/NativeArray;", "nativeProcessTransform", "(Lcom/facebook/react/bridge/NativeArray;[DFFLcom/facebook/react/bridge/NativeArray;)V", "Ljava/lang/ThreadLocal;", "Ljava/lang/ThreadLocal;", "helperMatrix", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class TransformHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TransformHelper f30130a = new TransformHelper();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final ThreadLocal helperMatrix = new b();

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30132a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f30132a = iArr;
        }
    }

    public static final class b extends ThreadLocal {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public double[] initialValue() {
            return new double[16];
        }
    }

    private TransformHelper() {
    }

    private final double a(ReadableMap transformMap, String key) {
        double d10;
        boolean z10 = true;
        if (transformMap.getType(key) == ReadableType.String) {
            String string = transformMap.getString(key);
            p026bb.n.d(string);
            if (p308vc.q.x(string, "rad", false, 2, null)) {
                string = p308vc.q.j1(string, 3);
            } else if (p308vc.q.x(string, "deg", false, 2, null)) {
                string = p308vc.q.j1(string, 3);
                z10 = false;
            }
            d10 = Double.parseDouble(string);
        } else {
            d10 = transformMap.getDouble(key);
        }
        return z10 ? d10 : C.l(d10);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0043  */
    private final double[] b(float viewWidth, float viewHeight, ReadableArray transformOrigin, boolean allowPercentageResolution) {
        if (transformOrigin == null || (viewHeight == 0.0f && viewWidth == 0.0f)) {
            return null;
        }
        double d10 = ((double) viewWidth) / 2.0d;
        double d11 = ((double) viewHeight) / 2.0d;
        double[] dArr = new double[3];
        boolean z10 = false;
        dArr[0] = d10;
        int i10 = 1;
        dArr[1] = d11;
        dArr[2] = 0.0d;
        int iMin = Math.min(transformOrigin.size(), 3);
        int i11 = 0;
        while (i11 < iMin) {
            int i12 = a.f30132a[transformOrigin.getType(i11).ordinal()];
            if (i12 == i10) {
                dArr[i11] = transformOrigin.getDouble(i11);
            } else if (i12 == 2 && allowPercentageResolution) {
                String string = transformOrigin.getString(i11);
                p026bb.n.d(string);
                if (p308vc.q.x(string, "%", z10, 2, null)) {
                    dArr[i11] = (((double) (i11 == 0 ? viewWidth : viewHeight)) * Double.parseDouble(p308vc.q.j1(string, i10))) / 100.0d;
                }
            }
            i11++;
            z10 = z10;
            i10 = i10;
        }
        boolean z11 = z10;
        int i13 = i10;
        double d12 = (-d10) + dArr[z11 ? 1 : 0];
        double d13 = (-d11) + dArr[i13];
        double d14 = dArr[2];
        double[] dArr2 = new double[3];
        dArr2[z11 ? 1 : 0] = d12;
        dArr2[i13] = d13;
        dArr2[2] = d14;
        return dArr2;
    }

    private final double c(String stringValue, double dimension) {
        try {
            return p308vc.q.x(stringValue, "%", false, 2, null) ? (Double.parseDouble(p308vc.q.j1(stringValue, 1)) * dimension) / 100.0d : Double.parseDouble(stringValue);
        } catch (NumberFormatException unused) {
            p146k4.a.I("ReactNative", "Invalid translate value: " + stringValue);
            return 0.0d;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x024a A[PHI: r6 r7
      0x024a: PHI (r6v24 int) = 
      (r6v4 int)
      (r6v5 int)
      (r6v6 int)
      (r6v7 int)
      (r6v8 int)
      (r6v9 int)
      (r6v10 int)
      (r6v11 int)
      (r6v12 int)
      (r6v13 int)
      (r6v25 int)
     binds: [B:107:0x0248, B:97:0x0218, B:91:0x01f9, B:87:0x01e1, B:83:0x01cb, B:79:0x01b5, B:75:0x019c, B:71:0x0184, B:67:0x016c, B:63:0x0156, B:29:0x00a5] A[DONT_GENERATE, DONT_INLINE]
      0x024a: PHI (r7v25 char) = 
      (r7v4 char)
      (r7v5 char)
      (r7v6 char)
      (r7v7 char)
      (r7v8 char)
      (r7v9 char)
      (r7v10 char)
      (r7v11 char)
      (r7v12 char)
      (r7v13 char)
      (r7v26 char)
     binds: [B:107:0x0248, B:97:0x0218, B:91:0x01f9, B:87:0x01e1, B:83:0x01cb, B:79:0x01b5, B:75:0x019c, B:71:0x0184, B:67:0x016c, B:63:0x0156, B:29:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a5  */
    /* JADX WARN: Instruction removed from duplicated block: B:108:0x024a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(ReadableArray transforms, double[] result, float viewWidth, float viewHeight, ReadableArray transformOrigin, boolean allowPercentageResolution) {
        int i10;
        char c10;
        double dC;
        double dC2;
        double dC3;
        double dC4;
        p026bb.n.g(transforms, "transforms");
        p026bb.n.g(result, "result");
        int i11 = 1;
        if (allowPercentageResolution && Q5.b.w() && (transforms instanceof NativeArray)) {
            if (transformOrigin == 0 ? true : transformOrigin instanceof NativeArray) {
                nativeProcessTransform((NativeArray) transforms, result, viewWidth, viewHeight, (NativeArray) transformOrigin);
                return;
            }
        }
        Object obj = helperMatrix.get();
        p026bb.n.d(obj);
        double[] dArr = (double[]) obj;
        C.r(result);
        double[] dArrB = f30130a.b(viewWidth, viewHeight, transformOrigin, allowPercentageResolution);
        if (dArrB != null) {
            C.r(dArr);
            C.j(dArr, dArrB[0], dArrB[1], dArrB[2]);
            C.p(result, result, dArr);
        }
        if (transforms.size() == 16 && transforms.getType(0) == ReadableType.Number) {
            C.r(dArr);
            int size = transforms.size();
            for (int i12 = 0; i12 < size; i12++) {
                dArr[i12] = transforms.getDouble(i12);
            }
            C.p(result, result, dArr);
        } else {
            int size2 = transforms.size();
            int i13 = 0;
            while (i13 < size2) {
                ReadableMap map = transforms.getMap(i13);
                p026bb.n.d(map);
                String strNextKey = map.keySetIterator().nextKey();
                C.r(dArr);
                int i14 = i13;
                switch (strNextKey.hashCode()) {
                    case -1721943862:
                        i10 = size2;
                        c10 = 16;
                        if (strNextKey.equals("translateX")) {
                            if (map.getType(strNextKey) == ReadableType.String && allowPercentageResolution) {
                                TransformHelper transformHelper = f30130a;
                                String string = map.getString(strNextKey);
                                p026bb.n.d(string);
                                dC = transformHelper.c(string, viewWidth);
                            } else {
                                dC = map.getDouble(strNextKey);
                            }
                            C.i(dArr, dC, 0.0d);
                        } else {
                            p146k4.a.I("ReactNative", "Unsupported transform type: " + strNextKey);
                        }
                        break;
                    case -1721943861:
                        i10 = size2;
                        c10 = 16;
                        if (strNextKey.equals("translateY")) {
                            if (map.getType(strNextKey) == ReadableType.String && allowPercentageResolution) {
                                TransformHelper transformHelper2 = f30130a;
                                String string2 = map.getString(strNextKey);
                                p026bb.n.d(string2);
                                dC2 = transformHelper2.c(string2, viewHeight);
                            } else {
                                dC2 = map.getDouble(strNextKey);
                            }
                            C.i(dArr, 0.0d, dC2);
                        } else {
                            p146k4.a.I("ReactNative", "Unsupported transform type: " + strNextKey);
                        }
                        break;
                    case -1081239615:
                        i10 = size2;
                        c10 = 16;
                        if (strNextKey.equals("matrix")) {
                            ReadableArray array = map.getArray(strNextKey);
                            p026bb.n.d(array);
                            for (int i15 = 0; i15 < 16; i15++) {
                                dArr[i15] = array.getDouble(i15);
                            }
                        } else {
                            p146k4.a.I("ReactNative", "Unsupported transform type: " + strNextKey);
                        }
                        break;
                    case -925180581:
                        i10 = size2;
                        c10 = 16;
                        if (strNextKey.equals("rotate")) {
                            C.d(dArr, f30130a.a(map, strNextKey));
                        } else {
                            p146k4.a.I("ReactNative", "Unsupported transform type: " + strNextKey);
                        }
                        break;
                    case -908189618:
                        i10 = size2;
                        c10 = 16;
                        if (strNextKey.equals("scaleX")) {
                            C.e(dArr, map.getDouble(strNextKey));
                        } else {
                            p146k4.a.I("ReactNative", "Unsupported transform type: " + strNextKey);
                        }
                        break;
                    case -908189617:
                        i10 = size2;
                        c10 = 16;
                        if (strNextKey.equals("scaleY")) {
                            C.f(dArr, map.getDouble(strNextKey));
                        } else {
                            p146k4.a.I("ReactNative", "Unsupported transform type: " + strNextKey);
                        }
                        break;
                    case 109250890:
                        i10 = size2;
                        c10 = 16;
                        if (strNextKey.equals("scale")) {
                            double d10 = map.getDouble(strNextKey);
                            C.e(dArr, d10);
                            C.f(dArr, d10);
                        } else {
                            p146k4.a.I("ReactNative", "Unsupported transform type: " + strNextKey);
                        }
                        break;
                    case 109493390:
                        i10 = size2;
                        c10 = 16;
                        if (strNextKey.equals("skewX")) {
                            C.g(dArr, f30130a.a(map, strNextKey));
                        } else {
                            p146k4.a.I("ReactNative", "Unsupported transform type: " + strNextKey);
                        }
                        break;
                    case 109493391:
                        i10 = size2;
                        c10 = 16;
                        if (strNextKey.equals("skewY")) {
                            C.h(dArr, f30130a.a(map, strNextKey));
                        } else {
                            p146k4.a.I("ReactNative", "Unsupported transform type: " + strNextKey);
                        }
                        break;
                    case 207960636:
                        i10 = size2;
                        c10 = 16;
                        if (strNextKey.equals("perspective")) {
                            C.a(dArr, map.getDouble(strNextKey));
                        } else {
                            p146k4.a.I("ReactNative", "Unsupported transform type: " + strNextKey);
                        }
                        break;
                    case 1052832078:
                        if (strNextKey.equals("translate")) {
                            ReadableArray array2 = map.getArray(strNextKey);
                            p026bb.n.d(array2);
                            ReadableType type = array2.getType(0);
                            ReadableType readableType = ReadableType.String;
                            if (type == readableType && allowPercentageResolution) {
                                TransformHelper transformHelper3 = f30130a;
                                String string3 = array2.getString(0);
                                p026bb.n.d(string3);
                                dC3 = transformHelper3.c(string3, viewWidth);
                            } else {
                                dC3 = array2.getDouble(0);
                            }
                            if (array2.getType(i11) == readableType && allowPercentageResolution) {
                                TransformHelper transformHelper4 = f30130a;
                                String string4 = array2.getString(i11);
                                p026bb.n.d(string4);
                                dC4 = transformHelper4.c(string4, viewHeight);
                            } else {
                                dC4 = array2.getDouble(i11);
                            }
                            dArr = dArr;
                            double d11 = dC4;
                            i10 = size2;
                            double d12 = dC3;
                            c10 = 16;
                            C.j(dArr, d12, d11, array2.size() > 2 ? array2.getDouble(2) : 0.0d);
                        } else {
                            i10 = size2;
                            c10 = 16;
                            p146k4.a.I("ReactNative", "Unsupported transform type: " + strNextKey);
                        }
                        break;
                    case 1384173149:
                        if (strNextKey.equals("rotateX")) {
                            C.b(dArr, f30130a.a(map, strNextKey));
                            i10 = size2;
                            c10 = 16;
                        }
                        i10 = size2;
                        c10 = 16;
                        p146k4.a.I("ReactNative", "Unsupported transform type: " + strNextKey);
                        break;
                    case 1384173150:
                        if (strNextKey.equals("rotateY")) {
                            C.c(dArr, f30130a.a(map, strNextKey));
                            i10 = size2;
                            c10 = 16;
                        }
                        i10 = size2;
                        c10 = 16;
                        p146k4.a.I("ReactNative", "Unsupported transform type: " + strNextKey);
                        break;
                    case 1384173151:
                        if (strNextKey.equals("rotateZ")) {
                            i10 = size2;
                            c10 = 16;
                            C.d(dArr, f30130a.a(map, strNextKey));
                        }
                        i10 = size2;
                        c10 = 16;
                        p146k4.a.I("ReactNative", "Unsupported transform type: " + strNextKey);
                        break;
                    default:
                        i10 = size2;
                        c10 = 16;
                        p146k4.a.I("ReactNative", "Unsupported transform type: " + strNextKey);
                        break;
                }
                C.p(result, result, dArr);
                i13 = i14 + 1;
                size2 = i10;
                i11 = 1;
            }
        }
        if (dArrB != null) {
            C.r(dArr);
            C.j(dArr, -dArrB[0], -dArrB[1], -dArrB[2]);
            C.p(result, result, dArr);
        }
    }

    private static final native void nativeProcessTransform(NativeArray transforms, double[] result, float viewWidth, float viewHeight, NativeArray transformOrigin);
}
