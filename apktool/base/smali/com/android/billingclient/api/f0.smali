.class abstract Lcom/android/billingclient/api/f0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static a:Z = false

.field private static b:J = 0xbb8L

.field private static c:J = 0x7530L

.field private static d:I = 0x3

.field private static volatile e:Z = true


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method static a()I
    .locals 1

    .line 1
    sget v0, Lcom/android/billingclient/api/f0;->d:I

    return v0
.end method

.method static b()J
    .locals 2

    .line 1
    sget-wide v0, Lcom/android/billingclient/api/f0;->c:J

    return-wide v0
.end method

.method static c()J
    .locals 2

    .line 1
    sget-wide v0, Lcom/android/billingclient/api/f0;->b:J

    return-wide v0
.end method

.method static d(J)V
    .locals 0

    .line 1
    sput-wide p0, Lcom/android/billingclient/api/f0;->c:J

    return-void
.end method

.method static e(I)V
    .locals 0

    .line 1
    sput p0, Lcom/android/billingclient/api/f0;->d:I

    return-void
.end method

.method static f(J)V
    .locals 0

    .line 1
    sput-wide p0, Lcom/android/billingclient/api/f0;->b:J

    return-void
.end method

.method static g(Z)V
    .locals 0

    .line 1
    sput-boolean p0, Lcom/android/billingclient/api/f0;->a:Z

    return-void
.end method

.method static h(Z)V
    .locals 0

    .line 1
    sput-boolean p0, Lcom/android/billingclient/api/f0;->e:Z

    return-void
.end method

.method static i()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/android/billingclient/api/f0;->e:Z

    return v0
.end method

.method static j()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/android/billingclient/api/f0;->a:Z

    return v0
.end method
