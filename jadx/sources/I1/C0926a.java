package I1;

import G1.AbstractC0879a;
import G1.Y;
import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: I1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0926a extends AbstractC0927b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AssetManager f7373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f7374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InputStream f7375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f7376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f7377i;

    /* JADX INFO: renamed from: I1.a$a, reason: collision with other inner class name */
    public static final class C0104a extends k {
        public C0104a(Throwable th, int i10) {
            super(th, i10);
        }
    }

    public C0926a(Context context) {
        super(false);
        this.f7373e = context.getAssets();
    }

    @Override // I1.f
    public void close() {
        this.f7374f = null;
        try {
            try {
                InputStream inputStream = this.f7375g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f7375g = null;
                if (this.f7377i) {
                    this.f7377i = false;
                    q();
                }
            } catch (IOException e10) {
                throw new C0104a(e10, 2000);
            }
        } catch (Throwable th) {
            this.f7375g = null;
            if (this.f7377i) {
                this.f7377i = false;
                q();
            }
            throw th;
        }
    }

    @Override // I1.f
    public Uri f() {
        return this.f7374f;
    }

    @Override // I1.f
    public long g(n nVar) throws C0104a {
        try {
            Uri uri = nVar.f7408a;
            this.f7374f = uri;
            String strSubstring = (String) AbstractC0879a.e(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            r(nVar);
            InputStream inputStreamOpen = this.f7373e.open(strSubstring, 1);
            this.f7375g = inputStreamOpen;
            if (inputStreamOpen.skip(nVar.f7414g) < nVar.f7414g) {
                throw new C0104a(null, 2008);
            }
            long j10 = nVar.f7415h;
            if (j10 != -1) {
                this.f7376h = j10;
            } else {
                long jAvailable = this.f7375g.available();
                this.f7376h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f7376h = -1L;
                }
            }
            this.f7377i = true;
            s(nVar);
            return this.f7376h;
        } catch (C0104a e10) {
            throw e10;
        } catch (IOException e11) {
            throw new C0104a(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // D1.InterfaceC0730l
    public int read(byte[] bArr, int i10, int i11) throws C0104a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f7376h;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new C0104a(e10, 2000);
            }
        }
        int i12 = ((InputStream) Y.l(this.f7375g)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f7376h;
        if (j11 != -1) {
            this.f7376h = j11 - ((long) i12);
        }
        p(i12);
        return i12;
    }
}
