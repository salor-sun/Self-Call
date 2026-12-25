.class public final LJ1/a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LI1/f$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:LI1/x;

.field private final b:LHc/e$a;

.field private c:Ljava/lang/String;

.field private d:LI1/B;

.field private e:LHc/d;

.field private f:La8/m;


# direct methods
.method public constructor <init>(LHc/e$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ1/a$b;->b:LHc/e$a;

    .line 5
    .line 6
    new-instance p1, LI1/x;

    .line 7
    .line 8
    invoke-direct {p1}, LI1/x;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LJ1/a$b;->a:LI1/x;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic a()LI1/f;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ1/a$b;->b()LJ1/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b()LJ1/a;
    .locals 7

    .line 1
    new-instance v0, LJ1/a;

    .line 2
    .line 3
    iget-object v1, p0, LJ1/a$b;->b:LHc/e$a;

    .line 4
    .line 5
    iget-object v2, p0, LJ1/a$b;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, LJ1/a$b;->e:LHc/d;

    .line 8
    .line 9
    iget-object v4, p0, LJ1/a$b;->a:LI1/x;

    .line 10
    .line 11
    iget-object v5, p0, LJ1/a$b;->f:La8/m;

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    invoke-direct/range {v0 .. v6}, LJ1/a;-><init>(LHc/e$a;Ljava/lang/String;LHc/d;LI1/x;La8/m;LJ1/a$a;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, LJ1/a$b;->d:LI1/B;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LI1/b;->i(LI1/B;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-object v0
.end method

.method public final c(Ljava/util/Map;)LJ1/a$b;
    .locals 1

    .line 1
    iget-object v0, p0, LJ1/a$b;->a:LI1/x;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI1/x;->a(Ljava/util/Map;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
