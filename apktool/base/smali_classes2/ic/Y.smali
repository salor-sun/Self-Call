.class public final Lic/Y;
.super Lic/O0;
.source "SourceFile"


# instance fields
.field private final r:Lhc/n;

.field private final s:Lab/a;

.field private final t:Lhc/i;


# direct methods
.method public constructor <init>(Lhc/n;Lab/a;)V
    .locals 1

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "computation"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lic/O0;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lic/Y;->r:Lhc/n;

    .line 15
    .line 16
    iput-object p2, p0, Lic/Y;->s:Lab/a;

    .line 17
    .line 18
    invoke-interface {p1, p2}, Lhc/n;->c(Lab/a;)Lhc/i;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lic/Y;->t:Lhc/i;

    .line 23
    .line 24
    return-void
.end method

.method static synthetic a1(Ljc/g;Lic/Y;)Lic/S;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lic/Y;->c1(Ljc/g;Lic/Y;)Lic/S;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c1(Ljc/g;Lic/Y;)Lic/S;
    .locals 0

    .line 1
    iget-object p1, p1, Lic/Y;->s:Lab/a;

    .line 2
    .line 3
    invoke-interface {p1}, Lab/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lmc/i;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Ljc/g;->h(Lmc/i;)Lic/S;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method


# virtual methods
.method public bridge synthetic W0(Ljc/g;)Lic/S;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lic/Y;->b1(Ljc/g;)Lic/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected Y0()Lic/S;
    .locals 1

    .line 1
    iget-object v0, p0, Lic/Y;->t:Lhc/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lic/S;

    .line 8
    .line 9
    return-object v0
.end method

.method public Z0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lic/Y;->t:Lhc/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lhc/i;->q()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b1(Ljc/g;)Lic/Y;
    .locals 3

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lic/Y;

    .line 7
    .line 8
    iget-object v1, p0, Lic/Y;->r:Lhc/n;

    .line 9
    .line 10
    new-instance v2, Lic/X;

    .line 11
    .line 12
    invoke-direct {v2, p1, p0}, Lic/X;-><init>(Ljc/g;Lic/Y;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, Lic/Y;-><init>(Lhc/n;Lab/a;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method
