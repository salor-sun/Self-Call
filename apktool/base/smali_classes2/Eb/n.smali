.class public final LEb/n;
.super Lub/j;
.source "SourceFile"

# interfaces
.implements LCb/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LEb/n$a;,
        LEb/n$b;
    }
.end annotation


# static fields
.field public static final O:LEb/n$a;

.field private static final P:Ljava/util/Set;


# instance fields
.field private final A:Lrb/e;

.field private final B:LDb/k;

.field private final C:Lkotlin/Lazy;

.field private final D:Lrb/f;

.field private final E:Lrb/E;

.field private final F:Lrb/x0;

.field private final G:Z

.field private final H:LEb/n$b;

.field private final I:LEb/z;

.field private final J:Lrb/f0;

.field private final K:Lbc/g;

.field private final L:LEb/a0;

.field private final M:Lsb/h;

.field private final N:Lhc/i;

.field private final y:LDb/k;

.field private final z:LHb/g;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, LEb/n$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LEb/n$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LEb/n;->O:LEb/n$a;

    .line 8
    .line 9
    const-string v7, "notifyAll"

    .line 10
    .line 11
    const-string v8, "toString"

    .line 12
    .line 13
    const-string v2, "equals"

    .line 14
    .line 15
    const-string v3, "hashCode"

    .line 16
    .line 17
    const-string v4, "getClass"

    .line 18
    .line 19
    const-string v5, "wait"

    .line 20
    .line 21
    const-string v6, "notify"

    .line 22
    .line 23
    filled-new-array/range {v2 .. v8}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, LNa/X;->g([Ljava/lang/Object;)Ljava/util/Set;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, LEb/n;->P:Ljava/util/Set;

    .line 32
    .line 33
    return-void
.end method

.method public constructor <init>(LDb/k;Lrb/m;LHb/g;Lrb/e;)V
    .locals 9

    const-string v0, "outerContext"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "containingDeclaration"

    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jClass"

    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LDb/k;->e()Lhc/n;

    move-result-object v1

    invoke-interface {p3}, LHb/t;->getName()LQb/f;

    move-result-object v3

    .line 3
    invoke-virtual {p1}, LDb/k;->a()LDb/d;

    move-result-object v0

    invoke-virtual {v0}, LDb/d;->t()LGb/b;

    move-result-object v0

    invoke-interface {v0, p3}, LGb/b;->a(LHb/l;)LGb/a;

    move-result-object v4

    const/4 v5, 0x0

    move-object v0, p0

    move-object v2, p2

    .line 4
    invoke-direct/range {v0 .. v5}, Lub/j;-><init>(Lhc/n;Lrb/m;LQb/f;Lrb/h0;Z)V

    .line 5
    iput-object p1, p0, LEb/n;->y:LDb/k;

    .line 6
    iput-object p3, p0, LEb/n;->z:LHb/g;

    .line 7
    iput-object p4, p0, LEb/n;->A:Lrb/e;

    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v1, p0

    move-object v0, p1

    move-object v2, p3

    .line 8
    invoke-static/range {v0 .. v5}, LDb/c;->f(LDb/k;Lrb/g;LHb/z;IILjava/lang/Object;)LDb/k;

    move-result-object v0

    iput-object v0, p0, LEb/n;->B:LDb/k;

    .line 9
    invoke-virtual {v0}, LDb/k;->a()LDb/d;

    move-result-object v3

    invoke-virtual {v3}, LDb/d;->h()LBb/j;

    move-result-object v3

    invoke-interface {v3, p3, p0}, LBb/j;->b(LHb/g;Lrb/e;)V

    .line 10
    invoke-interface {p3}, LHb/g;->O()LHb/D;

    .line 11
    new-instance v3, LEb/k;

    invoke-direct {v3, p0}, LEb/k;-><init>(LEb/n;)V

    invoke-static {v3}, LMa/j;->b(Lab/a;)Lkotlin/Lazy;

    move-result-object v3

    iput-object v3, p0, LEb/n;->C:Lkotlin/Lazy;

    .line 12
    invoke-interface {p3}, LHb/g;->r()Z

    move-result v3

    if-eqz v3, :cond_0

    sget-object v3, Lrb/f;->v:Lrb/f;

    goto :goto_0

    .line 13
    :cond_0
    invoke-interface {p3}, LHb/g;->N()Z

    move-result v3

    if-eqz v3, :cond_1

    sget-object v3, Lrb/f;->s:Lrb/f;

    goto :goto_0

    .line 14
    :cond_1
    invoke-interface {p3}, LHb/g;->x()Z

    move-result v3

    if-eqz v3, :cond_2

    sget-object v3, Lrb/f;->t:Lrb/f;

    goto :goto_0

    .line 15
    :cond_2
    sget-object v3, Lrb/f;->r:Lrb/f;

    .line 16
    :goto_0
    iput-object v3, p0, LEb/n;->D:Lrb/f;

    .line 17
    invoke-interface {p3}, LHb/g;->r()Z

    move-result v3

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-nez v3, :cond_6

    invoke-interface {p3}, LHb/g;->x()Z

    move-result v3

    if-eqz v3, :cond_3

    goto :goto_3

    .line 18
    :cond_3
    sget-object v3, Lrb/E;->q:Lrb/E$a;

    .line 19
    invoke-interface {p3}, LHb/g;->A()Z

    move-result v6

    .line 20
    invoke-interface {p3}, LHb/g;->A()Z

    move-result v7

    if-nez v7, :cond_5

    invoke-interface {p3}, LHb/s;->C()Z

    move-result v7

    if-nez v7, :cond_5

    invoke-interface {p3}, LHb/g;->N()Z

    move-result v7

    if-eqz v7, :cond_4

    goto :goto_1

    :cond_4
    move v7, v4

    goto :goto_2

    :cond_5
    :goto_1
    move v7, v5

    .line 21
    :goto_2
    invoke-interface {p3}, LHb/s;->H()Z

    move-result v8

    xor-int/2addr v8, v5

    .line 22
    invoke-virtual {v3, v6, v7, v8}, Lrb/E$a;->a(ZZZ)Lrb/E;

    move-result-object v3

    goto :goto_4

    .line 23
    :cond_6
    :goto_3
    sget-object v3, Lrb/E;->r:Lrb/E;

    :goto_4
    iput-object v3, p0, LEb/n;->E:Lrb/E;

    .line 24
    invoke-interface {p3}, LHb/s;->g()Lrb/x0;

    move-result-object v3

    iput-object v3, p0, LEb/n;->F:Lrb/x0;

    .line 25
    invoke-interface {p3}, LHb/g;->p()LHb/g;

    move-result-object v3

    if-eqz v3, :cond_7

    invoke-interface {p3}, LHb/s;->T()Z

    move-result v3

    if-nez v3, :cond_7

    move v3, v5

    goto :goto_5

    :cond_7
    move v3, v4

    :goto_5
    iput-boolean v3, p0, LEb/n;->G:Z

    .line 26
    new-instance v3, LEb/n$b;

    invoke-direct {v3, p0}, LEb/n$b;-><init>(LEb/n;)V

    iput-object v3, p0, LEb/n;->H:LEb/n$b;

    move-object v1, v0

    .line 27
    new-instance v0, LEb/z;

    if-eqz p4, :cond_8

    move v4, v5

    :cond_8
    const/16 v6, 0x10

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v2, p0

    move-object v3, p3

    invoke-direct/range {v0 .. v7}, LEb/z;-><init>(LDb/k;Lrb/e;LHb/g;ZLEb/z;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v3, v0

    iput-object v3, p0, LEb/n;->I:LEb/z;

    .line 28
    sget-object v4, Lrb/f0;->e:Lrb/f0$a;

    invoke-virtual {v1}, LDb/k;->e()Lhc/n;

    move-result-object v5

    invoke-virtual {v1}, LDb/k;->a()LDb/d;

    move-result-object v6

    invoke-virtual {v6}, LDb/d;->k()Ljc/p;

    move-result-object v6

    invoke-interface {v6}, Ljc/p;->d()Ljc/g;

    move-result-object v6

    new-instance v7, LEb/l;

    invoke-direct {v7, p0}, LEb/l;-><init>(LEb/n;)V

    invoke-virtual {v4, p0, v5, v6, v7}, Lrb/f0$a;->a(Lrb/e;Lhc/n;Ljc/g;Lkotlin/jvm/functions/Function1;)Lrb/f0;

    move-result-object v4

    iput-object v4, p0, LEb/n;->J:Lrb/f0;

    .line 29
    new-instance v4, Lbc/g;

    invoke-direct {v4, v3}, Lbc/g;-><init>(Lbc/k;)V

    iput-object v4, p0, LEb/n;->K:Lbc/g;

    .line 30
    new-instance v3, LEb/a0;

    invoke-direct {v3, v1, p3, p0}, LEb/a0;-><init>(LDb/k;LHb/g;LCb/c;)V

    iput-object v3, p0, LEb/n;->L:LEb/a0;

    .line 31
    invoke-static {v1, p3}, LDb/h;->a(LDb/k;LHb/d;)Lsb/h;

    move-result-object v2

    iput-object v2, p0, LEb/n;->M:Lsb/h;

    .line 32
    invoke-virtual {v1}, LDb/k;->e()Lhc/n;

    move-result-object v1

    new-instance v2, LEb/m;

    invoke-direct {v2, p0}, LEb/m;-><init>(LEb/n;)V

    invoke-interface {v1, v2}, Lhc/n;->c(Lab/a;)Lhc/i;

    move-result-object v1

    iput-object v1, p0, LEb/n;->N:Lhc/i;

    return-void
.end method

.method public synthetic constructor <init>(LDb/k;Lrb/m;LHb/g;Lrb/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, LEb/n;-><init>(LDb/k;Lrb/m;LHb/g;Lrb/e;)V

    return-void
.end method

.method public static final synthetic R0(LEb/n;)Lrb/e;
    .locals 0

    .line 1
    iget-object p0, p0, LEb/n;->A:Lrb/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic S0(LEb/n;)LDb/k;
    .locals 0

    .line 1
    iget-object p0, p0, LEb/n;->B:LDb/k;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic T0(LEb/n;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, LEb/n;->d1(LEb/n;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic U0(LEb/n;Ljc/g;)LEb/z;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LEb/n;->e1(LEb/n;Ljc/g;)LEb/z;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic V0(LEb/n;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, LEb/n;->X0(LEb/n;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final X0(LEb/n;)Ljava/util/List;
    .locals 4

    .line 1
    iget-object v0, p0, LEb/n;->z:LHb/g;

    .line 2
    .line 3
    invoke-interface {v0}, LHb/z;->getTypeParameters()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    const/16 v2, 0xa

    .line 10
    .line 11
    invoke-static {v0, v2}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, LHb/y;

    .line 33
    .line 34
    iget-object v3, p0, LEb/n;->B:LDb/k;

    .line 35
    .line 36
    invoke-virtual {v3}, LDb/k;->f()LDb/p;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-interface {v3, v2}, LDb/p;->a(LHb/y;)Lrb/m0;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    if-eqz v3, :cond_0

    .line 45
    .line 46
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 51
    .line 52
    new-instance v1, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v3, "Parameter "

    .line 58
    .line 59
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v2, " surely belongs to class "

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    iget-object p0, p0, LEb/n;->z:LHb/g;

    .line 71
    .line 72
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string p0, ", so it must be resolved"

    .line 76
    .line 77
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-direct {v0, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    throw v0

    .line 88
    :cond_1
    return-object v1
.end method

.method private static final d1(LEb/n;)Ljava/util/List;
    .locals 1

    .line 1
    invoke-static {p0}, LYb/e;->n(Lrb/h;)LQb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LEb/n;->y:LDb/k;

    .line 8
    .line 9
    invoke-virtual {p0}, LDb/k;->a()LDb/d;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, LDb/d;->f()LAb/A;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0, v0}, LAb/A;->a(LQb/b;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method private static final e1(LEb/n;Ljc/g;)LEb/z;
    .locals 7

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, LEb/z;

    .line 7
    .line 8
    iget-object v2, p0, LEb/n;->B:LDb/k;

    .line 9
    .line 10
    iget-object v4, p0, LEb/n;->z:LHb/g;

    .line 11
    .line 12
    iget-object p1, p0, LEb/n;->A:Lrb/e;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    :goto_0
    move v5, p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    goto :goto_0

    .line 21
    :goto_1
    iget-object v6, p0, LEb/n;->I:LEb/z;

    .line 22
    .line 23
    move-object v3, p0

    .line 24
    invoke-direct/range {v1 .. v6}, LEb/z;-><init>(LDb/k;Lrb/e;LHb/g;ZLEb/z;)V

    .line 25
    .line 26
    .line 27
    return-object v1
.end method


# virtual methods
.method public E()Ljava/util/Collection;
    .locals 8

    .line 1
    iget-object v0, p0, LEb/n;->E:Lrb/E;

    .line 2
    .line 3
    sget-object v1, Lrb/E;->s:Lrb/E;

    .line 4
    .line 5
    if-ne v0, v1, :cond_3

    .line 6
    .line 7
    sget-object v2, Lic/I0;->r:Lic/I0;

    .line 8
    .line 9
    const/4 v6, 0x7

    .line 10
    const/4 v7, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    invoke-static/range {v2 .. v7}, LFb/b;->b(Lic/I0;ZZLrb/m0;ILjava/lang/Object;)LFb/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, LEb/n;->z:LHb/g;

    .line 19
    .line 20
    invoke-interface {v1}, LHb/g;->F()Luc/i;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-interface {v1}, Luc/i;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, LHb/j;

    .line 44
    .line 45
    iget-object v4, p0, LEb/n;->B:LDb/k;

    .line 46
    .line 47
    invoke-virtual {v4}, LDb/k;->g()LFb/e;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v4, v3, v0}, LFb/e;->p(LHb/x;LFb/a;)Lic/S;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3}, Lic/S;->U0()Lic/v0;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-interface {v3}, Lic/v0;->r()Lrb/h;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    instance-of v4, v3, Lrb/e;

    .line 64
    .line 65
    if-eqz v4, :cond_1

    .line 66
    .line 67
    check-cast v3, Lrb/e;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    const/4 v3, 0x0

    .line 71
    :goto_1
    if-eqz v3, :cond_0

    .line 72
    .line 73
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    new-instance v0, LEb/n$c;

    .line 78
    .line 79
    invoke-direct {v0}, LEb/n$c;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-static {v2, v0}, LNa/u;->N0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    return-object v0

    .line 87
    :cond_3
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    return-object v0
.end method

.method public F()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LEb/n;->G:Z

    .line 2
    .line 3
    return v0
.end method

.method public J()Lrb/d;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public P0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final W0(LBb/j;Lrb/e;)LEb/n;
    .locals 3

    .line 1
    const-string v0, "javaResolverCache"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LEb/n;

    .line 7
    .line 8
    iget-object v1, p0, LEb/n;->B:LDb/k;

    .line 9
    .line 10
    invoke-virtual {v1}, LDb/k;->a()LDb/d;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2, p1}, LDb/d;->x(LBb/j;)LDb/d;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {v1, p1}, LDb/c;->m(LDb/k;LDb/d;)LDb/k;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0}, Lub/j;->b()Lrb/m;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "getContainingDeclaration(...)"

    .line 27
    .line 28
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, LEb/n;->z:LHb/g;

    .line 32
    .line 33
    invoke-direct {v0, p1, v1, v2, p2}, LEb/n;-><init>(LDb/k;Lrb/m;LHb/g;Lrb/e;)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public Y()Lbc/k;
    .locals 1

    .line 1
    iget-object v0, p0, LEb/n;->K:Lbc/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public Y0()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, LEb/n;->I:LEb/z;

    .line 2
    .line 3
    invoke-virtual {v0}, LEb/z;->a1()Lhc/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/util/List;

    .line 12
    .line 13
    return-object v0
.end method

.method public Z()Lrb/r0;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final Z0()LHb/g;
    .locals 1

    .line 1
    iget-object v0, p0, LEb/n;->z:LHb/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public final a1()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, LEb/n;->C:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 8
    .line 9
    return-object v0
.end method

.method public bridge synthetic b0()Lbc/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, LEb/n;->b1()LEb/z;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b1()LEb/z;
    .locals 2

    .line 1
    invoke-super {p0}, Lub/a;->b0()Lbc/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, LEb/z;

    .line 11
    .line 12
    return-object v0
.end method

.method public c0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method protected c1(Ljc/g;)LEb/z;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LEb/n;->J:Lrb/f0;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lrb/f0;->c(Ljc/g;)Lbc/k;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, LEb/z;

    .line 13
    .line 14
    return-object p1
.end method

.method public f0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public g()Lrb/u;
    .locals 2

    .line 1
    iget-object v0, p0, LEb/n;->F:Lrb/x0;

    .line 2
    .line 3
    sget-object v1, Lrb/t;->a:Lrb/u;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LEb/n;->z:LHb/g;

    .line 12
    .line 13
    invoke-interface {v0}, LHb/g;->p()LHb/g;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    sget-object v0, LAb/y;->a:Lrb/u;

    .line 20
    .line 21
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_0
    iget-object v0, p0, LEb/n;->F:Lrb/x0;

    .line 26
    .line 27
    invoke-static {v0}, LAb/V;->d(Lrb/x0;)Lrb/u;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method

.method public getAnnotations()Lsb/h;
    .locals 1

    .line 1
    iget-object v0, p0, LEb/n;->M:Lsb/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic i()Ljava/util/Collection;
    .locals 1

    .line 1
    invoke-virtual {p0}, LEb/n;->Y0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public j0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public l()Lrb/f;
    .locals 1

    .line 1
    iget-object v0, p0, LEb/n;->D:Lrb/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Lic/v0;
    .locals 1

    .line 1
    iget-object v0, p0, LEb/n;->H:LEb/n$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public o0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public q0()Lbc/k;
    .locals 1

    .line 1
    iget-object v0, p0, LEb/n;->L:LEb/a0;

    .line 2
    .line 3
    return-object v0
.end method

.method public r0()Lrb/e;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Lazy Java class "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, LYb/e;->p(Lrb/m;)LQb/d;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public u()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, LEb/n;->N:Lhc/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 8
    .line 9
    return-object v0
.end method

.method public w()Lrb/E;
    .locals 1

    .line 1
    iget-object v0, p0, LEb/n;->E:Lrb/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public x()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public bridge synthetic x0(Ljc/g;)Lbc/k;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LEb/n;->c1(Ljc/g;)LEb/z;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public z()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
