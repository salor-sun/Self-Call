.class public abstract Ls/r0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:[I

.field private static final b:[F

.field private static final c:Ls/t;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [I

    .line 3
    .line 4
    sput-object v1, Ls/r0;->a:[I

    .line 5
    .line 6
    new-array v0, v0, [F

    .line 7
    .line 8
    sput-object v0, Ls/r0;->b:[F

    .line 9
    .line 10
    new-instance v0, Ls/t;

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    new-array v2, v1, [I

    .line 14
    .line 15
    new-array v3, v1, [F

    .line 16
    .line 17
    new-array v4, v1, [F

    .line 18
    .line 19
    new-array v1, v1, [F

    .line 20
    .line 21
    filled-new-array {v4, v1}, [[F

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-direct {v0, v2, v3, v1}, Ls/t;-><init>([I[F[[F)V

    .line 26
    .line 27
    .line 28
    sput-object v0, Ls/r0;->c:Ls/t;

    .line 29
    .line 30
    return-void
.end method

.method public static final synthetic a(Ls/q;FF)Ls/s;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Ls/r0;->b(Ls/q;FF)Ls/s;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Ls/q;FF)Ls/s;
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    new-instance v0, Ls/r0$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, p2}, Ls/r0$a;-><init>(Ls/q;FF)V

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    new-instance p0, Ls/r0$b;

    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Ls/r0$b;-><init>(FF)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method
