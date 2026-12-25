package Q3;

import F3.v;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class j implements D3.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f13674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D3.j f13675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G3.b f13676c;

    public j(List list, D3.j jVar, G3.b bVar) {
        this.f13674a = list;
        this.f13675b = jVar;
        this.f13676c = bVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException e10) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e10);
            return null;
        }
    }

    @Override // D3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(InputStream inputStream, int i10, int i11, D3.h hVar) {
        byte[] bArrE = e(inputStream);
        if (bArrE == null) {
            return null;
        }
        return this.f13675b.b(ByteBuffer.wrap(bArrE), i10, i11, hVar);
    }

    @Override // D3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, D3.h hVar) {
        return !((Boolean) hVar.c(i.f13673b)).booleanValue() && com.bumptech.glide.load.a.f(this.f13674a, inputStream, this.f13676c) == ImageHeaderParser.ImageType.GIF;
    }
}
