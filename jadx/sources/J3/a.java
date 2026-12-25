package J3;

import android.content.res.AssetManager;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class a implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f7784c = 22;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f7785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0114a f7786b;

    /* JADX INFO: renamed from: J3.a$a, reason: collision with other inner class name */
    public interface InterfaceC0114a {
        com.bumptech.glide.load.data.d a(AssetManager assetManager, String str);
    }

    public a(AssetManager assetManager, InterfaceC0114a interfaceC0114a) {
        this.f7785a = assetManager;
        this.f7786b = interfaceC0114a;
    }

    @Override // J3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a a(Uri uri, int i10, int i11, D3.h hVar) {
        return new n.a(new Y3.c(uri), this.f7786b.a(this.f7785a, uri.toString().substring(f7784c)));
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    public static class b implements o, InterfaceC0114a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f7787a;

        public b(AssetManager assetManager) {
            this.f7787a = assetManager;
        }

        @Override // J3.a.InterfaceC0114a
        public com.bumptech.glide.load.data.d a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.h(assetManager, str);
        }

        @Override // J3.o
        public n c(r rVar) {
            return new a(this.f7787a, this);
        }

        @Override // J3.o
        public void e() {
        }
    }

    public static class c implements o, InterfaceC0114a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f7788a;

        public c(AssetManager assetManager) {
            this.f7788a = assetManager;
        }

        @Override // J3.a.InterfaceC0114a
        public com.bumptech.glide.load.data.d a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.m(assetManager, str);
        }

        @Override // J3.o
        public n c(r rVar) {
            return new a(this.f7788a, this);
        }

        @Override // J3.o
        public void e() {
        }
    }
}
