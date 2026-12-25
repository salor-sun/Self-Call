package M3;

import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class z implements D3.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O3.l f9633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G3.d f9634b;

    public z(O3.l lVar, G3.d dVar) {
        this.f9633a = lVar;
        this.f9634b = dVar;
    }

    @Override // D3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public F3.v b(Uri uri, int i10, int i11, D3.h hVar) {
        F3.v vVarB = this.f9633a.b(uri, i10, i11, hVar);
        if (vVarB == null) {
            return null;
        }
        return q.a(this.f9634b, (Drawable) vVarB.get(), i10, i11);
    }

    @Override // D3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri, D3.h hVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
