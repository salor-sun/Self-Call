package com.facebook.react.uimanager;

import kotlin.Lazy;

/* JADX INFO: renamed from: com.facebook.react.uimanager.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2095d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2095d0 f30172a = new C2095d0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Lazy f30173b;

    static {
        G5.b.b("ReactYogaConfigProvider", null, 2, null);
        f30173b = Ma.j.a(Ma.m.NONE, new p012ab.a() { // from class: com.facebook.react.uimanager.c0
            @Override // p012ab.a
            public final Object invoke() {
                return C2095d0.c();
            }
        });
    }

    private C2095d0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.facebook.yoga.c c() {
        com.facebook.yoga.c cVarA = com.facebook.yoga.d.a();
        cVarA.b(0.0f);
        cVarA.a(com.facebook.yoga.k.ALL);
        return cVarA;
    }

    public final com.facebook.yoga.c b() {
        Object value = f30173b.getValue();
        p026bb.n.f(value, "getValue(...)");
        return (com.facebook.yoga.c) value;
    }
}
