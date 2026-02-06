package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.savemonitorpattern;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 監視パターン保存画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SaveMonitorPatternBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SaveMonitorPatternBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0002";

    /**
     * 詳細行のコレクションです。
     */
    private List detail = null;

    /**
     * レコード更新日時です。
     */
    private String recTimestamp = null;

    /**
     * 監視パターンCDです。
     */
    private String kansipCd = null;

    /**
     * 監視パターンCD(画面間パラメータ)です。
     */
    private String kansipCdCp = null;

    /**
     * 監視パターンCD(コンボボックスデータ)です。
     */
    private String kansipCdCmb = null;

    /**
     * 監視パターン名称です。
     */
    private String kansipNm = null;

    /**
     * 端末グループIDです。
     */
    private long termGid = NullValueConstants.LONG_NULL;

    /**
     * 運用中FLGです。
     */
    private int kansipUnyoFlg = NullValueConstants.INT_NULL;

    /**
     * プロセスIDです。
     */
    private String processId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SaveMonitorPatternBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage リクエストメッセージ
     */
    public SaveMonitorPatternBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 詳細行を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   詳細行
     */
    public List getDetail() {
        return detail;
    }

    /**
     * <p>[概 要] 詳細行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDetail 詳細行
     */
    public void setDetail(List newDetail) {
        detail = newDetail;
    }

    /**
     * <p>[概 要] 監視パターンCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視パターンCD
     */
    public String getKansipCd() {
        return kansipCd;
    }

    /**
     * <p>[概 要] 監視パターンCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newKansipCd 監視パターンCD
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
     * <p>[概 要] 運用中FLGを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   運用中FLG
     */
    public int getKansipUnyoFlg() {
        return kansipUnyoFlg;
    }

    /**
     * <p>[概 要] 運用中FLGを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newKansipUnyoFlg 運用中FLG
     */
    public void setKansipUnyoFlg(int newKansipUnyoFlg) {
        kansipUnyoFlg = newKansipUnyoFlg;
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
     * <p>[概 要] 監視パターンCD(コンボボックスデータ)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視パターンCD(コンボボックスデータ)
     */
    public String getKansipCdCmb() {
        return kansipCdCmb;
    }

    /**
     * <p>[概 要] 監視パターンCD(コンボボックスデータ)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newKansipCdCmb 監視パターンCD(コンボボックスデータ)
     */
    public void setKansipCdCmb(String newKansipCdCmb) {
        kansipCdCmb = newKansipCdCmb;
    }

    /**
     * <p>[概 要] 監視パターンCD(画面間パラメータデータ)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視パターンCD(画面間パラメータデータ)
     */
    public String getKansipCdCp() {
        return kansipCdCp;
    }

    /**
     * <p>[概 要] 監視パターンCD(画面間パラメータデータ)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newKansipCdCp 監視パターンCD(画面間パラメータデータ)
     */
    public void setKansipCdCp(String newKansipCdCp) {
        kansipCdCp = newKansipCdCp;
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
        sb.append(", processId = ");
        sb.append(processId);
        sb.append(", kansipCd = ");
        sb.append(kansipCd);
        sb.append(", kansipNm = ");
        sb.append(kansipNm);
        sb.append(", kansipUnyoFlg = ");
        sb.append(kansipUnyoFlg);
        sb.append(", termGid = ");
        sb.append(termGid);
        sb.append(", kansipCdCmb = ");
        sb.append(kansipCdCmb);
        sb.append(", kansipCdCp = ");
        sb.append(kansipCdCp);
        sb.append(", recTimestamp = ");
        sb.append(recTimestamp);
        sb.append(", detail = {");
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
 * $Log: SaveMonitorPatternBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */