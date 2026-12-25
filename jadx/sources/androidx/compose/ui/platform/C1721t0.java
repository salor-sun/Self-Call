package androidx.compose.ui.platform;

import java.util.Map;

/* JADX INFO: renamed from: androidx.compose.ui.platform.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1721t0 implements P.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ P.e f22554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p012ab.a f22555b;

    public C1721t0(P.e eVar, p012ab.a aVar) {
        this.f22554a = eVar;
        this.f22555b = aVar;
    }

    @Override // P.e
    public boolean a(Object obj) {
        return this.f22554a.a(obj);
    }

    @Override // P.e
    public Map b() {
        return this.f22554a.b();
    }

    @Override // P.e
    public Object c(String str) {
        return this.f22554a.c(str);
    }

    @Override // P.e
    public P.e.a d(String str, p012ab.a aVar) {
        return this.f22554a.d(str, aVar);
    }

    public final void e() {
        this.f22555b.invoke();
    }
}
