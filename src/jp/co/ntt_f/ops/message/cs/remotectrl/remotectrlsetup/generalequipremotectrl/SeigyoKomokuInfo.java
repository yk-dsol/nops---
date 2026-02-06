package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 遠隔制御項目情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class SeigyoKomokuInfo implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SeigyoKomokuInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 制御区分です。
     */
    private int contlKbn = NullValueConstants.INT_NULL;

    /**
     * 制御・リレー番号です。
     */
    private int seigyoRelayNo = NullValueConstants.INT_NULL;

    /**
     * 遠隔制御項目名称です。
     */
    private String seigyoKomokuNm = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SeigyoKomokuInfo() {

    }


    /**
     * <p>[概 要] 制御区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御区分
     */
    public int getContlKbn() {

        return contlKbn;
    }


    /**
     * <p>[概 要] 制御区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContlKbn 制御区分
     */
    public void setContlKbn(int newContlKbn) {

        contlKbn = newContlKbn;
    }


    /**
     * <p>[概 要] 遠隔制御項目名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目名称
     */
    public String getSeigyoKomokuNm() {

        return seigyoKomokuNm;
    }


    /**
     * <p>[概 要] 遠隔制御項目名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoKomokuNm 遠隔制御項目名称
     */
    public void setSeigyoKomokuNm(String newSeigyoKomokuNm) {

        seigyoKomokuNm = newSeigyoKomokuNm;
    }


    /**
     * <p>[概 要] 制御・リレー番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御・リレー番号
     */
    public int getSeigyoRelayNo() {

        return seigyoRelayNo;
    }


    /**
     * <p>[概 要] 制御・リレー番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoRelayNo 制御・リレー番号
     */
    public void setSeigyoRelayNo(int newSeigyoRelayNo) {

        seigyoRelayNo = newSeigyoRelayNo;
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
        sb.append("contlKbn[" + index + "] = ");
        sb.append(contlKbn);
        sb.append(", seigyoRelayNo[" + index + "] = ");
        sb.append(seigyoRelayNo);
        sb.append(", seigyoKomokuNm[" + index + "] = ");
        sb.append(seigyoKomokuNm);
        return sb.toString();
    }

}

/*
 * $Log: SeigyoKomokuInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

