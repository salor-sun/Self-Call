.class public final synthetic Lu9/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;


# instance fields
.field public final synthetic a:LW9/c;

.field public final synthetic b:Lxc/N;

.field public final synthetic c:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic d:Ljava/util/concurrent/ConcurrentLinkedQueue;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu9/b;->a:LW9/c;

    iput-object p2, p0, Lu9/b;->b:Lxc/N;

    iput-object p3, p0, Lu9/b;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-object p4, p0, Lu9/b;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    iput-object p5, p0, Lu9/b;->e:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onPurchaseError(LM8/T;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lu9/b;->a:LW9/c;

    iget-object v1, p0, Lu9/b;->b:Lxc/N;

    iget-object v2, p0, Lu9/b;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v3, p0, Lu9/b;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    iget-object v4, p0, Lu9/b;->e:Ljava/lang/String;

    move-object v5, p1

    invoke-static/range {v0 .. v5}, Lu9/f;->c(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;LM8/T;)V

    return-void
.end method
