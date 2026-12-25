.class Lb8/f$a;
.super Lb8/F$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb8/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "a"
.end annotation


# instance fields
.field final synthetic q:Lb8/f;


# direct methods
.method constructor <init>(Lb8/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb8/f$a;->q:Lb8/f;

    .line 2
    .line 3
    invoke-direct {p0}, Lb8/F$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method a()Lb8/D;
    .locals 1

    .line 1
    iget-object v0, p0, Lb8/f$a;->q:Lb8/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    iget-object v0, p0, Lb8/f$a;->q:Lb8/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb8/f;->h()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
