package com.facebook.react.uimanager;

import com.facebook.react.bridge.ReadableMap;
import java.lang.reflect.Field;
import kotlin.Lazy;

/* JADX INFO: renamed from: com.facebook.react.uimanager.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2091b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Lazy f30169a = Ma.j.b(new p012ab.a() { // from class: com.facebook.react.uimanager.a0
        @Override // p012ab.a
        public final Object invoke() {
            return AbstractC2091b0.b();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Field b() throws NoSuchFieldException {
        Field declaredField = Z.class.getDeclaredField("a");
        declaredField.setAccessible(true);
        return declaredField;
    }

    public static final ReadableMap c(Z z10) {
        p026bb.n.g(z10, "<this>");
        try {
            Object obj = getBackingMapField().get(z10);
            p026bb.n.e(obj, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap");
            return (ReadableMap) obj;
        } catch (ReflectiveOperationException e10) {
            throw new RuntimeException("Unable to access internal_backingMap via reflection", e10);
        }
    }

    private static final Field getBackingMapField() {
        Object value = f30169a.getValue();
        p026bb.n.f(value, "getValue(...)");
        return (Field) value;
    }
}
