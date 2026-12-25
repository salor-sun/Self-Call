package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.core.view.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1740d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f23434a;

    /* JADX INFO: renamed from: androidx.core.view.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f23435a;

        public a(ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f23435a = new b(clipData, i10);
            } else {
                this.f23435a = new C0320d(clipData, i10);
            }
        }

        public C1740d a() {
            return this.f23435a.build();
        }

        public a b(Bundle bundle) {
            this.f23435a.setExtras(bundle);
            return this;
        }

        public a c(int i10) {
            this.f23435a.d(i10);
            return this;
        }

        public a d(Uri uri) {
            this.f23435a.a(uri);
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$b */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f23436a;

        b(ClipData clipData, int i10) {
            this.f23436a = AbstractC1746g.a(clipData, i10);
        }

        @Override // androidx.core.view.C1740d.c
        public void a(Uri uri) {
            this.f23436a.setLinkUri(uri);
        }

        @Override // androidx.core.view.C1740d.c
        public C1740d build() {
            return new C1740d(new e(this.f23436a.build()));
        }

        @Override // androidx.core.view.C1740d.c
        public void d(int i10) {
            this.f23436a.setFlags(i10);
        }

        @Override // androidx.core.view.C1740d.c
        public void setExtras(Bundle bundle) {
            this.f23436a.setExtras(bundle);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$c */
    private interface c {
        void a(Uri uri);

        C1740d build();

        void d(int i10);

        void setExtras(Bundle bundle);
    }

    /* JADX INFO: renamed from: androidx.core.view.d$d, reason: collision with other inner class name */
    private static final class C0320d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ClipData f23437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f23438b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f23439c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Uri f23440d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f23441e;

        C0320d(ClipData clipData, int i10) {
            this.f23437a = clipData;
            this.f23438b = i10;
        }

        @Override // androidx.core.view.C1740d.c
        public void a(Uri uri) {
            this.f23440d = uri;
        }

        @Override // androidx.core.view.C1740d.c
        public C1740d build() {
            return new C1740d(new g(this));
        }

        @Override // androidx.core.view.C1740d.c
        public void d(int i10) {
            this.f23439c = i10;
        }

        @Override // androidx.core.view.C1740d.c
        public void setExtras(Bundle bundle) {
            this.f23441e = bundle;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$e */
    private static final class e implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo f23442a;

        e(ContentInfo contentInfo) {
            this.f23442a = AbstractC1738c.a(p073f1.g.g(contentInfo));
        }

        @Override // androidx.core.view.C1740d.f
        public int b() {
            return this.f23442a.getFlags();
        }

        @Override // androidx.core.view.C1740d.f
        public int m() {
            return this.f23442a.getSource();
        }

        @Override // androidx.core.view.C1740d.f
        public ContentInfo n() {
            return this.f23442a;
        }

        @Override // androidx.core.view.C1740d.f
        public ClipData o() {
            return this.f23442a.getClip();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f23442a + "}";
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$f */
    private interface f {
        int b();

        int m();

        ContentInfo n();

        ClipData o();
    }

    /* JADX INFO: renamed from: androidx.core.view.d$g */
    private static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClipData f23443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f23444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f23445c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f23446d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Bundle f23447e;

        g(C0320d c0320d) {
            this.f23443a = (ClipData) p073f1.g.g(c0320d.f23437a);
            this.f23444b = p073f1.g.c(c0320d.f23438b, 0, 5, "source");
            this.f23445c = p073f1.g.f(c0320d.f23439c, 1);
            this.f23446d = c0320d.f23440d;
            this.f23447e = c0320d.f23441e;
        }

        @Override // androidx.core.view.C1740d.f
        public int b() {
            return this.f23445c;
        }

        @Override // androidx.core.view.C1740d.f
        public int m() {
            return this.f23444b;
        }

        @Override // androidx.core.view.C1740d.f
        public ContentInfo n() {
            return null;
        }

        @Override // androidx.core.view.C1740d.f
        public ClipData o() {
            return this.f23443a;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ContentInfoCompat{clip=");
            sb2.append(this.f23443a.getDescription());
            sb2.append(", source=");
            sb2.append(C1740d.e(this.f23444b));
            sb2.append(", flags=");
            sb2.append(C1740d.a(this.f23445c));
            if (this.f23446d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f23446d.toString().length() + ")";
            }
            sb2.append(str);
            sb2.append(this.f23447e != null ? ", hasExtras" : "");
            sb2.append("}");
            return sb2.toString();
        }
    }

    C1740d(f fVar) {
        this.f23434a = fVar;
    }

    static String a(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    static String e(int i10) {
        if (i10 == 0) {
            return "SOURCE_APP";
        }
        if (i10 == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i10 == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i10 == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i10 != 4) {
            return i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    public static C1740d g(ContentInfo contentInfo) {
        return new C1740d(new e(contentInfo));
    }

    public ClipData b() {
        return this.f23434a.o();
    }

    public int c() {
        return this.f23434a.b();
    }

    public int d() {
        return this.f23434a.m();
    }

    public ContentInfo f() {
        ContentInfo contentInfoN = this.f23434a.n();
        Objects.requireNonNull(contentInfoN);
        return AbstractC1738c.a(contentInfoN);
    }

    public String toString() {
        return this.f23434a.toString();
    }
}
