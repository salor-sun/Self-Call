package G1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: G1.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0892n implements Iterable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f6180q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Map f6181r = new HashMap();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Set f6182s = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f6183t = Collections.EMPTY_LIST;

    public Set A() {
        Set set;
        synchronized (this.f6180q) {
            set = this.f6182s;
        }
        return set;
    }

    public void a(Object obj) {
        synchronized (this.f6180q) {
            try {
                ArrayList arrayList = new ArrayList(this.f6183t);
                arrayList.add(obj);
                this.f6183t = Collections.unmodifiableList(arrayList);
                Integer num = (Integer) this.f6181r.get(obj);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f6182s);
                    hashSet.add(obj);
                    this.f6182s = Collections.unmodifiableSet(hashSet);
                }
                this.f6181r.put(obj, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int b(Object obj) {
        int iIntValue;
        synchronized (this.f6180q) {
            try {
                iIntValue = this.f6181r.containsKey(obj) ? ((Integer) this.f6181r.get(obj)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    public void f(Object obj) {
        synchronized (this.f6180q) {
            try {
                Integer num = (Integer) this.f6181r.get(obj);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f6183t);
                arrayList.remove(obj);
                this.f6183t = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f6181r.remove(obj);
                    HashSet hashSet = new HashSet(this.f6182s);
                    hashSet.remove(obj);
                    this.f6182s = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f6181r.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator it;
        synchronized (this.f6180q) {
            it = this.f6183t.iterator();
        }
        return it;
    }
}
