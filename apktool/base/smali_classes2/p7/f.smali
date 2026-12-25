.class public Lp7/f;
.super Lq7/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lp7/f;",
            ">;"
        }
    .end annotation
.end field

.field static final E:[Lcom/google/android/gms/common/api/Scope;

.field static final F:[Lm7/c;


# instance fields
.field final A:Z

.field final B:I

.field C:Z

.field private final D:Ljava/lang/String;

.field final q:I

.field final r:I

.field final s:I

.field t:Ljava/lang/String;

.field u:Landroid/os/IBinder;

.field v:[Lcom/google/android/gms/common/api/Scope;

.field w:Landroid/os/Bundle;

.field x:Landroid/accounts/Account;

.field y:[Lm7/c;

.field z:[Lm7/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lp7/Z;

    .line 2
    .line 3
    invoke-direct {v0}, Lp7/Z;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lp7/f;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v1, v0, [Lcom/google/android/gms/common/api/Scope;

    .line 10
    .line 11
    sput-object v1, Lp7/f;->E:[Lcom/google/android/gms/common/api/Scope;

    .line 12
    .line 13
    new-array v0, v0, [Lm7/c;

    .line 14
    .line 15
    sput-object v0, Lp7/f;->F:[Lm7/c;

    .line 16
    .line 17
    return-void
.end method

.method constructor <init>(IIILjava/lang/String;Landroid/os/IBinder;[Lcom/google/android/gms/common/api/Scope;Landroid/os/Bundle;Landroid/accounts/Account;[Lm7/c;[Lm7/c;ZIZLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lq7/a;-><init>()V

    if-nez p6, :cond_0

    sget-object p6, Lp7/f;->E:[Lcom/google/android/gms/common/api/Scope;

    :cond_0
    if-nez p7, :cond_1

    new-instance p7, Landroid/os/Bundle;

    invoke-direct {p7}, Landroid/os/Bundle;-><init>()V

    :cond_1
    if-nez p9, :cond_2

    sget-object p9, Lp7/f;->F:[Lm7/c;

    :cond_2
    if-nez p10, :cond_3

    sget-object p10, Lp7/f;->F:[Lm7/c;

    :cond_3
    iput p1, p0, Lp7/f;->q:I

    iput p2, p0, Lp7/f;->r:I

    iput p3, p0, Lp7/f;->s:I

    .line 2
    const-string p2, "com.google.android.gms"

    invoke-virtual {p2, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_4

    iput-object p2, p0, Lp7/f;->t:Ljava/lang/String;

    goto :goto_0

    .line 3
    :cond_4
    iput-object p4, p0, Lp7/f;->t:Ljava/lang/String;

    :goto_0
    const/4 p2, 0x2

    if-ge p1, p2, :cond_6

    if-eqz p5, :cond_5

    .line 4
    invoke-static {p5}, Lp7/i$a;->x(Landroid/os/IBinder;)Lp7/i;

    move-result-object p1

    .line 5
    invoke-static {p1}, Lp7/a;->z(Lp7/i;)Landroid/accounts/Account;

    move-result-object p1

    goto :goto_1

    :cond_5
    const/4 p1, 0x0

    :goto_1
    iput-object p1, p0, Lp7/f;->x:Landroid/accounts/Account;

    goto :goto_2

    :cond_6
    iput-object p5, p0, Lp7/f;->u:Landroid/os/IBinder;

    iput-object p8, p0, Lp7/f;->x:Landroid/accounts/Account;

    :goto_2
    iput-object p6, p0, Lp7/f;->v:[Lcom/google/android/gms/common/api/Scope;

    iput-object p7, p0, Lp7/f;->w:Landroid/os/Bundle;

    iput-object p9, p0, Lp7/f;->y:[Lm7/c;

    iput-object p10, p0, Lp7/f;->z:[Lm7/c;

    iput-boolean p11, p0, Lp7/f;->A:Z

    iput p12, p0, Lp7/f;->B:I

    iput-boolean p13, p0, Lp7/f;->C:Z

    iput-object p14, p0, Lp7/f;->D:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lp7/f;->D:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lp7/Z;->a(Lp7/f;Landroid/os/Parcel;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
