.class public final Lexpo/modules/medialibrary/next/objects/asset/Asset;
.super Lexpo/modules/kotlin/sharedobjects/SharedObject;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0086@\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0008H\u0086@\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0010\u0010\r\u001a\u00020\u000cH\u0086@\u00a2\u0006\u0004\u0008\r\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0004\u0008\u000f\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0004\u0008\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0004\u0008\u0012\u0010\nJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0008H\u0086@\u00a2\u0006\u0004\u0008\u0013\u0010\nJ\u0010\u0010\u0014\u001a\u00020\u0002H\u0086@\u00a2\u0006\u0004\u0008\u0014\u0010\nJ\u0010\u0010\u0016\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0004\u0008\u0016\u0010\nJ\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0004\u0008\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0004\u0008\u001d\u0010\nR\"\u0010\"\u001a\u0010\u0012\u000c\u0012\n \u001f*\u0004\u0018\u00010\u00040\u00040\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010!R\u001b\u0010(\u001a\u00020#8FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R\u0011\u0010\u0003\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008)\u0010*\u00a8\u0006+"
    }
    d2 = {
        "Lexpo/modules/medialibrary/next/objects/asset/Asset;",
        "Lexpo/modules/kotlin/sharedobjects/SharedObject;",
        "Landroid/net/Uri;",
        "contentUri",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Landroid/net/Uri;Landroid/content/Context;)V",
        "",
        "o0",
        "(LQa/e;)Ljava/lang/Object;",
        "p0",
        "",
        "r0",
        "",
        "v0",
        "N0",
        "Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;",
        "x0",
        "G0",
        "M0",
        "LAa/a;",
        "B0",
        "LAa/b;",
        "relativePath",
        "LMa/D;",
        "Q0",
        "(Ljava/lang/String;LQa/e;)Ljava/lang/Object;",
        "W",
        "Y",
        "Ljava/lang/ref/WeakReference;",
        "kotlin.jvm.PlatformType",
        "s",
        "Ljava/lang/ref/WeakReference;",
        "contextRef",
        "Lwa/a;",
        "t",
        "Lkotlin/Lazy;",
        "a0",
        "()Lwa/a;",
        "assetDelegate",
        "b0",
        "()Landroid/net/Uri;",
        "expo-media-library_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final s:Ljava/lang/ref/WeakReference;

.field private final t:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(Landroid/net/Uri;Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string v0, "contentUri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {p0, v0, v1, v0}, Lexpo/modules/kotlin/sharedobjects/SharedObject;-><init>(LL9/x;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    invoke-direct {v0, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lexpo/modules/medialibrary/next/objects/asset/Asset;->s:Ljava/lang/ref/WeakReference;

    .line 22
    .line 23
    new-instance p2, Lva/a;

    .line 24
    .line 25
    invoke-direct {p2, p1, p0}, Lva/a;-><init>(Landroid/net/Uri;Lexpo/modules/medialibrary/next/objects/asset/Asset;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p2}, LMa/j;->b(Lab/a;)Lkotlin/Lazy;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lexpo/modules/medialibrary/next/objects/asset/Asset;->t:Lkotlin/Lazy;

    .line 33
    .line 34
    return-void
.end method

.method public static synthetic T(Landroid/net/Uri;Lexpo/modules/medialibrary/next/objects/asset/Asset;)Lwa/a;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->U(Landroid/net/Uri;Lexpo/modules/medialibrary/next/objects/asset/Asset;)Lwa/a;

    move-result-object p0

    return-object p0
.end method

.method private static final U(Landroid/net/Uri;Lexpo/modules/medialibrary/next/objects/asset/Asset;)Lwa/a;
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lwa/g;

    .line 8
    .line 9
    iget-object p1, p1, Lexpo/modules/medialibrary/next/objects/asset/Asset;->s:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    invoke-static {p1}, Lsa/c;->a(Ljava/lang/ref/WeakReference;)Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {v0, p0, p1}, Lwa/g;-><init>(Landroid/net/Uri;Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    new-instance v0, Lwa/d;

    .line 20
    .line 21
    iget-object p1, p1, Lexpo/modules/medialibrary/next/objects/asset/Asset;->s:Ljava/lang/ref/WeakReference;

    .line 22
    .line 23
    invoke-static {p1}, Lsa/c;->a(Ljava/lang/ref/WeakReference;)Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-direct {v0, p0, p1}, Lwa/d;-><init>(Landroid/net/Uri;Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method


# virtual methods
.method public final B0(LQa/e;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, Lexpo/modules/medialibrary/next/objects/asset/Asset$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lexpo/modules/medialibrary/next/objects/asset/Asset$c;

    .line 7
    .line 8
    iget v1, v0, Lexpo/modules/medialibrary/next/objects/asset/Asset$c;->v:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lexpo/modules/medialibrary/next/objects/asset/Asset$c;->v:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lexpo/modules/medialibrary/next/objects/asset/Asset$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lexpo/modules/medialibrary/next/objects/asset/Asset$c;-><init>(Lexpo/modules/medialibrary/next/objects/asset/Asset;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lexpo/modules/medialibrary/next/objects/asset/Asset$c;->t:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lexpo/modules/medialibrary/next/objects/asset/Asset$c;->v:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    check-cast p1, LAa/a;

    .line 42
    .line 43
    invoke-virtual {p1}, LAa/a;->m()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->a0()Lwa/a;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput v3, v0, Lexpo/modules/medialibrary/next/objects/asset/Asset$c;->v:I

    .line 64
    .line 65
    invoke-interface {p1, v0}, Lwa/a;->g(LQa/e;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-ne p1, v1, :cond_3

    .line 70
    .line 71
    return-object v1

    .line 72
    :cond_3
    :goto_1
    check-cast p1, Ljava/lang/String;

    .line 73
    .line 74
    return-object p1
.end method

.method public final G0(LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->a0()Lwa/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lwa/a;->k(LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final M0(LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->a0()Lwa/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lwa/a;->e(LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final N0(LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->a0()Lwa/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lwa/a;->l(LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final Q0(Ljava/lang/String;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lexpo/modules/medialibrary/next/objects/asset/Asset$d;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v2}, Lexpo/modules/medialibrary/next/objects/asset/Asset$d;-><init>(Lexpo/modules/medialibrary/next/objects/asset/Asset;Ljava/lang/String;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p2}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    if-ne p1, p2, :cond_0

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 23
    .line 24
    return-object p1
.end method

.method public final W(Ljava/lang/String;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lexpo/modules/medialibrary/next/objects/asset/Asset$a;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v2}, Lexpo/modules/medialibrary/next/objects/asset/Asset$a;-><init>(Lexpo/modules/medialibrary/next/objects/asset/Asset;Ljava/lang/String;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p2}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final Y(LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lexpo/modules/medialibrary/next/objects/asset/Asset$b;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lexpo/modules/medialibrary/next/objects/asset/Asset$b;-><init>(Lexpo/modules/medialibrary/next/objects/asset/Asset;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p1}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 23
    .line 24
    return-object p1
.end method

.method public final a0()Lwa/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/medialibrary/next/objects/asset/Asset;->t:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lwa/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final b0()Landroid/net/Uri;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->a0()Lwa/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lwa/a;->a()Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final o0(LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->a0()Lwa/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lwa/a;->d(LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final p0(LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->a0()Lwa/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lwa/a;->i(LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final r0(LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->a0()Lwa/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lwa/a;->h(LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final v0(LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->a0()Lwa/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lwa/a;->b(LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final x0(LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->a0()Lwa/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lwa/a;->m(LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
