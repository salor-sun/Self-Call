.class public abstract LSb/i$b;
.super LSb/a$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LSb/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "b"
.end annotation


# instance fields
.field private q:LSb/d;


# direct methods
.method protected constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LSb/a$a;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LSb/d;->q:LSb/d;

    .line 5
    .line 6
    iput-object v0, p0, LSb/i$b;->q:LSb/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final j()LSb/d;
    .locals 1

    .line 1
    iget-object v0, p0, LSb/i$b;->q:LSb/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract k(LSb/i;)LSb/i$b;
.end method

.method public final l(LSb/d;)LSb/i$b;
    .locals 0

    .line 1
    iput-object p1, p0, LSb/i$b;->q:LSb/d;

    .line 2
    .line 3
    return-object p0
.end method
