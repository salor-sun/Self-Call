.class public final LE/G;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LE/G;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE/G;

    .line 2
    .line 3
    invoke-direct {v0}, LE/G;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE/G;->a:LE/G;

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


# virtual methods
.method public final a(LG/m;I)LE/e;
    .locals 0

    .line 1
    invoke-static {}, LE/f;->c()LG/W0;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1, p2}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LE/e;

    .line 10
    .line 11
    return-object p1
.end method

.method public final b(LG/m;I)LE/L;
    .locals 0

    .line 1
    invoke-static {}, LE/M;->a()LG/W0;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1, p2}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LE/L;

    .line 10
    .line 11
    return-object p1
.end method

.method public final c(LG/m;I)LE/b0;
    .locals 0

    .line 1
    invoke-static {}, LE/c0;->b()LG/W0;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1, p2}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LE/b0;

    .line 10
    .line 11
    return-object p1
.end method
