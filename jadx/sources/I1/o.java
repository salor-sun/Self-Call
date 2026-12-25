package I1;

import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.Y;
import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class o implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f7429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f7430b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f7431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f7432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f7433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f7434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f f7435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f f7436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f f7437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private f f7438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f f7439k;

    public static final class a implements f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f7440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f.a f7441b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private B f7442c;

        public a(Context context) {
            this(context, new p.b());
        }

        @Override // I1.f.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public o a() {
            o oVar = new o(this.f7440a, this.f7441b.a());
            B b10 = this.f7442c;
            if (b10 != null) {
                oVar.i(b10);
            }
            return oVar;
        }

        public a(Context context, f.a aVar) {
            this.f7440a = context.getApplicationContext();
            this.f7441b = (f.a) AbstractC0879a.e(aVar);
        }
    }

    public o(Context context, f fVar) {
        this.f7429a = context.getApplicationContext();
        this.f7431c = (f) AbstractC0879a.e(fVar);
    }

    private void p(f fVar) {
        for (int i10 = 0; i10 < this.f7430b.size(); i10++) {
            fVar.i((B) this.f7430b.get(i10));
        }
    }

    private f q() {
        if (this.f7433e == null) {
            C0926a c0926a = new C0926a(this.f7429a);
            this.f7433e = c0926a;
            p(c0926a);
        }
        return this.f7433e;
    }

    private f r() {
        if (this.f7434f == null) {
            d dVar = new d(this.f7429a);
            this.f7434f = dVar;
            p(dVar);
        }
        return this.f7434f;
    }

    private f s() {
        if (this.f7437i == null) {
            e eVar = new e();
            this.f7437i = eVar;
            p(eVar);
        }
        return this.f7437i;
    }

    private f t() {
        if (this.f7432d == null) {
            s sVar = new s();
            this.f7432d = sVar;
            p(sVar);
        }
        return this.f7432d;
    }

    private f u() {
        if (this.f7438j == null) {
            z zVar = new z(this.f7429a);
            this.f7438j = zVar;
            p(zVar);
        }
        return this.f7438j;
    }

    private f v() {
        if (this.f7435g == null) {
            try {
                f fVar = (f) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.f7435g = fVar;
                p(fVar);
            } catch (ClassNotFoundException unused) {
                AbstractC0899v.i("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e10) {
                throw new RuntimeException("Error instantiating RTMP extension", e10);
            }
            if (this.f7435g == null) {
                this.f7435g = this.f7431c;
            }
        }
        return this.f7435g;
    }

    private f w() {
        if (this.f7436h == null) {
            C c10 = new C();
            this.f7436h = c10;
            p(c10);
        }
        return this.f7436h;
    }

    private void x(f fVar, B b10) {
        if (fVar != null) {
            fVar.i(b10);
        }
    }

    @Override // I1.f
    public void close() {
        f fVar = this.f7439k;
        if (fVar != null) {
            try {
                fVar.close();
            } finally {
                this.f7439k = null;
            }
        }
    }

    @Override // I1.f
    public Uri f() {
        f fVar = this.f7439k;
        if (fVar == null) {
            return null;
        }
        return fVar.f();
    }

    @Override // I1.f
    public long g(n nVar) {
        AbstractC0879a.g(this.f7439k == null);
        String scheme = nVar.f7408a.getScheme();
        if (Y.N0(nVar.f7408a)) {
            String path = nVar.f7408a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f7439k = t();
            } else {
                this.f7439k = q();
            }
        } else if ("asset".equals(scheme)) {
            this.f7439k = q();
        } else if ("content".equals(scheme)) {
            this.f7439k = r();
        } else if ("rtmp".equals(scheme)) {
            this.f7439k = v();
        } else if ("udp".equals(scheme)) {
            this.f7439k = w();
        } else if ("data".equals(scheme)) {
            this.f7439k = s();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f7439k = u();
        } else {
            this.f7439k = this.f7431c;
        }
        return this.f7439k.g(nVar);
    }

    @Override // I1.f
    public Map h() {
        f fVar = this.f7439k;
        return fVar == null ? Collections.EMPTY_MAP : fVar.h();
    }

    @Override // I1.f
    public void i(B b10) {
        AbstractC0879a.e(b10);
        this.f7431c.i(b10);
        this.f7430b.add(b10);
        x(this.f7432d, b10);
        x(this.f7433e, b10);
        x(this.f7434f, b10);
        x(this.f7435g, b10);
        x(this.f7436h, b10);
        x(this.f7437i, b10);
        x(this.f7438j, b10);
    }

    @Override // D1.InterfaceC0730l
    public int read(byte[] bArr, int i10, int i11) {
        return ((f) AbstractC0879a.e(this.f7439k)).read(bArr, i10, i11);
    }
}
