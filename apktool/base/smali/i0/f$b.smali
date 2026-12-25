.class final Li0/f$b;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li0/f;->R1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lbb/z;


# direct methods
.method constructor <init>(Lbb/z;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li0/f$b;->r:Lbb/z;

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
.method public final a(Li0/f;)Lo0/E0;
    .locals 1

    .line 1
    invoke-static {p1}, Li0/f;->M1(Li0/f;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Li0/f$b;->r:Lbb/z;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p1, Lbb/z;->q:Z

    .line 11
    .line 12
    sget-object p1, Lo0/E0;->s:Lo0/E0;

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    sget-object p1, Lo0/E0;->q:Lo0/E0;

    .line 16
    .line 17
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li0/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Li0/f$b;->a(Li0/f;)Lo0/E0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
