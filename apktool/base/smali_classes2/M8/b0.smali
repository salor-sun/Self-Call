.class public final synthetic LM8/b0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx3/C;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic b:LM8/i0;

.field public final synthetic c:LN8/c;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/atomic/AtomicReference;LM8/i0;LN8/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/b0;->a:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object p2, p0, LM8/b0;->b:LM8/i0;

    iput-object p3, p0, LM8/b0;->c:LN8/c;

    return-void
.end method


# virtual methods
.method public final n(Lcom/android/billingclient/api/e;Ljava/util/List;)V
    .locals 3

    .line 1
    iget-object v0, p0, LM8/b0;->a:Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v1, p0, LM8/b0;->b:LM8/i0;

    iget-object v2, p0, LM8/b0;->c:LN8/c;

    invoke-static {v0, v1, v2, p1, p2}, LM8/i0;->s(Ljava/util/concurrent/atomic/AtomicReference;LM8/i0;LN8/c;Lcom/android/billingclient/api/e;Ljava/util/List;)V

    return-void
.end method
