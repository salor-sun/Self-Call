package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1794b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f24227a;

    public C1794b(Object obj) {
        this.f24227a = new AtomicReference(obj);
    }

    public final boolean a(Object obj, Object obj2) {
        return p253s.G.a(this.f24227a, obj, obj2);
    }

    public final Object b() {
        return this.f24227a.get();
    }
}
