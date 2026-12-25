.class public final Ln9/e$s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln9/e;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Ln9/e;


# direct methods
.method public constructor <init>(Ln9/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln9/e$s;->q:Ln9/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lexpo/modules/fetch/NativeResponse;

    .line 7
    .line 8
    iget-object v0, p0, Ln9/e$s;->q:Ln9/e;

    .line 9
    .line 10
    invoke-virtual {v0}, LW9/c;->a()LL9/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Ln9/e$s;->q:Ln9/e;

    .line 15
    .line 16
    invoke-static {v1}, Ln9/e;->u(Ln9/e;)Lxc/N;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-direct {p1, v0, v1}, Lexpo/modules/fetch/NativeResponse;-><init>(LL9/c;Lxc/N;)V

    .line 21
    .line 22
    .line 23
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ln9/e$s;->a([Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
