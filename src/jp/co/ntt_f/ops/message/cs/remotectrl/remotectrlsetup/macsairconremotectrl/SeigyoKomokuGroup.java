package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 遠隔制御項目情報クラスです。</p>
 * <p>[詳 細] 遠隔制御項目情報の繰り返し部です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public class SeigyoKomokuGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SeigyoKomokuGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 遠隔制御項目値です。
     */
    private String seigyokomokuVal;

    /**
     * 遠隔制御項目です。
     */
    private String seigyokomoku;

    /**
     * 遠隔制御項目CD1です。
     */
    private String seigyokomokuCd1;

    /**
     * 遠隔制御項目CD2です。
     */
    private String seigyokomokuCd2;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SeigyoKomokuGroup() {

        super();
    }


    /**
     * <p>[概 要] 遠隔制御項目値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目値
     */
    public String getSeigyokomokuVal() {

        return seigyokomokuVal;
    }


    /**
     * <p>[概 要] 遠隔制御項目値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyokomokuVal 遠隔制御項目値
     */
    public void setSeigyokomokuVal(String newSeigyokomokuVal) {

        seigyokomokuVal = newSeigyokomokuVal;
    }


    /**
     * <p>[概 要] 遠隔制御項目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目
     */
    public String getSeigyokomoku() {

        return seigyokomoku;
    }


    /**
     * <p>[概 要] 遠隔制御項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyokomoku 遠隔制御項目
     */
    public void setSeigyokomoku(String newSeigyokomoku) {

        seigyokomoku = newSeigyokomoku;
    }


    /**
     * <p>[概 要] 遠隔制御項目CD1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目CD1
     */
    public String getSeigyokomokuCd1() {

        return seigyokomokuCd1;
    }


    /**
     * <p>[概 要] 遠隔制御項目CD1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyokomokuCd1 遠隔制御項目CD1
     */
    public void setSeigyokomokuCd1(String newSeigyokomokuCd1) {

        seigyokomokuCd1 = newSeigyokomokuCd1;
    }


    /**
     * <p>[概 要] 遠隔制御項目CD2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目CD2
     */
    public String getSeigyokomokuCd2() {

        return seigyokomokuCd2;
    }


    /**
     * <p>[概 要] 遠隔制御項目CD2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyokomokuCd2 遠隔制御項目CD2
     */
    public void setSeigyokomokuCd2(String newSeigyokomokuCd2) {

        seigyokomokuCd2 = newSeigyokomokuCd2;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 配列添字
     * @return 文字列
     */
    public String toString(int index) {

        StringBuffer sb = new StringBuffer();

        sb.append("seigyokomokuVal[" + index + "] = ");
        sb.append(seigyokomokuVal);
        sb.append(", seigyokomoku[" + index + "] = ");
        sb.append(seigyokomoku);
        sb.append(", seigyokomokuCd1[" + index + "] = ");
        sb.append(seigyokomokuCd1);
        sb.append(", seigyokomokuCd2[" + index + "] = ");
        sb.append(seigyokomokuCd2);

        return sb.toString();

    }
}
/*
 * $Log: SeigyoKomokuGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
