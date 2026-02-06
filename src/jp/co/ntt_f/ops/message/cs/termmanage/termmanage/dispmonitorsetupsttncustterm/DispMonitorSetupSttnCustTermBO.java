package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorsetupsttncustterm;

import java.sql.Timestamp;
import java.util.List;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 監視設定状況表示(お客様端末)画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @see AbstractCsMessage
 */
public final class DispMonitorSetupSttnCustTermBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorSetupSttnCustTermBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0014";

    /**
     * 端末名です。
     */
    private String termName = null;

    /**
     * 監視区域設定フラグです。
     */
    private String areaFlg = null;

    /**
     * 他社資産停電設定フラグです。
     */
    private String ocPowerFailureFlg = null;

    /**
     * 他社資産エンジン設定フラグです。
     */
    private String ocEngineFlg = null;

    /**
     * 端末状態です。
     */
    private String termStatus = null;

    /**
     * 更新日時です。
     */
    private Timestamp updTime = null;

    /**
     * 処理IDです。
     */
    private String processId = null;

    /**
     * 自センタ詳細行のコレクションです。
     */
    private List detail = null;

    /**
     * 統制排他機能用フラグです。
     *
     */
    private boolean exclusiveFlg = false;

    /**
     * DBLINK名です。
     */
    private String dbLinkNm = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DispMonitorSetupSttnCustTermBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestMessage  コピーの基になるメッセージ
     */
    public DispMonitorSetupSttnCustTermBO(AbstractCsMessage newRequestMessage) {
        super(newRequestMessage);
    }

    /**
     * <p>[概 要] 監視区域設定フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視区域設定フラグ
     */
    public String getAreaFlg() {
        return areaFlg;
    }

    /**
     * <p>[概 要] 詳細行のコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 詳細行のコレクション
     */
    public List getDetail() {
        return detail;
    }

    /**
     * <p>[概 要] 統制端末排他制御フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 統制端末排他制御フラグ
     */
    public boolean isExclusiveFlg() {
        return exclusiveFlg;
    }

    /**
     * <p>[概 要] 他社資産エンジン設定フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 他社資産エンジン設定フラグ
     */
    public String getOcEngineFlg() {
        return ocEngineFlg;
    }

    /**
     * <p>[概 要] 他社資産停電設定フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 他社資産停電設定フラグ
     */
    public String getOcPowerFailureFlg() {
        return ocPowerFailureFlg;
    }

    /**
     * <p>[概 要] 処理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理ID
     */
    public String getProcessId() {
        return processId;
    }

    /**
     * <p>[概 要] 端末名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末名称
     */
    public String getTermName() {
        return termName;
    }

    /**
     * <p>[概 要] 端末状態名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末状態名称
     */
    public String getTermStatus() {
        return termStatus;
    }

    /**
     * <p>[概 要] DBLINK名をを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DBLINK名
     */
    public String getDbLinkNm() {
        return dbLinkNm;
    }

    /**
     * <p>[概 要] 更新日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新日時
     */
    public Timestamp getUpdTime() {
        return updTime;
    }

    /**
     * <p>[概 要] 監視区域設定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAreaFlg 監視区域設定フラグ
     */
    public void setAreaFlg(String newAreaFlg) {
        areaFlg = newAreaFlg;
    }

    /**
     * <p>[概 要] 詳細行のコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetail 詳細行のコレクション
     */
    public void setDetail(List newDetail) {
        detail = newDetail;
    }

    /**
     * <p>[概 要] 統制端末排他制御フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExclusiveFlg 統制端末排他制御フラグ
     */
    public void setExclusiveFlg(boolean newExclusiveFlg) {
        exclusiveFlg = newExclusiveFlg;
    }

    /**
     * <p>[概 要] 他社資産エンジン設定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOcEngineFlg 他社資産エンジン設定フラグ
     */
    public void setOcEngineFlg(String newOcEngineFlg) {
        ocEngineFlg = newOcEngineFlg;
    }

    /**
     * <p>[概 要] 他社資産停電設定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOcPowerFailureFlg 他社資産停電設定フラグ
     */
    public void setOcPowerFailureFlg(String newOcPowerFailureFlg) {
        ocPowerFailureFlg = newOcPowerFailureFlg;
    }

    /**
     * <p>[概 要] 処理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcessId 処理ID
     */
    public void setProcessId(String newProcessId) {
        processId = newProcessId;
    }

    /**
     * <p>[概 要] 端末名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermName 端末名称
     */
    public void setTermName(String newTermName) {
        termName = newTermName;
    }

    /**
     * <p>[概 要] 端末状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermStatus 端末状態
     */
    public void setTermStatus(String newTermStatus) {
        termStatus = newTermStatus;
    }

    /**
     * <p>[概 要] DBLINK名をを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDbLinkNm DBLINK名
     */
    public void setDbLinkNm(String newDbLinkNm) {
        dbLinkNm = newDbLinkNm;
    }

    /**
     * <p>[概 要] 更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdTime 更新日時
     */
    public void setUpdTime(Timestamp newUpdTime) {
        updTime = newUpdTime;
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
        sb.append(", processId = ");                //処理ＩＤ
        sb.append(processId);
        sb.append(", termName = ");                 //端末名
        sb.append(termName);
        sb.append(", termStatus = ");               //端末状態
        sb.append(termStatus);
        sb.append(", exclusiveFlg = ");             //統制排他用フラグ
        sb.append(String.valueOf(exclusiveFlg));
        sb.append(", areaFlg = ");                  //監視区域設定フラグ
        sb.append(String.valueOf(areaFlg));
        sb.append(", ocPowerFailureFlg = ");        //他社資産停電設定フラグ
        sb.append(String.valueOf(ocPowerFailureFlg));
        sb.append(", ocEngineFlg = ");              //他社資産エンジン設定フラグ
        sb.append(ocEngineFlg);
        sb.append(", updTime = ");                  //更新日時
        sb.append(updTime);
        sb.append(", detail = {");                  //詳細行のコレクション
        if (detail != null) {
            for (int i = 0; i < detail.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(detail.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        return sb.toString();
    }
}

/*
 * $Log: DispMonitorSetupSttnCustTermBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */