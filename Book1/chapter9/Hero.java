public class Hero {
  String name;
  int hp;
  // フィールドにクラス型の変数を宣言することもできる
  // あるクラスが別のクラスをフィールドとして利用している関係をhas-aの関係と言う
  Sword sword;
  public void attack() {
    System.out.println(this.name + "は攻撃した!");
    System.out.println("敵に5ポイントのダメージを与えた!");
  }
  // 以前からあったコンストラクタ①
  public Hero(String name) {
    this.hp = 100;
    this.name = name;
  }
  // 新しく作ったコンストラクタ②
  public Hero() {
    // this.hp = 100;
    // // ダミーの名前を設定する
    // this.name = "ダミー";

    // コンストラクタ①を呼び出すようにJVMに依頼する
    // this.メンバ名のthisは自分自身のインスタンスを表し、this（引数）のthis()は同一クラスの別コンストラクタを呼び出すためのもの
    this("ダミー");
  }
}