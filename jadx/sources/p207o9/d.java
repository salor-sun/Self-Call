package p207o9;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemFile;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements N9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y9.a f40660a;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40661a;

        static {
            int[] iArr = new int[r.values().length];
            try {
                iArr[r.DIRECTORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r.FILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f40661a = iArr;
        }
    }

    public d(Y9.a aVar) {
        n.g(aVar, "appContextProvider");
        this.f40660a = aVar;
    }

    private final ContentResolver d() {
        Context contextY = this.f40660a.a().y();
        if (contextY == null) {
            throw new IllegalArgumentException("React Application Context is null");
        }
        ContentResolver contentResolver = contextY.getContentResolver();
        n.f(contentResolver, "getContentResolver(...)");
        return contentResolver;
    }

    @Override // N9.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Intent b(Context context, e eVar) {
        Intent intent;
        n.g(context, "context");
        n.g(eVar, "input");
        if (eVar.c() == r.FILE) {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            String strB = eVar.b();
            if (strB == null) {
                strB = "*/*";
            }
            intent.setType(strB);
        } else {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        }
        if (Build.VERSION.SDK_INT >= 26) {
            intent.putExtra("android.provider.extra.INITIAL_URI", eVar.a());
        }
        return intent;
    }

    @Override // N9.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public f a(e eVar, int i10, Intent intent) {
        n.g(eVar, "input");
        if (i10 == 0 || intent == null) {
            return f.a.f40665a;
        }
        Uri data = intent.getData();
        int flags = intent.getFlags() & 3;
        if (data != null) {
            d().takePersistableUriPermission(data, flags);
        }
        int i11 = a.f40661a[eVar.c().ordinal()];
        if (i11 == 1) {
            if (data == null) {
                data = Uri.EMPTY;
            }
            n.d(data);
            return new f.b(new FileSystemDirectory(data));
        }
        if (i11 != 2) {
            throw new Ma.n();
        }
        if (data == null) {
            data = Uri.EMPTY;
        }
        n.d(data);
        return new f.b(new FileSystemFile(data));
    }
}
