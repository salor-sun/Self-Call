package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
final class H2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final H2 f31508b = new H2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap f31509a = new ConcurrentHashMap();

    private H2() {
        Z1.a();
    }

    static H2 a() {
        return f31508b;
    }

    private L2 c(Class cls) {
        Class cls2;
        L2 l2B;
        int i10 = M2.f31542b;
        if (!AbstractC2170c2.class.isAssignableFrom(cls)) {
            int i11 = AbstractC2259t1.f31796a;
        }
        int i12 = AbstractC2259t1.f31796a;
        if (!AbstractC2170c2.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            InterfaceC2285y2 interfaceC2285y2 = (InterfaceC2285y2) AbstractC2170c2.t(cls.asSubclass(AbstractC2170c2.class)).o(3, null, null);
            if (interfaceC2285y2.d()) {
                l2B = E2.j(M2.r(), V1.a(), interfaceC2285y2.c());
                cls2 = cls;
            } else {
                cls2 = cls;
                l2B = D2.B(cls2, interfaceC2285y2, G2.a(), AbstractC2241p2.a(), M2.r(), interfaceC2285y2.g() + (-1) != 1 ? V1.a() : null, AbstractC2280x2.a());
            }
            L2 l10 = (L2) this.f31509a.putIfAbsent(cls2, l2B);
            return l10 != null ? l10 : l2B;
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    final L2 b(Class cls) {
        Object obj = this.f31509a.get(cls);
        return obj == null ? c(cls) : (L2) obj;
    }
}
