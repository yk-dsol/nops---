package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupothercoasstinfo;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 他社資産情報設定画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 * @see AbstractCsMessage
 */
public final class SetupOtherCoAsstInfoBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupOtherCoAsstInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0017";

    /**
     * 詳細行のコレクションです。
     */
    private List detail = null;

    /**
     * 資産管理会社CDです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称です。
     */
    private String sisnkaiNm = null;

    /**
     * 停電エンジン資産識別（停電）です。
     */
    private int tidenSbt = NullValueConstants.INT_NULL;

    /**
     * 停電エンジン資産識別（エンジン）です。
     */
    private int engSbt = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * エンジン解除情報のコレクションです。
     */
    private List engList = null;

    /**
     * プロセスIDです。
     */
    private String processId = null;

    /**
     * シーケンス名称です。
     */
    private String seq = null;

    /**
     * DBLINK名です。
     */
    private String dbLinkNm = null;

    /**
     * 設定編集中のお客様端末管理IDです。
     */
    private String selectedTermId = null;

    /**
     * 設定編集中のお客様端末名称です。
     */
    private String selectedTermName = null;

    /**
     * 運用状態フラグです。
     */
    private boolean operationFlg;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupOtherCoAsstInfoBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage リクエストメッセージ
     */
    public SetupOtherCoAsstInfoBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] テーブル詳細行を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   テーブル詳細行
     */
    public List getDetail() {
        return detail;
    }

    /**
     * <p>[概 要] テーブル詳細行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDetail テーブル詳細行
     */
    public void setDetail(List newDetail) {
        detail = newDetail;
    }

    /**
     * <p>[概 要] 資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   資産管理会社CD
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSisnkaiCd 資産管理会社CD
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   資産管理会社名称
     */
    public String getSisnkaiNm() {
        return sisnkaiNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSisnkaiNm 資産管理会社名称
     */
    public void setSisnkaiNm(String newSisnkaiNm) {
        sisnkaiNm = newSisnkaiNm;
    }

    /**
     * <p>[概 要] 停電エンジン資産識別（停電）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   停電エンジン資産識別（停電）
     */
    public int getTidenSbt() {
        return tidenSbt;
    }

    /**
     * <p>[概 要] 停電エンジン資産識別（停電）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTidenSbt 停電エンジン資産識別（停電）
     */
    public void setTidenSbt(int newTidenSbt) {
        tidenSbt = newTidenSbt;
    }

    /**
     * <p>[概 要] 停電エンジン資産識別（エンジン）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   停電エンジン資産識別（エンジン）
     */
    public int getEngSbt() {
        return engSbt;
    }

    /**
     * <p>[概 要] 停電エンジン資産識別（エンジン）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newEngSbt 停電エンジン資産識別（エンジン）
     */
    public void setEngSbt(int newEngSbt) {
        engSbt = newEngSbt;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] エンジン解除情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エンジン解除情報
     */
    public List getEngList() {
        return engList;
    }

    /**
     * <p>[概 要] エンジン解除情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newEngList エンジン解除情報
     */
    public void setEngList(List newEngList) {
        engList = newEngList;
    }

    /**
     * <p>[概 要] プロセスIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   プロセスID
     */
    public String getProcessId() {
        return processId;
    }

    /**
     * <p>[概 要] プロセスIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newProcessId プロセスID
     */
    public void setProcessId(String newProcessId) {
        processId = newProcessId;
    }

    /**
     * <p>[概 要] DBLINK名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   DBLINK名
     */
    public String getDbLinkNm() {
        return dbLinkNm;
    }

    /**
     * <p>[概 要] DBLINK名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDbLinkNm DBLINK名
     */
    public void setDbLinkNm(String newDbLinkNm) {
        dbLinkNm = newDbLinkNm;
    }

    /**
     * <p>[概 要] シーケンスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   シーケンス
     */
    public String getSeq() {
        return seq;
    }

    /**
     * <p>[概 要] シーケンスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSeq シーケンス
     */
    public void setSeq(String newSeq) {
        seq = newSeq;
    }

    /**
     * <p>[概 要] 画面間パラメータ端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   画面間パラメータ端末管理ID
     */
    public String getSelectedTermId() {
        return selectedTermId;
    }

    /**
     * <p>[概 要] 画面間パラメータ端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSelectedTermId 画面間パラメータ端末管理ID
     */
    public void setSelectedTermId(String newSelectedTermId) {
        selectedTermId = newSelectedTermId;
    }

    /**
     * <p>[概 要] 編集中のお客様端末名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   編集中のお客様端末名称
     */
    public String getSelectedTermName() {
        return selectedTermName;
    }
    /**
     * <p>[概 要] 編集中のお客様端末名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSelectedTermName 編集中のお客様端末名称
     */
    public void setSelectedTermName(String newSelectedTermName) {
        selectedTermName = newSelectedTermName;
    }

    /**
     * <p>[概 要] 運用状態フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   運用状態フラグ
     */
    public boolean isOperationFlg() {
        return operationFlg;
    }

    /**
     * <p>[概 要] 運用状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newOperationFlg 運用状態フラグ
     */
    public void setOperationFlg(boolean newOperationFlg) {
        operationFlg = newOperationFlg;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", detail = { ");
        if (detail != null) {
            for (int i = 0; i < detail.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(detail.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(", engList = { ");
        if (engList != null) {
            for (int i = 0; i < engList.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(engList.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(", termId = ");
        sb.append(getTermId());
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnkaiNm = ");
        sb.append(sisnkaiNm);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", processId = ");
        sb.append(processId);
        sb.append(", tidenSbt = ");
        sb.append(tidenSbt);
        sb.append(", engSbt = ");
        sb.append(engSbt);
        sb.append(", seq = ");
        sb.append(seq);
        sb.append(", dbLinkNm = ");
        sb.append(dbLinkNm);
        sb.append(", operationFlg = ");
        sb.append(operationFlg);
        sb.append(", selectedTermId = ");
        sb.append(selectedTermId);
        sb.append(", selectedTermName = ");
        sb.append(selectedTermName);
        return sb.toString();
    }
}

/*
 * $Log: SetupOtherCoAsstInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */