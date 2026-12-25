.class public final LE/W;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LE/W;

.field private static final b:Ls/L;

.field private static final c:F


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, LE/W;

    .line 2
    .line 3
    invoke-direct {v0}, LE/W;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE/W;->a:LE/W;

    .line 7
    .line 8
    new-instance v1, Ls/L;

    .line 9
    .line 10
    const/4 v5, 0x7

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-direct/range {v1 .. v6}, Ls/L;-><init>(FFLjava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    .line 17
    .line 18
    sput-object v1, LE/W;->b:Ls/L;

    .line 19
    .line 20
    const/16 v0, 0x7d

    .line 21
    .line 22
    int-to-float v0, v0

    .line 23
    invoke-static {v0}, LK0/h;->j(F)F

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    sput v0, LE/W;->c:F

    .line 28
    .line 29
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

.method public static synthetic c(LE/W;Ljava/util/Set;FFILjava/lang/Object;)LE/H;
    .locals 1

    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 2
    .line 3
    const/high16 v0, 0x41200000    # 10.0f

    .line 4
    .line 5
    if-eqz p5, :cond_0

    .line 6
    .line 7
    move p2, v0

    .line 8
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 9
    .line 10
    if-eqz p4, :cond_1

    .line 11
    .line 12
    move p3, v0

    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, LE/W;->b(Ljava/util/Set;FF)LE/H;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final a()F
    .locals 1

    .line 1
    sget v0, LE/W;->c:F

    .line 2
    .line 3
    return v0
.end method

.method public final b(Ljava/util/Set;FF)LE/H;
    .locals 2

    .line 1
    const-string v0, "anchors"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/Set;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-gt v0, v1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    return-object p1

    .line 15
    :cond_0
    check-cast p1, Ljava/lang/Iterable;

    .line 16
    .line 17
    invoke-static {p1}, LNa/u;->z0(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-static {p1}, LNa/u;->B0(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    sub-float/2addr v0, p1

    .line 40
    new-instance p1, LE/H;

    .line 41
    .line 42
    invoke-direct {p1, v0, p2, p3}, LE/H;-><init>(FFF)V

    .line 43
    .line 44
    .line 45
    return-object p1
.end method
