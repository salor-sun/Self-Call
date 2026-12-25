.class public final LE/p;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LE/p;

.field private static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE/p;

    .line 2
    .line 3
    invoke-direct {v0}, LE/p;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE/p;->a:LE/p;

    .line 7
    .line 8
    const/16 v0, 0x10

    .line 9
    .line 10
    int-to-float v0, v0

    .line 11
    invoke-static {v0}, LK0/h;->j(F)F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    sput v0, LE/p;->b:F

    .line 16
    .line 17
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


# virtual methods
.method public final a()F
    .locals 1

    .line 1
    sget v0, LE/p;->b:F

    .line 2
    .line 3
    return v0
.end method

.method public final b(LG/m;I)J
    .locals 8

    .line 1
    const p2, 0x37305074

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, LG/m;->B(I)V

    .line 5
    .line 6
    .line 7
    sget-object p2, LE/G;->a:LE/G;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p2, p1, v0}, LE/G;->a(LG/m;I)LE/e;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2}, LE/e;->g()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    const/16 v6, 0xe

    .line 19
    .line 20
    const/4 v7, 0x0

    .line 21
    const v2, 0x3ea3d70a    # 0.32f

    .line 22
    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    invoke-static/range {v0 .. v7}, La0/Z;->k(JFFFFILjava/lang/Object;)J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    invoke-interface {p1}, LG/m;->V()V

    .line 32
    .line 33
    .line 34
    return-wide v0
.end method
