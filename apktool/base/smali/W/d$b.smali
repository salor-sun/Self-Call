.class final LW/d$b;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW/d;->M1(LW/b;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:LW/b;

.field final synthetic s:LW/d;

.field final synthetic t:Lbb/z;


# direct methods
.method constructor <init>(LW/b;LW/d;Lbb/z;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW/d$b;->r:LW/b;

    .line 2
    .line 3
    iput-object p2, p0, LW/d$b;->s:LW/d;

    .line 4
    .line 5
    iput-object p3, p0, LW/d$b;->t:Lbb/z;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LW/d;)Lo0/E0;
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->t1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lo0/E0;->r:Lo0/E0;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-static {p1}, LW/d;->P1(LW/d;)LW/f;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    move v0, v2

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    move v0, v1

    .line 21
    :goto_0
    if-nez v0, :cond_2

    .line 22
    .line 23
    const-string v0, "DragAndDropTarget self reference must be null at the start of a drag and drop session"

    .line 24
    .line 25
    invoke-static {v0}, Ll0/a;->b(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_2
    invoke-static {p1}, LW/d;->O1(LW/d;)Lkotlin/jvm/functions/Function1;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    iget-object v3, p0, LW/d$b;->r:LW/b;

    .line 35
    .line 36
    invoke-interface {v0, v3}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, LW/f;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_3
    const/4 v0, 0x0

    .line 44
    :goto_1
    invoke-static {p1, v0}, LW/d;->R1(LW/d;LW/f;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p1}, LW/d;->P1(LW/d;)LW/f;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    move v0, v2

    .line 54
    goto :goto_2

    .line 55
    :cond_4
    move v0, v1

    .line 56
    :goto_2
    if-eqz v0, :cond_5

    .line 57
    .line 58
    iget-object v3, p0, LW/d$b;->s:LW/d;

    .line 59
    .line 60
    invoke-static {v3}, LW/d;->N1(LW/d;)LW/c;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-interface {v3, p1}, LW/c;->a(LW/f;)V

    .line 65
    .line 66
    .line 67
    :cond_5
    iget-object p1, p0, LW/d$b;->t:Lbb/z;

    .line 68
    .line 69
    iget-boolean v3, p1, Lbb/z;->q:Z

    .line 70
    .line 71
    if-nez v3, :cond_6

    .line 72
    .line 73
    if-eqz v0, :cond_7

    .line 74
    .line 75
    :cond_6
    move v1, v2

    .line 76
    :cond_7
    iput-boolean v1, p1, Lbb/z;->q:Z

    .line 77
    .line 78
    sget-object p1, Lo0/E0;->q:Lo0/E0;

    .line 79
    .line 80
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LW/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LW/d$b;->a(LW/d;)Lo0/E0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
