.class public final synthetic Lu9/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldev/hyo/openiap/listener/OpenIapSubscriptionBillingIssueListener;


# instance fields
.field public final synthetic a:LW9/c;

.field public final synthetic b:Lxc/N;

.field public final synthetic c:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic d:Ljava/util/concurrent/ConcurrentLinkedQueue;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu9/e;->a:LW9/c;

    iput-object p2, p0, Lu9/e;->b:Lxc/N;

    iput-object p3, p0, Lu9/e;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-object p4, p0, Lu9/e;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    iput-object p5, p0, Lu9/e;->e:Ljava/lang/String;

    iput-object p6, p0, Lu9/e;->f:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onSubscriptionBillingIssue(LM8/h1;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lu9/e;->a:LW9/c;

    iget-object v1, p0, Lu9/e;->b:Lxc/N;

    iget-object v2, p0, Lu9/e;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v3, p0, Lu9/e;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    iget-object v4, p0, Lu9/e;->e:Ljava/lang/String;

    iget-object v5, p0, Lu9/e;->f:Ljava/lang/String;

    move-object v6, p1

    invoke-static/range {v0 .. v6}, Lu9/f;->b(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;LM8/h1;)V

    return-void
.end method
