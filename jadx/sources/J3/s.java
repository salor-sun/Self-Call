package J3;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class s implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f7869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f7870b;

    public s(Resources resources, n nVar) {
        this.f7870b = resources;
        this.f7869a = nVar;
    }

    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f7870b.getResourcePackageName(num.intValue()) + '/' + this.f7870b.getResourceTypeName(num.intValue()) + '/' + this.f7870b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e10) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e10);
            return null;
        }
    }

    @Override // J3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a a(Integer num, int i10, int i11, D3.h hVar) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.f7869a.a(uriD, i10, i11, hVar);
    }

    @Override // J3.n
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean b(Integer num) {
        return true;
    }

    public static final class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f7871a;

        public a(Resources resources) {
            this.f7871a = resources;
        }

        @Override // J3.o
        public n c(r rVar) {
            return new s(this.f7871a, rVar.d(Uri.class, AssetFileDescriptor.class));
        }

        @Override // J3.o
        public void e() {
        }
    }

    public static class b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f7872a;

        public b(Resources resources) {
            this.f7872a = resources;
        }

        @Override // J3.o
        public n c(r rVar) {
            return new s(this.f7872a, rVar.d(Uri.class, InputStream.class));
        }

        @Override // J3.o
        public void e() {
        }
    }

    public static class c implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f7873a;

        public c(Resources resources) {
            this.f7873a = resources;
        }

        @Override // J3.o
        public n c(r rVar) {
            return new s(this.f7873a, w.c());
        }

        @Override // J3.o
        public void e() {
        }
    }
}
