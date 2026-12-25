package p075f3;

import Wc.AbstractC1580o;
import Wc.Q;
import android.content.res.AssetFileDescriptor;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.util.concurrent.Callable;
import p026bb.n;
import p229q3.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class S {
    public static final ImageDecoder.Source b(w wVar, o oVar, boolean z10) {
        Q qK0;
        if (wVar.getFileSystem() == AbstractC1580o.f18387b && (qK0 = wVar.K0()) != null) {
            return ImageDecoder.createSource(qK0.toFile());
        }
        w.a metadata = wVar.getMetadata();
        if (metadata instanceof C2394a) {
            return ImageDecoder.createSource(oVar.c().getAssets(), ((C2394a) metadata).a());
        }
        if ((metadata instanceof C2402i) && Build.VERSION.SDK_INT >= 29) {
            try {
                final AssetFileDescriptor assetFileDescriptorA = ((C2402i) metadata).a();
                Os.lseek(assetFileDescriptorA.getFileDescriptor(), assetFileDescriptorA.getStartOffset(), OsConstants.SEEK_SET);
                return ImageDecoder.createSource((Callable<AssetFileDescriptor>) new Callable() { // from class: f3.Q
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return S.c(assetFileDescriptorA);
                    }
                });
            } catch (ErrnoException unused) {
                return null;
            }
        }
        if (metadata instanceof y) {
            y yVar = (y) metadata;
            if (n.c(yVar.a(), oVar.c().getPackageName())) {
                return ImageDecoder.createSource(oVar.c().getResources(), yVar.b());
            }
        }
        if (!(metadata instanceof C2401h)) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30 || !z10 || ((C2401h) metadata).a().isDirect()) {
            return ImageDecoder.createSource(((C2401h) metadata).a());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AssetFileDescriptor c(AssetFileDescriptor assetFileDescriptor) {
        return assetFileDescriptor;
    }
}
