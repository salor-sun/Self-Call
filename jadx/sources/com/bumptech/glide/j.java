package com.bumptech.glide;

import J3.o;
import J3.t;
import J3.u;
import J3.w;
import J3.y;
import M3.A;
import M3.C;
import M3.C1040a;
import M3.C1041b;
import M3.C1042c;
import M3.E;
import M3.p;
import M3.s;
import M3.v;
import M3.x;
import M3.z;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.module.AppGlideModule;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class j {

    class a implements Z3.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f28369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f28370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f28371c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AppGlideModule f28372d;

        a(c cVar, List list, AppGlideModule appGlideModule) {
            this.f28370b = cVar;
            this.f28371c = list;
            this.f28372d = appGlideModule;
        }

        @Override // Z3.f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i get() {
            if (this.f28369a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            p018b3.a.c("Glide registry");
            this.f28369a = true;
            try {
                return j.a(this.f28370b, this.f28371c, this.f28372d);
            } finally {
                this.f28369a = false;
                p018b3.a.f();
            }
        }
    }

    static i a(c cVar, List list, AppGlideModule appGlideModule) {
        G3.d dVarG = cVar.g();
        G3.b bVarF = cVar.f();
        Context applicationContext = cVar.j().getApplicationContext();
        f fVarF = cVar.j().f();
        i iVar = new i();
        b(applicationContext, iVar, dVarG, bVarF, fVarF);
        c(applicationContext, cVar, iVar, list, appGlideModule);
        return iVar;
    }

    private static void b(Context context, i iVar, G3.d dVar, G3.b bVar, f fVar) {
        D3.j hVar;
        D3.j a10;
        i iVar2;
        iVar.r(new M3.k());
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 27) {
            iVar.r(new s());
        }
        Resources resources = context.getResources();
        List listG = iVar.g();
        Q3.a aVar = new Q3.a(context, listG, dVar, bVar);
        D3.j jVarM = E.m(dVar);
        p pVar = new p(iVar.g(), resources.getDisplayMetrics(), dVar, bVar);
        if (i10 < 28 || !fVar.a(d.b.class)) {
            hVar = new M3.h(pVar);
            a10 = new A(pVar, bVar);
        } else {
            a10 = new v();
            hVar = new M3.i();
        }
        if (i10 >= 28) {
            iVar.e("Animation", InputStream.class, Drawable.class, O3.h.f(listG, bVar));
            iVar.e("Animation", ByteBuffer.class, Drawable.class, O3.h.a(listG, bVar));
        }
        O3.l lVar = new O3.l(context);
        C1042c c1042c = new C1042c(bVar);
        R3.a aVar2 = new R3.a();
        R3.d dVar2 = new R3.d();
        ContentResolver contentResolver = context.getContentResolver();
        iVar.a(ByteBuffer.class, new J3.c()).a(InputStream.class, new u(bVar)).e("Bitmap", ByteBuffer.class, Bitmap.class, hVar).e("Bitmap", InputStream.class, Bitmap.class, a10);
        if (ParcelFileDescriptorRewinder.c()) {
            iVar.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new x(pVar));
        }
        iVar.e("Bitmap", AssetFileDescriptor.class, Bitmap.class, E.c(dVar));
        iVar.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, jVarM).d(Bitmap.class, Bitmap.class, w.a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new C()).b(Bitmap.class, c1042c).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C1040a(resources, hVar)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C1040a(resources, a10)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C1040a(resources, jVarM)).b(BitmapDrawable.class, new C1041b(dVar, c1042c)).e("Animation", InputStream.class, Q3.c.class, new Q3.j(listG, aVar, bVar)).e("Animation", ByteBuffer.class, Q3.c.class, aVar).b(Q3.c.class, new Q3.d()).d(A3.a.class, A3.a.class, w.a.a()).e("Bitmap", A3.a.class, Bitmap.class, new Q3.h(dVar)).c(Uri.class, Drawable.class, lVar).c(Uri.class, Bitmap.class, new z(lVar, dVar)).s(new N3.a.C0162a()).d(File.class, ByteBuffer.class, new J3.d.b()).d(File.class, InputStream.class, new J3.g.e()).c(File.class, File.class, new P3.a()).d(File.class, ParcelFileDescriptor.class, new J3.g.b()).d(File.class, File.class, w.a.a()).s(new com.bumptech.glide.load.data.k.a(bVar));
        if (ParcelFileDescriptorRewinder.c()) {
            iVar2 = iVar;
            iVar2.s(new ParcelFileDescriptorRewinder.a());
        } else {
            iVar2 = iVar;
        }
        o oVarG = J3.f.g(context);
        o oVarC = J3.f.c(context);
        o oVarE = J3.f.e(context);
        Class cls = Integer.TYPE;
        iVar2.d(cls, InputStream.class, oVarG).d(Integer.class, InputStream.class, oVarG).d(cls, AssetFileDescriptor.class, oVarC).d(Integer.class, AssetFileDescriptor.class, oVarC).d(cls, Drawable.class, oVarE).d(Integer.class, Drawable.class, oVarE).d(Uri.class, InputStream.class, t.f(context)).d(Uri.class, AssetFileDescriptor.class, t.e(context));
        J3.s.c cVar = new J3.s.c(resources);
        J3.s.a aVar3 = new J3.s.a(resources);
        J3.s.b bVar2 = new J3.s.b(resources);
        iVar2.d(Integer.class, Uri.class, cVar).d(cls, Uri.class, cVar).d(Integer.class, AssetFileDescriptor.class, aVar3).d(cls, AssetFileDescriptor.class, aVar3).d(Integer.class, InputStream.class, bVar2).d(cls, InputStream.class, bVar2);
        iVar2.d(String.class, InputStream.class, new J3.e.c()).d(Uri.class, InputStream.class, new J3.e.c()).d(String.class, InputStream.class, new J3.v.c()).d(String.class, ParcelFileDescriptor.class, new J3.v.b()).d(String.class, AssetFileDescriptor.class, new J3.v.a()).d(Uri.class, InputStream.class, new J3.a.c(context.getAssets())).d(Uri.class, AssetFileDescriptor.class, new J3.a.b(context.getAssets())).d(Uri.class, InputStream.class, new K3.b.a(context)).d(Uri.class, InputStream.class, new K3.c.a(context));
        if (i10 >= 29) {
            iVar2.d(Uri.class, InputStream.class, new K3.d.c(context));
            iVar2.d(Uri.class, ParcelFileDescriptor.class, new K3.d.b(context));
        }
        iVar2.d(Uri.class, InputStream.class, new J3.x.d(contentResolver)).d(Uri.class, ParcelFileDescriptor.class, new J3.x.b(contentResolver)).d(Uri.class, AssetFileDescriptor.class, new J3.x.a(contentResolver)).d(Uri.class, InputStream.class, new y.a()).d(URL.class, InputStream.class, new K3.g.a()).d(Uri.class, File.class, new J3.l.a(context)).d(J3.h.class, InputStream.class, new K3.a.C0126a()).d(byte[].class, ByteBuffer.class, new J3.b.a()).d(byte[].class, InputStream.class, new J3.b.d()).d(Uri.class, Uri.class, w.a.a()).d(Drawable.class, Drawable.class, w.a.a()).c(Drawable.class, Drawable.class, new O3.m()).t(Bitmap.class, BitmapDrawable.class, new R3.b(resources)).t(Bitmap.class, byte[].class, aVar2).t(Drawable.class, byte[].class, new R3.c(dVar, aVar2, dVar2)).t(Q3.c.class, byte[].class, dVar2);
        D3.j jVarD = E.d(dVar);
        iVar2.c(ByteBuffer.class, Bitmap.class, jVarD);
        iVar2.c(ByteBuffer.class, BitmapDrawable.class, new C1040a(resources, jVarD));
    }

    private static void c(Context context, c cVar, i iVar, List list, AppGlideModule appGlideModule) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            T3.a aVar = (T3.a) it.next();
            try {
                aVar.b(context, cVar, iVar);
            } catch (AbstractMethodError e10) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + aVar.getClass().getName(), e10);
            }
        }
        if (appGlideModule != null) {
            appGlideModule.a(context, cVar, iVar);
        }
    }

    static Z3.f.b d(c cVar, List list, AppGlideModule appGlideModule) {
        return new a(cVar, list, appGlideModule);
    }
}
