.class public final synthetic Li6/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Li6/a;

.field public final synthetic r:Li6/n;

.field public final synthetic s:Li6/o;


# direct methods
.method public synthetic constructor <init>(Li6/a;Li6/n;Li6/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Li6/l;->q:Li6/a;

    iput-object p2, p0, Li6/l;->r:Li6/n;

    iput-object p3, p0, Li6/l;->s:Li6/o;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Li6/l;->q:Li6/a;

    iget-object v1, p0, Li6/l;->r:Li6/n;

    iget-object v2, p0, Li6/l;->s:Li6/o;

    invoke-static {v0, v1, v2}, Li6/n$a;->a(Li6/a;Li6/n;Li6/o;)V

    return-void
.end method
