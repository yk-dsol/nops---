package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorpattern;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 監視パターン設定画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SetupMonitorPatternBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorPatternBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0012";

    /**
     * パターン一覧の詳細行（上スプレッド）のコレクションです。
     */
    private List detailPt = null;

    /**
     * パターン詳細の詳細行(下スプレッド)のコレクションです。
     */
    private List detailPd = null;

    /**
     * 端末管理ＩＤです。
     */
    private String termId = null;

    /**
     * 端末名称です。
     */
    private String termName = null;

    /**
     * 監視パターンＣＤです。
     */
    private String kansipCd = null;

    /**
     * 監視パターンＣＤ(パターン切替前)です。
     */
    private String kansipCdCngBef = null;

    /**
     * 監視パターンＣＤ(パターン切替後)です。
     */
    private String kansipCdCngAft = null;

    /**
     * 監視パターン名称です。
     */
    private String kansipNm = null;

    /**
     * 監視端末種別名称です。
     */
    private String ktermSbtNm = null;

    /**
     * 端末グループＩＤです。
     */
    private long termGid = NullValueConstants.LONG_NULL;

    /**
     * 端末グループ名称です。
     */
    private String termGnm = null;

    /**
     * 警報確認(故障)フラグです。
     */
    private int keihoKakuninFlg1 = NullValueConstants.INT_NULL;

    /**
     * 警報確認(停電)フラグです。
     */
    private int keihoKakuninFlg2 = NullValueConstants.INT_NULL;

    /**
     * 警報確認(通信異常)フラグです。
     */
    private int keihoKakuninFlg3 = NullValueConstants.INT_NULL;

    /**
     * パターン運用フラグです。
     */
    private int kansipUnyoFlg = NullValueConstants.INT_NULL;

    /**
     * パターン修正フラグです。
     */
    private int kansipHenkoFlg = NullValueConstants.INT_NULL;

    /**
     * 監視区域有無フラグです。
     */
    private int monitorAreaFlag = NullValueConstants.INT_NULL;

    /**
     * 更新年月日です。
     */
    private String recTimestamp = null;

    /**
     * 処理IDです。
     */
    private String processId;

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage リクエストメッセージ
     */
    public SetupMonitorPatternBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupMonitorPatternBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 監視パターンCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視パターンCD
     */
    public String getKansipCd() {
        return kansipCd;
    }

    /**
     * <p>[概 要] 監視パターンCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansipCd 監視パターンCD
     */
    public void setKansipCd(String newKansipCd) {
        kansipCd = newKansipCd;
    }

    /**
     * <p>[概 要] パターン修正フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パターン修正フラグ
     */
    public int getKansipHenkoFlg() {
        return kansipHenkoFlg;
    }

    /**
     * <p>[概 要] パターン修正フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansipHenkoFlg パターン修正フラグ
     */
    public void setKansipHenkoFlg(int newKansipHenkoFlg) {
        kansipHenkoFlg = newKansipHenkoFlg;
    }

    /**
     * <p>[概 要] 監視パターン名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視パターン名称
     */
    public String getKansipNm() {
        return kansipNm;
    }

    /**
     * <p>[概 要] 監視パターン名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansipNm 監視パターン名称
     */
    public void setKansipNm(String newKansipNm) {
        kansipNm = newKansipNm;
    }

    /**
     * <p>[概 要] パターン運用フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パターン運用フラグ
     */
    public int getKansipUnyoFlg() {
        return kansipUnyoFlg;
    }

    /**
     * <p>[概 要] パターン運用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansipUnyoFlg パターン運用フラグ
     */
    public void setKansipUnyoFlg(int newKansipUnyoFlg) {
        kansipUnyoFlg = newKansipUnyoFlg;
    }

    /**
     * <p>[概 要] 警報確認FLG(故障)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認FLG(故障)
     */
    public int getKeihoKakuninFlg1() {
        return keihoKakuninFlg1;
    }

    /**
     * <p>[概 要] 警報確認FLG(故障)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoKakuninFlg1 警報確認FLG(故障)
     */
    public void setKeihoKakuninFlg1(int newKeihoKakuninFlg1) {
        keihoKakuninFlg1 = newKeihoKakuninFlg1;
    }

    /**
     * <p>[概 要] 警報確認FLG(停電)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認FLG(停電)
     */
    public int getKeihoKakuninFlg2() {
        return keihoKakuninFlg2;
    }

    /**
     * <p>[概 要] 警報確認FLG(停電)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoKakuninFlg2 警報確認FLG(停電)
     */
    public void setKeihoKakuninFlg2(int newKeihoKakuninFlg2) {
        keihoKakuninFlg2 = newKeihoKakuninFlg2;
    }

    /**
     * <p>[概 要] 警報確認FLG(通信異常)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認FLG(通信異常)
     */
    public int getKeihoKakuninFlg3() {
        return keihoKakuninFlg3;
    }

    /**
     * <p>[概 要] 警報確認FLG(通信異常)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoKakuninFlg3 警報確認FLG(通信異常)
     */
    public void setKeihoKakuninFlg3(int newKeihoKakuninFlg3) {
        keihoKakuninFlg3 = newKeihoKakuninFlg3;
    }

    /**
     * <p>[概 要] 監視端末種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視端末種別
     */
    public String getKtermSbtNm() {
        return ktermSbtNm;
    }

    /**
     * <p>[概 要] 監視端末種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKtermSbtNm 監視端末種別
     */
    public void setKtermSbtNm(String newKtermSbtNm) {
        ktermSbtNm = newKtermSbtNm;
    }

    /**
     * <p>[概 要] 監視区域有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視区域有無フラグ
     */
    public int getMonitorAreaFlag() {
        return monitorAreaFlag;
    }

    /**
     * <p>[概 要] 監視区域有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorAreaFlag 監視区域有無フラグ
     */
    public void setMonitorAreaFlag(int newMonitorAreaFlag) {
        monitorAreaFlag = newMonitorAreaFlag;
    }

    /**
     * <p>[概 要] 端末グループIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループID
     */
    public long getTermGid() {
        return termGid;
    }

    /**
     * <p>[概 要] 端末グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermGid 端末グループID
     */
    public void setTermGid(long newTermGid) {
        termGid = newTermGid;
    }

    /**
     * <p>[概 要] 端末グループ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループ名称
     */
    public String getTermGnm() {
        return termGnm;
    }

    /**
     * <p>[概 要] 端末グループ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermGnm 端末グループ名称
     */
    public void setTermGnm(String newTermGnm) {
        termGnm = newTermGnm;
    }

    /**
     * <p>[概 要] 端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理IDを取得
     */
    public String getTermId() {
        return termId;
    }

    /**
     * <p>[概 要] 端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理ID
     */
    public void setTermId(String newTermId) {
        termId = newTermId;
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
     * <p>[概 要] 端末名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermName 端末名称
     */
    public void setTermName(String newTermName) {
        termName = newTermName;
    }

    /**
     * <p>[概 要] 詳細行(メイン)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 詳細行(メイン)
     */
    public List getDetailPt() {
        return detailPt;
    }

    /**
     * <p>[概 要] 詳細行(メイン)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetailPt 詳細行(メイン)
     */
    public void setDetailPt(List newDetailPt) {
        detailPt = newDetailPt;
    }

    /**
     * <p>[概 要] 詳細行(メイン情報の詳細)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 詳細行(メイン情報の詳細)
     */
    public List getDetailPd() {
        return detailPd;
    }

    /**
     * <p>[概 要] 詳細行(メイン情報の詳細)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetailPd 詳細行(メイン情報の詳細)
     */
    public void setDetailPd(List newDetailPd) {
        detailPd = newDetailPd;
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
     * <p>[概 要] processIdを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcessId processId
     */
    public void setProcessId(String newProcessId) {
        processId = newProcessId;
    }

    /**
     * <p>[概 要] 更新年月日を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新年月日
     */
    public String getRecTimestamp() {
        return recTimestamp;
    }

    /**
     * <p>[概 要] 更新年月日を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp 更新年月日
     */
    public void setRecTimestamp(String newRecTimestamp) {
        recTimestamp = newRecTimestamp;
    }

    /**
     * <p>[概 要] 監視パターンCD(切替後)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視パターンCD(切替後)
     */
    public String getKansipCdCngAft() {
        return kansipCdCngAft;
    }

    /**
     * <p>[概 要] 監視パターンCD(切替後)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansipCdCngAft 監視パターンCD(切替後)
     */
    public void setKansipCdCngAft(String newKansipCdCngAft) {
        kansipCdCngAft = newKansipCdCngAft;
    }

    /**
     * <p>[概 要] 監視パターンCD(切替前)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視パターンCD(切替前)
     */
    public String getKansipCdCngBef() {
        return kansipCdCngBef;
    }

    /**
     * <p>[概 要] 監視パターンCD(切替前)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansipCdCngBef 監視パターンCD(切替前)
     */
    public void setKansipCdCngBef(String newKansipCdCngBef) {
        kansipCdCngBef = newKansipCdCngBef;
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
        sb.append(", detailPt = { ");
        if (detailPt != null) {
            for (int i = 0; i < detailPt.size(); i++) {
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(detailPt.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(", detailPd = { ");
        if (detailPd != null) {
            for (int i = 0; i < detailPd.size(); i++) {
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(detailPd.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(", processId = ");
        sb.append(processId);
        sb.append(", termId = ");
        sb.append(termId);
        sb.append(", termName = ");
        sb.append(termName);
        sb.append(", kansipCd = ");
        sb.append(kansipCd);
        sb.append(", kansipNm = ");
        sb.append(kansipNm);
        sb.append(", ktermSbtNm = ");
        sb.append(ktermSbtNm);
        sb.append(", termGid = ");
        sb.append(termGid);
        sb.append(", termGnm = ");
        sb.append(termGnm);
        sb.append(", keihoKakuninFlg1 = ");
        sb.append(keihoKakuninFlg1);
        sb.append(", keihoKakuninFlg2 = ");
        sb.append(keihoKakuninFlg2);
        sb.append(", keihoKakuninFlg3 = ");
        sb.append(keihoKakuninFlg3);
        sb.append(", kansipUnyoFlg = ");
        sb.append(kansipUnyoFlg);
        sb.append(", kansipHenkoFlg = ");
        sb.append(kansipHenkoFlg);
        sb.append(", monitorAreaFlag = ");
        sb.append(monitorAreaFlag);
        sb.append(", recTimestamp = ");
        sb.append(recTimestamp);
        sb.append(", kansipCdCngBef = ");
        sb.append(kansipCdCngBef);
        sb.append(", kansipCdCngAft = ");
        sb.append(kansipCdCngAft);

        return sb.toString();
    }
}

/*
 * $Log: SetupMonitorPatternBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */