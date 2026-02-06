package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

/**
 * <p>[概 要] 定間隔計測表示受取パラメータを表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IRegIntMeasDispCP {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IRegIntMeasDispCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 表示区分（メニューアイテム「ビル」からの起動）を表します。
     */
    int TYPE_BILL = 1;

    /**
     * 表示区分（メニューアイテム「設備」からの起動）を表します。
     */
    int TYPE_EQUIP = 2;

    /**
     * 表示区分（メニューアイテム「蓄電池（ビル）」からの起動）を表します。
     */
    int TYPE_BAT = 3;

    /**
     * 表示区分（メニューアイテム「ＥＮＧ（ビル）」からの起動）を表します。
     */
    int TYPE_ENG = 4;

    /**
     * <p>[概 要] 表示区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示区分
     */
    int getType();

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを返します。</p>
     * <p>[詳 細] 表示区分が <code>TYPE_BILL</code>, <code>TYPE_EQUIP</code>,
     * <code>TYPE_BAT</code>, <code>TYPE_ENG</code> 以外の場合、
     * このメソッドを呼び出すことはありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    int getOpssbtCd();

    /**
     * <p>[概 要] ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 表示区分が <code>TYPE_BILL</code>, <code>TYPE_EQUIP</code>,
     * <code>TYPE_BAT</code>, <code>TYPE_ENG</code> 以外の場合、
     * このメソッドを呼び出すことはありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    int getSitenCd();

    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 表示区分が <code>TYPE_BILL</code>, <code>TYPE_EQUIP</code>,
     * <code>TYPE_BAT</code>, <code>TYPE_ENG</code> 以外の場合、
     * このメソッドを呼び出すことはありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    int getEigyoCd();

    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 表示区分が <code>TYPE_BILL</code>, <code>TYPE_EQUIP</code>,
     * <code>TYPE_BAT</code>, <code>TYPE_ENG</code> 以外の場合、
     * このメソッドを呼び出すことはありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    int getScCd();

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 表示区分が <code>TYPE_BILL</code>, <code>TYPE_EQUIP</code>,
     * <code>TYPE_BAT</code>, <code>TYPE_ENG</code> 以外の場合、
     * このメソッドを呼び出すことはありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    String getBillId();

    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 表示区分が <code>TYPE_EQUIP</code> 以外の場合、
     * このメソッドを呼び出すことはありません。
     * つまり、表示区分が <code>TYPE_BILL</code>, <code>TYPE_BAT</code>, <code>TYPE_ENG</code>,
     * <code>TYPE_MAPSYS</code> の場合は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    String getSotiId();
}

/*
 * $Log: IRegIntMeasDispCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */