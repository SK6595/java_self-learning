public class Main {
  public static void main(String[] args) {
    // // Hero h1;を実行すると JVMは「Hero型の変数h1」をメモリ内に準備する
    // Hero h1;
    // // new Hero()が実行されると JVMはヒープ領域から必要な量のメモリを確保する
    // h1 = new Hero();
    // h.hp = 100;
    // Hero h2;
    // // 変数h1の内容をh2にコピーされているのは番地情報である
    // // 代入の結果 h1とh2の両方に同じ番地情報が入る
    // h2 = h1;
    // h2.hp = 200;
    // System.out.println(h1.hp)

    // Sword s = new Sword();
    // s.name = "炎の剣";
    // s.damage = 10;
    // Hero h = new Hero();
    // h.name = "ミナト";
    // h.hp = 100;
    // h.sword = s;
    // System.out.println("現在の武器は" + h.sword.name);

    // Hero h1 = new Hero();
    // h1.name = "ミナト";
    // h1.hp = 100;
    // Hero h2 = new Hero();
    // h2.name = "アサカ"
    // h2.hp = 100;
    // Wizard w = new Wizard();
    // w.name = "スガワラ"
    // w.hp = 50;
    // w.heal(h1); // ミナトを回復させる（HP: 100 →　110）
    // w.heal(h2); // アサカを回復させる（HP: 100 →　110）
    // w.heal(h2); // アサカを回復させる（HP: 100 →　110）

    // // Stringクラスはnewする時 ついでに追加情報を指定できる特別な仕組みに対応している
    // // Stringはインスタンスが生成された直後に 追加情報を自分自身の中に書き込む
    // String s = new String("こんにちは");
    // System.out.println(s);

    // 文字列引数があるのでコンストラクタ①が呼び出される
    Hero h = new Hero("ミナト");
    System.out.println(h1.name);
    // 引数がないのでコンストラクタ②が呼び出される
    Hero h2 = new Hero();
    System.out.println(h2.name);
  }
}