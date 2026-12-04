public class Main {
  public static void main(String[] args) {
      // 勇者を生成
      Hero h = new Hero();
      // フィールドに初期値をセット
      // 変数のnameに代入
      h.name = "ミナト";
      // 変数hのhpに代入
      h.hp = 100;
      
      // お化けキノコA（1匹目）を生成し初期化
      Matango m1 = new Matango();
      m1.hp = 50;
      m1.suffix = 'A';
      
      // お化けキノコB（2匹目）を生成し初期化
      Matango m2 = new Matango();
      m2.hp = 48;
      m2.suffix = 'B';
      
      // 冒険のはじまり
      // 勇者は転ぶ
      h.slip();
      // お化けキノコAが逃げる
      m1.run();
      // お化けキノコBも逃げる
      m2.run();
      // 勇者も逃げる
      h.run();
  }
}