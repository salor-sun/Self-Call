.class public LBb/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LCb/g;


# static fields
.field static final synthetic f:[Lib/k;


# instance fields
.field private final a:LQb/c;

.field private final b:Lrb/h0;

.field private final c:Lhc/i;

.field private final d:LHb/b;

.field private final e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lbb/x;

    .line 2
    .line 3
    const-class v1, LBb/c;

    .line 4
    .line 5
    const-string v2, "type"

    .line 6
    .line 7
    const-string v3, "getType()Lorg/jetbrains/kotlin/types/SimpleType;"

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
    sput-object v1, LBb/c;->f:[Lib/k;

    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(LDb/k;LHb/a;LQb/c;)V
    .locals 1

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fqName"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p3, p0, LBb/c;->a:LQb/c;

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, LDb/k;->a()LDb/d;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    invoke-virtual {p3}, LDb/d;->t()LGb/b;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    invoke-interface {p3, p2}, LGb/b;->a(LHb/l;)LGb/a;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    if-eqz p3, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    sget-object p3, Lrb/h0;->a:Lrb/h0;

    .line 34
    .line 35
    const-string v0, "NO_SOURCE"

    .line 36
    .line 37
    invoke-static {p3, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    iput-object p3, p0, LBb/c;->b:Lrb/h0;

    .line 41
    .line 42
    invoke-virtual {p1}, LDb/k;->e()Lhc/n;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    new-instance v0, LBb/b;

    .line 47
    .line 48
    invoke-direct {v0, p1, p0}, LBb/b;-><init>(LDb/k;LBb/c;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p3, v0}, Lhc/n;->c(Lab/a;)Lhc/i;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, LBb/c;->c:Lhc/i;

    .line 56
    .line 57
    if-eqz p2, :cond_1

    .line 58
    .line 59
    invoke-interface {p2}, LHb/a;->n()Ljava/util/Collection;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-eqz p1, :cond_1

    .line 64
    .line 65
    check-cast p1, Ljava/lang/Iterable;

    .line 66
    .line 67
    invoke-static {p1}, LNa/u;->k0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, LHb/b;

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    const/4 p1, 0x0

    .line 75
    :goto_1
    iput-object p1, p0, LBb/c;->d:LHb/b;

    .line 76
    .line 77
    const/4 p1, 0x0

    .line 78
    if-eqz p2, :cond_2

    .line 79
    .line 80
    invoke-interface {p2}, LHb/a;->c()Z

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    const/4 p3, 0x1

    .line 85
    if-ne p2, p3, :cond_2

    .line 86
    .line 87
    move p1, p3

    .line 88
    :cond_2
    iput-boolean p1, p0, LBb/c;->e:Z

    .line 89
    .line 90
    return-void
.end method

.method static synthetic b(LDb/k;LBb/c;)Lic/d0;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LBb/c;->g(LDb/k;LBb/c;)Lic/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(LDb/k;LBb/c;)Lic/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, LDb/k;->d()Lrb/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lrb/H;->p()Lob/i;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p1}, LBb/c;->f()LQb/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lob/i;->p(LQb/c;)Lrb/e;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0}, Lrb/e;->r()Lic/d0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string p1, "getDefaultType(...)"

    .line 22
    .line 23
    invoke-static {p0, p1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/Map;
    .locals 1

    .line 1
    invoke-static {}, LNa/O;->i()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LBb/c;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method protected final d()LHb/b;
    .locals 1

    .line 1
    iget-object v0, p0, LBb/c;->d:LHb/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Lic/d0;
    .locals 3

    .line 1
    iget-object v0, p0, LBb/c;->c:Lhc/i;

    .line 2
    .line 3
    sget-object v1, LBb/c;->f:[Lib/k;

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
    check-cast v0, Lic/d0;

    .line 13
    .line 14
    return-object v0
.end method

.method public f()LQb/c;
    .locals 1

    .line 1
    iget-object v0, p0, LBb/c;->a:LQb/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic getType()Lic/S;
    .locals 1

    .line 1
    invoke-virtual {p0}, LBb/c;->e()Lic/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public m()Lrb/h0;
    .locals 1

    .line 1
    iget-object v0, p0, LBb/c;->b:Lrb/h0;

    .line 2
    .line 3
    return-object v0
.end method
