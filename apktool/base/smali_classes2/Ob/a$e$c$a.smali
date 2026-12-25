.class final LOb/a$e$c$a;
.super LSb/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LOb/a$e$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LSb/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic c(LSb/e;LSb/g;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LOb/a$e$c$a;->j(LSb/e;LSb/g;)LOb/a$e$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j(LSb/e;LSb/g;)LOb/a$e$c;
    .locals 2

    .line 1
    new-instance v0, LOb/a$e$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, p2, v1}, LOb/a$e$c;-><init>(LSb/e;LSb/g;LOb/a$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
