.class public final synthetic LG/Z0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:LG/a1;

.field public final synthetic r:I

.field public final synthetic s:Lq/K;


# direct methods
.method public synthetic constructor <init>(LG/a1;ILq/K;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG/Z0;->q:LG/a1;

    iput p2, p0, LG/Z0;->r:I

    iput-object p3, p0, LG/Z0;->s:Lq/K;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LG/Z0;->q:LG/a1;

    iget v1, p0, LG/Z0;->r:I

    iget-object v2, p0, LG/Z0;->s:Lq/K;

    check-cast p1, LG/x;

    invoke-static {v0, v1, v2, p1}, LG/a1;->b(LG/a1;ILq/K;LG/x;)LMa/D;

    move-result-object p1

    return-object p1
.end method
