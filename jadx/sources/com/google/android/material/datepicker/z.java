package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public class z implements j {
    public static final Parcelable.Creator<z> CREATOR = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f32461q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Long f32462r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private SimpleDateFormat f32463s;

    class a extends g {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ x f32465y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f32466z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, C2292a c2292a, x xVar, TextInputLayout textInputLayout2) {
            super(str, dateFormat, textInputLayout, c2292a);
            this.f32465y = xVar;
            this.f32466z = textInputLayout2;
        }

        @Override // com.google.android.material.datepicker.g
        void d() {
            z.this.f32461q = this.f32466z.getError();
            this.f32465y.a();
        }

        @Override // com.google.android.material.datepicker.g
        void e(Long l10) {
            if (l10 == null) {
                z.this.d();
            } else {
                z.this.M(l10.longValue());
            }
            z.this.f32461q = null;
            this.f32465y.b(z.this.L());
        }
    }

    class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public z createFromParcel(Parcel parcel) {
            z zVar = new z();
            zVar.f32462r = (Long) parcel.readValue(Long.class.getClassLoader());
            return zVar;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public z[] newArray(int i10) {
            return new z[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.f32462r = null;
    }

    @Override // com.google.android.material.datepicker.j
    public Collection B() {
        return new ArrayList();
    }

    @Override // com.google.android.material.datepicker.j
    public View F(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, C2292a c2292a, x xVar) {
        View viewInflate = layoutInflater.inflate(B7.g.f1518u, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(B7.e.f1449O);
        EditText editText = textInputLayout.getEditText();
        if (com.google.android.material.internal.e.b()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormatF = this.f32463s;
        boolean z10 = simpleDateFormatF != null;
        if (!z10) {
            simpleDateFormatF = C.f();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatF;
        String pattern = z10 ? simpleDateFormat.toPattern() : C.g(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        Long l10 = this.f32462r;
        if (l10 != null) {
            editText.setText(simpleDateFormat.format(l10));
        }
        editText.addTextChangedListener(new a(pattern, simpleDateFormat, textInputLayout, c2292a, xVar, textInputLayout));
        j.E(editText);
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.j
    public boolean H() {
        return this.f32462r != null;
    }

    @Override // com.google.android.material.datepicker.j
    public Collection I() {
        ArrayList arrayList = new ArrayList();
        Long l10 = this.f32462r;
        if (l10 != null) {
            arrayList.add(l10);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.j
    public void M(long j10) {
        this.f32462r = Long.valueOf(j10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.j
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Long L() {
        return this.f32462r;
    }

    @Override // com.google.android.material.datepicker.j
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void C(Long l10) {
        this.f32462r = l10 == null ? null : Long.valueOf(C.a(l10.longValue()));
    }

    @Override // com.google.android.material.datepicker.j
    public int n() {
        return B7.i.f1522C;
    }

    @Override // com.google.android.material.datepicker.j
    public String p(Context context) {
        Resources resources = context.getResources();
        Long l10 = this.f32462r;
        return resources.getString(B7.i.f1568z, l10 == null ? resources.getString(B7.i.f1520A) : k.k(l10.longValue()));
    }

    @Override // com.google.android.material.datepicker.j
    public int q(Context context) {
        return Q7.b.d(context, B7.a.f1293F, r.class.getCanonicalName());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeValue(this.f32462r);
    }

    @Override // com.google.android.material.datepicker.j
    public String y(Context context) {
        Resources resources = context.getResources();
        Long l10 = this.f32462r;
        if (l10 == null) {
            return resources.getString(B7.i.f1523D);
        }
        return resources.getString(B7.i.f1521B, k.k(l10.longValue()));
    }
}
