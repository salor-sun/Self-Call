package p039ca;

import L9.c;
import T9.u;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.jni.ExpectedType;
import p026bb.E;
import p026bb.n;

/* JADX INFO: renamed from: ca.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1968c extends AbstractC1988x {

    /* JADX INFO: renamed from: ca.c$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27872a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Boolean.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.Number.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ReadableType.Map.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ReadableType.Array.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ReadableType.Null.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f27872a = iArr;
        }
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return new ExpectedType(V9.a.f17985M);
    }

    @Override // p039ca.AbstractC1988x
    public Object e(Object obj, c cVar, boolean z10) {
        n.g(obj, "value");
        return obj;
    }

    @Override // p039ca.AbstractC1988x
    public Object f(Dynamic dynamic, c cVar, boolean z10) throws u, DynamicCastException {
        n.g(dynamic, "value");
        switch (a.f27872a[dynamic.getType().ordinal()]) {
            case 1:
                return Boolean.valueOf(dynamic.asBoolean());
            case 2:
                return Double.valueOf(dynamic.asDouble());
            case 3:
                String strAsString = dynamic.asString();
                if (strAsString != null) {
                    return strAsString;
                }
                throw new DynamicCastException(E.b(String.class));
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                ReadableMap readableMapAsMap = dynamic.asMap();
                if (readableMapAsMap != null) {
                    return readableMapAsMap.toHashMap();
                }
                throw new DynamicCastException(E.b(ReadableMap.class));
            case 5:
                ReadableArray readableArrayAsArray = dynamic.asArray();
                if (readableArrayAsArray != null) {
                    return readableArrayAsArray.toArrayList();
                }
                throw new DynamicCastException(E.b(ReadableArray.class));
            case 6:
                throw new u();
            default:
                throw new Ma.n();
        }
    }
}
