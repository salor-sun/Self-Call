.class public final LE/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LE/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE/i;

    .line 2
    .line 3
    invoke-direct {v0}, LE/i;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE/i;->a:LE/i;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final a(FFLG/m;I)F
    .locals 4

    .line 1
    const p4, -0x595ccbd5

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, p4}, LG/m;->B(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, LE/k;->a()LG/W0;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    invoke-interface {p3, p4}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p4

    .line 15
    check-cast p4, La0/Z;

    .line 16
    .line 17
    invoke-virtual {p4}, La0/Z;->u()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    sget-object p4, LE/G;->a:LE/G;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-virtual {p4, p3, v2}, LE/G;->a(LG/m;I)LE/e;

    .line 25
    .line 26
    .line 27
    move-result-object p4

    .line 28
    invoke-virtual {p4}, LE/e;->m()Z

    .line 29
    .line 30
    .line 31
    move-result p4

    .line 32
    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    .line 33
    .line 34
    if-eqz p4, :cond_0

    .line 35
    .line 36
    invoke-static {v0, v1}, La0/b0;->f(J)F

    .line 37
    .line 38
    .line 39
    move-result p4

    .line 40
    float-to-double v0, p4

    .line 41
    cmpl-double p4, v0, v2

    .line 42
    .line 43
    if-lez p4, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-static {v0, v1}, La0/b0;->f(J)F

    .line 47
    .line 48
    .line 49
    move-result p4

    .line 50
    float-to-double v0, p4

    .line 51
    cmpg-double p4, v0, v2

    .line 52
    .line 53
    if-gez p4, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    move p1, p2

    .line 57
    :goto_0
    invoke-interface {p3}, LG/m;->V()V

    .line 58
    .line 59
    .line 60
    return p1
.end method


# virtual methods
.method public final b(LG/m;I)F
    .locals 1

    .line 1
    const v0, -0x26db188d

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, LG/m;->B(I)V

    .line 5
    .line 6
    .line 7
    shl-int/lit8 p2, p2, 0x6

    .line 8
    .line 9
    and-int/lit16 p2, p2, 0x380

    .line 10
    .line 11
    or-int/lit8 p2, p2, 0x36

    .line 12
    .line 13
    const v0, 0x3ec28f5c    # 0.38f

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, v0, v0, p1, p2}, LE/i;->a(FFLG/m;I)F

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    invoke-interface {p1}, LG/m;->V()V

    .line 21
    .line 22
    .line 23
    return p2
.end method

.method public final c(LG/m;I)F
    .locals 2

    .line 1
    const v0, -0x4dcc71a1

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, LG/m;->B(I)V

    .line 5
    .line 6
    .line 7
    shl-int/lit8 p2, p2, 0x6

    .line 8
    .line 9
    and-int/lit16 p2, p2, 0x380

    .line 10
    .line 11
    or-int/lit8 p2, p2, 0x36

    .line 12
    .line 13
    const/high16 v0, 0x3f800000    # 1.0f

    .line 14
    .line 15
    const v1, 0x3f5eb852    # 0.87f

    .line 16
    .line 17
    .line 18
    invoke-direct {p0, v0, v1, p1, p2}, LE/i;->a(FFLG/m;I)F

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    invoke-interface {p1}, LG/m;->V()V

    .line 23
    .line 24
    .line 25
    return p2
.end method
