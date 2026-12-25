package p026bb;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f27320a;

    public H(int i10) {
        this.f27320a = new ArrayList(i10);
    }

    public void a(Object obj) {
        this.f27320a.add(obj);
    }

    public void b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList arrayList = this.f27320a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f27320a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f27320a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f27320a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.f27320a.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public int c() {
        return this.f27320a.size();
    }

    public Object[] d(Object[] objArr) {
        return this.f27320a.toArray(objArr);
    }
}
