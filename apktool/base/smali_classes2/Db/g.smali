.class public final LDb/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lsb/h;


# instance fields
.field private final q:LDb/k;

.field private final r:LHb/d;

.field private final s:Z

.field private final t:Lhc/h;


# direct methods
.method public constructor <init>(LDb/k;LHb/d;Z)V
    .locals 1

    const-string v0, "c"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotationOwner"

    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LDb/g;->q:LDb/k;

    .line 3
    iput-object p2, p0, LDb/g;->r:LHb/d;

    .line 4
    iput-boolean p3, p0, LDb/g;->s:Z

    .line 5
    invoke-virtual {p1}, LDb/k;->a()LDb/d;

    move-result-object p1

    invoke-virtual {p1}, LDb/d;->u()Lhc/n;

    move-result-object p1

    new-instance p2, LDb/f;

    invoke-direct {p2, p0}, LDb/f;-><init>(LDb/g;)V

    invoke-interface {p1, p2}, Lhc/n;->e(Lkotlin/jvm/functions/Function1;)Lhc/h;

    move-result-object p1

    iput-object p1, p0, LDb/g;->t:Lhc/h;

    return-void
.end method

.method public synthetic constructor <init>(LDb/k;LHb/d;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, LDb/g;-><init>(LDb/k;LHb/d;Z)V

    return-void
.end method

.method static synthetic a(LDb/g;LHb/a;)Lsb/c;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LDb/g;->b(LDb/g;LHb/a;)Lsb/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(LDb/g;LHb/a;)Lsb/c;
    .locals 2

    .line 1
    const-string v0, "annotation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LBb/d;->a:LBb/d;

    .line 7
    .line 8
    iget-object v1, p0, LDb/g;->q:LDb/k;

    .line 9
    .line 10
    iget-boolean p0, p0, LDb/g;->s:Z

    .line 11
    .line 12
    invoke-virtual {v0, p1, v1, p0}, LBb/d;->e(LHb/a;LDb/k;Z)Lsb/c;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method


# virtual methods
.method public h(LQb/c;)Lsb/c;
    .locals 3

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LDb/g;->r:LHb/d;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LHb/d;->h(LQb/c;)LHb/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, LDb/g;->t:Lhc/h;

    .line 15
    .line 16
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lsb/c;

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-object v0

    .line 26
    :cond_1
    :goto_0
    sget-object v0, LBb/d;->a:LBb/d;

    .line 27
    .line 28
    iget-object v1, p0, LDb/g;->r:LHb/d;

    .line 29
    .line 30
    iget-object v2, p0, LDb/g;->q:LDb/k;

    .line 31
    .line 32
    invoke-virtual {v0, p1, v1, v2}, LBb/d;->a(LQb/c;LHb/d;LDb/k;)Lsb/c;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    iget-object v0, p0, LDb/g;->r:LHb/d;

    .line 2
    .line 3
    invoke-interface {v0}, LHb/d;->getAnnotations()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LDb/g;->r:LHb/d;

    .line 14
    .line 15
    invoke-interface {v0}, LHb/d;->G()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 5

    .line 1
    iget-object v0, p0, LDb/g;->r:LHb/d;

    .line 2
    .line 3
    invoke-interface {v0}, LHb/d;->getAnnotations()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Iterable;

    .line 8
    .line 9
    invoke-static {v0}, LNa/u;->Z(Ljava/lang/Iterable;)Luc/i;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LDb/g;->t:Lhc/h;

    .line 14
    .line 15
    invoke-static {v0, v1}, Luc/l;->J(Luc/i;Lkotlin/jvm/functions/Function1;)Luc/i;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v1, LBb/d;->a:LBb/d;

    .line 20
    .line 21
    sget-object v2, Lob/o$a;->y:LQb/c;

    .line 22
    .line 23
    iget-object v3, p0, LDb/g;->r:LHb/d;

    .line 24
    .line 25
    iget-object v4, p0, LDb/g;->q:LDb/k;

    .line 26
    .line 27
    invoke-virtual {v1, v2, v3, v4}, LBb/d;->a(LQb/c;LHb/d;LDb/k;)Lsb/c;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v0, v1}, Luc/l;->M(Luc/i;Ljava/lang/Object;)Luc/i;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Luc/l;->A(Luc/i;)Luc/i;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {v0}, Luc/i;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    return-object v0
.end method

.method public k(LQb/c;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lsb/h$b;->b(Lsb/h;LQb/c;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
