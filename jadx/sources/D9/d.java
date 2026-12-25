package D9;

import android.graphics.Bitmap;
import android.util.Base64;
import com.bumptech.glide.h;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f3736q;

    public d(String str) {
        this.f3736q = str;
    }

    @Override // com.bumptech.glide.load.data.d
    public Class a() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public D3.a d() {
        return D3.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public void f(h hVar, com.bumptech.glide.load.data.d.a aVar) {
        n.g(hVar, "priority");
        n.g(aVar, "callback");
        try {
            byte[] bArrDecode = Base64.decode(this.f3736q, 0);
            a aVar2 = a.f3725a;
            n.d(bArrDecode);
            aVar.e(aVar2.b(bArrDecode));
        } catch (Exception e10) {
            aVar.c(new b(this.f3736q, e10));
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
