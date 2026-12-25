package J3;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class f implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f7801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f7802b;

    private interface e {
        Class a();

        void b(Object obj);

        Object d(Resources.Theme theme, Resources resources, int i10);
    }

    f(Context context, e eVar) {
        this.f7801a = context.getApplicationContext();
        this.f7802b = eVar;
    }

    public static o c(Context context) {
        return new a(context);
    }

    public static o e(Context context) {
        return new b(context);
    }

    public static o g(Context context) {
        return new c(context);
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public n.a a(Integer num, int i10, int i11, D3.h hVar) {
        Resources.Theme theme = (Resources.Theme) hVar.c(O3.l.f12258b);
        return new n.a(new Y3.c(num), new d(theme, theme != null ? theme.getResources() : this.f7801a.getResources(), this.f7802b, num.intValue()));
    }

    @Override // J3.n
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean b(Integer num) {
        return true;
    }

    private static final class a implements o, e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f7803a;

        a(Context context) {
            this.f7803a = context;
        }

        @Override // J3.f.e
        public Class a() {
            return AssetFileDescriptor.class;
        }

        @Override // J3.o
        public n c(r rVar) {
            return new f(this.f7803a, this);
        }

        @Override // J3.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // J3.f.e
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AssetFileDescriptor d(Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResourceFd(i10);
        }

        @Override // J3.o
        public void e() {
        }
    }

    private static final class b implements o, e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f7804a;

        b(Context context) {
            this.f7804a = context;
        }

        @Override // J3.f.e
        public Class a() {
            return Drawable.class;
        }

        @Override // J3.o
        public n c(r rVar) {
            return new f(this.f7804a, this);
        }

        @Override // J3.f.e
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Drawable d(Resources.Theme theme, Resources resources, int i10) {
            return O3.i.a(this.f7804a, i10, theme);
        }

        @Override // J3.o
        public void e() {
        }

        @Override // J3.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(Drawable drawable) {
        }
    }

    private static final class c implements o, e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f7805a;

        c(Context context) {
            this.f7805a = context;
        }

        @Override // J3.f.e
        public Class a() {
            return InputStream.class;
        }

        @Override // J3.o
        public n c(r rVar) {
            return new f(this.f7805a, this);
        }

        @Override // J3.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // J3.f.e
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public InputStream d(Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResource(i10);
        }

        @Override // J3.o
        public void e() {
        }
    }

    private static final class d implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Resources.Theme f7806q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Resources f7807r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final e f7808s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final int f7809t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Object f7810u;

        d(Resources.Theme theme, Resources resources, e eVar, int i10) {
            this.f7806q = theme;
            this.f7807r = resources;
            this.f7808s = eVar;
            this.f7809t = i10;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return this.f7808s.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            Object obj = this.f7810u;
            if (obj != null) {
                try {
                    this.f7808s.b(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public D3.a d() {
            return D3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void f(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a aVar) {
            try {
                Object objD = this.f7808s.d(this.f7806q, this.f7807r, this.f7809t);
                this.f7810u = objD;
                aVar.e(objD);
            } catch (Resources.NotFoundException e10) {
                aVar.c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
