package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common;
import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage.InputNoticeInfoBO;

/**
 * <p>[概 要] アラーム設定条件取得時の結果格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/09 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/09 山田 直樹 初版
 */
public final class ResultNoticeInfoSetupCondBO extends InputNoticeInfoBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResultNoticeInfoSetupCondBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理対象区分がアラームタイマタイムアウト警報であることを表す定数です。
     */
    public static final int TIMEOUT_NOTICE_INFO = 1;

    /**
     * 処理対象区分が配信先アラームまとめ警報であることを表す定数です。
     */
    public static final int ADD_NOTICE_INFO = 2;

    /**
     * 条件区分です。
     */
    private int jokenKbn = NullValueConstants.INT_NULL;

    /**
     * ビル資産管理会社CD（ウィザード条件設定）です。
     */
    private int bSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 装置資産管理会社CD（ウィザード条件設定）です。
     */
    private int sSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 装置群CD（ウィザード条件設定）です。
     */
    private BigDecimal sotignCd;

    /**
     * 装置種別群CD（ウィザード条件設定）です。
     */
    private BigDecimal sotisbtCd;

    /**
     * ビルID（ウィザード条件設定）です。
     */
    private String billId = "";

    /**
     * 監視装置ID（ウィザード条件設定）です。
     */
    private String sotiId = "";

    /**
     * 警報種別CD（ウィザード条件設定）です。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報内容CD（ウィザード条件設定）です。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別CD（ウィザード条件設定）です。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細CD（ウィザード条件設定）です。
     */
    private int keihoSistCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類CD（ウィザード条件設定）です。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 検索パターンフラグです。
     */
    private int srhPtnFlg = NullValueConstants.INT_NULL;

    /**
     * 処理対象区分フラグです。
     */
    private int procKbnFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 条件区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 条件区分
     */
    public int getJokenKbn() {
        return jokenKbn;
    }

    /**
     * <p>[概 要] 条件区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJokenKbn 条件区分
     */
    public void setJokenKbn(int newJokenKbn) {
        jokenKbn = newJokenKbn;
    }

    /**
     * <p>[概 要] ビル資産管理会社CD（ウィザード条件設定）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産管理会社CD（ウィザード条件設定）
     */
    public int getBSisnkaiCd() {
        return bSisnkaiCd;
    }

    /**
     * <p>[概 要] ビル資産管理会社CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBSisnkaiCd ビル資産管理会社CD（ウィザード条件設定）
     */
    public void setBSisnkaiCd(int newBSisnkaiCd) {
        bSisnkaiCd = newBSisnkaiCd;
    }

    /**
     * <p>[概 要] ビル資産管理会社CD（ウィザード条件設定）が指定されているかを
     *            判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true  指定あり
     *          false 指定なし
     */
    public boolean isBSisnkaiCd() {
        if (bSisnkaiCd == TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 装置資産管理会社CD（ウィザード条件設定）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置資産管理会社CD（ウィザード条件設定）
     */
    public int getSSisnkaiCd() {
        return sSisnkaiCd;
    }

    /**
     * <p>[概 要] 装置資産管理会社CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSSisnkaiCd 装置資産管理会社CD（ウィザード条件設定）
     */
    public void setSSisnkaiCd(int newSSisnkaiCd) {
        sSisnkaiCd = newSSisnkaiCd;
    }

    /**
     * <p>[概 要] 装置資産管理会社CD（ウィザード条件設定）が指定されているかを
     *            判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true  指定あり
     *          false 指定なし
     */
    public boolean isSSisnkaiCd() {
        if (sSisnkaiCd == TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 装置群CD（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群CD（ウィザード条件設定）
     */
    public BigDecimal getSotignCd() {
        return sotignCd;
    }

    /**
     * <p>[概 要] 装置群CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignCd 装置群CD（ウィザード条件設定）
     */
    public void setSotignCd(BigDecimal newSotignCd) {
        sotignCd = newSotignCd;
    }

    /**
     * <p>[概 要] 装置群CD（ウィザード条件設定）が指定されているかを
     *            判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true  指定あり
     *          false 指定なし
     */
    public boolean isSotignCd() {
        if (sotignCd.equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW)) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 装置種別群CD（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置種別群CD（ウィザード条件設定）
     */
    public BigDecimal getSotisbtCd() {
        return sotisbtCd;
    }

    /**
     * <p>[概 要] 装置種別群CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtCd 装置種別群CD（ウィザード条件設定）
     */
    public void setSotisbtCd(BigDecimal newSotisbtCd) {
        sotisbtCd = newSotisbtCd;
    }

    /**
     * <p>[概 要] 装置種別群CD（ウィザード条件設定）が指定されているかを
     *            判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true  指定あり
     *          false 指定なし
     */
    public boolean isSotisbtCd() {
        if (sotisbtCd.equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW)) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] ビルID（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID（ウィザード条件設定）
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルID（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID（ウィザード条件設定）
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] ビルID（ウィザード条件設定）が指定されているかを
     *            判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true  指定あり
     *          false 指定なし
     */
    public boolean isBillId() {
        if (billId.equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_BILL_IDW)) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 監視装置ID（ウィザード条件設定）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID（ウィザード条件設定）
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置ID（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID（ウィザード条件設定）
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 監視装置ID（ウィザード条件設定）が指定されているかを
     *            判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true  指定あり
     *          false 指定なし
     */
    public boolean isSotiId() {
        if (sotiId.equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 警報種別CD（ウィザード条件設定）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD（ウィザード条件設定）
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別CD（ウィザード条件設定）
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別CD（ウィザード条件設定）が指定されているかを
     *            判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true  指定あり
     *          false 指定なし
     */
    public boolean isKeihousbtCd() {
        if (keihousbtCd == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 警報内容CD（ウィザード条件設定）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD（ウィザード条件設定）
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容CD（ウィザード条件設定）
     */
    public void setKeihouCd(int newKeihouCd) {
        keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報内容CD（ウィザード条件設定）が指定されているかを
     *            判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true  指定あり
     *          false 指定なし
     */
    public boolean isKeihouCd() {
        if (keihouCd == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 警報識別CD（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD（ウィザード条件設定）
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別CD（ウィザード条件設定）
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {
        keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別CD（ウィザード条件設定）が指定されているかを
     *            判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true  指定あり
     *          false 指定なし
     */
    public boolean isKeihoSibtCd() {
        if (keihoSibtCd == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIBT_CDW) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 警報識別詳細CD（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細CD（ウィザード条件設定）
     */
    public int getKeihoSistCd() {
        return keihoSistCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細CD（ウィザード条件設定）
     */
    public void setKeihoSistCd(int newKeihoSistCd) {
        keihoSistCd = newKeihoSistCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CD（ウィザード条件設定）が指定されているかを
     *            判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true  指定あり
     *          false 指定なし
     */
    public boolean isKeihoSistCd() {
        if (keihoSistCd == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIST_CDW) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 対応分類CD（ウィザード条件設定）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD（ウィザード条件設定）
     */
    public int getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類CD（ウィザード条件設定）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類CD（ウィザード条件設定）
     */
    public void setTaioubunruiCd(int newTaioubunruiCd) {
        taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類CD（ウィザード条件設定）が指定されているかを
     *            判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true  指定あり
     *          false 指定なし
     */
    public boolean isTaioubunruiCd() {
        if (taioubunruiCd == TaioBunruiNoticeInfoCondFlgConstants.WIZ_TAIOUBUNRUI_CDW) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 検索パターンフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索パターンフラグ
     */
    public int getSrhPtnFlg() {
        return srhPtnFlg;
    }

    /**
     * <p>[概 要] 検索パターンフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSrhPtnFlg 検索パターンフラグ
     */
    public void setSrhPtnFlg(int newSrhPtnFlg) {
        srhPtnFlg = newSrhPtnFlg;
    }

    /**
     * <p>[概 要] 処理対象区分フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理対象区分フラグ
     */
    public int getProcKbnFlg() {
        return procKbnFlg;
    }

    /**
     * <p>[概 要] 処理対象区分フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcKbnFlg 処理対象区分フラグ
     */
    public void setProcKbnFlg(int newProcKbnFlg) {
        procKbnFlg = newProcKbnFlg;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append(super.toString());
        sb.append(", jokenKbn = ");
        sb.append(jokenKbn);
        sb.append(", bSisnkaiCd = ");
        sb.append(bSisnkaiCd);
        sb.append(", sSisnkaiCd = ");
        sb.append(sSisnkaiCd);
        sb.append(", sotignCd = ");
        sb.append(sotignCd);
        sb.append(", sotisbtCd = ");
        sb.append(sotisbtCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        sb.append(", keihoSistCd = ");
        sb.append(keihoSistCd);
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        sb.append(", newSrhPtnFlg = ");
        sb.append(srhPtnFlg);
        sb.append(", procKbnFlg = ");
        sb.append(procKbnFlg);

        return sb.toString();
   }
}

/*
 * $Log: ResultNoticeInfoSetupCondBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */