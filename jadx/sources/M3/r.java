package M3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class r implements D3.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D3.l f9604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9605c;

    public r(D3.l lVar, boolean z10) {
        this.f9604b = lVar;
        this.f9605c = z10;
    }

    private F3.v d(Context context, F3.v vVar) {
        return w.d(context.getResources(), vVar);
    }

    @Override // D3.l
    public F3.v a(Context context, F3.v vVar, int i10, int i11) {
        G3.d dVarG = com.bumptech.glide.c.d(context).g();
        Drawable drawable = (Drawable) vVar.get();
        F3.v vVarA = q.a(dVarG, drawable, i10, i11);
        if (vVarA != null) {
            F3.v vVarA2 = this.f9604b.a(context, vVarA, i10, i11);
            if (!vVarA2.equals(vVarA)) {
                return d(context, vVarA2);
            }
            vVarA2.recycle();
            return vVar;
        }
        if (!this.f9605c) {
            return vVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // D3.f
    public void b(MessageDigest messageDigest) {
        this.f9604b.b(messageDigest);
    }

    @Override // D3.f
    public boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f9604b.equals(((r) obj).f9604b);
        }
        return false;
    }

    @Override // D3.f
    public int hashCode() {
        return this.f9604b.hashCode();
    }

    public D3.l c() {
        return this;
    }
}
