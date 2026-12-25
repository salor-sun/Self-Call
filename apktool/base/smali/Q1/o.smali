.class public final synthetic LQ1/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LQ1/t$a;

.field public final synthetic r:LQ1/t;

.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(LQ1/t$a;LQ1/t;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ1/o;->q:LQ1/t$a;

    iput-object p2, p0, LQ1/o;->r:LQ1/t;

    iput p3, p0, LQ1/o;->s:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LQ1/o;->q:LQ1/t$a;

    iget-object v1, p0, LQ1/o;->r:LQ1/t;

    iget v2, p0, LQ1/o;->s:I

    invoke-static {v0, v1, v2}, LQ1/t$a;->c(LQ1/t$a;LQ1/t;I)V

    return-void
.end method
