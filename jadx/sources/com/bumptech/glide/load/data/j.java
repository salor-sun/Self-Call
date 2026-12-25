package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j implements d {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final b f28437w = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final J3.h f28438q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f28439r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final b f28440s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private HttpURLConnection f28441t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private InputStream f28442u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile boolean f28443v;

    private static class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.data.j.b
        public HttpURLConnection a(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    interface b {
        HttpURLConnection a(URL url);
    }

    public j(J3.h hVar, int i10) {
        this(hVar, i10, f28437w);
    }

    private HttpURLConnection c(URL url, Map map) throws D3.e {
        try {
            HttpURLConnection httpURLConnectionA = this.f28440s.a(url);
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnectionA.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnectionA.setConnectTimeout(this.f28439r);
            httpURLConnectionA.setReadTimeout(this.f28439r);
            httpURLConnectionA.setUseCaches(false);
            httpURLConnectionA.setDoInput(true);
            httpURLConnectionA.setInstanceFollowRedirects(false);
            return httpURLConnectionA;
        } catch (IOException e10) {
            throw new D3.e("URL.openConnection threw", 0, e10);
        }
    }

    private static int e(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e10) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e10);
            return -1;
        }
    }

    private InputStream g(HttpURLConnection httpURLConnection) throws D3.e {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f28442u = Z3.c.b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.f28442u = httpURLConnection.getInputStream();
            }
            return this.f28442u;
        } catch (IOException e10) {
            throw new D3.e("Failed to obtain InputStream", e(httpURLConnection), e10);
        }
    }

    private static boolean h(int i10) {
        return i10 / 100 == 2;
    }

    private static boolean i(int i10) {
        return i10 / 100 == 3;
    }

    private InputStream j(URL url, int i10, URL url2, Map map) throws D3.e {
        if (i10 >= 5) {
            throw new D3.e("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new D3.e("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionC = c(url, map);
        this.f28441t = httpURLConnectionC;
        try {
            httpURLConnectionC.connect();
            this.f28442u = this.f28441t.getInputStream();
            if (this.f28443v) {
                return null;
            }
            int iE = e(this.f28441t);
            if (h(iE)) {
                return g(this.f28441t);
            }
            if (!i(iE)) {
                if (iE == -1) {
                    throw new D3.e(iE);
                }
                try {
                    throw new D3.e(this.f28441t.getResponseMessage(), iE);
                } catch (IOException e10) {
                    throw new D3.e("Failed to get a response message", iE, e10);
                }
            }
            String headerField = this.f28441t.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new D3.e("Received empty or null redirect url", iE);
            }
            try {
                URL url3 = new URL(url, headerField);
                b();
                return j(url3, i10 + 1, url, map);
            } catch (MalformedURLException e11) {
                throw new D3.e("Bad redirect url: " + headerField, iE, e11);
            }
        } catch (IOException e12) {
            throw new D3.e("Failed to connect or obtain data", e(this.f28441t), e12);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        InputStream inputStream = this.f28442u;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f28441t;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f28441t = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        this.f28443v = true;
    }

    @Override // com.bumptech.glide.load.data.d
    public D3.a d() {
        return D3.a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void f(com.bumptech.glide.h hVar, d.a aVar) {
        long jB = Z3.g.b();
        try {
            aVar.e(j(this.f28438q.i(), 0, null, this.f28438q.e()));
        } catch (IOException e10) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e10);
            }
            aVar.c(e10);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + Z3.g.a(jB));
            }
        }
    }

    j(J3.h hVar, int i10, b bVar) {
        this.f28438q = hVar;
        this.f28439r = i10;
        this.f28440s = bVar;
    }
}
