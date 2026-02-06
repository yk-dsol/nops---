package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 通信サーバの特定格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 制御・リレー番号と処理番号に関しては注意が必要です。
 * 画面からは「制御・リレー番号(NUMBER)」が渡ってきます。この値は制御依頼の
 * 処理番号(CHAR(2))に登録します。DB項目「処理番号」はHEXの文字列で登録するので、
 * 変換をかけてINSERTする必要があります。また、このDB項目値「処理番号」は最終的にMUREに
 * 送信されますが、当処理は3種類の電文項目として送信するします。
 * 「処理番号(HEX)」、「処理番号(CHAR(2))」及び「リレ番号(HEX)」です。
 * ただし、同名の電文項目を作成することはできないので、CHAR(2)の方を
 * 電文項目「制御・リレー番号」としています。
 * 電文項目「制御・リレー番号」にはDB項目「処理番号」を引数に渡せるコンストラクタが
 * 定義されています。ゆえに、DBから電文項目を起こす際には変換を意識する必要はありません。
 * <li>16(画面よりDEC) ⇒ "0F"(DB HEX) ⇒ "16" (電文項目 制御・リレー番号)</li>
 * <li>16(画面よりDEC) ⇒ "0F"(DB HEX) ⇒ 0X0F (電文項目 処理番号)</li>
 * <li>16(画面よりDEC) ⇒ "0F"(DB HEX) ⇒ 0X0F (電文項目 リレ番号)</li>
 * </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
final class CommServerSpecifyBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommServerSpecifyBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 現用フラグです。
     */
    private int genyouFlg = NullValueConstants.INT_NULL;

    /**
     * センタ接続装置IDです。
     */
    private String centerDivId;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CommServerSpecifyBO() {
        super();
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 現用フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現用フラグ
     */
    public int getGenyouFlg() {
        return genyouFlg;
    }

    /**
     * <p>[概 要] 現用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenyouFlg 現用フラグ
     */
    public void setGenyouFlg(int newGenyouFlg) {
        genyouFlg = newGenyouFlg;
    }

    /**
     * <p>[概 要] センタ接続装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ID
     */
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ID
     */
    public void setCenterDivId(String newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", genyouFlg = ");
        sb.append(genyouFlg);
        sb.append(", centerDivId = ");
        sb.append(centerDivId);

        return sb.toString();

    }
}

/*
 * $Log: CommServerSpecifyBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
