.class final Li0/f$c;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li0/f;->S1()Li0/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lbb/D;


# direct methods
.method constructor <init>(Lbb/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li0/f$c;->r:Lbb/D;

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
    .locals 2

    .line 1
    sget-object v0, Lo0/E0;->q:Lo0/E0;

    .line 2
    .line 3
    invoke-static {p1}, Li0/f;->M1(Li0/f;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Li0/f$c;->r:Lbb/D;

    .line 10
    .line 11
    iput-object p1, v1, Lbb/D;->q:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-virtual {p1}, Li0/f;->U1()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    sget-object p1, Lo0/E0;->r:Lo0/E0;

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    return-object v0
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li0/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Li0/f$c;->a(Li0/f;)Lo0/E0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
