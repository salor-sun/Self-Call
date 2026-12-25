.class public final synthetic Lf7/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lf7/r;

.field public final synthetic r:LY6/o;

.field public final synthetic s:I

.field public final synthetic t:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Lf7/r;LY6/o;ILjava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf7/g;->q:Lf7/r;

    iput-object p2, p0, Lf7/g;->r:LY6/o;

    iput p3, p0, Lf7/g;->s:I

    iput-object p4, p0, Lf7/g;->t:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lf7/g;->q:Lf7/r;

    iget-object v1, p0, Lf7/g;->r:LY6/o;

    iget v2, p0, Lf7/g;->s:I

    iget-object v3, p0, Lf7/g;->t:Ljava/lang/Runnable;

    invoke-static {v0, v1, v2, v3}, Lf7/r;->i(Lf7/r;LY6/o;ILjava/lang/Runnable;)V

    return-void
.end method
