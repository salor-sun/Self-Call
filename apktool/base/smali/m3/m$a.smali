.class public final Lm3/m$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/j$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm3/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Lkotlin/Lazy;

.field private final b:Lkotlin/Lazy;

.field private final c:Ln3/b;


# direct methods
.method public constructor <init>(Lab/a;Lab/a;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {p1}, LMa/j;->b(Lab/a;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Lm3/m$a;->a:Lkotlin/Lazy;

    .line 3
    invoke-static {p2}, LMa/j;->b(Lab/a;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Lm3/m$a;->b:Lkotlin/Lazy;

    .line 4
    invoke-static {p3}, Ln3/c;->a(Lkotlin/jvm/functions/Function1;)Ln3/b;

    move-result-object p1

    iput-object p1, p0, Lm3/m$a;->c:Ln3/b;

    return-void
.end method

.method public synthetic constructor <init>(Lab/a;Lab/a;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    .line 5
    new-instance p2, Lm3/l;

    invoke-direct {p2}, Lm3/l;-><init>()V

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    .line 6
    sget-object p3, Lm3/m$a$a;->z:Lm3/m$a$a;

    .line 7
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lm3/m$a;-><init>(Lab/a;Lab/a;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public static synthetic b()Lm3/b;
    .locals 1

    .line 1
    invoke-static {}, Lm3/m$a;->d()Lm3/b;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic c(Le3/r;)Lg3/a;
    .locals 0

    .line 1
    invoke-static {p0}, Lm3/m$a;->f(Le3/r;)Lg3/a;

    move-result-object p0

    return-object p0
.end method

.method private static final d()Lm3/b;
    .locals 1

    .line 1
    sget-object v0, Lm3/b;->b:Lm3/b;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final f(Le3/r;)Lg3/a;
    .locals 0

    .line 1
    invoke-interface {p0}, Le3/r;->a()Lg3/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final g(Le3/C;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Le3/C;->c()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "http"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1}, Le3/C;->c()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v0, "https"

    .line 18
    .line 19
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    return p1

    .line 28
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 29
    return p1
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;Lq3/o;Le3/r;)Lh3/j;
    .locals 0

    .line 1
    check-cast p1, Le3/C;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lm3/m$a;->e(Le3/C;Lq3/o;Le3/r;)Lh3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public e(Le3/C;Lq3/o;Le3/r;)Lh3/j;
    .locals 7

    .line 1
    invoke-direct {p0, p1}, Lm3/m$a;->g(Le3/C;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    new-instance v0, Lm3/m;

    .line 10
    .line 11
    invoke-virtual {p1}, Le3/C;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v3, p0, Lm3/m$a;->a:Lkotlin/Lazy;

    .line 16
    .line 17
    new-instance p1, Lm3/k;

    .line 18
    .line 19
    invoke-direct {p1, p3}, Lm3/k;-><init>(Le3/r;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1}, LMa/j;->b(Lab/a;)Lkotlin/Lazy;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    iget-object v5, p0, Lm3/m$a;->b:Lkotlin/Lazy;

    .line 27
    .line 28
    iget-object p1, p0, Lm3/m$a;->c:Ln3/b;

    .line 29
    .line 30
    invoke-virtual {p2}, Lq3/o;->c()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object p3

    .line 34
    invoke-virtual {p1, p3}, Ln3/b;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    move-object v6, p1

    .line 39
    check-cast v6, Lm3/d;

    .line 40
    .line 41
    move-object v2, p2

    .line 42
    invoke-direct/range {v0 .. v6}, Lm3/m;-><init>(Ljava/lang/String;Lq3/o;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lm3/d;)V

    .line 43
    .line 44
    .line 45
    return-object v0
.end method
