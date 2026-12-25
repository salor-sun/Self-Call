package M3;

import android.os.Build;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class x implements D3.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f9626a;

    public x(p pVar) {
        this.f9626a = pVar;
    }

    private boolean e(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    @Override // D3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public F3.v b(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, D3.h hVar) {
        return this.f9626a.e(parcelFileDescriptor, i10, i11, hVar);
    }

    @Override // D3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ParcelFileDescriptor parcelFileDescriptor, D3.h hVar) {
        return e(parcelFileDescriptor) && this.f9626a.o(parcelFileDescriptor);
    }
}
