package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 変更要求運転状態情報クラスです。</p>
 * <p>[詳 細] 変更要求運転状態情報の繰り返し部です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class ChgReqOpeStatInfoGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChgReqOpeStatInfoGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ゾーン番号です。
     */
    private String zoneNo;

    /**
     * ユニット番号です。
     */
    private String unitNo;

    /**
     * 遠隔制御項目です。
     */
    private String seigyokomoku;

    /**
     * 制御項目CDです。
     */
    private String seigyokomokuCd;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ChgReqOpeStatInfoGroup() {

        super();
    }


    /**
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号
     */
    public String getZoneNo() {

        return zoneNo;
    }


    /**
     * <p>[概 要] ゾーン番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZoneNo ゾーン番号
     */
    public void setZoneNo(String newZoneNo) {

        zoneNo = newZoneNo;
    }


    /**
     * <p>[概 要] ユニット番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット番号
     */
    public String getUnitNo() {

        return unitNo;
    }


    /**
     * <p>[概 要] ユニット番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitNo ユニット番号
     */
    public void setUnitNo(String newUnitNo) {

        unitNo = newUnitNo;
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
     * <p>[概 要] 制御項目CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御項目CD
     */
    public String getSeigyokomokuCd() {

        return seigyokomokuCd;
    }


    /**
     * <p>[概 要] 制御項目CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyokomokuCd 制御項目CD
     */
    public void setSeigyokomokuCd(String newSeigyokomokuCd) {

        seigyokomokuCd = newSeigyokomokuCd;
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

        sb.append("zoneNo[" + index + "] = ");
        sb.append(zoneNo);
        sb.append(", unitNo[" + index + "] = ");
        sb.append(unitNo);
        sb.append(", seigyokomoku[" + index + "] = ");
        sb.append(seigyokomoku);
        sb.append(", seigyokomokuCd[" + index + "] = ");
        sb.append(seigyokomokuCd);

        return sb.toString();

    }
}
/*
 * $Log: ChgReqOpeStatInfoGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
