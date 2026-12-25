package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2270v2 extends LinkedHashMap {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final C2270v2 f31816r;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f31817q;

    static {
        C2270v2 c2270v2 = new C2270v2();
        f31816r = c2270v2;
        c2270v2.f31817q = false;
    }

    private C2270v2() {
        this.f31817q = true;
    }

    public static C2270v2 c() {
        return f31816r;
    }

    private static int i(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof InterfaceC2182e2) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = AbstractC2206i2.f31698a;
        int length = bArr.length;
        int iB = AbstractC2206i2.b(length, bArr, 0, length);
        if (iB == 0) {
            return 1;
        }
        return iB;
    }

    private final void k() {
        if (!this.f31817q) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        k();
        super.clear();
    }

    public final C2270v2 d() {
        return isEmpty() ? new C2270v2() : new C2270v2(this);
    }

    public final void e() {
        this.f31817q = false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        Iterator it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    public final void g(C2270v2 c2270v2) {
        k();
        if (c2270v2.isEmpty()) {
            return;
        }
        putAll(c2270v2);
    }

    public final boolean h() {
        return this.f31817q;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator it = entrySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            i10 += i(entry.getValue()) ^ i(entry.getKey());
        }
        return i10;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        k();
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        k();
        for (Object obj : map.keySet()) {
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        k();
        return super.remove(obj);
    }

    private C2270v2(Map map) {
        super(map);
        this.f31817q = true;
    }
}
