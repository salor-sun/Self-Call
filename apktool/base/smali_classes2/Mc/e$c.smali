.class public final LMc/e$c;
.super LWc/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LMc/e;-><init>(LHc/z;LHc/B;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic o:LMc/e;


# direct methods
.method constructor <init>(LMc/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LMc/e$c;->o:LMc/e;

    .line 2
    .line 3
    invoke-direct {p0}, LWc/f;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method protected B()V
    .locals 1

    .line 1
    iget-object v0, p0, LMc/e$c;->o:LMc/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LMc/e;->cancel()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
