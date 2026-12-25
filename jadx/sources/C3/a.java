package C3;

import D3.e;
import Hc.B;
import Hc.D;
import Hc.E;
import Hc.InterfaceC0921e;
import Hc.InterfaceC0922f;
import J3.h;
import Z3.c;
import Z3.k;
import android.util.Log;
import com.bumptech.glide.load.data.d;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a implements d, InterfaceC0922f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC0921e.a f2467q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final h f2468r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private InputStream f2469s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private E f2470t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private d.a f2471u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile InterfaceC0921e f2472v;

    public a(InterfaceC0921e.a aVar, h hVar) {
        this.f2467q = aVar;
        this.f2468r = hVar;
    }

    @Override // com.bumptech.glide.load.data.d
    public Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        try {
            InputStream inputStream = this.f2469s;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        E e10 = this.f2470t;
        if (e10 != null) {
            e10.close();
        }
        this.f2471u = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        InterfaceC0921e interfaceC0921e = this.f2472v;
        if (interfaceC0921e != null) {
            interfaceC0921e.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public D3.a d() {
        return D3.a.REMOTE;
    }

    @Override // Hc.InterfaceC0922f
    public void e(InterfaceC0921e interfaceC0921e, IOException iOException) {
        if (Log.isLoggable("OkHttpFetcher", 3)) {
            Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
        }
        this.f2471u.c(iOException);
    }

    @Override // com.bumptech.glide.load.data.d
    public void f(com.bumptech.glide.h hVar, d.a aVar) {
        B.a aVarM = new B.a().m(this.f2468r.h());
        for (Map.Entry entry : this.f2468r.e().entrySet()) {
            aVarM.a((String) entry.getKey(), (String) entry.getValue());
        }
        B b10 = aVarM.b();
        this.f2471u = aVar;
        this.f2472v = this.f2467q.c(b10);
        this.f2472v.P(this);
    }

    @Override // Hc.InterfaceC0922f
    public void m(InterfaceC0921e interfaceC0921e, D d10) {
        this.f2470t = d10.m();
        if (!d10.U()) {
            this.f2471u.c(new e(d10.W(), d10.z()));
            return;
        }
        InputStream inputStreamB = c.b(this.f2470t.a(), ((E) k.d(this.f2470t)).j());
        this.f2469s = inputStreamB;
        this.f2471u.e(inputStreamB);
    }
}
