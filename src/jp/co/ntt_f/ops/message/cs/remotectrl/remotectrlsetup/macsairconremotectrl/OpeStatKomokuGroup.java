package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態項目情報クラスです。</p>
 * <p>[詳 細] 運転状態項目情報の繰り返し部です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class OpeStatKomokuGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatKomokuGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 運転状態項目CDです。
     */
    private String untenJyotaiKomokuCd = null;

    /**
     * 運転状態名称です。
     */
    private String untenJyotaiNm = null;

    /**
     * 表示対象遠隔制御項目CDです。
     */
    private String dispTargetSeigyoKomokuCd = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatKomokuGroup() {

        super();
    }


    /**
     * <p>[概 要] 表示対象遠隔制御項目CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示対象遠隔制御項目CD
     */
    public String getDispTargetSeigyoKomokuCd() {

        return dispTargetSeigyoKomokuCd;
    }


    /**
     * <p>[概 要] 表示対象遠隔制御項目CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDispTargetSeigyoKomokuCd　表示対象遠隔制御項目CD
     */
    public void setDispTargetSeigyoKomokuCd(String newDispTargetSeigyoKomokuCd) {

        dispTargetSeigyoKomokuCd = newDispTargetSeigyoKomokuCd;
    }


    /**
     * <p>[概 要] 運転状態項目CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態項目CD
     */
    public String getUntenJyotaiKomokuCd() {

        return untenJyotaiKomokuCd;
    }


    /**
     * <p>[概 要] 運転状態項目CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntenJyotaiKomokuCd 運転状態項目CD
     */
    public void setUntenJyotaiKomokuCd(String newUntenJyotaiKomokuCd) {

        untenJyotaiKomokuCd = newUntenJyotaiKomokuCd;
    }


    /**
     * <p>[概 要] 運転状態名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態名称
     */
    public String getUntenJyotaiNm() {

        return untenJyotaiNm;
    }


    /**
     * <p>[概 要] 運転状態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntenJyotaiNm 運転状態名称
     */
    public void setUntenJyotaiNm(String newUntenJyotaiNm) {

        untenJyotaiNm = newUntenJyotaiNm;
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

        sb.append("untenJyotaiKomokuCd[" + index + "] = ");
        sb.append(untenJyotaiKomokuCd);
        sb.append(", untenJyotaiNm[" + index + "] = ");
        sb.append(untenJyotaiNm);
        sb.append(", dispTargetSeigyoKomokuCd[" + index + "] = ");
        sb.append(dispTargetSeigyoKomokuCd);

        return sb.toString();

    }
}
/*
 * $Log: OpeStatKomokuGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
