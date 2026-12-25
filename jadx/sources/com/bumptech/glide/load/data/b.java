package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f28422q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AssetManager f28423r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Object f28424s;

    public b(AssetManager assetManager, String str) {
        this.f28423r = assetManager;
        this.f28422q = str;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        Object obj = this.f28424s;
        if (obj == null) {
            return;
        }
        try {
            c(obj);
        } catch (IOException unused) {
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

    protected abstract Object e(AssetManager assetManager, String str);

    @Override // com.bumptech.glide.load.data.d
    public void f(com.bumptech.glide.h hVar, d.a aVar) {
        try {
            Object objE = e(this.f28423r, this.f28422q);
            this.f28424s = objE;
            aVar.e(objE);
        } catch (IOException e10) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e10);
            }
            aVar.c(e10);
        }
    }
}
