package M3;

import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* JADX INFO: renamed from: M3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1041b implements D3.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G3.d f9561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D3.k f9562b;

    public C1041b(G3.d dVar, D3.k kVar) {
        this.f9561a = dVar;
        this.f9562b = kVar;
    }

    @Override // D3.k
    public D3.c a(D3.h hVar) {
        return this.f9562b.a(hVar);
    }

    @Override // D3.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(F3.v vVar, File file, D3.h hVar) {
        return this.f9562b.b(new f(((BitmapDrawable) vVar.get()).getBitmap(), this.f9561a), file, hVar);
    }
}
