package p179m9;

import L9.s;
import Ma.D;
import Na.AbstractC1199u;
import S9.k;
import U9.f;
import W9.e;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.FileUtils;
import bd.d;
import com.facebook.react.bridge.BaseJavaModule;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.documentpicker.DocumentInfo;
import expo.modules.documentpicker.DocumentPickerOptions;
import expo.modules.documentpicker.DocumentPickerResult;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p026bb.E;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.a0;
import p125ib.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lm9/c;", "LW9/c;", "<init>", "()V", "Landroid/net/Uri;", "documentUri", "", "name", "s", "(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;", "Landroid/content/Intent;", "intent", "LMa/D;", "v", "(Landroid/content/Intent;)V", "u", "uri", "Lexpo/modules/documentpicker/DocumentInfo;", "w", "(Landroid/net/Uri;)Lexpo/modules/documentpicker/DocumentInfo;", "LW9/e;", "d", "()LW9/e;", "LL9/s;", "LL9/s;", "pendingPromise", "", "e", "Z", "copyToCacheDirectory", "Landroid/content/Context;", "t", "()Landroid/content/Context;", "context", "expo-document-picker_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class c extends W9.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private s pendingPromise;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean copyToCacheDirectory = true;

    public static final class a implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f39468q = new a();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return E.m(DocumentPickerOptions.class);
        }
    }

    public static final class b implements Function2 {
        public b() {
        }

        public final void a(Object[] objArr, s sVar) throws e {
            String str;
            p026bb.n.g(objArr, "<destruct>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            DocumentPickerOptions documentPickerOptions = (DocumentPickerOptions) objArr[0];
            if (c.this.pendingPromise != null) {
                throw new e();
            }
            c.this.pendingPromise = sVar;
            c.this.copyToCacheDirectory = documentPickerOptions.getCopyToCacheDirectory();
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", documentPickerOptions.getMultiple());
            if (documentPickerOptions.getType().size() > 1) {
                intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) documentPickerOptions.getType().toArray(new String[0]));
                str = "*/*";
            } else {
                str = documentPickerOptions.getType().get(0);
            }
            intent.setType(str);
            c.this.a().A().startActivityForResult(intent, 4137);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws e {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    /* JADX INFO: renamed from: m9.c$c, reason: collision with other inner class name */
    public static final class C0521c implements Function2 {
        public C0521c() {
        }

        public final void a(Activity activity, k kVar) {
            CodedException unexpectedException;
            CodedException codedException;
            ClipData clipData;
            p026bb.n.g(activity, "sender");
            p026bb.n.g(kVar, "payload");
            int iA = kVar.a();
            int iB = kVar.b();
            Intent intentC = kVar.c();
            if (iA != 4137 || c.this.pendingPromise == null) {
                return;
            }
            s sVar = c.this.pendingPromise;
            p026bb.n.d(sVar);
            if (iB == -1) {
                if (intentC != null) {
                    try {
                        clipData = intentC.getClipData();
                    } catch (Exception e10) {
                        if (e10 instanceof CodedException) {
                            codedException = (CodedException) e10;
                        } else {
                            if (e10 instanceof p053d9.a) {
                                p053d9.a aVar = (p053d9.a) e10;
                                String strA = aVar.a();
                                p026bb.n.f(strA, "getCode(...)");
                                unexpectedException = new CodedException(strA, aVar.getMessage(), aVar.getCause());
                            } else {
                                unexpectedException = new UnexpectedException(e10);
                            }
                            codedException = unexpectedException;
                        }
                        sVar.h(codedException);
                    }
                } else {
                    clipData = null;
                }
                if (clipData != null) {
                    c.this.u(intentC);
                } else {
                    c.this.v(intentC);
                }
            } else {
                sVar.resolve(new DocumentPickerResult(true, null, 2, null));
            }
            c.this.pendingPromise = null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Activity) obj, (k) obj2);
            return D.f10906a;
        }
    }

    private final Uri s(Uri documentUri, String name) throws IOException {
        File file = new File(p109h9.a.b(t().getCacheDir(), "DocumentPicker", d.a(name)));
        InputStream inputStreamOpenInputStream = t().getContentResolver().openInputStream(documentUri);
        try {
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Inputstream for " + documentUri + " was null.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    FileUtils.copy(inputStreamOpenInputStream, fileOutputStream);
                } else {
                    Xa.b.b(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                }
                Xa.c.a(fileOutputStream, null);
                Xa.c.a(inputStreamOpenInputStream, null);
                Uri uriFromFile = Uri.fromFile(file);
                p026bb.n.f(uriFromFile, "fromFile(...)");
                return uriFromFile;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                Xa.c.a(inputStreamOpenInputStream, th3);
                throw th4;
            }
        }
    }

    private final Context t() throws T9.k {
        Context contextY = a().y();
        if (contextY != null) {
            return contextY;
        }
        throw new T9.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(Intent intent) throws d {
        ClipData clipData;
        ClipData.Item itemAt;
        Uri uri;
        ClipData clipData2;
        int itemCount = (intent == null || (clipData2 = intent.getClipData()) == null) ? 0 : clipData2.getItemCount();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < itemCount; i10++) {
            if (intent == null || (clipData = intent.getClipData()) == null || (itemAt = clipData.getItemAt(i10)) == null || (uri = itemAt.getUri()) == null) {
                throw new d();
            }
            arrayList.add(w(uri));
        }
        s sVar = this.pendingPromise;
        if (sVar != null) {
            sVar.resolve(new DocumentPickerResult(false, arrayList, 1, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(Intent intent) throws d {
        Uri data;
        if (intent != null && (data = intent.getData()) != null) {
            D d10 = null;
            DocumentPickerResult documentPickerResult = new DocumentPickerResult(false, AbstractC1199u.e(w(data)), 1, null);
            s sVar = this.pendingPromise;
            if (sVar != null) {
                sVar.resolve(documentPickerResult);
                d10 = D.f10906a;
            }
            if (d10 != null) {
                return;
            }
        }
        throw new d();
    }

    private final DocumentInfo w(Uri uri) throws IOException {
        DocumentInfo documentInfoA = new p179m9.a(t()).a(uri);
        return !this.copyToCacheDirectory ? documentInfoA : DocumentInfo.copy$default(documentInfoA, s(uri, documentInfoA.getName()), null, null, null, 0L, 30, null);
    }

    @Override // W9.c
    public e d() {
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoDocumentPicker");
            a0 a0VarP = dVar.p();
            C1967b c1967b = (C1967b) C1969d.f27873a.a().get(new Pair(E.b(DocumentPickerOptions.class), Boolean.FALSE));
            if (c1967b == null) {
                c1967b = new C1967b(new P(E.b(DocumentPickerOptions.class), false, a.f39468q), a0VarP);
            }
            dVar.n().put("getDocumentAsync", new f("getDocumentAsync", new C1967b[]{c1967b}, new b()));
            Map mapY = dVar.y();
            S9.f fVar = S9.f.ON_ACTIVITY_RESULT;
            mapY.put(fVar, new S9.e(fVar, new C0521c()));
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
