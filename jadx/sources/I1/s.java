package I1;

import G1.AbstractC0879a;
import G1.Y;
import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public final class s extends AbstractC0927b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RandomAccessFile f7469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f7470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f7471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f7472h;

    public static class a extends k {
        public a(Throwable th, int i10) {
            super(th, i10);
        }

        public a(String str, Throwable th, int i10) {
            super(str, th, i10);
        }
    }

    public s() {
        super(false);
    }

    private static RandomAccessFile t(Uri uri) throws a {
        try {
            return new RandomAccessFile((String) AbstractC0879a.e(uri.getPath()), "r");
        } catch (FileNotFoundException e10) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new a(e10, ((e10.getCause() instanceof ErrnoException) && ((ErrnoException) e10.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005);
            }
            throw new a(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e10, 1004);
        } catch (SecurityException e11) {
            throw new a(e11, 2006);
        } catch (RuntimeException e12) {
            throw new a(e12, 2000);
        }
    }

    @Override // I1.f
    public void close() {
        this.f7470f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f7469e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f7469e = null;
                if (this.f7472h) {
                    this.f7472h = false;
                    q();
                }
            } catch (IOException e10) {
                throw new a(e10, 2000);
            }
        } catch (Throwable th) {
            this.f7469e = null;
            if (this.f7472h) {
                this.f7472h = false;
                q();
            }
            throw th;
        }
    }

    @Override // I1.f
    public Uri f() {
        return this.f7470f;
    }

    @Override // I1.f
    public long g(n nVar) throws a {
        Uri uri = nVar.f7408a;
        this.f7470f = uri;
        r(nVar);
        RandomAccessFile randomAccessFileT = t(uri);
        this.f7469e = randomAccessFileT;
        try {
            randomAccessFileT.seek(nVar.f7414g);
            long length = nVar.f7415h;
            if (length == -1) {
                length = this.f7469e.length() - nVar.f7414g;
            }
            this.f7471g = length;
            if (length < 0) {
                throw new a(null, null, 2008);
            }
            this.f7472h = true;
            s(nVar);
            return this.f7471g;
        } catch (IOException e10) {
            throw new a(e10, 2000);
        }
    }

    @Override // D1.InterfaceC0730l
    public int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        if (this.f7471g == 0) {
            return -1;
        }
        try {
            int i12 = ((RandomAccessFile) Y.l(this.f7469e)).read(bArr, i10, (int) Math.min(this.f7471g, i11));
            if (i12 > 0) {
                this.f7471g -= (long) i12;
                p(i12);
            }
            return i12;
        } catch (IOException e10) {
            throw new a(e10, 2000);
        }
    }
}
