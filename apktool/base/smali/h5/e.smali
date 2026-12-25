.class public final synthetic Lh5/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Ljava/lang/Object;

.field public final synthetic r:Lh5/j;

.field public final synthetic s:Ld4/d;

.field public final synthetic t:Lo5/k;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Lh5/j;Ld4/d;Lo5/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh5/e;->q:Ljava/lang/Object;

    iput-object p2, p0, Lh5/e;->r:Lh5/j;

    iput-object p3, p0, Lh5/e;->s:Ld4/d;

    iput-object p4, p0, Lh5/e;->t:Lo5/k;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lh5/e;->q:Ljava/lang/Object;

    iget-object v1, p0, Lh5/e;->r:Lh5/j;

    iget-object v2, p0, Lh5/e;->s:Ld4/d;

    iget-object v3, p0, Lh5/e;->t:Lo5/k;

    invoke-static {v0, v1, v2, v3}, Lh5/j;->c(Ljava/lang/Object;Lh5/j;Ld4/d;Lo5/k;)V

    return-void
.end method
