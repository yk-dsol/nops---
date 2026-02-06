package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setuptermgroup;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 端末グループ設定画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SetupTermGroupBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupTermGroupBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0007";

    /**
     * 詳細行のコレクションです。
     */
    private List detail = null;

    /**
     * 端末グループIDです。
     */
    private long termGid = NullValueConstants.LONG_NULL;

    /**
     * 端末グループ名称です。
     */
    private String termGnm = null;

    /**
     * レコード更新日時です。
     */
    private String recTimestamp = null;

    /**
     * 監視パターンCDです。
     */
    private String kansipCd = null;

    /**
     * 監視パターン名称です。
     */
    private String kansipNm = null;

    /**
     * プロセスIDです。
     */
    private String processId = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupTermGroupBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage リクエストメッセージ
     */
    public SetupTermGroupBO(AbstractCsMessage requestMessage) {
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
     * <p>[概 要] 監視パターンコードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視パターンコード
     */
    public String getKansipCd() {
        return kansipCd;
    }

    /**
     * <p>[概 要] 監視パターンコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newKansipCd 監視パターンコード
     */
    public void setKansipCd(String newKansipCd) {
        kansipCd = newKansipCd;
    }

    /**
     * <p>[概 要] 監視パターン名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視パターン名称
     */
    public String getKansipNm() {
        return kansipNm;
    }

    /**
     * <p>[概 要] 監視パターン名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newKansipNm 監視パターン名称
     */
    public void setKansipNm(String newKansipNm) {
        kansipNm = newKansipNm;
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
     * <p>[概 要] 更新年月日を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   更新年月日
     */
    public String getRecTimestamp() {
        return recTimestamp;
    }

    /**
     * <p>[概 要] 更新年月日を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newRecTimestamp 更新年月日
     */
    public void setRecTimestamp(String newRecTimestamp) {
        recTimestamp = newRecTimestamp;
    }

    /**
     * <p>[概 要] 端末グループIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末グループID
     */
    public long getTermGid() {
        return termGid;
    }

    /**
     * <p>[概 要] 端末グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTermGid 端末グループID
     */
    public void setTermGid(long newTermGid) {
        termGid = newTermGid;
    }

    /**
     * <p>[概 要] 端末グループ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末グループ名称
     */
    public String getTermGnm() {
        return termGnm;
    }

    /**
     * <p>[概 要] 端末グループ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTermGnm 端末グループ名称
     */
    public void setTermGnm(String newTermGnm) {
        termGnm = newTermGnm;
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
        sb.append(", kansipCd = ");
        sb.append(kansipCd);
        sb.append(", kansipNm = ");
        sb.append(kansipNm);
        sb.append(", processId = ");
        sb.append(processId);
        sb.append(", recTimestamp = ");
        sb.append(recTimestamp);
        sb.append(", termGid = ");
        sb.append(termGid);
        sb.append(", termGnm = ");
        sb.append(termGnm);
        return sb.toString();
    }
}

/*
 * $Log: SetupTermGroupBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */