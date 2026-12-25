.class public final Lcom/google/android/gms/internal/play_billing/M3;
.super Lcom/google/android/gms/internal/play_billing/c2;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/play_billing/B2;


# static fields
.field private static final zzb:Lcom/google/android/gms/internal/play_billing/M3;


# instance fields
.field private zzd:I

.field private zze:Ljava/lang/String;

.field private zzf:I

.field private zzg:Lcom/google/android/gms/internal/play_billing/g2;

.field private zzh:Lcom/google/android/gms/internal/play_billing/h2;

.field private zzi:Lcom/google/android/gms/internal/play_billing/D3;

.field private zzj:Z

.field private zzk:Z

.field private zzl:Lcom/google/android/gms/internal/play_billing/n4;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/play_billing/M3;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/play_billing/M3;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/play_billing/M3;->zzb:Lcom/google/android/gms/internal/play_billing/M3;

    .line 7
    .line 8
    const-class v1, Lcom/google/android/gms/internal/play_billing/M3;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/play_billing/c2;->i(Ljava/lang/Class;Lcom/google/android/gms/internal/play_billing/c2;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/play_billing/c2;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/M3;->zze:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/c2;->w()Lcom/google/android/gms/internal/play_billing/g2;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzg:Lcom/google/android/gms/internal/play_billing/g2;

    .line 13
    .line 14
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/c2;->x()Lcom/google/android/gms/internal/play_billing/h2;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzh:Lcom/google/android/gms/internal/play_billing/h2;

    .line 19
    .line 20
    return-void
.end method

.method public static C()Lcom/google/android/gms/internal/play_billing/J3;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/M3;->zzb:Lcom/google/android/gms/internal/play_billing/M3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/c2;->r()Lcom/google/android/gms/internal/play_billing/a2;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/gms/internal/play_billing/J3;

    .line 8
    .line 9
    return-object v0
.end method

.method static bridge synthetic D()Lcom/google/android/gms/internal/play_billing/M3;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/M3;->zzb:Lcom/google/android/gms/internal/play_billing/M3;

    return-object v0
.end method

.method static synthetic E(Lcom/google/android/gms/internal/play_billing/M3;Lcom/google/android/gms/internal/play_billing/I3;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzg:Lcom/google/android/gms/internal/play_billing/g2;

    .line 5
    .line 6
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/h2;->g()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    add-int/2addr v1, v1

    .line 17
    invoke-interface {v0, v1}, Lcom/google/android/gms/internal/play_billing/g2;->w(I)Lcom/google/android/gms/internal/play_billing/g2;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzg:Lcom/google/android/gms/internal/play_billing/g2;

    .line 22
    .line 23
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzg:Lcom/google/android/gms/internal/play_billing/g2;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/I3;->c()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-interface {p0, p1}, Lcom/google/android/gms/internal/play_billing/g2;->c(I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method static synthetic F(Lcom/google/android/gms/internal/play_billing/M3;Lcom/google/android/gms/internal/play_billing/D3;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzi:Lcom/google/android/gms/internal/play_billing/D3;

    .line 5
    .line 6
    iget p1, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzd:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzd:I

    .line 11
    .line 12
    return-void
.end method

.method static synthetic G(Lcom/google/android/gms/internal/play_billing/M3;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget p1, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzd:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzd:I

    const-string p1, "ProxyBillingBroadcastReceiver"

    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/M3;->zze:Ljava/lang/String;

    return-void
.end method

.method static synthetic H(Lcom/google/android/gms/internal/play_billing/M3;Lcom/google/android/gms/internal/play_billing/n4;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzl:Lcom/google/android/gms/internal/play_billing/n4;

    .line 5
    .line 6
    iget p1, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzd:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzd:I

    .line 11
    .line 12
    return-void
.end method

.method static synthetic I(Lcom/google/android/gms/internal/play_billing/M3;I)V
    .locals 0

    .line 1
    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzf:I

    iget p1, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzd:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lcom/google/android/gms/internal/play_billing/M3;->zzd:I

    return-void
.end method


# virtual methods
.method protected final o(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    add-int/lit8 p1, p1, -0x1

    .line 2
    .line 3
    if-eqz p1, :cond_4

    .line 4
    .line 5
    const/4 p2, 0x2

    .line 6
    if-eq p1, p2, :cond_3

    .line 7
    .line 8
    const/4 p2, 0x3

    .line 9
    if-eq p1, p2, :cond_2

    .line 10
    .line 11
    const/4 p2, 0x4

    .line 12
    const/4 p3, 0x0

    .line 13
    if-eq p1, p2, :cond_1

    .line 14
    .line 15
    const/4 p2, 0x5

    .line 16
    if-ne p1, p2, :cond_0

    .line 17
    .line 18
    sget-object p1, Lcom/google/android/gms/internal/play_billing/M3;->zzb:Lcom/google/android/gms/internal/play_billing/M3;

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    throw p3

    .line 22
    :cond_1
    new-instance p1, Lcom/google/android/gms/internal/play_billing/J3;

    .line 23
    .line 24
    invoke-direct {p1, p3}, Lcom/google/android/gms/internal/play_billing/J3;-><init>(Lcom/google/android/gms/internal/play_billing/L3;)V

    .line 25
    .line 26
    .line 27
    return-object p1

    .line 28
    :cond_2
    new-instance p1, Lcom/google/android/gms/internal/play_billing/M3;

    .line 29
    .line 30
    invoke-direct {p1}, Lcom/google/android/gms/internal/play_billing/M3;-><init>()V

    .line 31
    .line 32
    .line 33
    return-object p1

    .line 34
    :cond_3
    sget-object v3, Lcom/google/android/gms/internal/play_billing/K3;->a:Lcom/google/android/gms/internal/play_billing/f2;

    .line 35
    .line 36
    sget-object v5, Lcom/google/android/gms/internal/play_billing/H3;->a:Lcom/google/android/gms/internal/play_billing/f2;

    .line 37
    .line 38
    const-string v10, "zzk"

    .line 39
    .line 40
    const-string v11, "zzl"

    .line 41
    .line 42
    const-string v0, "zzd"

    .line 43
    .line 44
    const-string v1, "zze"

    .line 45
    .line 46
    const-string v2, "zzf"

    .line 47
    .line 48
    const-string v4, "zzg"

    .line 49
    .line 50
    const-string v6, "zzh"

    .line 51
    .line 52
    const-class v7, Lcom/google/android/gms/internal/play_billing/i4;

    .line 53
    .line 54
    const-string v8, "zzi"

    .line 55
    .line 56
    const-string v9, "zzj"

    .line 57
    .line 58
    filled-new-array/range {v0 .. v11}, [Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    sget-object p2, Lcom/google/android/gms/internal/play_billing/M3;->zzb:Lcom/google/android/gms/internal/play_billing/M3;

    .line 63
    .line 64
    const-string p3, "\u0004\u0008\u0000\u0001\u0001\u0008\u0008\u0000\u0002\u0000\u0001\u1008\u0000\u0002\u180c\u0001\u0003\u082c\u0004\u001b\u0005\u1009\u0002\u0006\u1007\u0003\u0007\u1007\u0004\u0008\u1009\u0005"

    .line 65
    .line 66
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/c2;->A(Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    return-object p1

    .line 71
    :cond_4
    const/4 p1, 0x1

    .line 72
    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    return-object p1
.end method
