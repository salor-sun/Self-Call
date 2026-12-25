package D5;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class u extends AbstractC0745b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f3570h = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f3571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final JavaOnlyMap f3572g;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3573a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Null.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.Boolean.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReadableType.Number.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ReadableType.Map.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ReadableType.Array.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f3573a = iArr;
        }
    }

    public u(ReadableMap readableMap, t tVar) {
        p026bb.n.g(readableMap, "config");
        p026bb.n.g(tVar, "nativeAnimatedNodesManager");
        this.f3571f = tVar;
        this.f3572g = JavaOnlyMap.INSTANCE.deepClone(readableMap);
    }

    private final JavaOnlyArray j(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int size = readableArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            switch (b.f3573a[readableArray.getType(i10).ordinal()]) {
                case 1:
                    javaOnlyArray.pushNull();
                    break;
                case 2:
                    javaOnlyArray.pushBoolean(readableArray.getBoolean(i10));
                    break;
                case 3:
                    javaOnlyArray.pushDouble(readableArray.getDouble(i10));
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    javaOnlyArray.pushString(readableArray.getString(i10));
                    break;
                case 5:
                    ReadableMap map = readableArray.getMap(i10);
                    if (map != null && map.hasKey("nodeTag") && map.getType("nodeTag") == ReadableType.Number) {
                        AbstractC0745b abstractC0745bK = this.f3571f.k(map.getInt("nodeTag"));
                        if (abstractC0745bK == null) {
                            throw new IllegalArgumentException("Mapped value node does not exist");
                        }
                        if (abstractC0745bK instanceof B) {
                            B b10 = (B) abstractC0745bK;
                            Object objK = b10.k();
                            if (objK instanceof Integer) {
                                javaOnlyArray.pushInt(((Number) objK).intValue());
                            } else if (objK instanceof String) {
                                javaOnlyArray.pushString((String) objK);
                            } else {
                                javaOnlyArray.pushDouble(b10.l());
                            }
                        } else if (abstractC0745bK instanceof f) {
                            javaOnlyArray.pushInt(((f) abstractC0745bK).i());
                        }
                    } else {
                        javaOnlyArray.pushMap(k(readableArray.getMap(i10)));
                    }
                    break;
                case 6:
                    javaOnlyArray.pushArray(j(readableArray.getArray(i10)));
                    break;
                default:
                    throw new Ma.n();
            }
        }
        return javaOnlyArray;
    }

    private final JavaOnlyMap k(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (b.f3573a[readableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    javaOnlyMap.putNull(strNextKey);
                    break;
                case 2:
                    javaOnlyMap.putBoolean(strNextKey, readableMap.getBoolean(strNextKey));
                    break;
                case 3:
                    javaOnlyMap.putDouble(strNextKey, readableMap.getDouble(strNextKey));
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    javaOnlyMap.putString(strNextKey, readableMap.getString(strNextKey));
                    break;
                case 5:
                    ReadableMap map = readableMap.getMap(strNextKey);
                    if (map != null && map.hasKey("nodeTag") && map.getType("nodeTag") == ReadableType.Number) {
                        AbstractC0745b abstractC0745bK = this.f3571f.k(map.getInt("nodeTag"));
                        if (abstractC0745bK == null) {
                            throw new IllegalArgumentException("Mapped value node does not exist");
                        }
                        if (abstractC0745bK instanceof B) {
                            B b10 = (B) abstractC0745bK;
                            Object objK = b10.k();
                            if (objK instanceof Integer) {
                                javaOnlyMap.putInt(strNextKey, ((Number) objK).intValue());
                            } else if (!(objK instanceof String)) {
                                javaOnlyMap.putDouble(strNextKey, b10.l());
                            } else {
                                javaOnlyMap.putString(strNextKey, (String) objK);
                            }
                        } else if (abstractC0745bK instanceof f) {
                            javaOnlyMap.putInt(strNextKey, ((f) abstractC0745bK).i());
                        }
                    } else {
                        javaOnlyMap.putMap(strNextKey, k(map));
                    }
                    break;
                case 6:
                    javaOnlyMap.putArray(strNextKey, j(readableMap.getArray(strNextKey)));
                    break;
                default:
                    throw new Ma.n();
            }
        }
        return javaOnlyMap;
    }

    @Override // D5.AbstractC0745b
    public String e() {
        return "ObjectAnimatedNode[" + this.f3491d + "]: mConfig: " + this.f3572g;
    }

    public final void i(String str, JavaOnlyMap javaOnlyMap) {
        p026bb.n.g(str, "propKey");
        p026bb.n.g(javaOnlyMap, "propsMap");
        ReadableType type = this.f3572g.getType("value");
        if (type == ReadableType.Map) {
            javaOnlyMap.putMap(str, k(this.f3572g.getMap("value")));
        } else {
            if (type != ReadableType.Array) {
                throw new IllegalArgumentException("Invalid value type for ObjectAnimatedNode");
            }
            javaOnlyMap.putArray(str, j(this.f3572g.getArray("value")));
        }
    }
}
