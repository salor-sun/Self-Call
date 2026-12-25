.class public final LHc/c$a$a;
.super LWc/r;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LHc/c$a;-><init>(LKc/d$d;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic r:LHc/c$a;


# direct methods
.method constructor <init>(LWc/a0;LHc/c$a;)V
    .locals 0

    .line 1
    iput-object p2, p0, LHc/c$a$a;->r:LHc/c$a;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LWc/r;-><init>(LWc/a0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, LHc/c$a$a;->r:LHc/c$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LHc/c$a;->s()LKc/d$d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LKc/d$d;->close()V

    .line 8
    .line 9
    .line 10
    invoke-super {p0}, LWc/r;->close()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
