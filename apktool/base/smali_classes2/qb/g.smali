.class public final Lqb/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ltb/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lqb/g$a;
    }
.end annotation


# static fields
.field public static final d:Lqb/g$a;

.field static final synthetic e:[Lib/k;

.field private static final f:LQb/c;

.field private static final g:LQb/f;

.field private static final h:LQb/b;


# instance fields
.field private final a:Lrb/H;

.field private final b:Lkotlin/jvm/functions/Function1;

.field private final c:Lhc/i;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lbb/x;

    .line 2
    .line 3
    const-class v1, Lqb/g;

    .line 4
    .line 5
    const-string v2, "cloneable"

    .line 6
    .line 7
    const-string v3, "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lbb/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Lbb/E;->j(Lbb/w;)Lib/m;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x1

    .line 18
    new-array v1, v1, [Lib/k;

    .line 19
    .line 20
    aput-object v0, v1, v4

    .line 21
    .line 22
    sput-object v1, Lqb/g;->e:[Lib/k;

    .line 23
    .line 24
    new-instance v0, Lqb/g$a;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-direct {v0, v1}, Lqb/g$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lqb/g;->d:Lqb/g$a;

    .line 31
    .line 32
    sget-object v0, Lob/o;->A:LQb/c;

    .line 33
    .line 34
    sput-object v0, Lqb/g;->f:LQb/c;

    .line 35
    .line 36
    sget-object v0, Lob/o$a;->d:LQb/d;

    .line 37
    .line 38
    invoke-virtual {v0}, LQb/d;->j()LQb/f;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sput-object v1, Lqb/g;->g:LQb/f;

    .line 43
    .line 44
    sget-object v1, LQb/b;->d:LQb/b$a;

    .line 45
    .line 46
    invoke-virtual {v0}, LQb/d;->m()LQb/c;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v1, v0}, LQb/b$a;->c(LQb/c;)LQb/b;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sput-object v0, Lqb/g;->h:LQb/b;

    .line 55
    .line 56
    return-void
.end method

.method public constructor <init>(Lhc/n;Lrb/H;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const-string v0, "storageManager"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "moduleDescriptor"

    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "computeContainingDeclaration"

    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lqb/g;->a:Lrb/H;

    .line 3
    iput-object p3, p0, Lqb/g;->b:Lkotlin/jvm/functions/Function1;

    .line 4
    new-instance p2, Lqb/e;

    invoke-direct {p2, p0, p1}, Lqb/e;-><init>(Lqb/g;Lhc/n;)V

    invoke-interface {p1, p2}, Lhc/n;->c(Lab/a;)Lhc/i;

    move-result-object p1

    iput-object p1, p0, Lqb/g;->c:Lhc/i;

    return-void
.end method

.method public synthetic constructor <init>(Lhc/n;Lrb/H;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    .line 5
    sget-object p3, Lqb/f;->q:Lqb/f;

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lqb/g;-><init>(Lhc/n;Lrb/H;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method private static final d(Lrb/H;)Lob/c;
    .locals 3

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lqb/g;->f:LQb/c;

    .line 7
    .line 8
    invoke-interface {p0, v0}, Lrb/H;->G(LQb/c;)Lrb/V;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0}, Lrb/V;->n0()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    instance-of v2, v1, Lob/c;

    .line 36
    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-static {v0}, LNa/u;->j0(Ljava/util/List;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Lob/c;

    .line 48
    .line 49
    return-object p0
.end method

.method public static final synthetic e()LQb/b;
    .locals 1

    .line 1
    sget-object v0, Lqb/g;->h:LQb/b;

    .line 2
    .line 3
    return-object v0
.end method

.method static synthetic f(Lqb/g;Lhc/n;)Lub/k;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lqb/g;->h(Lqb/g;Lhc/n;)Lub/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic g(Lrb/H;)Lob/c;
    .locals 0

    .line 1
    invoke-static {p0}, Lqb/g;->d(Lrb/H;)Lob/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(Lqb/g;Lhc/n;)Lub/k;
    .locals 9

    .line 1
    new-instance v0, Lub/k;

    .line 2
    .line 3
    iget-object v1, p0, Lqb/g;->b:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    iget-object v2, p0, Lqb/g;->a:Lrb/H;

    .line 6
    .line 7
    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lrb/m;

    .line 12
    .line 13
    sget-object v2, Lqb/g;->g:LQb/f;

    .line 14
    .line 15
    sget-object v3, Lrb/E;->u:Lrb/E;

    .line 16
    .line 17
    sget-object v4, Lrb/f;->s:Lrb/f;

    .line 18
    .line 19
    iget-object p0, p0, Lqb/g;->a:Lrb/H;

    .line 20
    .line 21
    invoke-interface {p0}, Lrb/H;->p()Lob/i;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Lob/i;->i()Lic/d0;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p0}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    sget-object v6, Lrb/h0;->a:Lrb/h0;

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    move-object v8, p1

    .line 37
    invoke-direct/range {v0 .. v8}, Lub/k;-><init>(Lrb/m;LQb/f;Lrb/E;Lrb/f;Ljava/util/Collection;Lrb/h0;ZLhc/n;)V

    .line 38
    .line 39
    .line 40
    new-instance p0, Lqb/a;

    .line 41
    .line 42
    invoke-direct {p0, v8, v0}, Lqb/a;-><init>(Lhc/n;Lrb/e;)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, LNa/X;->d()Ljava/util/Set;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-virtual {v0, p0, p1, v1}, Lub/k;->R0(Lbc/k;Ljava/util/Set;Lrb/d;)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method

.method private final i()Lub/k;
    .locals 3

    .line 1
    iget-object v0, p0, Lqb/g;->c:Lhc/i;

    .line 2
    .line 3
    sget-object v1, Lqb/g;->e:[Lib/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, Lhc/m;->a(Lhc/i;Ljava/lang/Object;Lib/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lub/k;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public a(LQb/c;LQb/f;)Z
    .locals 1

    .line 1
    const-string v0, "packageFqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "name"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lqb/g;->g:LQb/f;

    .line 12
    .line 13
    invoke-static {p2, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    sget-object p2, Lqb/g;->f:LQb/c;

    .line 20
    .line 21
    invoke-static {p1, p2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    return p1
.end method

.method public b(LQb/b;)Lrb/e;
    .locals 1

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lqb/g;->h:LQb/b;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lqb/g;->i()Lub/k;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return-object p1
.end method

.method public c(LQb/c;)Ljava/util/Collection;
    .locals 1

    .line 1
    const-string v0, "packageFqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lqb/g;->f:LQb/c;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lqb/g;->i()Lub/k;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, LNa/X;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Ljava/util/Collection;

    .line 23
    .line 24
    return-object p1

    .line 25
    :cond_0
    invoke-static {}, LNa/X;->d()Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Ljava/util/Collection;

    .line 30
    .line 31
    return-object p1
.end method
