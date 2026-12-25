package Z8;

import Ma.D;
import Na.AbstractC1199u;
import android.content.ContentProviderOperation;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p026bb.I;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private List f19576A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private List f19577B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private List f19578C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f19579D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private L9.c f19581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f19582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f19583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f19584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f19585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f19586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f19587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f19588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f19589j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f19590k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f19591l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f19592m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f19593n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f19594o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f19595p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f19596q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f19597r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f19598s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f19599t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f19600u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List f19601v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List f19602w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List f19603x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List f19604y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List f19605z;

    public c(String str, L9.c cVar) {
        p026bb.n.g(str, "contactId");
        p026bb.n.g(cVar, "appContext");
        this.f19580a = str;
        this.f19581b = cVar;
        this.f19588i = "person";
        this.f19589j = "";
        this.f19590k = "";
        this.f19591l = "";
        this.f19592m = "";
        this.f19593n = "";
        this.f19594o = "";
        this.f19595p = "";
        this.f19596q = "";
        this.f19597r = "";
        this.f19598s = "";
        this.f19599t = "";
        this.f19601v = new ArrayList();
        this.f19602w = new ArrayList();
        this.f19603x = new ArrayList();
        this.f19604y = new ArrayList();
        this.f19605z = new ArrayList();
        this.f19576A = new ArrayList();
        this.f19577B = new ArrayList();
        this.f19578C = new ArrayList();
    }

    private final byte[] J(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        p026bb.n.f(byteArray, "toByteArray(...)");
        return byteArray;
    }

    private final List[] b() {
        return new List[]{this.f19601v, this.f19602w, this.f19603x, this.f19604y, this.f19605z, this.f19576A, this.f19577B, this.f19578C};
    }

    private final String[] c() {
        return new String[]{"vnd.android.cursor.item/contact_event", "vnd.android.cursor.item/email_v2", "vnd.android.cursor.item/im", "vnd.android.cursor.item/phone_v2", "vnd.android.cursor.item/postal-address_v2", "vnd.android.cursor.item/relation", "vnd.android.cursor.item/website", "vnd.android.cursor.item/nickname"};
    }

    private final ContentProviderOperation j(String str, String str2) {
        ContentProviderOperation contentProviderOperationBuild = ContentProviderOperation.newDelete(ContactsContract.Data.CONTENT_URI).withSelection("mimetype=? AND raw_contact_id=?", new String[]{str, str2}).build();
        p026bb.n.f(contentProviderOperationBuild, "build(...)");
        return contentProviderOperationBuild;
    }

    private final Bitmap l(String str) throws T9.k, IOException {
        Context contextY = this.f19581b.y();
        if (contextY == null) {
            throw new T9.k();
        }
        InputStream inputStreamOpenInputStream = contextY.getContentResolver().openInputStream(Uri.parse(str));
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
            p026bb.n.f(bitmapDecodeStream, "decodeStream(...)");
            Xa.c.a(inputStreamOpenInputStream, null);
            return bitmapDecodeStream;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Xa.c.a(inputStreamOpenInputStream, th);
                throw th2;
            }
        }
    }

    public final void A(List list) {
        p026bb.n.g(list, "<set-?>");
        this.f19604y = list;
    }

    public final void B(String str) {
        this.f19594o = str;
    }

    public final void C(String str) {
        this.f19596q = str;
    }

    public final void D(String str) {
        this.f19595p = str;
    }

    public final void E(String str) {
        this.f19586g = str;
    }

    public final void F(String str) {
        this.f19592m = str;
    }

    public final void G(List list) {
        p026bb.n.g(list, "<set-?>");
        this.f19576A = list;
    }

    public final void H(String str) {
        this.f19593n = str;
    }

    public final void I(List list) {
        p026bb.n.g(list, "<set-?>");
        this.f19577B = list;
    }

    public final ArrayList K() throws T9.k, IOException {
        ArrayList arrayList = new ArrayList();
        ContentProviderOperation.Builder builderWithValue = ContentProviderOperation.newInsert(ContactsContract.RawContacts.CONTENT_URI).withValue("account_type", null).withValue("account_name", null).withValue("starred", Boolean.valueOf(this.f19579D));
        p026bb.n.f(builderWithValue, "withValue(...)");
        arrayList.add(builderWithValue.build());
        Uri uri = ContactsContract.Data.CONTENT_URI;
        ContentProviderOperation.Builder builderWithValue2 = ContentProviderOperation.newInsert(uri).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/name").withValue("data1", this.f19584e).withValue("data2", this.f19589j).withValue("data5", this.f19590k).withValue("data3", this.f19591l).withValue("data7", this.f19594o).withValue("data8", this.f19595p).withValue("data9", this.f19596q).withValue("data4", this.f19592m).withValue("data6", this.f19593n);
        p026bb.n.f(builderWithValue2, "withValue(...)");
        arrayList.add(builderWithValue2.build());
        ContentProviderOperation.Builder builderWithValue3 = ContentProviderOperation.newInsert(uri).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/organization").withValue("data1", this.f19597r).withValue("data4", this.f19599t).withValue("data5", this.f19598s);
        p026bb.n.f(builderWithValue3, "withValue(...)");
        arrayList.add(builderWithValue3.build());
        ContentProviderOperation.Builder builderWithValue4 = ContentProviderOperation.newInsert(uri).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/note").withValue("data1", this.f19600u);
        p026bb.n.f(builderWithValue4, "withValue(...)");
        arrayList.add(builderWithValue4.build());
        builderWithValue4.withYieldAllowed(true);
        String str = this.f19587h;
        if (str == null) {
            str = this.f19586g;
        }
        if (str != null && !p308vc.q.i0(str)) {
            arrayList.add(ContentProviderOperation.newInsert(uri).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/photo").withValue("data15", J(l(str))).build());
        }
        for (List list : b()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((p010a9.a) it.next()).i());
            }
        }
        return arrayList;
    }

    public final Bundle L(Set set) {
        p026bb.n.g(set, "fieldSet");
        Bundle bundle = new Bundle();
        bundle.putString("lookupKey", this.f19583d);
        bundle.putString("id", this.f19580a);
        String str = this.f19584e;
        bundle.putString("name", (str == null || str.length() == 0) ? this.f19589j + " " + this.f19591l : this.f19584e);
        String str2 = this.f19589j;
        if (str2 != null) {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 != null) {
                bundle.putString("firstName", str2);
                D d10 = D.f10906a;
            }
        }
        String str3 = this.f19590k;
        if (str3 != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                bundle.putString("middleName", str3);
                D d11 = D.f10906a;
            }
        }
        String str4 = this.f19591l;
        if (str4 != null) {
            if (str4.length() <= 0) {
                str4 = null;
            }
            if (str4 != null) {
                bundle.putString("lastName", str4);
                D d12 = D.f10906a;
            }
        }
        String str5 = this.f19593n;
        if (str5 != null) {
            if (str5.length() <= 0) {
                str5 = null;
            }
            if (str5 != null) {
                bundle.putString("nameSuffix", str5);
                D d13 = D.f10906a;
            }
        }
        String str6 = this.f19592m;
        if (str6 != null) {
            if (str6.length() <= 0) {
                str6 = null;
            }
            if (str6 != null) {
                bundle.putString("namePrefix", str6);
                D d14 = D.f10906a;
            }
        }
        String str7 = this.f19594o;
        if (str7 != null) {
            if (str7.length() <= 0) {
                str7 = null;
            }
            if (str7 != null) {
                bundle.putString("phoneticFirstName", str7);
                D d15 = D.f10906a;
            }
        }
        String str8 = this.f19596q;
        if (str8 != null) {
            if (str8.length() <= 0) {
                str8 = null;
            }
            if (str8 != null) {
                bundle.putString("phoneticLastName", str8);
                D d16 = D.f10906a;
            }
        }
        String str9 = this.f19595p;
        if (str9 != null) {
            if (str9.length() <= 0) {
                str9 = null;
            }
            if (str9 != null) {
                bundle.putString("phoneticMiddleName", str9);
                D d17 = D.f10906a;
            }
        }
        bundle.putString("contactType", this.f19588i);
        String str10 = this.f19597r;
        if (str10 != null) {
            if (str10.length() <= 0) {
                str10 = null;
            }
            if (str10 != null) {
                bundle.putString("company", str10);
                D d18 = D.f10906a;
            }
        }
        String str11 = this.f19599t;
        if (str11 != null) {
            if (str11.length() <= 0) {
                str11 = null;
            }
            if (str11 != null) {
                bundle.putString("jobTitle", str11);
                D d19 = D.f10906a;
            }
        }
        String str12 = this.f19598s;
        if (str12 != null) {
            if (str12.length() <= 0) {
                str12 = null;
            }
            if (str12 != null) {
                bundle.putString("department", str12);
                D d20 = D.f10906a;
            }
        }
        bundle.putBoolean("imageAvailable", this.f19585f);
        bundle.putBoolean("isFavorite", this.f19579D);
        if (set.contains("image") && this.f19586g != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("uri", this.f19586g);
            D d21 = D.f10906a;
            bundle.putBundle("image", bundle2);
        }
        if (set.contains("rawImage") && this.f19587h != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putString("uri", this.f19587h);
            D d22 = D.f10906a;
            bundle.putBundle("image", bundle3);
        }
        if (set.contains("note") && !TextUtils.isEmpty(this.f19600u)) {
            bundle.putString("note", this.f19600u);
        }
        if (set.contains("phoneNumbers") && this.f19604y.size() > 0) {
            List list = this.f19604y;
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((p010a9.g) it.next()).n());
            }
            bundle.putParcelableArrayList("phoneNumbers", new ArrayList<>(arrayList));
        }
        if (set.contains("emails") && this.f19602w.size() > 0) {
            List list2 = this.f19602w;
            ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((p010a9.d) it2.next()).n());
            }
            bundle.putParcelableArrayList("emails", new ArrayList<>(arrayList2));
        }
        if (set.contains("addresses") && this.f19605z.size() > 0) {
            List list3 = this.f19605z;
            ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(list3, 10));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((p010a9.h) it3.next()).n());
            }
            bundle.putParcelableArrayList("addresses", new ArrayList<>(arrayList3));
        }
        if (set.contains("instantMessageAddresses") && this.f19603x.size() > 0) {
            List list4 = this.f19603x;
            ArrayList arrayList4 = new ArrayList(AbstractC1199u.w(list4, 10));
            Iterator it4 = list4.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((p010a9.f) it4.next()).n());
            }
            bundle.putParcelableArrayList("instantMessageAddresses", new ArrayList<>(arrayList4));
        }
        if (set.contains("urlAddresses") && this.f19577B.size() > 0) {
            List list5 = this.f19577B;
            ArrayList arrayList5 = new ArrayList(AbstractC1199u.w(list5, 10));
            Iterator it5 = list5.iterator();
            while (it5.hasNext()) {
                arrayList5.add(((p010a9.j) it5.next()).n());
            }
            bundle.putParcelableArrayList("urlAddresses", new ArrayList<>(arrayList5));
        }
        if (set.contains("relationships") && this.f19576A.size() > 0) {
            List list6 = this.f19576A;
            ArrayList arrayList6 = new ArrayList(AbstractC1199u.w(list6, 10));
            Iterator it6 = list6.iterator();
            while (it6.hasNext()) {
                arrayList6.add(((p010a9.i) it6.next()).n());
            }
            bundle.putParcelableArrayList("relationships", new ArrayList<>(arrayList6));
        }
        boolean z10 = false;
        if (this.f19578C.size() > 0) {
            boolean zContains = set.contains("nickname");
            boolean zContains2 = set.contains("maidenName");
            int size = this.f19578C.size();
            for (int i10 = 0; i10 < size; i10++) {
                p010a9.e eVar = (p010a9.e) this.f19578C.get(i10);
                String strE = eVar.e();
                String strK = eVar.k();
                if (zContains2 && strK != null && p026bb.n.c(strK, "maidenName") && !TextUtils.isEmpty(strE)) {
                    bundle.putString(strK, strE);
                }
                if (zContains && strK != null && p026bb.n.c(strK, "nickname") && !TextUtils.isEmpty(strE)) {
                    bundle.putString(strK, strE);
                }
            }
        }
        boolean zContains3 = set.contains("birthday");
        boolean zContains4 = set.contains("dates");
        if (zContains4 || zContains3) {
            ArrayList<? extends Parcelable> arrayList7 = new ArrayList<>();
            ArrayList<? extends Parcelable> arrayList8 = new ArrayList<>();
            for (p010a9.c cVar : this.f19601v) {
                Calendar calendar = Calendar.getInstance();
                Bundle bundle4 = new Bundle();
                String strE2 = cVar.e();
                String strK2 = cVar.k();
                Bundle bundle5 = new Bundle();
                bundle5.putString("type", strK2);
                bundle5.putString("value", strE2);
                arrayList7.add(bundle5);
                try {
                    p026bb.n.d(strE2);
                    boolean zN = p308vc.q.N(strE2, "--", z10, 2, null);
                    if (zN) {
                        Date date = new SimpleDateFormat("--MM-dd", Locale.US).parse(strE2);
                        p026bb.n.d(date);
                        calendar.setTime(date);
                    } else {
                        Date date2 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(strE2);
                        p026bb.n.d(date2);
                        calendar.setTime(date2);
                    }
                    if (!zN) {
                        bundle4.putInt("year", calendar.get(1));
                    }
                    bundle4.putInt("month", calendar.get(2));
                    bundle4.putInt("day", calendar.get(5));
                    bundle4.putString("format", "gregorian");
                    if (zContains3 && strK2 != null && p026bb.n.c(strK2, "birthday")) {
                        bundle.putBundle("birthday", bundle4);
                        D d23 = D.f10906a;
                    } else {
                        bundle4.putString("label", strK2);
                        arrayList8.add(bundle4);
                    }
                } catch (Exception e10) {
                    Log.w("Contact", e10.toString());
                }
                z10 = false;
            }
            if (zContains4 && arrayList8.size() > 0) {
                bundle.putParcelableArrayList("dates", arrayList8);
            }
            if (arrayList7.size() > 0) {
                bundle.putParcelableArrayList("rawDates", arrayList7);
            }
        }
        return bundle;
    }

    public final ArrayList M() throws T9.k, IOException {
        I i10 = I.f27321a;
        String str = String.format("%s=? AND %s=?", Arrays.copyOf(new Object[]{"contact_id", "mimetype"}, 2));
        p026bb.n.f(str, "format(...)");
        String[] strArr = {this.f19580a, "vnd.android.cursor.item/name"};
        ArrayList arrayList = new ArrayList();
        Uri uri = ContactsContract.Data.CONTENT_URI;
        ContentProviderOperation.Builder builderWithValue = ContentProviderOperation.newUpdate(uri).withSelection(str, strArr).withValue("data1", this.f19584e).withValue("data2", this.f19589j).withValue("data5", this.f19590k).withValue("data3", this.f19591l).withValue("data7", this.f19594o).withValue("data8", this.f19595p).withValue("data9", this.f19596q).withValue("data4", this.f19592m).withValue("data6", this.f19593n);
        p026bb.n.f(builderWithValue, "withValue(...)");
        arrayList.add(builderWithValue.build());
        ContentProviderOperation.Builder builderWithValue2 = ContentProviderOperation.newUpdate(uri).withSelection(str, strArr).withValue("data1", this.f19597r).withValue("data4", this.f19599t).withValue("data5", this.f19598s);
        p026bb.n.f(builderWithValue2, "withValue(...)");
        arrayList.add(builderWithValue2.build());
        ContentProviderOperation.Builder builderWithValue3 = ContentProviderOperation.newUpdate(uri).withSelection(str, new String[]{this.f19580a, "vnd.android.cursor.item/note"}).withValue("data1", this.f19600u);
        p026bb.n.f(builderWithValue3, "withValue(...)");
        arrayList.add(builderWithValue3.build());
        builderWithValue3.withYieldAllowed(true);
        String str2 = this.f19587h;
        if (str2 == null) {
            str2 = this.f19586g;
        }
        if (str2 != null && !p308vc.q.i0(str2)) {
            Bitmap bitmapL = l(str2);
            arrayList.add(ContentProviderOperation.newDelete(uri).withSelection(str, new String[]{this.f19582c, "vnd.android.cursor.item/photo"}).build());
            arrayList.add(ContentProviderOperation.newInsert(uri).withValue("raw_contact_id", this.f19582c).withValue("mimetype", "vnd.android.cursor.item/photo").withValue("data15", J(bitmapL)).build());
        }
        ContentProviderOperation.Builder builderWithValue4 = ContentProviderOperation.newUpdate(ContactsContract.Contacts.CONTENT_URI).withSelection("_id=?", new String[]{this.f19580a}).withValue("starred", Integer.valueOf(this.f19579D ? 1 : 0));
        p026bb.n.f(builderWithValue4, "withValue(...)");
        arrayList.add(builderWithValue4.build());
        String str3 = this.f19582c;
        if (str3 != null) {
            for (String str4 : c()) {
                arrayList.add(j(str4, str3));
            }
        }
        for (List list : b()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((p010a9.a) it.next()).j(this.f19582c));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(Cursor cursor) {
        p026bb.n.g(cursor, "cursor");
        this.f19582c = cursor.getString(cursor.getColumnIndexOrThrow("raw_contact_id"));
        String string = cursor.getString(cursor.getColumnIndexOrThrow("mimetype"));
        String string2 = cursor.getString(cursor.getColumnIndexOrThrow("display_name"));
        boolean z10 = false;
        this.f19579D = cursor.getInt(cursor.getColumnIndexOrThrow("starred")) == 1;
        if (!TextUtils.isEmpty(string2) && TextUtils.isEmpty(this.f19584e)) {
            this.f19584e = string2;
        }
        if (TextUtils.isEmpty(this.f19587h)) {
            String string3 = cursor.getString(cursor.getColumnIndexOrThrow("photo_uri"));
            if (!TextUtils.isEmpty(string3)) {
                this.f19585f = true;
                this.f19587h = string3;
            }
        }
        if (TextUtils.isEmpty(this.f19586g)) {
            String string4 = cursor.getString(cursor.getColumnIndexOrThrow("photo_thumb_uri"));
            if (!TextUtils.isEmpty(string4)) {
                this.f19585f = true;
                this.f19586g = string4;
            }
        }
        if (string != null) {
            switch (string.hashCode()) {
                case -1569536764:
                    if (string.equals("vnd.android.cursor.item/email_v2")) {
                        p010a9.d dVar = new p010a9.d();
                        dVar.a(cursor);
                        this.f19602w.add(dVar);
                    }
                    break;
                case -1328682538:
                    if (string.equals("vnd.android.cursor.item/contact_event")) {
                        p010a9.c cVar = new p010a9.c();
                        cVar.a(cursor);
                        this.f19601v.add(cVar);
                    }
                    break;
                case -1079224304:
                    if (string.equals("vnd.android.cursor.item/name")) {
                        this.f19583d = cursor.getString(cursor.getColumnIndexOrThrow("lookup"));
                        this.f19589j = cursor.getString(cursor.getColumnIndexOrThrow("data2"));
                        this.f19590k = cursor.getString(cursor.getColumnIndexOrThrow("data5"));
                        this.f19591l = cursor.getString(cursor.getColumnIndexOrThrow("data3"));
                        this.f19592m = cursor.getString(cursor.getColumnIndexOrThrow("data4"));
                        this.f19593n = cursor.getString(cursor.getColumnIndexOrThrow("data6"));
                        this.f19594o = cursor.getString(cursor.getColumnIndexOrThrow("data7"));
                        this.f19595p = cursor.getString(cursor.getColumnIndexOrThrow("data8"));
                        this.f19596q = cursor.getString(cursor.getColumnIndexOrThrow("data9"));
                    }
                    break;
                case -1079210633:
                    if (string.equals("vnd.android.cursor.item/note")) {
                        this.f19600u = cursor.getString(cursor.getColumnIndexOrThrow("data1"));
                    }
                    break;
                case -601229436:
                    if (string.equals("vnd.android.cursor.item/postal-address_v2")) {
                        p010a9.h hVar = new p010a9.h();
                        hVar.a(cursor);
                        this.f19605z.add(hVar);
                    }
                    break;
                case 456415478:
                    if (string.equals("vnd.android.cursor.item/website")) {
                        p010a9.j jVar = new p010a9.j();
                        jVar.a(cursor);
                        this.f19577B.add(jVar);
                    }
                    break;
                case 684173810:
                    if (string.equals("vnd.android.cursor.item/phone_v2")) {
                        p010a9.g gVar = new p010a9.g();
                        gVar.a(cursor);
                        this.f19604y.add(gVar);
                    }
                    break;
                case 689862072:
                    if (string.equals("vnd.android.cursor.item/organization")) {
                        this.f19597r = cursor.getString(cursor.getColumnIndexOrThrow("data1"));
                        this.f19599t = cursor.getString(cursor.getColumnIndexOrThrow("data4"));
                        this.f19598s = cursor.getString(cursor.getColumnIndexOrThrow("data5"));
                    }
                    break;
                case 950831081:
                    if (string.equals("vnd.android.cursor.item/im")) {
                        p010a9.f fVar = new p010a9.f();
                        fVar.a(cursor);
                        this.f19603x.add(fVar);
                    }
                    break;
                case 1409846529:
                    if (string.equals("vnd.android.cursor.item/relation")) {
                        p010a9.i iVar = new p010a9.i();
                        iVar.a(cursor);
                        this.f19576A.add(iVar);
                    }
                    break;
                case 2034973555:
                    if (string.equals("vnd.android.cursor.item/nickname")) {
                        p010a9.e eVar = new p010a9.e();
                        eVar.a(cursor);
                        this.f19578C.add(eVar);
                    }
                    break;
            }
        }
        String str = this.f19597r;
        String str2 = "person";
        if (str != null && !p026bb.n.c(str, "")) {
            String str3 = this.f19589j;
            boolean z11 = (str3 == null || p026bb.n.c(str3, "")) ? false : true;
            String str4 = this.f19590k;
            boolean z12 = (str4 == null || p026bb.n.c(str4, "")) ? false : true;
            String str5 = this.f19591l;
            if (str5 != null && !p026bb.n.c(str5, "")) {
                z10 = true;
            }
            if (!z11 && !z12 && !z10) {
                str2 = "company";
            }
        }
        this.f19588i = str2;
    }

    public final String d() {
        return this.f19580a;
    }

    public final ArrayList e() throws T9.k, IOException {
        ArrayList arrayList = new ArrayList();
        ContentValues contentValues = new ContentValues();
        contentValues.put("mimetype", "vnd.android.cursor.item/identity");
        contentValues.put("data2", this.f19589j);
        contentValues.put("data5", this.f19590k);
        contentValues.put("data3", this.f19591l);
        contentValues.put("data4", this.f19592m);
        contentValues.put("data6", this.f19593n);
        contentValues.put("data7", this.f19594o);
        contentValues.put("data8", this.f19595p);
        contentValues.put("data9", this.f19596q);
        arrayList.add(contentValues);
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("mimetype", "vnd.android.cursor.item/organization");
        contentValues2.put("data1", this.f19597r);
        contentValues2.put("data4", this.f19599t);
        contentValues2.put("data5", this.f19598s);
        arrayList.add(contentValues2);
        ContentValues contentValues3 = new ContentValues();
        contentValues3.put("mimetype", "vnd.android.cursor.item/note");
        contentValues3.put("data1", this.f19600u);
        arrayList.add(contentValues3);
        String str = this.f19586g;
        if (str != null && !p308vc.q.i0(str)) {
            Bitmap bitmapL = l(str);
            ContentValues contentValues4 = new ContentValues();
            contentValues4.put("mimetype", "vnd.android.cursor.item/photo");
            contentValues4.put("data15", J(bitmapL));
            arrayList.add(contentValues4);
        }
        String str2 = this.f19587h;
        if (str2 != null && !p308vc.q.i0(str2)) {
            Bitmap bitmapL2 = l(str2);
            ContentValues contentValues5 = new ContentValues();
            contentValues5.put("mimetype", "vnd.android.cursor.item/photo");
            contentValues5.put("data15", J(bitmapL2));
            arrayList.add(contentValues5);
        }
        ContentValues contentValues6 = new ContentValues();
        contentValues6.put("isFavorite", Integer.valueOf(this.f19579D ? 1 : 0));
        arrayList.add(contentValues6);
        for (List list : b()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((p010a9.a) it.next()).d());
            }
        }
        return arrayList;
    }

    public final List f() {
        return this.f19601v;
    }

    public final String g() {
        String str;
        String str2 = this.f19584e;
        if (str2 != null || (str = this.f19589j) == null) {
            return str2;
        }
        String str3 = this.f19591l;
        if (str3 == null) {
            return str;
        }
        I i10 = I.f27321a;
        String str4 = String.format("%s %s", Arrays.copyOf(new Object[]{str, str3}, 2));
        p026bb.n.f(str4, "format(...)");
        int length = str4.length() - 1;
        int i11 = 0;
        boolean z10 = false;
        while (i11 <= length) {
            boolean z11 = p026bb.n.h(str4.charAt(!z10 ? i11 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i11++;
            } else {
                z10 = true;
            }
        }
        return str4.subSequence(i11, length + 1).toString();
    }

    public final String h() {
        String str = this.f19589j;
        if (str == null) {
            str = this.f19584e;
            if (str == null) {
                return "";
            }
            p026bb.n.d(str);
        }
        return str;
    }

    public final String i() {
        String str = this.f19591l;
        if (str == null) {
            str = this.f19584e;
            if (str == null) {
                return "";
            }
            p026bb.n.d(str);
        }
        return str;
    }

    public final String k() {
        return this.f19583d;
    }

    public final void m(List list) {
        p026bb.n.g(list, "<set-?>");
        this.f19605z = list;
    }

    public final void n(String str) {
        this.f19597r = str;
    }

    public final void o(List list) {
        p026bb.n.g(list, "<set-?>");
        this.f19601v = list;
    }

    public final void p(String str) {
        this.f19598s = str;
    }

    public final void q(List list) {
        p026bb.n.g(list, "<set-?>");
        this.f19602w = list;
    }

    public final void r(List list) {
        p026bb.n.g(list, "<set-?>");
        this.f19578C = list;
    }

    public final void s(boolean z10) {
        this.f19579D = z10;
    }

    public final void t(String str) {
        this.f19589j = str;
    }

    public final void u(boolean z10) {
        this.f19585f = z10;
    }

    public final void v(List list) {
        p026bb.n.g(list, "<set-?>");
        this.f19603x = list;
    }

    public final void w(String str) {
        this.f19599t = str;
    }

    public final void x(String str) {
        this.f19591l = str;
    }

    public final void y(String str) {
        this.f19590k = str;
    }

    public final void z(String str) {
        this.f19600u = str;
    }
}
