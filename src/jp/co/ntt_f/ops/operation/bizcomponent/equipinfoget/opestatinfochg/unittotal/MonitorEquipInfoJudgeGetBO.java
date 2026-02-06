package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.unittotal;

// CWK2-0110MA 追加開始
import java.sql.Timestamp;
// CWK2-0110MA 追加終了

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 監視装置情報判定格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/15 CWK2-0110 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/08/15 野崎 啓史 CWK2-0110 MA 故障対応
 */
public class MonitorEquipInfoJudgeGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorEquipInfoJudgeGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 処理番号です。
     */
    private String shoriNo;

// CWK2-0110MA 追加開始
     /**
      * ユニット集計起動開始時刻です。
      */
     private Timestamp unitStartTime;
// CWK2-0110MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitorEquipInfoJudgeGetBO() {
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
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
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
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] ユニット集計起動開始時刻を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0110 MA 対応により追加。</p>
     * @return unitStartTime ユニット集計起動開始時刻
     */
    public Timestamp getUnitStartTime() {
        return unitStartTime;
    }

    /**
     * <p>[概 要] ユニット集計起動開始時刻を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0110 MA 対応により追加。</p>
     * @param newUnitStartTime ユニット集計起動開始時刻
     */
    public void setUnitStartTime(Timestamp newUnitStartTime) {
        unitStartTime = newUnitStartTime;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        // CWK2-0110MA 追加開始
        sb.append(", unitStartTime = ");
        sb.append(unitStartTime);
        // CWK2-0110MA 追加終了
        return sb.toString();
    }
}
/*
 * $Log: MonitorEquipInfoJudgeGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */