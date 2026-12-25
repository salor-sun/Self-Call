.class public abstract Lub/g;
.super Lub/n;
.source "SourceFile"

# interfaces
.implements Lrb/l0;


# static fields
.field static final synthetic z:[Lib/k;


# instance fields
.field private final u:Lhc/n;

.field private final v:Lrb/u;

.field private final w:Lhc/i;

.field private x:Ljava/util/List;

.field private final y:Lub/g$a;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lbb/x;

    .line 2
    .line 3
    const-class v1, Lub/g;

    .line 4
    .line 5
    const-string v2, "constructors"

    .line 6
    .line 7
    const-string v3, "getConstructors()Ljava/util/Collection;"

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
    sput-object v1, Lub/g;->z:[Lib/k;

    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(Lhc/n;Lrb/m;Lsb/h;LQb/f;Lrb/h0;Lrb/u;)V
    .locals 1

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "containingDeclaration"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "annotations"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "name"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "sourceElement"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "visibilityImpl"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0, p2, p3, p4, p5}, Lub/n;-><init>(Lrb/m;Lsb/h;LQb/f;Lrb/h0;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lub/g;->u:Lhc/n;

    .line 35
    .line 36
    iput-object p6, p0, Lub/g;->v:Lrb/u;

    .line 37
    .line 38
    new-instance p2, Lub/d;

    .line 39
    .line 40
    invoke-direct {p2, p0}, Lub/d;-><init>(Lub/g;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, p2}, Lhc/n;->c(Lab/a;)Lhc/i;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Lub/g;->w:Lhc/i;

    .line 48
    .line 49
    new-instance p1, Lub/g$a;

    .line 50
    .line 51
    invoke-direct {p1, p0}, Lub/g$a;-><init>(Lub/g;)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lub/g;->y:Lub/g$a;

    .line 55
    .line 56
    return-void
.end method

.method static synthetic M0(Lub/g;)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-static {p0}, Lub/g;->V0(Lub/g;)Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic R0(Lub/g;Lic/M0;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lub/g;->a1(Lub/g;Lic/M0;)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic S0(Lub/g;Ljc/g;)Lic/d0;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lub/g;->U0(Lub/g;Ljc/g;)Lic/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final U0(Lub/g;Ljc/g;)Lic/d0;
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Ljc/g;->f(Lrb/m;)Lrb/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lrb/h;->r()Lic/d0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method private static final V0(Lub/g;)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lub/g;->X0()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final a1(Lub/g;Lic/M0;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lic/W;->a(Lic/S;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lic/S;->U0()Lic/v0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1}, Lic/v0;->r()Lrb/h;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    instance-of v0, p1, Lrb/m0;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    check-cast p1, Lrb/m0;

    .line 23
    .line 24
    invoke-interface {p1}, Lrb/n;->b()Lrb/m;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {p1, p0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-nez p0, :cond_0

    .line 33
    .line 34
    const/4 p0, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 p0, 0x0

    .line 37
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method


# virtual methods
.method public F()Z
    .locals 2

    .line 1
    invoke-interface {p0}, Lrb/l0;->w0()Lic/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lub/e;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lub/e;-><init>(Lub/g;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v1}, Lic/J0;->c(Lic/S;Lkotlin/jvm/functions/Function1;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public bridge synthetic J0()Lrb/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lub/g;->W0()Lrb/l0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected final R()Lhc/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lub/g;->u:Lhc/n;

    .line 2
    .line 3
    return-object v0
.end method

.method protected final T0()Lic/d0;
    .locals 2

    .line 1
    invoke-interface {p0}, Lrb/l0;->y()Lrb/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Lrb/e;->b0()Lbc/k;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    :cond_0
    sget-object v0, Lbc/k$b;->b:Lbc/k$b;

    .line 14
    .line 15
    :cond_1
    new-instance v1, Lub/f;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lub/f;-><init>(Lub/g;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p0, v0, v1}, Lic/J0;->v(Lrb/h;Lbc/k;Lkotlin/jvm/functions/Function1;)Lic/d0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "makeUnsubstitutedType(...)"

    .line 25
    .line 26
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public U(Lrb/o;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string v0, "visitor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0, p2}, Lrb/o;->e(Lrb/l0;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public W0()Lrb/l0;
    .locals 2

    .line 1
    invoke-super {p0}, Lub/n;->J0()Lrb/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, Lrb/l0;

    .line 11
    .line 12
    return-object v0
.end method

.method public final X0()Ljava/util/Collection;
    .locals 5

    .line 1
    invoke-interface {p0}, Lrb/l0;->y()Lrb/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-interface {v0}, Lrb/e;->i()Ljava/util/Collection;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "getConstructors(...)"

    .line 17
    .line 18
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    check-cast v0, Ljava/lang/Iterable;

    .line 22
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
    :cond_1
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
    check-cast v2, Lrb/d;

    .line 43
    .line 44
    sget-object v3, Lub/T;->Y:Lub/T$a;

    .line 45
    .line 46
    iget-object v4, p0, Lub/g;->u:Lhc/n;

    .line 47
    .line 48
    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3, v4, p0, v2}, Lub/T$a;->b(Lhc/n;Lrb/l0;Lrb/d;)Lub/Q;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    return-object v1
.end method

.method protected abstract Y0()Ljava/util/List;
.end method

.method public final Z0(Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "declaredTypeParameters"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lub/g;->x:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic a()Lrb/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lub/g;->W0()Lrb/l0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()Lrb/m;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lub/g;->W0()Lrb/l0;

    move-result-object v0

    return-object v0
.end method

.method public c0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public g()Lrb/u;
    .locals 1

    .line 1
    iget-object v0, p0, Lub/g;->v:Lrb/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Lic/v0;
    .locals 1

    .line 1
    iget-object v0, p0, Lub/g;->y:Lub/g$a;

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
    const-string v1, "typealias "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lub/m;->getName()LQb/f;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, LQb/f;->f()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method

.method public u()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lub/g;->x:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "declaredTypeParametersImpl"

    .line 6
    .line 7
    invoke-static {v0}, Lbb/n;->t(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :cond_0
    return-object v0
.end method

.method public v()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
