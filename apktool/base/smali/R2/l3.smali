.class public final synthetic LR2/l3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/D3$e;


# instance fields
.field public final synthetic a:LR2/R6;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:LR2/c3$g;


# direct methods
.method public synthetic constructor <init>(LR2/R6;ZZLR2/c3$g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/l3;->a:LR2/R6;

    iput-boolean p2, p0, LR2/l3;->b:Z

    iput-boolean p3, p0, LR2/l3;->c:Z

    iput-object p4, p0, LR2/l3;->d:LR2/c3$g;

    return-void
.end method


# virtual methods
.method public final a(LR2/c3$f;I)V
    .locals 6

    .line 1
    iget-object v0, p0, LR2/l3;->a:LR2/R6;

    iget-boolean v1, p0, LR2/l3;->b:Z

    iget-boolean v2, p0, LR2/l3;->c:Z

    iget-object v3, p0, LR2/l3;->d:LR2/c3$g;

    move-object v4, p1

    move v5, p2

    invoke-static/range {v0 .. v5}, LR2/D3;->v(LR2/R6;ZZLR2/c3$g;LR2/c3$f;I)V

    return-void
.end method
