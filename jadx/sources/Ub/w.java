package Ub;

import java.util.Collection;
import java.util.Iterator;
import p251rb.AbstractC2945t;
import p251rb.InterfaceC2928b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w {
    public static final InterfaceC2928b a(Collection collection) {
        Integer numD;
        p026bb.n.g(collection, "descriptors");
        collection.isEmpty();
        Iterator it = collection.iterator();
        InterfaceC2928b interfaceC2928b = null;
        while (it.hasNext()) {
            InterfaceC2928b interfaceC2928b2 = (InterfaceC2928b) it.next();
            if (interfaceC2928b == null || ((numD = AbstractC2945t.d(interfaceC2928b.g(), interfaceC2928b2.g())) != null && numD.intValue() < 0)) {
                interfaceC2928b = interfaceC2928b2;
            }
        }
        p026bb.n.d(interfaceC2928b);
        return interfaceC2928b;
    }
}
