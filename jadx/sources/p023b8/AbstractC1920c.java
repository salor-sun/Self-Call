package p023b8;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: b8.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1920c extends AbstractC1921d implements InterfaceC1942z {
    protected AbstractC1920c(Map map) {
        super(map);
    }

    @Override // p023b8.AbstractC1921d, p023b8.D
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public List get(Object obj) {
        return (List) super.get(obj);
    }

    @Override // p023b8.AbstractC1923f, p023b8.D
    public Map asMap() {
        return super.asMap();
    }

    @Override // p023b8.AbstractC1923f
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // p023b8.AbstractC1921d, p023b8.D
    public boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // p023b8.AbstractC1921d
    Collection x(Collection collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // p023b8.AbstractC1921d
    Collection y(Object obj, Collection collection) {
        return z(obj, (List) collection, null);
    }
}
