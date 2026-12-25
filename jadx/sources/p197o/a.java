package p197o;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final HashMap f39920u = new HashMap();

    @Override // p197o.b
    protected b.c b(Object obj) {
        return (b.c) this.f39920u.get(obj);
    }

    public boolean contains(Object obj) {
        return this.f39920u.containsKey(obj);
    }

    @Override // p197o.b
    public Object o(Object obj, Object obj2) {
        b.c cVarB = b(obj);
        if (cVarB != null) {
            return cVarB.f39926r;
        }
        this.f39920u.put(obj, n(obj, obj2));
        return null;
    }

    @Override // p197o.b
    public Object p(Object obj) {
        Object objP = super.p(obj);
        this.f39920u.remove(obj);
        return objP;
    }

    public Map.Entry q(Object obj) {
        if (contains(obj)) {
            return ((b.c) this.f39920u.get(obj)).f39928t;
        }
        return null;
    }
}
