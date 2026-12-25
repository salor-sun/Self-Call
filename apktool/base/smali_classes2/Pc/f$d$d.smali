.class public final LPc/f$d$d;
.super LLc/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LPc/f$d;->l(ZLPc/m;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic e:LPc/f$d;

.field final synthetic f:Z

.field final synthetic g:LPc/m;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLPc/f$d;ZLPc/m;)V
    .locals 0

    .line 1
    iput-object p3, p0, LPc/f$d$d;->e:LPc/f$d;

    .line 2
    .line 3
    iput-boolean p4, p0, LPc/f$d$d;->f:Z

    .line 4
    .line 5
    iput-object p5, p0, LPc/f$d$d;->g:LPc/m;

    .line 6
    .line 7
    invoke-direct {p0, p1, p2}, LLc/a;-><init>(Ljava/lang/String;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public f()J
    .locals 3

    .line 1
    iget-object v0, p0, LPc/f$d$d;->e:LPc/f$d;

    .line 2
    .line 3
    iget-boolean v1, p0, LPc/f$d$d;->f:Z

    .line 4
    .line 5
    iget-object v2, p0, LPc/f$d$d;->g:LPc/m;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, LPc/f$d;->o(ZLPc/m;)V

    .line 8
    .line 9
    .line 10
    const-wide/16 v0, -0x1

    .line 11
    .line 12
    return-wide v0
.end method
