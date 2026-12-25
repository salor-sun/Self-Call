.class public final Lca/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lib/n;

.field private final b:Lca/a0;

.field private final c:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(Lib/n;Lca/a0;)V
    .locals 1

    const-string v0, "kType"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lca/b;->a:Lib/n;

    .line 3
    iput-object p2, p0, Lca/b;->b:Lca/a0;

    .line 4
    new-instance p1, Lca/a;

    invoke-direct {p1, p0}, Lca/a;-><init>(Lca/b;)V

    invoke-static {p1}, LMa/j;->b(Lab/a;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Lca/b;->c:Lkotlin/Lazy;

    return-void
.end method

.method public synthetic constructor <init>(Lib/n;Lca/a0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    return-void
.end method

.method public static synthetic a(Lca/b;)Lexpo/modules/kotlin/types/b;
    .locals 0

    .line 1
    invoke-static {p0}, Lca/b;->d(Lca/b;)Lexpo/modules/kotlin/types/b;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(Lca/b;Ljava/lang/Object;LL9/c;ZILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 7
    .line 8
    if-eqz p4, :cond_1

    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lca/b;->b(Ljava/lang/Object;LL9/c;Z)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static final d(Lca/b;)Lexpo/modules/kotlin/types/b;
    .locals 2

    .line 1
    iget-object v0, p0, Lca/b;->b:Lca/a0;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lca/b;->a:Lib/n;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lca/a0;->a(Lib/n;)Lexpo/modules/kotlin/types/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-object v0

    .line 15
    :cond_1
    :goto_0
    sget-object v0, Lca/d0;->a:Lca/d0;

    .line 16
    .line 17
    iget-object p0, p0, Lca/b;->a:Lib/n;

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Lca/d0;->a(Lib/n;)Lexpo/modules/kotlin/types/b;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method private final e()Lexpo/modules/kotlin/types/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lca/b;->c:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lexpo/modules/kotlin/types/b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final b(Ljava/lang/Object;LL9/c;Z)Ljava/lang/Object;
    .locals 1

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lca/b;->e()Lexpo/modules/kotlin/types/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lexpo/modules/kotlin/types/b;->b()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    instance-of v0, p1, Lcom/facebook/react/bridge/Dynamic;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-direct {p0}, Lca/b;->e()Lexpo/modules/kotlin/types/b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0, p1, p2, p3}, Lexpo/modules/kotlin/types/b;->a(Ljava/lang/Object;LL9/c;Z)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final f()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 1

    .line 1
    invoke-direct {p0}, Lca/b;->e()Lexpo/modules/kotlin/types/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lexpo/modules/kotlin/types/b;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final g()Lib/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lca/b;->a:Lib/n;

    .line 2
    .line 3
    return-object v0
.end method
