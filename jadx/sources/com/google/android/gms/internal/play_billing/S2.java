package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
abstract class S2 extends AbstractMap {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object[] f31569q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f31570r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Map f31571s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f31572t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile Q2 f31573u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Map f31574v;

    /* synthetic */ S2(R2 r10) {
        Map map = Collections.EMPTY_MAP;
        this.f31571s = map;
        this.f31574v = map;
    }

    private final int n(W1 w10) {
        int i10 = this.f31570r;
        int i11 = i10 - 1;
        int i12 = 0;
        if (i11 >= 0) {
            ((O2) this.f31569q[i11]).a();
            int iCompareTo = w10.compareTo(null);
            if (iCompareTo > 0) {
                return -(i10 + 1);
            }
            if (iCompareTo == 0) {
                return i11;
            }
        }
        while (i12 <= i11) {
            int i13 = (i12 + i11) / 2;
            ((O2) this.f31569q[i13]).a();
            int iCompareTo2 = w10.compareTo(null);
            if (iCompareTo2 < 0) {
                i11 = i13 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i13;
                }
                i12 = i13 + 1;
            }
        }
        return -(i12 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object o(int i10) {
        q();
        Object value = ((O2) this.f31569q[i10]).getValue();
        Object[] objArr = this.f31569q;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.f31570r - i10) - 1);
        this.f31570r--;
        if (!this.f31571s.isEmpty()) {
            Iterator it = p().entrySet().iterator();
            Object[] objArr2 = this.f31569q;
            int i11 = this.f31570r;
            Map.Entry entry = (Map.Entry) it.next();
            android.support.v4.media.session.b.a(entry.getKey());
            objArr2[i11] = new O2(this, null, entry.getValue());
            this.f31570r++;
            it.remove();
        }
        return value;
    }

    private final SortedMap p() {
        q();
        if (this.f31571s.isEmpty() && !(this.f31571s instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f31571s = treeMap;
            this.f31574v = treeMap.descendingMap();
        }
        return (SortedMap) this.f31571s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q() {
        if (this.f31572t) {
            throw new UnsupportedOperationException();
        }
    }

    public void a() {
        if (this.f31572t) {
            return;
        }
        this.f31571s = this.f31571s.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f31571s);
        this.f31574v = this.f31574v.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f31574v);
        this.f31572t = true;
    }

    public final int c() {
        return this.f31570r;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        q();
        if (this.f31570r != 0) {
            this.f31569q = null;
            this.f31570r = 0;
        }
        if (this.f31571s.isEmpty()) {
            return;
        }
        this.f31571s.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        android.support.v4.media.session.b.a(obj);
        return n(null) >= 0 || this.f31571s.containsKey(null);
    }

    public final Iterable d() {
        return this.f31571s.isEmpty() ? Collections.EMPTY_SET : this.f31571s.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f31573u == null) {
            this.f31573u = new Q2(this, null);
        }
        return this.f31573u;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S2)) {
            return super.equals(obj);
        }
        S2 s10 = (S2) obj;
        int size = size();
        if (size != s10.size()) {
            return false;
        }
        int i10 = this.f31570r;
        if (i10 != s10.f31570r) {
            return entrySet().equals(s10.entrySet());
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!h(i11).equals(s10.h(i11))) {
                return false;
            }
        }
        if (i10 != size) {
            return this.f31571s.equals(s10.f31571s);
        }
        return true;
    }

    public final Object g(W1 w10, Object obj) {
        q();
        int iN = n(w10);
        if (iN >= 0) {
            return ((O2) this.f31569q[iN]).setValue(obj);
        }
        q();
        if (this.f31569q == null) {
            this.f31569q = new Object[16];
        }
        int i10 = -(iN + 1);
        if (i10 >= 16) {
            return p().put(w10, obj);
        }
        if (this.f31570r == 16) {
            O2 o10 = (O2) this.f31569q[15];
            this.f31570r = 15;
            SortedMap sortedMapP = p();
            o10.a();
            sortedMapP.put(null, o10.getValue());
        }
        Object[] objArr = this.f31569q;
        int length = objArr.length;
        System.arraycopy(objArr, i10, objArr, i10 + 1, 15 - i10);
        this.f31569q[i10] = new O2(this, w10, obj);
        this.f31570r++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        android.support.v4.media.session.b.a(obj);
        int iN = n(null);
        return iN >= 0 ? ((O2) this.f31569q[iN]).getValue() : this.f31571s.get(null);
    }

    public final Map.Entry h(int i10) {
        if (i10 < this.f31570r) {
            return (O2) this.f31569q[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i10 = this.f31570r;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f31569q[i11].hashCode();
        }
        return this.f31571s.size() > 0 ? iHashCode + this.f31571s.hashCode() : iHashCode;
    }

    public final boolean l() {
        return this.f31572t;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        android.support.v4.media.session.b.a(obj);
        return g(null, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        q();
        android.support.v4.media.session.b.a(obj);
        int iN = n(null);
        if (iN >= 0) {
            return o(iN);
        }
        if (this.f31571s.isEmpty()) {
            return null;
        }
        return this.f31571s.remove(null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f31570r + this.f31571s.size();
    }
}
