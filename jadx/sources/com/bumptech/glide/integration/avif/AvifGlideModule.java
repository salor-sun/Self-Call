package com.bumptech.glide.integration.avif;

import B3.a;
import T3.b;
import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.c;
import com.bumptech.glide.i;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class AvifGlideModule extends b {
    @Override // T3.b
    public void a(Context context, c cVar, i iVar) {
        a aVar = new a(cVar.g());
        iVar.o(ByteBuffer.class, Bitmap.class, aVar);
        iVar.o(InputStream.class, Bitmap.class, new B3.b(iVar.g(), aVar, cVar.f()));
    }
}
