package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;

/**
 * <p>[概 要] 自OPC検索オブジェクトを格納するユーティルクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/02/01 v2_2-18変更
 *            2007/03/29 CW22-0140 SI変更
 *            2007/12/18 v3_1-43 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2007/02/01 山田 直樹 v2_2-18 変更
 * @author 2007/03/29 山田 直樹 CW22-0140 変更
 * @author 2007/12/18 山田 直樹 v3_1-43 変更
 * @see IInitialLoadingDaoUtil
 */
public final class InitialLoadingPrimeDaoUtil implements IInitialLoadingDaoUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingPrimeDaoUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 当クラスを取得するキーです。
     */
    public static final String INIT_LOAD_PRIME_DAO = "INIT_LOAD_PRIME_DAO";

    /**
     * 自OPC子ビル検索処理です。
     */
    private ISelectDataAccessObject selBillTreeChild = new SelectPrimeBillTreeChildDAO(null);

    /**
     * 自OPC親ビル検索処理です。
     */
    private ISelectDataAccessObject selBillTreeParent = new SelectPrimeBillTreeParentDAO(null);

    /**
     * 自OPC設備運転状態情報検索処理です。
     */
    private ISelectDataAccessObject selUntenTm = new SelectPrimeUntenTmDAO(null);

    /**
     * 自OPC簡易RE検索処理です。
     */
    private ISelectDataAccessObject selKannire = new SelectPrimeKannireDAO(null);

    /**
     * 自OPC発生警報電文ヘッダ検索処理です。
     */
    private ISelectDataAccessObject selHeaderGenStatChg = new SelectPrimeOpcDuringGenAlarmHeaderDAO(null);

    /**
     * 自OPC発生警報検索処理です。
     */
    private ISelectDataAccessObject selDetailGen = new SelectKeihoPrimeOpcExceptCommTrblDAO(null);

    /**
     * 自OPC発生警報検索処理（通信異常）です。
     */
    private ISelectDataAccessObject selDetailCommGen = new SelectKeihoPrimeOpcCommTrblDAO(null);

    /**
     * 自OPC状態変化情報検索処理です。
     */
    private ISelectDataAccessObject selStatChg = new SelectKeihoPrimeStatChgDAO(null);

    /**
     * 自OPC未確認発生警報検索処理です。
     */
    private ISelectDataAccessObject selConDetailGen = new SelectKeihorPrimeOpcExceptCommTrblNoConfirmGenDAO(null);

    /**
     * 自OPC未確認復旧警報検索処理です。
     */
    private ISelectDataAccessObject selConDetailRest = new SelectKeihorPrimeOpcExceptCommTrblNoConfirmRestDAO(null);

    /**
     * 自OPC未確認発生警報検索処理（通信異常）です。
     */
    private ISelectDataAccessObject selConDetailCommGen = new SelectKeihorPrimeOpcCommTrblNoConfirmGenDAO(null);

    /**
     * 自OPC未確認復旧警報検索処理（通信異常）です。
     */
    private ISelectDataAccessObject selConDetailCommRest = new SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO(null);

    /**
     * 自OPC履歴警報電文ヘッダ情報検索処理です。
     */
    private ISelectDataAccessObject selHeaderHistory = new SelectPrimeOpcHistoryAlarmHeaderDAO(null);

    /**
     * 自OPC多発警報マスク中発生警報検索処理です。
     */
    private ISelectDataAccessObject selChatDetailGen = new SelectChatteringPrimeOpcGenDAO(null);

    /**
     * 自OPC多発警報マスク中復旧警報検索処理です。
     */
    private ISelectDataAccessObject selChatDetailRest = new SelectChatteringPrimeOpcRestDAO(null);

    /**
     * 自OPC通信異常マスク中発生警報検索処理です。
     */
    private ISelectDataAccessObject selTushinDetailGen = new SelectCommTrblMaskGenPrimeOpcDAO(null);

    /**
     * 自OPC通信異常マスク中復旧警報検索処理です。
     */
    private ISelectDataAccessObject selTushinDetailRest = new SelectCommTrblMaskRestPrimeOpcDAO(null);

    /**
     * 自OPC共有警報検索処理です。
     */
    private ISelectDataAccessObject selKyoyuDetail = new SelectKeihoKanrenPrimeDAO(null);

    /**
     * 自OPC警報マスク設定検索処理です。
     */
    private ISelectDataAccessObject selDetailMask = new SelectKeihoMaskPosPrimeOpcDAO(null);

    /**
     * 自OPC確認済警報検索処理です。
     */
    private ISelectDataAccessObject selConDetailConfirm = new SelectKeihorPrimeOpcConfirmGenDAO(null);

    //v2_2-18 追加開始
    /**
     * 自OPC内停電警報電文ヘッダ情報検索処理です。
     */
    private ISelectDataAccessObject selHeaderPowerfail = new SelectPrimeOpcPowerfailAlarmHeaderDAO(null);

    /**
     * 自OPCビル階層検索処理です。
     */
    private ISelectDataAccessObject selBilHierarchy = new SelectBilHierarchyDAO(null);

    /**
     * 自OPC内停電警報詳細発生復旧ＩＤ検索処理です。
     */
    private ISelectDataAccessObject selPowerfailHahuId = new SelectKeihoIdPowerfailDAO(null);

    /**
     * 自OPC内停電警報詳細検索処理です。
     */
    private ISelectDataAccessObject selPowerfailDetail = new SelectKeihoPrimePowerfailDAO(null);

    //v2_2-18 追加終了

    //CW22-0140 追加開始
    /** 
     * 自OPC発生警報(ST警報有り)検索処理です。
  	 */
    private ISelectDataAccessObject selDetailGenDr = new SelectKeihoPrimeOpcExceptCommTrblDataReflectDAO(null);
    //CW22-0140 追加終了

    //v3_1-43 追加開始
    /**
     * 自OPC発生中警報検索(状態変化(B系))処理です。
     */
    private ISelectDataAccessObject selBkupAlarmStatChg = new SelectBkupKeihoPrimeStatChgDAO();
    //v3_1-43 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InitialLoadingPrimeDaoUtil() {
    }

    /**
     * <p>[概 要] 子ビル検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子ビル検索処理
     */
    public ISelectDataAccessObject getSelBillTreeChild() {
        return selBillTreeChild;
    }

    /**
     * <p>[概 要] 親ビル検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親ビル検索処理
     */
    public ISelectDataAccessObject getSelBillTreeParent() {
        return selBillTreeParent;
    }

    /**
     * <p>[概 要] 設備運転状態情報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備運転状態情報検索処理
     */
    public ISelectDataAccessObject getSelUntenTm() {
        return selUntenTm;
    }

    /**
     * <p>[概 要] 簡易RE検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易RE検索処理
     */
    public ISelectDataAccessObject getSelKannire() {
        return selKannire;
    }

    /**
     * <p>[概 要] 発生警報電文ヘッダ検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報電文ヘッダ検索処理
     */
    public ISelectDataAccessObject getSelHeaderGenStatChg() {
        return selHeaderGenStatChg;
    }

    /**
     * <p>[概 要] 発生警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報検索処理
     */
    public ISelectDataAccessObject getSelDetailGen() {
        return selDetailGen;
    }

    /**
     * <p>[概 要] 発生警報検索処理（通信異常）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報検索処理（通信異常）
     */
    public ISelectDataAccessObject getSelDetailCommGen() {
        return selDetailCommGen;
    }

    /**
     * <p>[概 要] 状態変化情報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態変化情報検索処理
     */
    public ISelectDataAccessObject getSelStatChg() {
        return selStatChg;
    }

    /**
     * <p>[概 要] 未確認発生警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認発生警報検索処理
     */
    public ISelectDataAccessObject getSelConDetailGen() {
        return selConDetailGen;
    }

    /**
     * <p>[概 要] 未確認復旧警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認復旧警報検索処理
     */
    public ISelectDataAccessObject getSelConDetailRest() {
        return selConDetailRest;
    }

    /**
     * <p>[概 要] 未確認発生警報検索処理（通信異常）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認発生警報検索処理（通信異常）
     */
    public ISelectDataAccessObject getSelConDetailCommGen() {
        return selConDetailCommGen;
    }

    /**
     * <p>[概 要] 未確認復旧警報検索処理（通信異常）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認復旧警報検索処理（通信異常）
     */
    public ISelectDataAccessObject getSelConDetailCommRest() {
        return selConDetailCommRest;
    }

    /**
     * <p>[概 要] 履歴警報電文ヘッダ情報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 履歴警報電文ヘッダ情報検索処理
     */
    public ISelectDataAccessObject getSelHeaderHistory() {
        return selHeaderHistory;
    }

    /**
     * <p>[概 要] 多発警報マスク中発生警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 多発警報マスク中発生警報検索処理
     */
    public ISelectDataAccessObject getSelChatDetailGen() {
        return selChatDetailGen;
    }

    /**
     * <p>[概 要] 多発警報マスク中復旧警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 多発警報マスク中復旧警報検索処理
     */
    public ISelectDataAccessObject getSelChatDetailRest() {
        return selChatDetailRest;
    }

    /**
     * <p>[概 要] 通信異常マスク中発生警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常マスク中発生警報検索処理
     */
    public ISelectDataAccessObject getSelTushinDetailGen() {
        return selTushinDetailGen;
    }

    /**
     * <p>[概 要] 通信異常マスク中復旧警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常マスク中復旧警報検索処理
     */
    public ISelectDataAccessObject getSelTushinDetailRest() {
        return selTushinDetailRest;
    }

    /**
     * <p>[概 要] 共有警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報検索処理
     */
    public ISelectDataAccessObject getSelKyoyuDetail() {
        return selKyoyuDetail;
    }

    /**
     * <p>[概 要] 警報マスク設定検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク設定検索処理
     */
    public ISelectDataAccessObject getSelDetailMask() {
        return selDetailMask;
    }

    /**
     * <p>[概 要] 確認済警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認済警報検索処理
     */
    public ISelectDataAccessObject getSelConDetailConfirm() {
        return selConDetailConfirm;
    }

    //v2_2-18 追加開始
    /**
     * <p>[概 要] 停電警報電文ヘッダ情報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電警報電文ヘッダ情報検索処理
     */
    public ISelectDataAccessObject getSelHeaderPowerfail() {
        return selHeaderPowerfail;
    }
    /**
     * <p>[概 要] ビル階層検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル階層検索処理
     */
    public ISelectDataAccessObject getSelBilHierarchy() {
        return selBilHierarchy;
    }

    /**
     * <p>[概 要] 停電警報詳細発生復旧警報ＩＤ検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電警報詳細検索処理
     */
    public ISelectDataAccessObject getSelPowerfailHahuId() {
        return selPowerfailHahuId;
    }

    /**
     * <p>[概 要] 停電警報詳細検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電警報詳細検索処理
     */
    public ISelectDataAccessObject getSelPowerfailDetail() {
        return selPowerfailDetail;
    }
    //v2_2-18 追加終了

    //CW22-0140 SI追加開始
    /**
     * <p>[概 要] 自OPC発生警報(ST警報有り)検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自OPC発生警報(ST警報有り)検索処理
     */
    public ISelectDataAccessObject getSelDetailGenDr() {
        return selDetailGenDr;
    }
    //CW22-0140 SI追加終了

    //v3_1-43 追加開始
    /**
     * <p>[概 要] 自OPC発生中警報検索(状態変化(B系))処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自OPC発生中警報検索(状態変化(B系))処理
     */
    public ISelectDataAccessObject getSelBkupAlarmStatChgInfo() {
        return selBkupAlarmStatChg;
    }
    //v3_1-43 追加終了
}

/*
 * $Log: InitialLoadingPrimeDaoUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */