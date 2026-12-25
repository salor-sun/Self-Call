.class public final synthetic LR2/q6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LR2/c3$g;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(LR2/c3$g;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/q6;->a:LR2/c3$g;

    iput p2, p0, LR2/q6;->b:I

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/q6;->a:LR2/c3$g;

    iget v1, p0, LR2/q6;->b:I

    check-cast p1, Lcom/google/common/util/concurrent/o;

    invoke-static {v0, v1, p1}, LR2/D6;->u2(LR2/c3$g;ILcom/google/common/util/concurrent/o;)V

    return-void
.end method
