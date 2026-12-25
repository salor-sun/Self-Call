.class public final Lqb/a;
.super Lbc/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lqb/a$a;
    }
.end annotation


# static fields
.field public static final e:Lqb/a$a;

.field private static final f:LQb/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lqb/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lqb/a$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lqb/a;->e:Lqb/a$a;

    .line 8
    .line 9
    const-string v0, "clone"

    .line 10
    .line 11
    invoke-static {v0}, LQb/f;->l(Ljava/lang/String;)LQb/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "identifier(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lqb/a;->f:LQb/f;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(Lhc/n;Lrb/e;)V
    .locals 1

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "containingClass"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Lbc/f;-><init>(Lhc/n;Lrb/e;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static final synthetic n()LQb/f;
    .locals 1

    .line 1
    sget-object v0, Lqb/a;->f:LQb/f;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method protected j()Ljava/util/List;
    .locals 14

    .line 1
    invoke-virtual {p0}, Lbc/f;->m()Lrb/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lsb/h;->m:Lsb/h$a;

    .line 6
    .line 7
    invoke-virtual {v1}, Lsb/h$a;->b()Lsb/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Lqb/a;->f:LQb/f;

    .line 12
    .line 13
    sget-object v3, Lrb/b$a;->q:Lrb/b$a;

    .line 14
    .line 15
    sget-object v4, Lrb/h0;->a:Lrb/h0;

    .line 16
    .line 17
    invoke-static {v0, v1, v2, v3, v4}, Lub/O;->s1(Lrb/m;Lsb/h;LQb/f;Lrb/b$a;Lrb/h0;)Lub/O;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-virtual {p0}, Lbc/f;->m()Lrb/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Lrb/e;->Q0()Lrb/c0;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v9

    .line 37
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v10

    .line 41
    invoke-virtual {p0}, Lbc/f;->m()Lrb/e;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, LYb/e;->m(Lrb/m;)Lob/i;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0}, Lob/i;->i()Lic/d0;

    .line 50
    .line 51
    .line 52
    move-result-object v11

    .line 53
    sget-object v12, Lrb/E;->t:Lrb/E;

    .line 54
    .line 55
    sget-object v13, Lrb/t;->c:Lrb/u;

    .line 56
    .line 57
    const/4 v6, 0x0

    .line 58
    invoke-virtual/range {v5 .. v13}, Lub/O;->u1(Lrb/c0;Lrb/c0;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lic/S;Lrb/E;Lrb/u;)Lub/O;

    .line 59
    .line 60
    .line 61
    invoke-static {v5}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    return-object v0
.end method
