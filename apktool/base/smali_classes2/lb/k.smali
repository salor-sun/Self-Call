.class public final Llb/k;
.super Llb/d0;
.source "SourceFile"


# static fields
.field public static final t:Llb/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Llb/k;

    .line 2
    .line 3
    invoke-direct {v0}, Llb/k;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Llb/k;->t:Llb/k;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Llb/d0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final Y()Ljava/lang/Void;
    .locals 2

    .line 1
    new-instance v0, Llb/Y0;

    .line 2
    .line 3
    const-string v1, "Introspecting local functions, lambdas, anonymous functions, local variables and typealiases is not yet fully supported in Kotlin reflection"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Llb/Y0;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method


# virtual methods
.method public N()Ljava/util/Collection;
    .locals 1

    .line 1
    invoke-direct {p0}, Llb/k;->Y()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance v0, LMa/g;

    .line 5
    .line 6
    invoke-direct {v0}, LMa/g;-><init>()V

    .line 7
    .line 8
    .line 9
    throw v0
.end method

.method public O(LQb/f;)Ljava/util/Collection;
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Llb/k;->Y()Ljava/lang/Void;

    .line 7
    .line 8
    .line 9
    new-instance p1, LMa/g;

    .line 10
    .line 11
    invoke-direct {p1}, LMa/g;-><init>()V

    .line 12
    .line 13
    .line 14
    throw p1
.end method

.method public P(I)Lrb/Z;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public S(LQb/f;)Ljava/util/Collection;
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Llb/k;->Y()Ljava/lang/Void;

    .line 7
    .line 8
    .line 9
    new-instance p1, LMa/g;

    .line 10
    .line 11
    invoke-direct {p1}, LMa/g;-><init>()V

    .line 12
    .line 13
    .line 14
    throw p1
.end method

.method public c()Ljava/lang/Class;
    .locals 1

    .line 1
    invoke-direct {p0}, Llb/k;->Y()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance v0, LMa/g;

    .line 5
    .line 6
    invoke-direct {v0}, LMa/g;-><init>()V

    .line 7
    .line 8
    .line 9
    throw v0
.end method
