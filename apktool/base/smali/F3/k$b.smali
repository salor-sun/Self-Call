.class LF3/k$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF3/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "b"
.end annotation


# instance fields
.field final a:LI3/a;

.field final b:LI3/a;

.field final c:LI3/a;

.field final d:LI3/a;

.field final e:LF3/m;

.field final f:LF3/p$a;

.field final g:Lf1/e;


# direct methods
.method constructor <init>(LI3/a;LI3/a;LI3/a;LI3/a;LF3/m;LF3/p$a;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LF3/k$b$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LF3/k$b$a;-><init>(LF3/k$b;)V

    .line 7
    .line 8
    .line 9
    const/16 v1, 0x96

    .line 10
    .line 11
    invoke-static {v1, v0}, La4/a;->d(ILa4/a$d;)Lf1/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LF3/k$b;->g:Lf1/e;

    .line 16
    .line 17
    iput-object p1, p0, LF3/k$b;->a:LI3/a;

    .line 18
    .line 19
    iput-object p2, p0, LF3/k$b;->b:LI3/a;

    .line 20
    .line 21
    iput-object p3, p0, LF3/k$b;->c:LI3/a;

    .line 22
    .line 23
    iput-object p4, p0, LF3/k$b;->d:LI3/a;

    .line 24
    .line 25
    iput-object p5, p0, LF3/k$b;->e:LF3/m;

    .line 26
    .line 27
    iput-object p6, p0, LF3/k$b;->f:LF3/p$a;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method a(LD3/f;ZZZZ)LF3/l;
    .locals 7

    .line 1
    iget-object v0, p0, LF3/k$b;->g:Lf1/e;

    .line 2
    .line 3
    invoke-interface {v0}, Lf1/e;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LF3/l;

    .line 8
    .line 9
    invoke-static {v0}, LZ3/k;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    move-object v1, v0

    .line 14
    check-cast v1, LF3/l;

    .line 15
    .line 16
    move-object v2, p1

    .line 17
    move v3, p2

    .line 18
    move v4, p3

    .line 19
    move v5, p4

    .line 20
    move v6, p5

    .line 21
    invoke-virtual/range {v1 .. v6}, LF3/l;->l(LD3/f;ZZZZ)LF3/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method
