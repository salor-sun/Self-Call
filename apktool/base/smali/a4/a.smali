.class public abstract La4/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La4/a$d;,
        La4/a$g;,
        La4/a$e;,
        La4/a$f;
    }
.end annotation


# static fields
.field private static final a:La4/a$g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, La4/a$a;

    .line 2
    .line 3
    invoke-direct {v0}, La4/a$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, La4/a;->a:La4/a$g;

    .line 7
    .line 8
    return-void
.end method

.method private static a(Lf1/e;La4/a$d;)Lf1/e;
    .locals 1

    .line 1
    invoke-static {}, La4/a;->c()La4/a$g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, p1, v0}, La4/a;->b(Lf1/e;La4/a$d;La4/a$g;)Lf1/e;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static b(Lf1/e;La4/a$d;La4/a$g;)Lf1/e;
    .locals 1

    .line 1
    new-instance v0, La4/a$e;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, La4/a$e;-><init>(Lf1/e;La4/a$d;La4/a$g;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static c()La4/a$g;
    .locals 1

    .line 1
    sget-object v0, La4/a;->a:La4/a$g;

    .line 2
    .line 3
    return-object v0
.end method

.method public static d(ILa4/a$d;)Lf1/e;
    .locals 1

    .line 1
    new-instance v0, Lf1/f;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lf1/f;-><init>(I)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p1}, La4/a;->a(Lf1/e;La4/a$d;)Lf1/e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static e()Lf1/e;
    .locals 1

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    invoke-static {v0}, La4/a;->f(I)Lf1/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static f(I)Lf1/e;
    .locals 2

    .line 1
    new-instance v0, Lf1/f;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lf1/f;-><init>(I)V

    .line 4
    .line 5
    .line 6
    new-instance p0, La4/a$b;

    .line 7
    .line 8
    invoke-direct {p0}, La4/a$b;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, La4/a$c;

    .line 12
    .line 13
    invoke-direct {v1}, La4/a$c;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, p0, v1}, La4/a;->b(Lf1/e;La4/a$d;La4/a$g;)Lf1/e;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
