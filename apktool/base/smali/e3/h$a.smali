.class public final Le3/h$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le3/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Ljava/util/List;

.field private final b:Ljava/util/List;

.field private final c:Ljava/util/List;

.field private final d:Ljava/util/List;

.field private final e:Ljava/util/List;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Le3/h$a;->a:Ljava/util/List;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Le3/h$a;->b:Ljava/util/List;

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Le3/h$a;->c:Ljava/util/List;

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Le3/h$a;->d:Ljava/util/List;

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Le3/h$a;->e:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Le3/h;)V
    .locals 4

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    invoke-virtual {p1}, Le3/h;->g()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, LNa/u;->W0(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Le3/h$a;->a:Ljava/util/List;

    .line 9
    invoke-virtual {p1}, Le3/h;->i()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, LNa/u;->W0(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Le3/h$a;->b:Ljava/util/List;

    .line 10
    invoke-virtual {p1}, Le3/h;->h()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, LNa/u;->W0(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Le3/h$a;->c:Ljava/util/List;

    .line 11
    invoke-virtual {p1}, Le3/h;->f()Ljava/util/List;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 13
    check-cast v2, Lkotlin/Pair;

    .line 14
    new-instance v3, Le3/e;

    invoke-direct {v3, v2}, Le3/e;-><init>(Lkotlin/Pair;)V

    .line 15
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 16
    :cond_0
    iput-object v1, p0, Le3/h$a;->d:Ljava/util/List;

    .line 17
    invoke-virtual {p1}, Le3/h;->e()Ljava/util/List;

    move-result-object p1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 19
    check-cast v1, Lf3/m$a;

    .line 20
    new-instance v2, Le3/f;

    invoke-direct {v2, v1}, Le3/f;-><init>(Lf3/m$a;)V

    .line 21
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 22
    :cond_1
    iput-object v0, p0, Le3/h$a;->e:Ljava/util/List;

    return-void
.end method

.method public static synthetic a(Lf3/m$a;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, Le3/h$a;->f(Lf3/m$a;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Lf3/m$a;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, Le3/h$a;->l(Lf3/m$a;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(Lkotlin/Pair;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, Le3/h$a;->e(Lkotlin/Pair;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic d(Lh3/j$a;Lib/d;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Le3/h$a;->m(Lh3/j$a;Lib/d;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method private static final e(Lkotlin/Pair;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final f(Lf3/m$a;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final l(Lf3/m$a;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final m(Lh3/j$a;Lib/d;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public final g(Lf3/m$a;)Le3/h$a;
    .locals 2

    .line 1
    iget-object v0, p0, Le3/h$a;->e:Ljava/util/List;

    .line 2
    .line 3
    new-instance v1, Le3/d;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Le3/d;-><init>(Lf3/m$a;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final h(Lh3/j$a;Lib/d;)Le3/h$a;
    .locals 2

    .line 1
    iget-object v0, p0, Le3/h$a;->d:Ljava/util/List;

    .line 2
    .line 3
    new-instance v1, Le3/g;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2}, Le3/g;-><init>(Lh3/j$a;Lib/d;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final i(Li3/c;)Le3/h$a;
    .locals 1

    .line 1
    iget-object v0, p0, Le3/h$a;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final j(Lj3/c;Lib/d;)Le3/h$a;
    .locals 1

    .line 1
    iget-object v0, p0, Le3/h$a;->c:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p1, p2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final k(Lk3/c;Lib/d;)Le3/h$a;
    .locals 1

    .line 1
    iget-object v0, p0, Le3/h$a;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p1, p2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final n(Lab/a;)Le3/h$a;
    .locals 1

    .line 1
    iget-object v0, p0, Le3/h$a;->e:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final o(Lab/a;)Le3/h$a;
    .locals 1

    .line 1
    iget-object v0, p0, Le3/h$a;->d:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final p()Le3/h;
    .locals 7

    .line 1
    new-instance v0, Le3/h;

    .line 2
    .line 3
    iget-object v1, p0, Le3/h$a;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-static {v1}, Lw3/c;->c(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Le3/h$a;->b:Ljava/util/List;

    .line 10
    .line 11
    invoke-static {v2}, Lw3/c;->c(Ljava/util/List;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, Le3/h$a;->c:Ljava/util/List;

    .line 16
    .line 17
    invoke-static {v3}, Lw3/c;->c(Ljava/util/List;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget-object v4, p0, Le3/h$a;->d:Ljava/util/List;

    .line 22
    .line 23
    invoke-static {v4}, Lw3/c;->c(Ljava/util/List;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    iget-object v5, p0, Le3/h$a;->e:Ljava/util/List;

    .line 28
    .line 29
    invoke-static {v5}, Lw3/c;->c(Ljava/util/List;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    const/4 v6, 0x0

    .line 34
    invoke-direct/range {v0 .. v6}, Le3/h;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 35
    .line 36
    .line 37
    return-object v0
.end method

.method public final q()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Le3/h$a;->e:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final r()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Le3/h$a;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method
