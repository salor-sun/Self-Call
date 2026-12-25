package p115i1;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f37519a;

    private interface c {
        Uri a();

        ClipDescription b();

        Object c();

        void d();

        Uri e();
    }

    public f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f37519a = new a(uri, clipDescription, uri2);
        } else {
            this.f37519a = new b(uri, clipDescription, uri2);
        }
    }

    public static f f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new f(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.f37519a.a();
    }

    public ClipDescription b() {
        return this.f37519a.b();
    }

    public Uri c() {
        return this.f37519a.e();
    }

    public void d() {
        this.f37519a.d();
    }

    public Object e() {
        return this.f37519a.c();
    }

    private static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InputContentInfo f37520a;

        a(Object obj) {
            this.f37520a = (InputContentInfo) obj;
        }

        @Override // i1.f.c
        public Uri a() {
            return this.f37520a.getContentUri();
        }

        @Override // i1.f.c
        public ClipDescription b() {
            return this.f37520a.getDescription();
        }

        @Override // i1.f.c
        public Object c() {
            return this.f37520a;
        }

        @Override // i1.f.c
        public void d() {
            this.f37520a.requestPermission();
        }

        @Override // i1.f.c
        public Uri e() {
            return this.f37520a.getLinkUri();
        }

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f37520a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private f(c cVar) {
        this.f37519a = cVar;
    }

    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f37521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ClipDescription f37522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Uri f37523c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f37521a = uri;
            this.f37522b = clipDescription;
            this.f37523c = uri2;
        }

        @Override // i1.f.c
        public Uri a() {
            return this.f37521a;
        }

        @Override // i1.f.c
        public ClipDescription b() {
            return this.f37522b;
        }

        @Override // i1.f.c
        public Object c() {
            return null;
        }

        @Override // i1.f.c
        public Uri e() {
            return this.f37523c;
        }

        @Override // i1.f.c
        public void d() {
        }
    }
}
