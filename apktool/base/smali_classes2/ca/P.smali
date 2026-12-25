.class public final Lca/P;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lib/n;


# instance fields
.field private final q:Lib/d;

.field private final r:Z

.field private final s:Lab/a;

.field private t:Lib/n;


# direct methods
.method public constructor <init>(Lib/d;ZLab/a;)V
    .locals 1

    const-string v0, "classifier"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kTypeProvider"

    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lca/P;->q:Lib/d;

    .line 3
    iput-boolean p2, p0, Lca/P;->r:Z

    .line 4
    iput-object p3, p0, Lca/P;->s:Lab/a;

    return-void
.end method

.method public synthetic constructor <init>(Lib/d;ZLab/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    const/4 p2, 0x0

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    return-void
.end method

.method private final g()Lib/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lca/P;->t:Lib/n;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lca/P;->s:Lab/a;

    .line 6
    .line 7
    invoke-interface {v0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lib/n;

    .line 12
    .line 13
    iput-object v0, p0, Lca/P;->t:Lib/n;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lca/P;->t:Lib/n;

    .line 16
    .line 17
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method


# virtual methods
.method public c()Lib/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lca/P;->q:Lib/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic d()Lib/e;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lca/P;->c()Lib/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lca/P;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    invoke-direct {p0}, Lca/P;->g()Lib/n;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_1
    invoke-virtual {p0}, Lca/P;->c()Lib/d;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast p1, Lca/P;

    .line 23
    .line 24
    invoke-virtual {p1}, Lca/P;->c()Lib/d;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v1, v2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, Lca/P;->f()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {p1}, Lca/P;->f()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-ne v1, p1, :cond_2

    .line 43
    .line 44
    return v0

    .line 45
    :cond_2
    const/4 p1, 0x0

    .line 46
    return p1
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lca/P;->r:Z

    .line 2
    .line 3
    return v0
.end method

.method public getAnnotations()Ljava/util/List;
    .locals 1

    .line 1
    invoke-direct {p0}, Lca/P;->g()Lib/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lib/b;->getAnnotations()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lca/P;->c()Lib/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lib/d;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    mul-int/lit8 v0, v0, 0x1f

    .line 10
    .line 11
    invoke-virtual {p0}, Lca/P;->f()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    add-int/2addr v0, v1

    .line 20
    return v0
.end method

.method public n()Ljava/util/List;
    .locals 1

    .line 1
    invoke-direct {p0}, Lca/P;->g()Lib/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lib/n;->n()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lca/P;->g()Lib/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
