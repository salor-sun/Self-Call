package Q3;

import D3.l;
import F3.v;
import Z3.k;
import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class f implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f13647b;

    public f(l lVar) {
        this.f13647b = (l) k.d(lVar);
    }

    @Override // D3.l
    public v a(Context context, v vVar, int i10, int i11) {
        c cVar = (c) vVar.get();
        v fVar = new M3.f(cVar.e(), com.bumptech.glide.c.d(context).g());
        v vVarA = this.f13647b.a(context, fVar, i10, i11);
        if (!fVar.equals(vVarA)) {
            fVar.recycle();
        }
        cVar.m(this.f13647b, (Bitmap) vVarA.get());
        return vVar;
    }

    @Override // D3.f
    public void b(MessageDigest messageDigest) {
        this.f13647b.b(messageDigest);
    }

    @Override // D3.f
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f13647b.equals(((f) obj).f13647b);
        }
        return false;
    }

    @Override // D3.f
    public int hashCode() {
        return this.f13647b.hashCode();
    }
}
