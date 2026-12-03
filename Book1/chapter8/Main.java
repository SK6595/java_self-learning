public class Main {
  public static void main(String[] args) {
      // 1.勇者を生成
      Hero h = new Hero();
      // 2.フィールドに初期値をセット
      // 変数のnameに代入
      h.name = "ミナト";
      // 変数hのhpに代入
      h.hp = 100;
      // 変数hのnameを取り出す
      System.out.println("勇者" + h.name + "を生み出しました!");
      // 3.勇者のメソッドを呼び出してゆく
      h.sit(5);
      h.slip();
      h.sit(25);
      h.run();
  }
}