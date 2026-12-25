package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class l implements d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Uri f28446q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ContentResolver f28447r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Object f28448s;

    public l(ContentResolver contentResolver, Uri uri) {
        this.f28447r = contentResolver;
        this.f28446q = uri;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        Object obj = this.f28448s;
        if (obj != null) {
            try {
                c(obj);
            } catch (IOException unused) {
            }
        }
    }

    protected abstract void c(Object obj);

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.data.d
    public D3.a d() {
        return D3.a.LOCAL;
    }

    protected abstract Object e(Uri uri, ContentResolver contentResolver);

    @Override // com.bumptech.glide.load.data.d
    public final void f(com.bumptech.glide.h hVar, d.a aVar) {
        try {
            Object objE = e(this.f28446q, this.f28447r);
            this.f28448s = objE;
            aVar.e(objE);
        } catch (FileNotFoundException e10) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e10);
            }
            aVar.c(e10);
        }
    }
}
