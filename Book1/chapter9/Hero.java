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
}