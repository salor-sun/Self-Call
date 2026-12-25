package D5;

import Na.O;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x extends AbstractC0745b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f3598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f3599g;

    public x(ReadableMap readableMap, t tVar) {
        p026bb.n.g(readableMap, "config");
        p026bb.n.g(tVar, "nativeAnimatedNodesManager");
        this.f3598f = tVar;
        ReadableMap map = readableMap.getMap("style");
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map != null ? map.keySetIterator() : null;
        Map mapC = O.c();
        while (readableMapKeySetIteratorKeySetIterator != null && readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            mapC.put(strNextKey, Integer.valueOf(map.getInt(strNextKey)));
        }
        this.f3599g = O.b(mapC);
    }

    @Override // D5.AbstractC0745b
    public String e() {
        return "StyleAnimatedNode[" + this.f3491d + "] mPropMapping: " + this.f3599g;
    }

    public final void i(JavaOnlyMap javaOnlyMap) {
        p026bb.n.g(javaOnlyMap, "propsMap");
        for (Map.Entry entry : this.f3599g.entrySet()) {
            String str = (String) entry.getKey();
            AbstractC0745b abstractC0745bK = this.f3598f.k(((Number) entry.getValue()).intValue());
            if (abstractC0745bK == null) {
                throw new IllegalArgumentException("Mapped style node does not exist");
            }
            if (abstractC0745bK instanceof A) {
                ((A) abstractC0745bK).i(javaOnlyMap);
            } else if (abstractC0745bK instanceof B) {
                B b10 = (B) abstractC0745bK;
                Object objK = b10.k();
                if (objK instanceof Integer) {
                    javaOnlyMap.putInt(str, ((Number) objK).intValue());
                } else if (objK instanceof String) {
                    javaOnlyMap.putString(str, (String) objK);
                } else {
                    javaOnlyMap.putDouble(str, b10.l());
                }
            } else if (abstractC0745bK instanceof f) {
                javaOnlyMap.putInt(str, ((f) abstractC0745bK).i());
            } else {
                if (!(abstractC0745bK instanceof u)) {
                    throw new IllegalArgumentException("Unsupported type of node used in property node " + abstractC0745bK.getClass());
                }
                ((u) abstractC0745bK).i(str, javaOnlyMap);
            }
        }
    }
}
