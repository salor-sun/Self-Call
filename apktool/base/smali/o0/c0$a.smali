.class final Lo0/c0$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo0/c0;->d(Landroidx/compose/ui/e;LI/c;LI/c;)LI/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:LI/c;


# direct methods
.method constructor <init>(LI/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo0/c0$a;->r:LI/c;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/e$b;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/c0$a;->r:LI/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI/c;->b(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 7
    .line 8
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/compose/ui/e$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo0/c0$a;->a(Landroidx/compose/ui/e$b;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
