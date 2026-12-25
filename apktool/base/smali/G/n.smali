.class public final synthetic LG/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LG/s;

.field public final synthetic r:LH/a;

.field public final synthetic s:LG/z1;

.field public final synthetic t:LG/v0;


# direct methods
.method public synthetic constructor <init>(LG/s;LH/a;LG/z1;LG/v0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG/n;->q:LG/s;

    iput-object p2, p0, LG/n;->r:LH/a;

    iput-object p3, p0, LG/n;->s:LG/z1;

    iput-object p4, p0, LG/n;->t:LG/v0;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LG/n;->q:LG/s;

    iget-object v1, p0, LG/n;->r:LH/a;

    iget-object v2, p0, LG/n;->s:LG/z1;

    iget-object v3, p0, LG/n;->t:LG/v0;

    invoke-static {v0, v1, v2, v3}, LG/s;->c0(LG/s;LH/a;LG/z1;LG/v0;)LMa/D;

    move-result-object v0

    return-object v0
.end method
