package p333x9;

import android.util.Base64;
import com.bumptech.glide.h;
import com.bumptech.glide.load.data.d;
import java.nio.ByteBuffer;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f45193q;

    public a(String str) {
        n.g(str, "data");
        this.f45193q = str;
    }

    private final String c() {
        String strSubstring = this.f45193q.substring(q.f0(this.f45193q, ',', 0, false, 6, null) + 1);
        n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // com.bumptech.glide.load.data.d
    public Class a() {
        return ByteBuffer.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public D3.a d() {
        return D3.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public void f(h hVar, d.a aVar) {
        n.g(hVar, "priority");
        n.g(aVar, "callback");
        aVar.e(ByteBuffer.wrap(Base64.decode(c(), 0)));
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
