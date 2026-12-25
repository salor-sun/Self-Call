package com.facebook.react.uimanager;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes2.dex */
public final class R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final R0 f30128a = new R0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Lazy f30129b;

    static {
        G5.b.a("YogaNodePool", G5.a.ERROR);
        f30129b = Ma.j.a(Ma.m.SYNCHRONIZED, new p012ab.a() { // from class: com.facebook.react.uimanager.Q0
            @Override // p012ab.a
            public final Object invoke() {
                return R0.d();
            }
        });
    }

    private R0() {
    }

    public static final E5.b b() {
        return f30128a.c();
    }

    private final E5.b c() {
        return (E5.b) f30129b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E5.b d() {
        return new E5.b(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
    }
}
