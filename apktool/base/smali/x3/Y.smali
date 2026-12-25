.class public final enum Lx3/Y;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum q:Lx3/Y;

.field public static final enum r:Lx3/Y;

.field public static final enum s:Lx3/Y;

.field public static final enum t:Lx3/Y;

.field public static final enum u:Lx3/Y;

.field public static final enum v:Lx3/Y;

.field public static final enum w:Lx3/Y;

.field private static final synthetic x:[Lx3/Y;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Lx3/Y;

    .line 2
    .line 3
    const-string v1, "CANCEL"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lx3/Y;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lx3/Y;->q:Lx3/Y;

    .line 10
    .line 11
    new-instance v1, Lx3/Y;

    .line 12
    .line 13
    const-string v2, "RESTORE"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Lx3/Y;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lx3/Y;->r:Lx3/Y;

    .line 20
    .line 21
    new-instance v2, Lx3/Y;

    .line 22
    .line 23
    const-string v3, "PAUSE"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Lx3/Y;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lx3/Y;->s:Lx3/Y;

    .line 30
    .line 31
    new-instance v3, Lx3/Y;

    .line 32
    .line 33
    const-string v4, "RESUME"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Lx3/Y;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lx3/Y;->t:Lx3/Y;

    .line 40
    .line 41
    new-instance v4, Lx3/Y;

    .line 42
    .line 43
    const-string v5, "FIX_PAYMENT"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Lx3/Y;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v4, Lx3/Y;->u:Lx3/Y;

    .line 50
    .line 51
    new-instance v5, Lx3/Y;

    .line 52
    .line 53
    const-string v6, "CONFIRM_PRICE_CHANGE"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7}, Lx3/Y;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v5, Lx3/Y;->v:Lx3/Y;

    .line 60
    .line 61
    new-instance v6, Lx3/Y;

    .line 62
    .line 63
    const-string v7, "CONFIRM_PRICE_STEP_UP"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8}, Lx3/Y;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v6, Lx3/Y;->w:Lx3/Y;

    .line 70
    .line 71
    filled-new-array/range {v0 .. v6}, [Lx3/Y;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, Lx3/Y;->x:[Lx3/Y;

    .line 76
    .line 77
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static values()[Lx3/Y;
    .locals 1

    .line 1
    sget-object v0, Lx3/Y;->x:[Lx3/Y;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lx3/Y;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lx3/Y;

    .line 8
    .line 9
    return-object v0
.end method
