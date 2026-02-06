package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態情報項目です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class OpeStatInfoKomoku implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoKomoku.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 試験項目名称です。
     */
    private String sknkomokuNm = null;

    /**
     * 処理番号です。
     */
    private String shoriNo = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfoKomoku() {

    }


    /**
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public String getShoriNo() {

        return shoriNo;
    }


    /**
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(String newShoriNo) {

        shoriNo = newShoriNo;
    }


    /**
     * <p>[概 要] 試験項目名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験項目名称
     */
    public String getSknkomokuNm() {

        return sknkomokuNm;
    }


    /**
     * <p>[概 要] 試験項目名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknkomokuNm 試験項目名称
     */
    public void setSknkomokuNm(String newSknkomokuNm) {

        sknkomokuNm = newSknkomokuNm;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index インデックス
     * @return 文字列
     */
    public String toString(int index) {

        StringBuffer sb = new StringBuffer();
        sb.append("sknkomokuNm[" + index + "] = ");
        sb.append(sknkomokuNm);
        sb.append(", shoriNo[" + index + "] = ");
        sb.append(shoriNo);
        return sb.toString();
    }

}

/*
 * $Log: OpeStatInfoKomoku.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

