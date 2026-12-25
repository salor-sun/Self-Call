package Sb;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public class m extends AbstractList implements RandomAccess, n {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final n f16332r = new m().K();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f16333q;

    public m() {
        this.f16333q = new ArrayList();
    }

    private static d b(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        return obj instanceof String ? d.o((String) obj) : d.j((byte[]) obj);
    }

    private static String f(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof d ? ((d) obj).G() : j.b((byte[]) obj);
    }

    @Override // Sb.n
    public n K() {
        return new w(this);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(int i10, String str) {
        this.f16333q.add(i10, str);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f16333q.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        Object obj = this.f16333q.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String strG = dVar.G();
            if (dVar.x()) {
                this.f16333q.set(i10, strG);
            }
            return strG;
        }
        byte[] bArr = (byte[]) obj;
        String strB = j.b(bArr);
        if (j.a(bArr)) {
            this.f16333q.set(i10, strB);
        }
        return strB;
    }

    @Override // Sb.n
    public List m() {
        return Collections.unmodifiableList(this.f16333q);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public String remove(int i10) {
        Object objRemove = this.f16333q.remove(i10);
        ((AbstractList) this).modCount++;
        return f(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public String set(int i10, String str) {
        return f(this.f16333q.set(i10, str));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f16333q.size();
    }

    @Override // Sb.n
    public void t(d dVar) {
        this.f16333q.add(dVar);
        ((AbstractList) this).modCount++;
    }

    @Override // Sb.n
    public d v(int i10) {
        Object obj = this.f16333q.get(i10);
        d dVarB = b(obj);
        if (dVarB != obj) {
            this.f16333q.set(i10, dVarB);
        }
        return dVarB;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        if (collection instanceof n) {
            collection = ((n) collection).m();
        }
        boolean zAddAll = this.f16333q.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    public m(n nVar) {
        this.f16333q = new ArrayList(nVar.size());
        addAll(nVar);
    }
}
