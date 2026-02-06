package jp.co.ntt_f.ops.common.bizcomponent.alarm;

import java.util.Date;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] アラームタイマ管理機能ビジネスオブジェクト</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福
 */
public class SComAlarmTimerManageBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComAlarmTimerManageBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * アラーム設定IDです。
     */
    private String almsId = null;

    /**
     * 通知時間です。
     */
    private Date tuchiMtm = null;

    /**
     * 通知間隔です。
     */
    private String tuchiIntval = null;

    /**
     * 繰り返し有効フラグです。
     */
    private String orikaeFlg = null;
    
    /**
     * タイマ管理ID(タスクＩＤ)です。
     */
    private String taskId = null;

    /**
     * 対応基本IDです。
     */
    private String taiouId = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComAlarmTimerManageBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SComAlarmTimerManageBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] アラーム設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム設定ID
     */
    public String getAlmsId() {
        return almsId;
    }

    /**
     * <p>[概 要] アラーム設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmsId アラーム設定ID
     */
    public void setAlmsId(String newAlmsId) {
        almsId = newAlmsId;
    }

    /**
     * <p>[概 要] 通知時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知時間
     */
    public Date getTuchiMtm() {
        return tuchiMtm;
    }

    /**
     * <p>[概 要] 通知時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiMtm 通知時間
     */
    public void setTuchiMtm(Date newTuchiMtm) {
        tuchiMtm = newTuchiMtm;
    }

    /**
     * <p>[概 要] タイマ管理ID(タスクＩＤ)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイマ管理ID(タスクＩＤ)
     */
    public String getTaskId() {
        return taskId;
    }

    /**
     * <p>[概 要] タイマ管理ID(タスクＩＤ)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaskId タイマ管理ID(タスクＩＤ)
     */
    public void setTaskId(String newTaskId) {
        taskId = newTaskId;
    }

    /**
     * <p>[概 要] 対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return taiouId 対応基本ID
     */
    public String getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(String newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 通知間隔を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return tuchiIntval 通知間隔
     */
    public String getTuchiIntval() {
        return tuchiIntval;
    }

    /**
     * <p>[概 要] 通知間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiIntval 通知間隔
     */
    public void setTuchiIntval(String newTuchiIntval) {
        tuchiIntval = newTuchiIntval;
    }

    /**
     * <p>[概 要] 繰り返し有効フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return tuchiIntval 繰り返し有効フラグ
     */
    public String getOrikaeFlg() {
        return orikaeFlg;
    }

    /**
     * <p>[概 要] 繰り返し有効フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOrikaeFlg 繰り返し有効フラグ
     */
    public void setOrikaeFlg(String newOrikaeFlg) {
        orikaeFlg = newOrikaeFlg;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", almsId = ");
        sb.append(almsId);
        sb.append(", tuchiMtm = ");
        sb.append(tuchiMtm);
        sb.append(", tuchiIntval = ");
        sb.append(tuchiIntval);
        sb.append(", taskId = ");
        sb.append(taskId);
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", orikaeFlg = ");
        sb.append(orikaeFlg);
        return sb.toString();

    }
}

/*
 * $Log: SComAlarmTimerManageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
