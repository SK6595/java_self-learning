public class Hero {
  // 属性の定義
  String name; // 名前の宣言
  int hp; // HPの宣言
  // 操作の定義
  public void attack() {...}
  public void sleep() {
    // 自分自身のhpフィールド
    // thisは特別に準備された変数で 自分自身のインスタンスを意味する
    // 自分自身のインスタンスのhpフィールドに100を代入する
    this.hp = 100;
    // 自分自身のnameフィールド
    System.out.println(this.name + "は、眠って回復した！");
  }
  // 座る
  // 何秒座るか引数で受け取る
  public void sit(int sec) {
    // 座る秒数だけHPを増やす
    this.hp += sec;
    System.out.println(this.name + "は、" + sec + "秒座った！");
    System.out.println("HPが" + sec + "ポイント回復した");
  }
  // 転ぶ
  public void slip() {
    this.hp -= 5;
    System.out.println(this.name + "は、転んだ！");
    System.out.println("5のダメージ！");
  }
  // 逃げる
  public void run() {
    System.out.println(this.name + "は、逃げ出した！");
    System.out.println("GAMEOVER");
    System.out.println("最終HPは" + this.hp + "でした");
  }
}