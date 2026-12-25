.class public final LJb/h$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJb/x$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJb/h$a;->b(LQb/f;LQb/b;)LJb/x$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field private final synthetic a:LJb/x$a;

.field final synthetic b:LJb/x$a;

.field final synthetic c:LJb/h$a;

.field final synthetic d:LQb/f;

.field final synthetic e:Ljava/util/ArrayList;


# direct methods
.method constructor <init>(LJb/x$a;LJb/h$a;LQb/f;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJb/h$a$a;->b:LJb/x$a;

    .line 2
    .line 3
    iput-object p2, p0, LJb/h$a$a;->c:LJb/h$a;

    .line 4
    .line 5
    iput-object p3, p0, LJb/h$a$a;->d:LQb/f;

    .line 6
    .line 7
    iput-object p4, p0, LJb/h$a$a;->e:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, LJb/h$a$a;->a:LJb/x$a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a()V
    .locals 4

    .line 1
    iget-object v0, p0, LJb/h$a$a;->b:LJb/x$a;

    .line 2
    .line 3
    invoke-interface {v0}, LJb/x$a;->a()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJb/h$a$a;->c:LJb/h$a;

    .line 7
    .line 8
    iget-object v1, p0, LJb/h$a$a;->d:LQb/f;

    .line 9
    .line 10
    new-instance v2, LWb/a;

    .line 11
    .line 12
    iget-object v3, p0, LJb/h$a$a;->e:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-static {v3}, LNa/u;->I0(Ljava/util/List;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Lsb/c;

    .line 19
    .line 20
    invoke-direct {v2, v3}, LWb/a;-><init>(Lsb/c;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1, v2}, LJb/h$a;->h(LQb/f;LWb/g;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public b(LQb/f;LQb/b;)LJb/x$a;
    .locals 1

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJb/h$a$a;->a:LJb/x$a;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2}, LJb/x$a;->b(LQb/f;LQb/b;)LJb/x$a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public c(LQb/f;LQb/b;LQb/f;)V
    .locals 1

    .line 1
    const-string v0, "enumClassId"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "enumEntryName"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LJb/h$a$a;->a:LJb/x$a;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2, p3}, LJb/x$a;->c(LQb/f;LQb/b;LQb/f;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public d(LQb/f;LWb/f;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJb/h$a$a;->a:LJb/x$a;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2}, LJb/x$a;->d(LQb/f;LWb/f;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public e(LQb/f;)LJb/x$b;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h$a$a;->a:LJb/x$a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LJb/x$a;->e(LQb/f;)LJb/x$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public f(LQb/f;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LJb/h$a$a;->a:LJb/x$a;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LJb/x$a;->f(LQb/f;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
