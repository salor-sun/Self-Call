package Oa;

import Na.AbstractC1189j;
import java.util.Map;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends AbstractC1189j {
    public final boolean b(Map.Entry entry) {
        n.g(entry, "element");
        return n(entry);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return b((Map.Entry) obj);
        }
        return false;
    }

    public abstract boolean n(Map.Entry entry);

    public abstract /* bridge */ boolean o(Map.Entry entry);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return o((Map.Entry) obj);
        }
        return false;
    }
}
