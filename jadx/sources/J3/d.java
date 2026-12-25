package J3;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class d implements n {
    @Override // J3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a a(File file, int i10, int i11, D3.h hVar) {
        return new n.a(new Y3.c(file), new a(file));
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(File file) {
        return true;
    }

    private static final class a implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final File f7794q;

        a(File file) {
            this.f7794q = file;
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
        public void f(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a aVar) {
            try {
                aVar.e(Z3.a.a(this.f7794q));
            } catch (IOException e10) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e10);
                }
                aVar.c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }

    public static class b implements o {
        @Override // J3.o
        public n c(r rVar) {
            return new d();
        }

        @Override // J3.o
        public void e() {
        }
    }
}
