package p103h3;

import Na.AbstractC1199u;
import Qa.e;
import Wc.K;
import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.io.FileNotFoundException;
import java.util.List;
import p026bb.n;
import p061e3.C;
import p061e3.D;
import p061e3.E;
import p061e3.r;
import p075f3.C2402i;
import p075f3.EnumC2403j;
import p075f3.x;
import p229q3.o;

/* JADX INFO: loaded from: classes.dex */
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f37070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f37071b;

    public static final class a implements j.a {
        private final boolean c(C c10) {
            return n.c(c10.c(), "content");
        }

        @Override // h3.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(C c10, o oVar, r rVar) {
            if (c(c10)) {
                return new g(c10, oVar);
            }
            return null;
        }
    }

    public g(C c10, o oVar) {
        this.f37070a = c10;
        this.f37071b = oVar;
    }

    private final Bundle d() {
        p243r3.a aVarB = this.f37071b.k().b();
        p243r3.a.C0562a c0562a = aVarB instanceof p243r3.a.C0562a ? (p243r3.a.C0562a) aVarB : null;
        if (c0562a == null) {
            return null;
        }
        int iF = c0562a.f();
        p243r3.a aVarA = this.f37071b.k().a();
        p243r3.a.C0562a c0562a2 = aVarA instanceof p243r3.a.C0562a ? (p243r3.a.C0562a) aVarA : null;
        if (c0562a2 == null) {
            return null;
        }
        int iF2 = c0562a2.f();
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("android.content.extra.SIZE", new Point(iF, iF2));
        return bundle;
    }

    @Override // p103h3.j
    public Object a(e eVar) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        Uri uriA = E.a(this.f37070a);
        ContentResolver contentResolver = this.f37071b.c().getContentResolver();
        if (b(this.f37070a)) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriA, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with '" + uriA + "'.").toString());
            }
        } else if (Build.VERSION.SDK_INT < 29 || !c(this.f37070a)) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriA, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new IllegalStateException(("Unable to open '" + uriA + "'.").toString());
            }
        } else {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFile(uriA, "image/*", d(), null);
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new IllegalStateException(("Unable to find a music thumbnail associated with '" + uriA + "'.").toString());
            }
        }
        return new o(x.a(K.d(K.l(assetFileDescriptorOpenAssetFileDescriptor.createInputStream())), this.f37071b.g(), new C2402i(this.f37070a, assetFileDescriptorOpenAssetFileDescriptor)), contentResolver.getType(uriA), EnumC2403j.DISK);
    }

    public final boolean b(C c10) {
        return n.c(c10.a(), "com.android.contacts") && n.c(AbstractC1199u.x0(D.f(c10)), "display_photo");
    }

    public final boolean c(C c10) {
        List listF;
        int size;
        return n.c(c10.a(), "media") && (size = (listF = D.f(c10)).size()) >= 3 && n.c(listF.get(size + (-3)), "audio") && n.c(listF.get(size + (-2)), "albums");
    }
}
