.class public final LU9/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Lca/a0;

.field private c:LU9/g;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lca/a0;)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LU9/b;->a:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p2, p0, LU9/b;->b:Lca/a0;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()LU9/g;
    .locals 2

    .line 1
    iget-object v0, p0, LU9/b;->c:LU9/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v1, "Required value was null."

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final b()Lca/a0;
    .locals 1

    .line 1
    iget-object v0, p0, LU9/b;->b:Lca/a0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LU9/b;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d(LU9/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU9/b;->c:LU9/g;

    .line 2
    .line 3
    return-void
.end method
