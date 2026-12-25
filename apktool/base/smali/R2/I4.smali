.class public final synthetic LR2/I4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/H4$b;

.field public final synthetic r:I

.field public final synthetic s:Ljava/util/List;

.field public final synthetic t:LR2/c3$g;


# direct methods
.method public synthetic constructor <init>(LR2/H4$b;ILjava/util/List;LR2/c3$g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/I4;->q:LR2/H4$b;

    iput p2, p0, LR2/I4;->r:I

    iput-object p3, p0, LR2/I4;->s:Ljava/util/List;

    iput-object p4, p0, LR2/I4;->t:LR2/c3$g;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/I4;->q:LR2/H4$b;

    iget v1, p0, LR2/I4;->r:I

    iget-object v2, p0, LR2/I4;->s:Ljava/util/List;

    iget-object v3, p0, LR2/I4;->t:LR2/c3$g;

    invoke-static {v0, v1, v2, v3}, LR2/H4$b;->c(LR2/H4$b;ILjava/util/List;LR2/c3$g;)V

    return-void
.end method
