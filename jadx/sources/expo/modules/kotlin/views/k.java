package expo.modules.kotlin.views;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements ReadableMap {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ReadableMap f35032q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f35033r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final L9.k f35034s;

    public k(ReadableMap readableMap, List list) {
        p026bb.n.g(readableMap, "backingMap");
        p026bb.n.g(list, "filteredKeys");
        this.f35032q = readableMap;
        this.f35033r = list;
        this.f35034s = new L9.k(readableMap.getEntryIterator(), new L9.j() { // from class: expo.modules.kotlin.views.j
            @Override // L9.j
            public final boolean apply(Object obj) {
                return k.c(this.f35031a, (Map.Entry) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(k kVar, Map.Entry entry) {
        p026bb.n.g(entry, "it");
        return !kVar.f35033r.contains(entry.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(k kVar, String str) {
        p026bb.n.g(str, "it");
        return !kVar.f35033r.contains(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public L9.k getEntryIterator() {
        return this.f35034s;
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public ReadableArray getArray(String str) {
        p026bb.n.g(str, "name");
        return this.f35032q.getArray(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public boolean getBoolean(String str) {
        p026bb.n.g(str, "name");
        return this.f35032q.getBoolean(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public double getDouble(String str) {
        p026bb.n.g(str, "name");
        return this.f35032q.getDouble(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public Dynamic getDynamic(String str) {
        p026bb.n.g(str, "name");
        return this.f35032q.getDynamic(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public int getInt(String str) {
        p026bb.n.g(str, "name");
        return this.f35032q.getInt(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public long getLong(String str) {
        p026bb.n.g(str, "name");
        return this.f35032q.getLong(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public ReadableMap getMap(String str) {
        p026bb.n.g(str, "name");
        return this.f35032q.getMap(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public String getString(String str) {
        p026bb.n.g(str, "name");
        return this.f35032q.getString(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public ReadableType getType(String str) {
        p026bb.n.g(str, "name");
        return this.f35032q.getType(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public boolean hasKey(String str) {
        p026bb.n.g(str, "name");
        return this.f35032q.hasKey(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public boolean isNull(String str) {
        p026bb.n.g(str, "name");
        return this.f35032q.isNull(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public ReadableMapKeySetIterator keySetIterator() {
        return new l(this.f35032q.keySetIterator(), new L9.j() { // from class: expo.modules.kotlin.views.i
            @Override // L9.j
            public final boolean apply(Object obj) {
                return k.e(this.f35030a, (String) obj);
            }
        });
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public HashMap toHashMap() {
        return this.f35032q.toHashMap();
    }
}
