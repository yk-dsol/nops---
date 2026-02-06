package jp.co.ntt_f.ops.message.cs.support.common;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportBasicOutputBO;

/**
 * <p>[概 要] 対応基本・履歴情報ステータス変更BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/03/21 CW22-0211SI 対応。
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 * @author 松島 寿 2007/03/21 CW22-0211SI 対応
 */
public class SComSupportStatusChgAndDelBO
        extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportStatusChgAndDelBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * APエラー(入力チェックエラー) です。
     */
    public static final String ERROR_INVALID_PARAM = "CE01";

    /**
     * APエラー(激甚中更新不可) です。
     */
    public static final String ERROR_SVRE = "CE02";

    /**
     * APエラー(更新権限無し) です。
     */
    public static final String ERROR_AUTH_NONE = "CE03";

    /**
     * APエラー(DB更新競合) です。
     */
    public static final String ERROR_LOCK_FAIL = "CE04";

    /**
     * APエラー(DBエラー) です。
     */
    public static final String ERROR_DB_FAIL = "CE05";

    /**
     * APエラー(更新対象データなし) です。
     */
    public static final String ERROR_NO_DATA_UPDATED = "CE06";

    /**
     * APエラー(削除対象データなし) です。
     */
    public static final String ERROR_NO_DATA_DELETED = "CE07";

    /**
     * 呼び出し元(システム自動発行) です。
     */
    public static final int CALL_ORIGIN_SYSTEM = SComSupportBasicEntryBO.CALL_ORIGIN_SYSTEM;

    /**
     * 呼び出し元(警報画面、イベント履歴) です。
     */
    public static final int CALL_ORIGIN_EVENT = SComSupportBasicEntryBO.CALL_ORIGIN_EVENT;

    /**
     * 呼び出し元(個別入力) です。
     */
    public static final int CALL_ORIGIN_INDIVIDUAL = SComSupportBasicEntryBO.CALL_ORIGIN_INDIVIDUAL;

    /**
     * 呼び出し元(履歴画面) です。
     */
    public static final int CALL_ORIGIN_TAIOU_R = SComSupportBasicEntryBO.CALL_ORIGIN_TAIOU_R;

    /**
     * 機能区分です。
     */
    private int reqSbtCd = NullValueConstants.INT_NULL;

    /**
     * 共通クラスの呼び出し元です。
     */
    private int callOrigin = NullValueConstants.INT_NULL;

    /**
     * 対応基本ID（リスト）です。
     */
    private long[] taiouIdList;

    /**
     * 対応番号（リスト）です。
     */
    private String[] taiouNoList;

    /**
     * 対応履歴ID（リスト）です。
     */
    private long[] taiouRidList;

    /**
     * 対応情報詳細（リスト）です。
     */
    private SupportBasicOutputBO[] taiouDataList;

    /**
     * 会社名（対応完了）です。
     */
    private String taiouEndKnm;

    /**
     * 部署名（対応完了）です。
     */
    private String taiouEndBnm;

    /**
     * 担当者名（対応完了）です。
     */
    private String taiouEndNm;

    /**
     * 停電原因です。
     */
    private String tidenGein;

    /**
     * 集計区分です。
     */
    private String syukeiKbn;

    /**
     * 記事４００です。
     */
    private String kiji400;

    /**
     * 停電原因の更新フラグです。
     */
    private boolean tidenGeinFlg;

    /**
     * 集計区分の更新フラグです。
     */
    private boolean syukeiKbnFlg;

    /**
     * 記事の更新フラグです。
     */
    private boolean kiji400Flg;

    /**
     * 更新者ブロック支店ＣＤです。
     */
    private int updSitenCd = NullValueConstants.INT_NULL;

    /**
     * 複数件更新の一括更新フラグです。
     */
    private boolean singleTransactionFlg = false;

    /**
     * 複数件更新の正常分ID（リスト）です。
     */
    private List okList = new ArrayList();

    /**
     * 複数件更新の失敗分ID（リスト）です。
     */
    private List ngList = new ArrayList();

    // CW22-0211SI 追加開始
    /**
     * ダイアログメッセージ種別です。
     */
    private int dialogMessageKind = NullValueConstants.INT_NULL;
    // CW22-0211SI 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComSupportStatusChgAndDelBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SComSupportStatusChgAndDelBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        if (requestMessage instanceof SComSupportStatusChgAndDelBO) {
            SComSupportStatusChgAndDelBO bo = (SComSupportStatusChgAndDelBO) requestMessage;
            this.reqSbtCd = bo.getReqSbtCd();
            this.callOrigin = bo.getCallOrigin();
            this.taiouIdList = bo.getTaiouIdList();
            this.taiouNoList = bo.getTaiouNoList();
            this.taiouRidList = bo.getTaiouRidList();
            this.taiouEndKnm = bo.getTaiouEndKnm();
            this.taiouEndBnm = bo.getTaiouEndBnm();
            this.taiouEndNm = bo.getTaiouEndNm();
            this.tidenGein = bo.getTidenGein();
            this.syukeiKbn = bo.getSyukeiKbn();
            this.kiji400 = bo.getKiji400();
            this.tidenGeinFlg = bo.isTidenGein();
            this.syukeiKbnFlg = bo.isSyukeiKbn();
            this.kiji400Flg = bo.isKiji400();
            this.updSitenCd = bo.getUpdSitenCd();
            this.singleTransactionFlg = bo.isSingleTransactionFlg();
            this.okList = bo.getOkList();
            this.ngList = bo.getNgList();
            this.taiouDataList = bo.getTaiouDataList();
            // CW22-0211SI 追加行
            this.dialogMessageKind = bo.getDialogMessageKind();
        }
    }

    /**
     * <p>[概 要] 機能区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能区分
     */
    public int getReqSbtCd() {
        return reqSbtCd;
    }

    /**
     * <p>[概 要] 機能区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqSbtCd 機能区分
     */
    public void setReqSbtCd(int newReqSbtCd) {
        reqSbtCd = newReqSbtCd;
    }

    /**
     * <p>[概 要] 共通クラスの呼び出し元を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共通クラスの呼び出し元
     */
    public int getCallOrigin() {
        return callOrigin;
    }

    /**
     * <p>[概 要] 共通クラスの呼び出し元を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 共通クラスの呼び出し元
     */
    public void setCallOrigin(int value) {
        callOrigin = value;
    }

    /**
     * <p>[概 要] 対応基本ID（リスト）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID（リスト）
     */
    public long[] getTaiouIdList() {
        return taiouIdList;
    }

    /**
     * <p>[概 要] 対応基本ID（リスト）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouIdList 対応基本ID（リスト）
     */
    public void setTaiouIdList(long[] newTaiouIdList) {
        taiouIdList = newTaiouIdList;
    }

    /**
     * <p>[概 要] 対応番号（リスト）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号（リスト）
     */
    public String[] getTaiouNoList() {
        return taiouNoList;
    }

    /**
     * <p>[概 要] 対応番号（リスト）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouNoList 対応番号（リスト）
     */
    public void setTaiouNoList(String[] newTaiouNoList) {
        taiouNoList = newTaiouNoList;
    }

    /**
     * <p>[概 要] 対応履歴ID（リスト）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴ID（リスト）
     */
    public long[] getTaiouRidList() {
        return taiouRidList;
    }

    /**
     * <p>[概 要] 対応履歴ID（リスト）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouRidList 対応履歴ID（リスト）
     */
    public void setTaiouRidList(long[] newTaiouRidList) {
        taiouRidList = newTaiouRidList;
    }

    /**
     * <p>[概 要]会社名（対応完了）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 会社名（対応完了）
     */
    public void setTaiouEndKnm(String value) {
        taiouEndKnm = value;
    }

    /**
     * <p>[概 要]部署名（対応完了）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 部署名（対応完了）
     */
    public void setTaiouEndBnm(String value) {
        taiouEndBnm = value;
    }

    /**
     * <p>[概 要]担当者名（対応完了）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 部署名（対応完了2）
     */
    public void setTaiouEndNm(String value) {
        taiouEndNm = value;
    }

    /**
     * <p>[概 要] 記事を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事
     */
    public String getKiji400() {
        return kiji400;
    }

    /**
     * <p>[概 要] 記事を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKiji400 記事
     */
    public void setKiji400(String newKiji400) {
        kiji400 = newKiji400;
    }

    /**
     * <p>[概 要] 集計区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 集計区分
     */
    public String getSyukeiKbn() {
        return syukeiKbn;
    }

    /**
     * <p>[概 要] 集計区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyukeiKbn 集計区分
     */
    public void setSyukeiKbn(String newSyukeiKbn) {
        syukeiKbn = newSyukeiKbn;
    }

    /**
     * <p>[概 要] 停電原因を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因
     */
    public String getTidenGein() {
        return tidenGein;
    }

    /**
     * <p>[概 要] 停電原因を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenGein 停電原因
     */
    public void setTidenGein(String newTidenGein) {
        tidenGein = newTidenGein;
    }

    /**
     * <p>[概 要] 記事チェックを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事チェック
     */
    public boolean isKiji400() {
        return kiji400Flg;
    }

    /**
     * <p>[概 要] 記事チェックを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKiji400Flg 記事チェック
     */
    public void setKiji400Flg(boolean newKiji400Flg) {
        kiji400Flg = newKiji400Flg;
    }

    /**
     * <p>[概 要] 集計区分チェックを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 集計区分チェック
     */
    public boolean isSyukeiKbn() {
        return syukeiKbnFlg;
    }

    /**
     * <p>[概 要] 集計区分チェックを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyukeiKbnFlg 集計区分チェック
     */
    public void setSyukeiKbnFlg(boolean newSyukeiKbnFlg) {
        syukeiKbnFlg = newSyukeiKbnFlg;
    }

    /**
     * <p>[概 要] 停電原因チェックを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因チェック
     */
    public boolean isTidenGein() {
        return tidenGeinFlg;
    }

    /**
     * <p>[概 要] 停電原因チェックを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenGeinFLg 停電原因チェック
     */
    public void setTidenGeinFlg(boolean newTidenGeinFLg) {
        tidenGeinFlg = newTidenGeinFLg;
    }

    /**
     * <p>[概 要]更新者ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 更新者ブロック支店ＣＤ
     */
    public void setUpdSitenCd(int value) {
        updSitenCd = value;
    }

    /**
     * <p>[概 要] 会社名（対応完了）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 会社名（対応完了）
     */
    public String getTaiouEndKnm() {
        return taiouEndKnm;
    }

    /**
     * <p>[概 要] 部署名（対応完了）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 部署名（対応完了）
     */
    public String getTaiouEndBnm() {
        return taiouEndBnm;
    }

    /**
     * <p>[概 要] 担当者名（対応完了）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 担当者名（対応完了）
     */
    public String getTaiouEndNm() {
        return taiouEndNm;
    }

    /**
     * <p>[概 要] 更新者ブロック支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新者ブロック支店ＣＤ
     */
    public int getUpdSitenCd() {
        return updSitenCd;
    }

    /**
     * <p>[概 要] 複数件更新の失敗分ID（リスト）です。を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 複数件更新の失敗分ID（リスト）です。
     */
    public List getNgList() {
        return ngList;
    }

    /**
     * <p>[概 要]複数件更新の失敗分ID（リスト）です。を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNgList 複数件更新の失敗分ID（リスト）です。
     */
    public void setNgList(List newNgList) {
        ngList = newNgList;
    }

    /**
     * <p>[概 要] 複数件更新の一括更新フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 複数件更新の一括更新フラグ
     */
    public boolean isSingleTransactionFlg() {
        return singleTransactionFlg;
    }

    /**
     * <p>[概 要]複数件更新の一括更新フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSingleTransactionFlg 複数件更新の一括更新フラグ
     */
    public void setSingleTransactionFlg(boolean newSingleTransactionFlg) {
        singleTransactionFlg = newSingleTransactionFlg;
    }

    /**
     * <p>[概 要] 複数件更新の正常分ID（リスト）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 複数件更新の正常分ID（リスト）
     */
    public List getOkList() {
        return okList;
    }

    /**
     * <p>[概 要]複数件更新の正常分ID（リスト）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOkList 複数件更新の正常分ID（リスト）
     */
    public void setOkList(List newOkList) {
        okList = newOkList;
    }

    /**
     * <p>[概 要] 対応情報詳細（リスト）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportBasicOutputBO[] getTaiouDataList() {
        return taiouDataList;
    }

    /**
     * <p>[概 要] 対応情報詳細（リスト）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setTaiouDataList(SupportBasicOutputBO[] newTaiouDataList) {
        taiouDataList = newTaiouDataList;
    }

    // CW22-0211SI 追加開始
    /**
     * <p>[概 要] ダイアログメッセージ種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/21 CW22-0211SI 追加。</p>
     * @return ダイアログメッセージ種別
     */
    public int getDialogMessageKind() {
        return dialogMessageKind;
    }

    /**
     * <p>[概 要] ダイアログメッセージ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/21 CW22-0211SI 追加。</p>
     * @param newDialogMessageKind ダイアログメッセージ種別
     */
    public void setDialogMessageKind(int newDialogMessageKind) {
        dialogMessageKind = newDialogMessageKind;
    }
    // CW22-0211SI 追加終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(super.toString());
        sb.append(", reqSbtCd = ");
        sb.append(reqSbtCd);
        if (taiouIdList == null) {
            sb.append(", taiouIdList = null");
        } else {
            for (int i = 0; i < taiouIdList.length; i++) {
                sb.append(", taiouIdList[" + i + "]");
                sb.append(taiouIdList[i]);

            }
        }
        if (taiouNoList == null) {
            sb.append(", taiouNoList = null");
        } else {
            for (int i = 0; i < taiouNoList.length; i++) {
                sb.append(", taiouNoList[" + i + "]");
                sb.append(taiouNoList[i]);

            }
        }
        if (taiouRidList == null) {
            sb.append(", taiouRidList = null");
        } else {
            for (int i = 0; i < taiouRidList.length; i++) {
                sb.append(", taiouRidList[" + i + "]");
                sb.append(taiouRidList[i]);

            }
        }
        if (taiouDataList == null) {
            sb.append(", taiouDataList = null");
        } else {
            for (int i = 0; i < taiouDataList.length; i++) {
                sb.append(", taiouDataList[" + i + "]");
                sb.append(taiouDataList[i]);

            }
        }
        sb.append(", taiouEndBnm = ");
        sb.append(taiouEndBnm);
        sb.append(", taiouEndKnm = ");
        sb.append(taiouEndKnm);
        sb.append(", taiouEndNm = ");
        sb.append(taiouEndNm);
        sb.append(", tidenGein = ");
        sb.append(tidenGein);
        sb.append(", syukeiKbn = ");
        sb.append(syukeiKbn);
        sb.append(", kiji400 = ");
        sb.append(kiji400);
        sb.append(", tidenGeinFlg = ");
        sb.append(tidenGeinFlg);
        sb.append(", syukeiKbnFlg = ");
        sb.append(syukeiKbnFlg);
        sb.append(", kiji400Flg = ");
        sb.append(kiji400Flg);
        sb.append(", updSitenCd = ");
        sb.append(updSitenCd);
        sb.append(", singleTransactionFlg = ");
        sb.append(singleTransactionFlg);
        if (okList == null) {
            sb.append(", okList = null");
        } else {
            for (int i = 0; i < okList.size(); i++) {
                sb.append(", okList[" + i + "]");
                sb.append(okList.get(i));

            }
        }
        if (ngList == null) {
            sb.append(", ngList = null");
        } else {
            for (int i = 0; i < ngList.size(); i++) {
                sb.append(", ngList[" + i + "]");
                sb.append(ngList.get(i));

            }
        }
        // CW22-0211SI 追加開始
        sb.append(", dialogMessageKind = ");
        sb.append(dialogMessageKind);
        // CW22-0211SI 追加終了
        return sb.toString();
    }
}

/*
 * $Log: SComSupportStatusChgAndDelBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
