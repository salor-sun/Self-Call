.class public final LEb/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LCb/g;


# static fields
.field static final synthetic i:[Lib/k;


# instance fields
.field private final a:LDb/k;

.field private final b:LHb/a;

.field private final c:Lhc/j;

.field private final d:Lhc/i;

.field private final e:LGb/a;

.field private final f:Lhc/i;

.field private final g:Z

.field private final h:Z


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lbb/x;

    .line 2
    .line 3
    const-class v1, LEb/j;

    .line 4
    .line 5
    const-string v2, "fqName"

    .line 6
    .line 7
    const-string v3, "getFqName()Lorg/jetbrains/kotlin/name/FqName;"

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
    new-instance v2, Lbb/x;

    .line 18
    .line 19
    const-string v3, "type"

    .line 20
    .line 21
    const-string v5, "getType()Lorg/jetbrains/kotlin/types/SimpleType;"

    .line 22
    .line 23
    invoke-direct {v2, v1, v3, v5, v4}, Lbb/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    invoke-static {v2}, Lbb/E;->j(Lbb/w;)Lib/m;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    new-instance v3, Lbb/x;

    .line 31
    .line 32
    const-string v5, "allValueArguments"

    .line 33
    .line 34
    const-string v6, "getAllValueArguments()Ljava/util/Map;"

    .line 35
    .line 36
    invoke-direct {v3, v1, v5, v6, v4}, Lbb/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    invoke-static {v3}, Lbb/E;->j(Lbb/w;)Lib/m;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const/4 v3, 0x3

    .line 44
    new-array v3, v3, [Lib/k;

    .line 45
    .line 46
    aput-object v0, v3, v4

    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    aput-object v2, v3, v0

    .line 50
    .line 51
    const/4 v0, 0x2

    .line 52
    aput-object v1, v3, v0

    .line 53
    .line 54
    sput-object v3, LEb/j;->i:[Lib/k;

    .line 55
    .line 56
    return-void
.end method

.method public constructor <init>(LDb/k;LHb/a;Z)V
    .locals 2

    const-string v0, "c"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaAnnotation"

    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LEb/j;->a:LDb/k;

    .line 3
    iput-object p2, p0, LEb/j;->b:LHb/a;

    .line 4
    invoke-virtual {p1}, LDb/k;->e()Lhc/n;

    move-result-object v0

    new-instance v1, LEb/g;

    invoke-direct {v1, p0}, LEb/g;-><init>(LEb/j;)V

    invoke-interface {v0, v1}, Lhc/n;->h(Lab/a;)Lhc/j;

    move-result-object v0

    iput-object v0, p0, LEb/j;->c:Lhc/j;

    .line 5
    invoke-virtual {p1}, LDb/k;->e()Lhc/n;

    move-result-object v0

    new-instance v1, LEb/h;

    invoke-direct {v1, p0}, LEb/h;-><init>(LEb/j;)V

    invoke-interface {v0, v1}, Lhc/n;->c(Lab/a;)Lhc/i;

    move-result-object v0

    iput-object v0, p0, LEb/j;->d:Lhc/i;

    .line 6
    invoke-virtual {p1}, LDb/k;->a()LDb/d;

    move-result-object v0

    invoke-virtual {v0}, LDb/d;->t()LGb/b;

    move-result-object v0

    invoke-interface {v0, p2}, LGb/b;->a(LHb/l;)LGb/a;

    move-result-object v0

    iput-object v0, p0, LEb/j;->e:LGb/a;

    .line 7
    invoke-virtual {p1}, LDb/k;->e()Lhc/n;

    move-result-object p1

    new-instance v0, LEb/i;

    invoke-direct {v0, p0}, LEb/i;-><init>(LEb/j;)V

    invoke-interface {p1, v0}, Lhc/n;->c(Lab/a;)Lhc/i;

    move-result-object p1

    iput-object p1, p0, LEb/j;->f:Lhc/i;

    .line 8
    invoke-interface {p2}, LHb/a;->c()Z

    move-result p1

    iput-boolean p1, p0, LEb/j;->g:Z

    .line 9
    invoke-interface {p2}, LHb/a;->K()Z

    move-result p1

    if-nez p1, :cond_1

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    iput-boolean p1, p0, LEb/j;->h:Z

    return-void
.end method

.method public synthetic constructor <init>(LDb/k;LHb/a;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 10
    :cond_0
    invoke-direct {p0, p1, p2, p3}, LEb/j;-><init>(LDb/k;LHb/a;Z)V

    return-void
.end method

.method static synthetic b(LEb/j;)LQb/c;
    .locals 0

    .line 1
    invoke-static {p0}, LEb/j;->i(LEb/j;)LQb/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic d(LEb/j;)Lic/d0;
    .locals 0

    .line 1
    invoke-static {p0}, LEb/j;->s(LEb/j;)Lic/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic e(LEb/j;)Ljava/util/Map;
    .locals 0

    .line 1
    invoke-static {p0}, LEb/j;->g(LEb/j;)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(LEb/j;)Ljava/util/Map;
    .locals 4

    .line 1
    iget-object v0, p0, LEb/j;->b:LHb/a;

    .line 2
    .line 3
    invoke-interface {v0}, LHb/a;->n()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Iterable;

    .line 8
    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_3

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, LHb/b;

    .line 29
    .line 30
    invoke-interface {v2}, LHb/b;->getName()LQb/f;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    if-nez v3, :cond_1

    .line 35
    .line 36
    sget-object v3, LAb/I;->c:LQb/f;

    .line 37
    .line 38
    :cond_1
    invoke-direct {p0, v2}, LEb/j;->n(LHb/b;)LWb/g;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    invoke-static {v3, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    const/4 v2, 0x0

    .line 50
    :goto_1
    if-eqz v2, :cond_0

    .line 51
    .line 52
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    invoke-static {v1}, LNa/O;->r(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method

.method private final h(LQb/c;)Lrb/e;
    .locals 2

    .line 1
    iget-object v0, p0, LEb/j;->a:LDb/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LDb/k;->d()Lrb/H;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, LQb/b;->d:LQb/b$a;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, LQb/b$a;->c(LQb/c;)LQb/b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v1, p0, LEb/j;->a:LDb/k;

    .line 14
    .line 15
    invoke-virtual {v1}, LDb/k;->a()LDb/d;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, LDb/d;->b()LJb/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, LJb/n;->f()Lec/n;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lec/n;->r()Lrb/M;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v0, p1, v1}, Lrb/y;->d(Lrb/H;LQb/b;Lrb/M;)Lrb/e;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method private static final i(LEb/j;)LQb/c;
    .locals 0

    .line 1
    iget-object p0, p0, LEb/j;->b:LHb/a;

    .line 2
    .line 3
    invoke-interface {p0}, LHb/a;->o()LQb/b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LQb/b;->a()LQb/c;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method private final n(LHb/b;)LWb/g;
    .locals 3

    .line 1
    instance-of v0, p1, LHb/o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v0, LWb/i;->a:LWb/i;

    .line 7
    .line 8
    check-cast p1, LHb/o;

    .line 9
    .line 10
    invoke-interface {p1}, LHb/o;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v2, 0x2

    .line 15
    invoke-static {v0, p1, v1, v2, v1}, LWb/i;->f(LWb/i;Ljava/lang/Object;Lrb/H;ILjava/lang/Object;)LWb/g;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    instance-of v0, p1, LHb/m;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    check-cast p1, LHb/m;

    .line 25
    .line 26
    invoke-interface {p1}, LHb/m;->d()LQb/b;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {p1}, LHb/m;->e()LQb/f;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {p0, v0, p1}, LEb/j;->q(LQb/b;LQb/f;)LWb/g;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1

    .line 39
    :cond_1
    instance-of v0, p1, LHb/e;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    check-cast p1, LHb/e;

    .line 44
    .line 45
    invoke-interface {p1}, LHb/b;->getName()LQb/f;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    sget-object v0, LAb/I;->c:LQb/f;

    .line 52
    .line 53
    :cond_2
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p1}, LHb/e;->c()Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-direct {p0, v0, p1}, LEb/j;->p(LQb/f;Ljava/util/List;)LWb/g;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    return-object p1

    .line 65
    :cond_3
    instance-of v0, p1, LHb/c;

    .line 66
    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    check-cast p1, LHb/c;

    .line 70
    .line 71
    invoke-interface {p1}, LHb/c;->a()LHb/a;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-direct {p0, p1}, LEb/j;->o(LHb/a;)LWb/g;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1

    .line 80
    :cond_4
    instance-of v0, p1, LHb/h;

    .line 81
    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    check-cast p1, LHb/h;

    .line 85
    .line 86
    invoke-interface {p1}, LHb/h;->b()LHb/x;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-direct {p0, p1}, LEb/j;->r(LHb/x;)LWb/g;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    return-object p1

    .line 95
    :cond_5
    return-object v1
.end method

.method private final o(LHb/a;)LWb/g;
    .locals 7

    .line 1
    new-instance v0, LWb/a;

    .line 2
    .line 3
    new-instance v1, LEb/j;

    .line 4
    .line 5
    iget-object v2, p0, LEb/j;->a:LDb/k;

    .line 6
    .line 7
    const/4 v5, 0x4

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    move-object v3, p1

    .line 11
    invoke-direct/range {v1 .. v6}, LEb/j;-><init>(LDb/k;LHb/a;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, v1}, LWb/a;-><init>(Lsb/c;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method private final p(LQb/f;Ljava/util/List;)LWb/g;
    .locals 3

    .line 1
    invoke-virtual {p0}, LEb/j;->k()Lic/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lic/W;->a(Lic/S;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    invoke-static {p0}, LYb/e;->l(Lsb/c;)Lrb/e;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p1, v0}, LBb/a;->b(LQb/f;Lrb/e;)Lrb/t0;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-interface {p1}, Lrb/s0;->getType()Lic/S;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-nez p1, :cond_2

    .line 31
    .line 32
    :cond_1
    iget-object p1, p0, LEb/j;->a:LDb/k;

    .line 33
    .line 34
    invoke-virtual {p1}, LDb/k;->a()LDb/d;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, LDb/d;->m()Lrb/H;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-interface {p1}, Lrb/H;->p()Lob/i;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    sget-object v0, Lic/N0;->u:Lic/N0;

    .line 47
    .line 48
    sget-object v1, Lkc/k;->T0:Lkc/k;

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    new-array v2, v2, [Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v1, v2}, Lkc/l;->d(Lkc/k;[Ljava/lang/String;)Lkc/i;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {p1, v0, v1}, Lob/i;->m(Lic/N0;Lic/S;)Lic/d0;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const-string v0, "getArrayType(...)"

    .line 62
    .line 63
    invoke-static {p1, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    .line 67
    .line 68
    const/16 v1, 0xa

    .line 69
    .line 70
    invoke-static {p2, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 75
    .line 76
    .line 77
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_4

    .line 86
    .line 87
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    check-cast v1, LHb/b;

    .line 92
    .line 93
    invoke-direct {p0, v1}, LEb/j;->n(LHb/b;)LWb/g;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    if-nez v1, :cond_3

    .line 98
    .line 99
    new-instance v1, LWb/u;

    .line 100
    .line 101
    invoke-direct {v1}, LWb/u;-><init>()V

    .line 102
    .line 103
    .line 104
    :cond_3
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_4
    sget-object p2, LWb/i;->a:LWb/i;

    .line 109
    .line 110
    invoke-virtual {p2, v0, p1}, LWb/i;->b(Ljava/util/List;Lic/S;)LWb/b;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    return-object p1
.end method

.method private final q(LQb/b;LQb/f;)LWb/g;
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, LWb/k;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2}, LWb/k;-><init>(LQb/b;LQb/f;)V

    .line 9
    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method private final r(LHb/x;)LWb/g;
    .locals 8

    .line 1
    sget-object v0, LWb/s;->b:LWb/s$a;

    .line 2
    .line 3
    iget-object v1, p0, LEb/j;->a:LDb/k;

    .line 4
    .line 5
    invoke-virtual {v1}, LDb/k;->g()LFb/e;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lic/I0;->r:Lic/I0;

    .line 10
    .line 11
    const/4 v6, 0x7

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    invoke-static/range {v2 .. v7}, LFb/b;->b(Lic/I0;ZZLrb/m0;ILjava/lang/Object;)LFb/a;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v1, p1, v2}, LFb/e;->p(LHb/x;LFb/a;)Lic/S;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, LWb/s$a;->a(Lic/S;)LWb/g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method private static final s(LEb/j;)Lic/d0;
    .locals 6

    .line 1
    invoke-virtual {p0}, LEb/j;->f()LQb/c;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lkc/k;->U0:Lkc/k;

    .line 8
    .line 9
    iget-object p0, p0, LEb/j;->b:LHb/a;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    filled-new-array {p0}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {v0, p0}, Lkc/l;->d(Lkc/k;[Ljava/lang/String;)Lkc/i;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    sget-object v0, Lqb/d;->a:Lqb/d;

    .line 25
    .line 26
    iget-object v2, p0, LEb/j;->a:LDb/k;

    .line 27
    .line 28
    invoke-virtual {v2}, LDb/k;->d()Lrb/H;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-interface {v2}, Lrb/H;->p()Lob/i;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const/4 v4, 0x4

    .line 37
    const/4 v5, 0x0

    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-static/range {v0 .. v5}, Lqb/d;->f(Lqb/d;LQb/c;Lob/i;Ljava/lang/Integer;ILjava/lang/Object;)Lrb/e;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    iget-object v0, p0, LEb/j;->b:LHb/a;

    .line 46
    .line 47
    invoke-interface {v0}, LHb/a;->b()LHb/g;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    iget-object v2, p0, LEb/j;->a:LDb/k;

    .line 54
    .line 55
    invoke-virtual {v2}, LDb/k;->a()LDb/d;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v2}, LDb/d;->n()LDb/n;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-interface {v2, v0}, LDb/n;->a(LHb/g;)Lrb/e;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    const/4 v0, 0x0

    .line 69
    :goto_0
    if-nez v0, :cond_2

    .line 70
    .line 71
    invoke-direct {p0, v1}, LEb/j;->h(LQb/c;)Lrb/e;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    :cond_2
    invoke-interface {v0}, Lrb/e;->r()Lic/d0;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/Map;
    .locals 3

    .line 1
    iget-object v0, p0, LEb/j;->f:Lhc/i;

    .line 2
    .line 3
    sget-object v1, LEb/j;->i:[Lib/k;

    .line 4
    .line 5
    const/4 v2, 0x2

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
    check-cast v0, Ljava/util/Map;

    .line 13
    .line 14
    return-object v0
.end method

.method public c()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LEb/j;->g:Z

    .line 2
    .line 3
    return v0
.end method

.method public f()LQb/c;
    .locals 3

    .line 1
    iget-object v0, p0, LEb/j;->c:Lhc/j;

    .line 2
    .line 3
    sget-object v1, LEb/j;->i:[Lib/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, Lhc/m;->b(Lhc/j;Ljava/lang/Object;Lib/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, LQb/c;

    .line 13
    .line 14
    return-object v0
.end method

.method public bridge synthetic getType()Lic/S;
    .locals 1

    .line 1
    invoke-virtual {p0}, LEb/j;->k()Lic/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public j()LGb/a;
    .locals 1

    .line 1
    iget-object v0, p0, LEb/j;->e:LGb/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()Lic/d0;
    .locals 3

    .line 1
    iget-object v0, p0, LEb/j;->d:Lhc/i;

    .line 2
    .line 3
    sget-object v1, LEb/j;->i:[Lib/k;

    .line 4
    .line 5
    const/4 v2, 0x1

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
    check-cast v0, Lic/d0;

    .line 13
    .line 14
    return-object v0
.end method

.method public final l()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LEb/j;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic m()Lrb/h0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LEb/j;->j()LGb/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, LTb/n;->h:LTb/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-static {v0, p0, v1, v2, v1}, LTb/n;->O(LTb/n;Lsb/c;Lsb/e;ILjava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
