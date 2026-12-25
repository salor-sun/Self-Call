.class public final synthetic Li6/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li6/a;


# instance fields
.field public final synthetic a:Li6/o;

.field public final synthetic b:Li6/a;

.field public final synthetic c:Ljava/util/concurrent/Executor;


# direct methods
.method public synthetic constructor <init>(Li6/o;Li6/a;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Li6/e;->a:Li6/o;

    iput-object p2, p0, Li6/e;->b:Li6/a;

    iput-object p3, p0, Li6/e;->c:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final a(Li6/n;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Li6/e;->a:Li6/o;

    iget-object v1, p0, Li6/e;->b:Li6/a;

    iget-object v2, p0, Li6/e;->c:Ljava/util/concurrent/Executor;

    invoke-static {v0, v1, v2, p1}, Li6/n;->d(Li6/o;Li6/a;Ljava/util/concurrent/Executor;Li6/n;)LMa/D;

    move-result-object p1

    return-object p1
.end method
