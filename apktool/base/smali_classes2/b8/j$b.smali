.class Lb8/j$b;
.super Lb8/j$e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb8/j;->A()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic u:Lb8/j;


# direct methods
.method constructor <init>(Lb8/j;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lb8/j$b;->u:Lb8/j;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, v0}, Lb8/j$e;-><init>(Lb8/j;Lb8/j$a;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method bridge synthetic b(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lb8/j$b;->e(I)Ljava/util/Map$Entry;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method e(I)Ljava/util/Map$Entry;
    .locals 2

    .line 1
    new-instance v0, Lb8/j$g;

    .line 2
    .line 3
    iget-object v1, p0, Lb8/j$b;->u:Lb8/j;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1}, Lb8/j$g;-><init>(Lb8/j;I)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
