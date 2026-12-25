package M3;

import android.content.res.Resources;

/* JADX INFO: renamed from: M3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1040a implements D3.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D3.j f9559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f9560b;

    public C1040a(Resources resources, D3.j jVar) {
        this.f9560b = (Resources) Z3.k.d(resources);
        this.f9559a = (D3.j) Z3.k.d(jVar);
    }

    @Override // D3.j
    public boolean a(Object obj, D3.h hVar) {
        return this.f9559a.a(obj, hVar);
    }

    @Override // D3.j
    public F3.v b(Object obj, int i10, int i11, D3.h hVar) {
        return w.d(this.f9560b, this.f9559a.b(obj, i10, i11, hVar));
    }
}
