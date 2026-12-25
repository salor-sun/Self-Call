package p208oa;

import Ma.D;
import Ma.r;
import Qa.e;
import Ra.b;
import Sa.m;
import Xa.c;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p166la.g;
import p166la.j;
import p166la.w;
import p336xc.AbstractC3145i;
import p336xc.AbstractC3179z0;
import p336xc.C3134c0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: oa.a$a, reason: collision with other inner class name */
    static final class C0543a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f40752u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f40753v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Context f40754w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f40755x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ String[] f40756y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ boolean f40757z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0543a(Context context, String str, String[] strArr, boolean z10, e eVar) {
            super(2, eVar);
            this.f40754w = context;
            this.f40755x = str;
            this.f40756y = strArr;
            this.f40757z = z10;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            C0543a c0543a = new C0543a(this.f40754w, this.f40755x, this.f40756y, this.f40757z, eVar);
            c0543a.f40753v = obj;
            return c0543a;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws Exception {
            w wVar;
            b.e();
            if (this.f40752u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            N n10 = (N) this.f40753v;
            ContentResolver contentResolver = this.f40754w.getContentResolver();
            try {
                Cursor cursorQuery = contentResolver.query(j.c(), j.a(), this.f40755x, this.f40756y, null);
                boolean z10 = this.f40757z;
                try {
                    AbstractC3179z0.i(n10.getCoroutineContext());
                    if (cursorQuery == null) {
                        throw new g();
                    }
                    if (cursorQuery.getCount() != 1) {
                        c.a(cursorQuery, null);
                        return null;
                    }
                    cursorQuery.moveToFirst();
                    ArrayList arrayList = new ArrayList();
                    n.d(contentResolver);
                    a.g(contentResolver, cursorQuery, arrayList, 1, 0, z10);
                    c.a(cursorQuery, null);
                    return arrayList;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        c.a(cursorQuery, th);
                        throw th2;
                    }
                }
            } catch (Exception e10) {
                if (e10 instanceof SecurityException) {
                    wVar = new w("Could not get asset: need READ_EXTERNAL_STORAGE permission", e10);
                } else if (e10 instanceof IOException) {
                    wVar = new w("Could not read file " + e10.getMessage(), e10);
                } else {
                    if (!(e10 instanceof UnsupportedOperationException)) {
                        throw e10;
                    }
                    String message = e10.getMessage();
                    if (message == null) {
                        message = "Invalid MediaType";
                    }
                    wVar = new w(message, e10);
                }
                throw wVar;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((C0543a) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0012  */
    public static final String a(int i10) {
        p166la.r rVar;
        if (i10 == 1) {
            rVar = p166la.r.PHOTO;
        } else if (i10 == 2) {
            rVar = p166la.r.AUDIO;
        } else if (i10 == 3) {
            rVar = p166la.r.VIDEO;
        } else if (i10 != 4) {
            rVar = p166la.r.UNKNOWN;
        } else {
            rVar = p166la.r.AUDIO;
        }
        return rVar.f();
    }

    public static final Pair b(ContentResolver contentResolver, androidx.exifinterface.media.a aVar, Cursor cursor, int i10, int i11) throws IOException {
        int iE;
        n.g(contentResolver, "contentResolver");
        n.g(cursor, "cursor");
        String string = cursor.getString(i11);
        if (i10 == 3) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(Uri.parse("file://" + string), "r");
                try {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        MediaMetadataRetriever mediaMetadataRetriever2 = mediaMetadataRetriever;
                        n.d(assetFileDescriptorOpenAssetFileDescriptor);
                        mediaMetadataRetriever2.setDataSource(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                        String strExtractMetadata = mediaMetadataRetriever2.extractMetadata(18);
                        n.d(strExtractMetadata);
                        int i12 = Integer.parseInt(strExtractMetadata);
                        String strExtractMetadata2 = mediaMetadataRetriever2.extractMetadata(19);
                        n.d(strExtractMetadata2);
                        int i13 = Integer.parseInt(strExtractMetadata2);
                        String strExtractMetadata3 = mediaMetadataRetriever2.extractMetadata(24);
                        n.d(strExtractMetadata3);
                        Pair pairF = f(i12, i13, Integer.parseInt(strExtractMetadata3));
                        Ya.a.a(mediaMetadataRetriever, null);
                        c.a(assetFileDescriptorOpenAssetFileDescriptor, null);
                        return pairF;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            Ya.a.a(mediaMetadataRetriever, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        c.a(assetFileDescriptorOpenAssetFileDescriptor, th3);
                        throw th4;
                    }
                }
            } catch (FileNotFoundException e10) {
                Log.e("expo-media-library", "ContentResolver failed to read " + string + ": " + e10.getMessage());
            } catch (NumberFormatException e11) {
                Log.e("expo-media-library", "MediaMetadataRetriever unexpectedly returned non-integer: " + e11.getMessage());
            } catch (RuntimeException e12) {
                Log.e("expo-media-library", "MediaMetadataRetriever finished with unexpected error: " + e12.getMessage());
            }
        }
        int columnIndex = cursor.getColumnIndex(Snapshot.WIDTH);
        int columnIndex2 = cursor.getColumnIndex(Snapshot.HEIGHT);
        int columnIndex3 = cursor.getColumnIndex("orientation");
        int i14 = cursor.getInt(columnIndex);
        int i15 = cursor.getInt(columnIndex2);
        int i16 = cursor.getInt(columnIndex3);
        if (i10 == 1 && (i14 <= 0 || i15 <= 0)) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(string, options);
            int i17 = options.outWidth;
            i15 = options.outHeight;
            i14 = i17;
        }
        if (aVar != null && ((iE = aVar.e("Orientation", 1)) == 5 || iE == 6 || iE == 7 || iE == 8)) {
            i16 = 90;
        }
        return f(i14, i15, i16);
    }

    public static final void c(androidx.exifinterface.media.a aVar, Bundle bundle) {
        n.g(aVar, "exifInterface");
        n.g(bundle, "response");
        Bundle bundle2 = new Bundle();
        for (String[] strArr : j.b()) {
            String str = strArr[0];
            String str2 = strArr[1];
            if (aVar.c(str2) != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1325958191) {
                    if (iHashCode != -891985903) {
                        if (iHashCode == 104431 && str.equals("int")) {
                            bundle2.putInt(str2, aVar.e(str2, 0));
                        }
                    } else if (str.equals("string")) {
                        bundle2.putString(str2, aVar.c(str2));
                    }
                } else if (str.equals("double")) {
                    bundle2.putDouble(str2, aVar.d(str2, 0.0d));
                }
            }
        }
        bundle.putParcelable("exif", bundle2);
    }

    public static final Bundle d(ContentResolver contentResolver, Uri uri) {
        Bundle bundle;
        n.g(contentResolver, "contentResolver");
        n.g(uri, "photoUri");
        try {
            Uri requireOriginal = MediaStore.setRequireOriginal(uri);
            n.f(requireOriginal, "setRequireOriginal(...)");
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(requireOriginal);
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            try {
                double[] dArrI = new androidx.exifinterface.media.a(inputStreamOpenInputStream).i();
                if (dArrI != null) {
                    double d10 = dArrI[0];
                    double d11 = dArrI[1];
                    bundle = new Bundle();
                    bundle.putDouble("latitude", d10);
                    bundle.putDouble("longitude", d11);
                } else {
                    bundle = null;
                }
                c.a(inputStreamOpenInputStream, null);
                return bundle;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    c.a(inputStreamOpenInputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e10) {
            Log.w("expo-media-library", "Could not parse EXIF tags for " + uri);
            e10.printStackTrace();
            return null;
        } catch (UnsupportedOperationException unused) {
            throw new UnsupportedOperationException("Cannot access ExifInterface because of missing ACCESS_MEDIA_LOCATION permission");
        }
    }

    public static final Bundle e(androidx.exifinterface.media.a aVar) {
        n.g(aVar, "exifInterface");
        double[] dArrI = aVar.i();
        if (dArrI == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble("latitude", dArrI[0]);
        bundle.putDouble("longitude", dArrI[1]);
        return bundle;
    }

    public static final Pair f(int i10, int i11, int i12) {
        return Math.abs(i12) % 180 == 90 ? new Pair(Integer.valueOf(i11), Integer.valueOf(i10)) : new Pair(Integer.valueOf(i10), Integer.valueOf(i11));
    }

    public static final void g(ContentResolver contentResolver, Cursor cursor, List list, int i10, int i11, boolean z10) throws IOException {
        androidx.exifinterface.media.a aVar;
        Bundle bundleE;
        n.g(contentResolver, "contentResolver");
        n.g(cursor, "cursor");
        n.g(list, "response");
        int columnIndex = cursor.getColumnIndex("_id");
        int columnIndex2 = cursor.getColumnIndex("_display_name");
        int columnIndex3 = cursor.getColumnIndex("media_type");
        int columnIndex4 = cursor.getColumnIndex("datetaken");
        int columnIndex5 = cursor.getColumnIndex("date_modified");
        int columnIndex6 = cursor.getColumnIndex("duration");
        int columnIndex7 = cursor.getColumnIndex("_data");
        int columnIndex8 = cursor.getColumnIndex("bucket_id");
        if (cursor.moveToPosition(i11)) {
            int i12 = 0;
            while (i12 < i10 && !cursor.isAfterLast()) {
                String string = cursor.getString(columnIndex);
                String string2 = cursor.getString(columnIndex7);
                int i13 = columnIndex;
                StringBuilder sb2 = new StringBuilder();
                int i14 = i12;
                sb2.append("file://");
                sb2.append(string2);
                String string3 = sb2.toString();
                int i15 = cursor.getInt(columnIndex3);
                int i16 = columnIndex3;
                if (z10 && i15 == 1) {
                    try {
                        aVar = new androidx.exifinterface.media.a(string2);
                    } catch (IOException e10) {
                        Log.w("expo-media-library", "Could not parse EXIF tags for " + string3);
                        e10.printStackTrace();
                        aVar = null;
                    }
                } else {
                    aVar = null;
                }
                Pair pairB = b(contentResolver, aVar, cursor, i15, columnIndex7);
                int iIntValue = ((Number) pairB.getFirst()).intValue();
                int i17 = columnIndex7;
                int iIntValue2 = ((Number) pairB.getSecond()).intValue();
                Bundle bundle = new Bundle();
                bundle.putString("id", string);
                bundle.putString("filename", cursor.getString(columnIndex2));
                bundle.putString("uri", string3);
                bundle.putString("mediaType", a(i15));
                int i18 = columnIndex2;
                bundle.putLong(Snapshot.WIDTH, iIntValue);
                bundle.putLong(Snapshot.HEIGHT, iIntValue2);
                bundle.putLong("creationTime", cursor.getLong(columnIndex4));
                bundle.putDouble("modificationTime", cursor.getLong(columnIndex5) * 1000.0d);
                bundle.putDouble("duration", ((double) cursor.getInt(columnIndex6)) / 1000.0d);
                bundle.putString("albumId", cursor.getString(columnIndex8));
                if (z10 && aVar != null) {
                    c(aVar, bundle);
                    if (Build.VERSION.SDK_INT >= 29) {
                        Uri uriWithAppendedPath = Uri.withAppendedPath(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, string);
                        n.d(uriWithAppendedPath);
                        bundleE = d(contentResolver, uriWithAppendedPath);
                    } else {
                        bundleE = e(aVar);
                    }
                    bundle.putParcelable("location", bundleE);
                    bundle.putString("localUri", string3);
                }
                cursor.moveToNext();
                list.add(bundle);
                i12 = i14 + 1;
                columnIndex2 = i18;
                columnIndex = i13;
                columnIndex3 = i16;
                columnIndex7 = i17;
            }
        }
    }

    public static final Object h(Context context, String str, String[] strArr, boolean z10, e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new C0543a(context, str, strArr, z10, null), eVar);
    }
}
