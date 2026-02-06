package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.losttestinfoget;

// CWK2-0109MA 追加開始
import java.sql.Timestamp;
// CWK2-0109MA 追加終了

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 劣化対象監視装置情報判定格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/15 CWK2-0109 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/08/15 野崎 啓史 CWK2-0109 MA 故障対応
 */
final class LostTargetMonitorEquipInfoJudgeGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LostTargetMonitorEquipInfoJudgeGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 監視装置履歴IDです。
     */
    private long ksouchiRid;

    /**
     * 処理番号です。
     */
    private String shoriNo;

// CWK2-0110MA 追加開始
      /**
       * 劣化試験情報取得起動開始時刻です。
       */
      private Timestamp lostStartTime;
// CWK2-0110MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public LostTargetMonitorEquipInfoJudgeGetBO() {
    }

    /**
     * <p>[概 要] 監視装置履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置履歴ID
     */
    public long getKsouchiRid() {
        return ksouchiRid;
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
     * <p>[概 要] 監視装置履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKsouchiRid 監視装置履歴ID
     */
    public void setKsouchiRid(long newKsouchiRid) {
        ksouchiRid = newKsouchiRid;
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
     * <p>[概 要] 劣化試験情報取得起動開始時刻を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0109 MA 対応により追加。</p>
     * @return lostStartTime 劣化試験情報取得起動開始時刻
     */
    public Timestamp getLostStartTime() {
        return lostStartTime;
    }

    /**
     * <p>[概 要] 劣化試験情報取得起動開始時刻を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0109 MA 対応により追加。</p>
     * @param newLostStartTime 劣化試験情報取得起動開始時刻
     */
    public void setLostStartTime(Timestamp newLostStartTime) {
        lostStartTime = newLostStartTime;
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
        sb.append(", ksouchiRid = ");
        sb.append(ksouchiRid);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        // CWK2-0109MA 追加開始
        sb.append(", lostStartTime = ");
        sb.append(lostStartTime);
        // CWK2-0109MA 追加終了
        return sb.toString();
    }
}
/*
 * $Log: LostTargetMonitorEquipInfoJudgeGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */