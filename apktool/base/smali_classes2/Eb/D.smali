.class public final LEb/D;
.super Lub/H;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LEb/D$a;
    }
.end annotation


# static fields
.field static final synthetic E:[Lib/k;


# instance fields
.field private final A:LEb/f;

.field private final B:Lhc/i;

.field private final C:Lsb/h;

.field private final D:Lhc/i;

.field private final w:LHb/u;

.field private final x:LDb/k;

.field private final y:LNb/c;

.field private final z:Lhc/i;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lbb/x;

    .line 2
    .line 3
    const-class v1, LEb/D;

    .line 4
    .line 5
    const-string v2, "binaryClasses"

    .line 6
    .line 7
    const-string v3, "getBinaryClasses$descriptors_jvm()Ljava/util/Map;"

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
    const-string v3, "partToFacade"

    .line 20
    .line 21
    const-string v5, "getPartToFacade()Ljava/util/HashMap;"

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
    move-result-object v1

    .line 30
    const/4 v2, 0x2

    .line 31
    new-array v2, v2, [Lib/k;

    .line 32
    .line 33
    aput-object v0, v2, v4

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    aput-object v1, v2, v0

    .line 37
    .line 38
    sput-object v2, LEb/D;->E:[Lib/k;

    .line 39
    .line 40
    return-void
.end method

.method public constructor <init>(LDb/k;LHb/u;)V
    .locals 8

    .line 1
    const-string v0, "outerContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jPackage"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LDb/k;->d()Lrb/H;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {p2}, LHb/u;->f()LQb/c;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {p0, v0, v1}, Lub/H;-><init>(Lrb/H;LQb/c;)V

    .line 20
    .line 21
    .line 22
    iput-object p2, p0, LEb/D;->w:LHb/u;

    .line 23
    .line 24
    const/4 v6, 0x6

    .line 25
    const/4 v7, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    move-object v3, p0

    .line 29
    move-object v2, p1

    .line 30
    invoke-static/range {v2 .. v7}, LDb/c;->f(LDb/k;Lrb/g;LHb/z;IILjava/lang/Object;)LDb/k;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, v3, LEb/D;->x:LDb/k;

    .line 35
    .line 36
    invoke-virtual {v2}, LDb/k;->a()LDb/d;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, LDb/d;->b()LJb/n;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, LJb/n;->f()Lec/n;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Lec/n;->g()Lec/o;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-interface {v0}, Lec/o;->d()LNb/c;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, v3, LEb/D;->y:LNb/c;

    .line 57
    .line 58
    invoke-virtual {p1}, LDb/k;->e()Lhc/n;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v1, LEb/A;

    .line 63
    .line 64
    invoke-direct {v1, p0}, LEb/A;-><init>(LEb/D;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v0, v1}, Lhc/n;->c(Lab/a;)Lhc/i;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iput-object v0, v3, LEb/D;->z:Lhc/i;

    .line 72
    .line 73
    new-instance v0, LEb/f;

    .line 74
    .line 75
    invoke-direct {v0, p1, p2, p0}, LEb/f;-><init>(LDb/k;LHb/u;LEb/D;)V

    .line 76
    .line 77
    .line 78
    iput-object v0, v3, LEb/D;->A:LEb/f;

    .line 79
    .line 80
    invoke-virtual {p1}, LDb/k;->e()Lhc/n;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    new-instance v1, LEb/B;

    .line 85
    .line 86
    invoke-direct {v1, p0}, LEb/B;-><init>(LEb/D;)V

    .line 87
    .line 88
    .line 89
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-interface {v0, v1, v2}, Lhc/n;->f(Lab/a;Ljava/lang/Object;)Lhc/i;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iput-object v0, v3, LEb/D;->B:Lhc/i;

    .line 98
    .line 99
    invoke-virtual {p1}, LDb/k;->a()LDb/d;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v0}, LDb/d;->i()LAb/D;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0}, LAb/D;->b()Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_0

    .line 112
    .line 113
    sget-object p2, Lsb/h;->m:Lsb/h$a;

    .line 114
    .line 115
    invoke-virtual {p2}, Lsb/h$a;->b()Lsb/h;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    goto :goto_0

    .line 120
    :cond_0
    invoke-static {p1, p2}, LDb/h;->a(LDb/k;LHb/d;)Lsb/h;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    :goto_0
    iput-object p2, v3, LEb/D;->C:Lsb/h;

    .line 125
    .line 126
    invoke-virtual {p1}, LDb/k;->e()Lhc/n;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    new-instance p2, LEb/C;

    .line 131
    .line 132
    invoke-direct {p2, p0}, LEb/C;-><init>(LEb/D;)V

    .line 133
    .line 134
    .line 135
    invoke-interface {p1, p2}, Lhc/n;->c(Lab/a;)Lhc/i;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    iput-object p1, v3, LEb/D;->D:Lhc/i;

    .line 140
    .line 141
    return-void
.end method

.method static synthetic M0(LEb/D;)Ljava/util/Map;
    .locals 0

    .line 1
    invoke-static {p0}, LEb/D;->T0(LEb/D;)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic R0(LEb/D;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, LEb/D;->Z0(LEb/D;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic S0(LEb/D;)Ljava/util/HashMap;
    .locals 0

    .line 1
    invoke-static {p0}, LEb/D;->Y0(LEb/D;)Ljava/util/HashMap;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final T0(LEb/D;)Ljava/util/Map;
    .locals 6

    .line 1
    iget-object v0, p0, LEb/D;->x:LDb/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LDb/k;->a()LDb/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LDb/d;->o()LJb/D;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Lub/H;->f()LQb/c;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, LQb/c;->a()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v0, v1}, LJb/D;->a(Ljava/lang/String;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Ljava/lang/String;

    .line 43
    .line 44
    sget-object v3, LQb/b;->d:LQb/b$a;

    .line 45
    .line 46
    invoke-static {v2}, LZb/d;->d(Ljava/lang/String;)LZb/d;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-virtual {v4}, LZb/d;->e()LQb/c;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    const-string v5, "getFqNameForTopLevelClassMaybeWithDollars(...)"

    .line 55
    .line 56
    invoke-static {v4, v5}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3, v4}, LQb/b$a;->c(LQb/c;)LQb/b;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    iget-object v4, p0, LEb/D;->x:LDb/k;

    .line 64
    .line 65
    invoke-virtual {v4}, LDb/k;->a()LDb/d;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-virtual {v4}, LDb/d;->j()LJb/v;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    iget-object v5, p0, LEb/D;->y:LNb/c;

    .line 74
    .line 75
    invoke-static {v4, v3, v5}, LJb/w;->b(LJb/v;LQb/b;LNb/c;)LJb/x;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    if-eqz v3, :cond_1

    .line 80
    .line 81
    invoke-static {v2, v3}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    goto :goto_1

    .line 86
    :cond_1
    const/4 v2, 0x0

    .line 87
    :goto_1
    if-eqz v2, :cond_0

    .line 88
    .line 89
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_2
    invoke-static {v1}, LNa/O;->r(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0
.end method

.method private static final Y0(LEb/D;)Ljava/util/HashMap;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LEb/D;->V0()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_3

    .line 23
    .line 24
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/util/Map$Entry;

    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Ljava/lang/String;

    .line 35
    .line 36
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, LJb/x;

    .line 41
    .line 42
    invoke-static {v2}, LZb/d;->d(Ljava/lang/String;)LZb/d;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    const-string v3, "byInternalName(...)"

    .line 47
    .line 48
    invoke-static {v2, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v1}, LJb/x;->d()LKb/a;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v1}, LKb/a;->c()LKb/a$a;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    sget-object v4, LEb/D$a;->a:[I

    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    aget v3, v4, v3

    .line 66
    .line 67
    const/4 v4, 0x1

    .line 68
    if-eq v3, v4, :cond_1

    .line 69
    .line 70
    const/4 v1, 0x2

    .line 71
    if-eq v3, v1, :cond_0

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    invoke-interface {v0, v2, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    invoke-virtual {v1}, LKb/a;->e()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    if-nez v1, :cond_2

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    invoke-static {v1}, LZb/d;->d(Ljava/lang/String;)LZb/d;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_3
    return-object v0
.end method

.method private static final Z0(LEb/D;)Ljava/util/List;
    .locals 2

    .line 1
    iget-object p0, p0, LEb/D;->w:LHb/u;

    .line 2
    .line 3
    invoke-interface {p0}, LHb/u;->w()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Iterable;

    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    const/16 v1, 0xa

    .line 12
    .line 13
    invoke-static {p0, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, LHb/u;

    .line 35
    .line 36
    invoke-interface {v1}, LHb/u;->f()LQb/c;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    return-object v0
.end method


# virtual methods
.method public final U0(LHb/g;)Lrb/e;
    .locals 1

    .line 1
    const-string v0, "jClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LEb/D;->A:LEb/f;

    .line 7
    .line 8
    invoke-virtual {v0}, LEb/f;->i()LEb/G;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, LEb/G;->k0(LHb/g;)Lrb/e;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final V0()Ljava/util/Map;
    .locals 3

    .line 1
    iget-object v0, p0, LEb/D;->z:Lhc/i;

    .line 2
    .line 3
    sget-object v1, LEb/D;->E:[Lib/k;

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
    check-cast v0, Ljava/util/Map;

    .line 13
    .line 14
    return-object v0
.end method

.method public W0()LEb/f;
    .locals 1

    .line 1
    iget-object v0, p0, LEb/D;->A:LEb/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public final X0()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, LEb/D;->B:Lhc/i;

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

.method public getAnnotations()Lsb/h;
    .locals 1

    .line 1
    iget-object v0, p0, LEb/D;->C:Lsb/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Lrb/h0;
    .locals 1

    .line 1
    new-instance v0, LJb/y;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LJb/y;-><init>(LEb/D;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic q()Lbc/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, LEb/D;->W0()LEb/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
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
    const-string v1, "Lazy Java package fragment: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lub/H;->f()LQb/c;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, " of module "

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, LEb/D;->x:LDb/k;

    .line 24
    .line 25
    invoke-virtual {v1}, LDb/k;->a()LDb/d;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, LDb/d;->m()Lrb/H;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method
