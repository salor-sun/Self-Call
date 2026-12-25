.class public final LLc/c;
.super LLc/a;
.source "SourceFile"


# instance fields
.field final synthetic e:Lab/a;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLab/a;)V
    .locals 0

    .line 1
    iput-object p3, p0, LLc/c;->e:Lab/a;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, LLc/a;-><init>(Ljava/lang/String;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public f()J
    .locals 2

    .line 1
    iget-object v0, p0, LLc/c;->e:Lab/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, -0x1

    .line 7
    .line 8
    return-wide v0
.end method
