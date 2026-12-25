.class Lb8/A$b$a;
.super Lb8/X;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb8/A$b;->listIterator(I)Ljava/util/ListIterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic r:Lb8/A$b;


# direct methods
.method constructor <init>(Lb8/A$b;Ljava/util/ListIterator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb8/A$b$a;->r:Lb8/A$b;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lb8/X;-><init>(Ljava/util/ListIterator;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lb8/A$b$a;->r:Lb8/A$b;

    .line 2
    .line 3
    iget-object v0, v0, Lb8/A$b;->r:La8/e;

    .line 4
    .line 5
    invoke-interface {v0, p1}, La8/e;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
