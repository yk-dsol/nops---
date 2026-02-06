package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;

/**
 * <p>[概 要] 検索処理オブジェクト格納オブジェクトのインタフェースクラスです。</p>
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
 * @author 2007/03/29 山田 直樹 CW22-0140 SI変更
 * @author 2007/12/18 山田 直樹 v3_1-43 変更
 */
public interface IInitialLoadingDaoUtil {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IInitialLoadingDaoUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 当クラスを取得するキーです。
     */
    public static final String INIT_LOAD_DAO = "INIT_LOAD_DAO";

    /**
     * <p>[概 要] 子ビル検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子ビル検索処理
     */
    ISelectDataAccessObject getSelBillTreeChild();

    /**
     * <p>[概 要] 親ビル検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親ビル検索処理
     */
    ISelectDataAccessObject getSelBillTreeParent();

    /**
     * <p>[概 要] 設備運転状態情報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備運転状態情報検索処理
     */
    ISelectDataAccessObject getSelUntenTm();

    /**
     * <p>[概 要] 簡易RE検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易RE検索処理
     */
    ISelectDataAccessObject getSelKannire();

    /**
     * <p>[概 要] 発生警報電文ヘッダ検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報電文ヘッダ検索処理
     */
    ISelectDataAccessObject getSelHeaderGenStatChg();

    /**
     * <p>[概 要] 発生警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報検索処理
     */
    ISelectDataAccessObject getSelDetailGen();

    /**
     * <p>[概 要] 発生警報検索処理（通信異常）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報検索処理（通信異常）
     */
    ISelectDataAccessObject getSelDetailCommGen();

    /**
     * <p>[概 要] 状態変化情報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態変化情報検索処理
     */
    ISelectDataAccessObject getSelStatChg();

    /**
     * <p>[概 要] 未確認発生警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認発生警報検索処理
     */
    ISelectDataAccessObject getSelConDetailGen();

    /**
     * <p>[概 要] 未確認復旧警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認復旧警報検索処理
     */
    ISelectDataAccessObject getSelConDetailRest();

    /**
     * <p>[概 要] 未確認発生警報検索処理（通信異常）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認発生警報検索処理（通信異常）
     */
    ISelectDataAccessObject getSelConDetailCommGen();

    /**
     * <p>[概 要] 未確認復旧警報検索処理（通信異常）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認復旧警報検索処理（通信異常）
     */
    ISelectDataAccessObject getSelConDetailCommRest();

    /**
     * <p>[概 要] 履歴警報電文ヘッダ情報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 履歴警報電文ヘッダ情報検索処理
     */
    ISelectDataAccessObject getSelHeaderHistory();

    /**
     * <p>[概 要] 多発警報マスク中発生警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 多発警報マスク中発生警報検索処理
     */
    ISelectDataAccessObject getSelChatDetailGen();

    /**
     * <p>[概 要] 多発警報マスク中復旧警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 多発警報マスク中復旧警報検索処理
     */
    ISelectDataAccessObject getSelChatDetailRest();

    /**
     * <p>[概 要] 通信異常マスク中発生警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常マスク中発生警報検索処理
     */
    ISelectDataAccessObject getSelTushinDetailGen();

    /**
     * <p>[概 要] 通信異常マスク中復旧警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常マスク中復旧警報検索処理
     */
    ISelectDataAccessObject getSelTushinDetailRest();

    /**
     * <p>[概 要] 共有警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報検索処理
     */
    ISelectDataAccessObject getSelKyoyuDetail();

    /**
     * <p>[概 要] 警報マスク設定検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク設定検索処理
     */
    ISelectDataAccessObject getSelDetailMask();

    /**
     * <p>[概 要] 確認済警報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認済警報検索処理
     */
    ISelectDataAccessObject getSelConDetailConfirm();

    //v2_2-18 追加開始
    /**
     * <p>[概 要] 停電警報電文ヘッダ情報検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電警報電文ヘッダ情報検索処理
     */
    ISelectDataAccessObject getSelHeaderPowerfail();

    /**
     * <p>[概 要] ビル階層検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル階層検索処理
     */
    ISelectDataAccessObject getSelBilHierarchy();

    /**
     * <p>[概 要] 停電警報詳細発生復旧警報ＩＤ検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電警報詳細検索処理
     */
    ISelectDataAccessObject getSelPowerfailHahuId();

    /**
     * <p>[概 要] 停電警報詳細検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電警報詳細検索処理
     */
    ISelectDataAccessObject getSelPowerfailDetail();
    //v2_2-18 追加終了

    //CW22-0140 SI追加開始
    /**
     * <p>[概 要] 自OPC発生警報(ST警報有り)検索処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自OPC発生警報(ST警報有り)検索処理
     */
    ISelectDataAccessObject getSelDetailGenDr();
    //CW22-0140 SI追加終了

    //v3_1-43 追加開始
    /**
     * <p>[概 要] 自OPC発生中警報検索(状態変化(B系))処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自OPC発生中警報検索(状態変化(B系))処理
     */
    ISelectDataAccessObject getSelBkupAlarmStatChgInfo();
    //v3_1-43 追加終了
}

/*
 * $Log: IInitialLoadingDaoUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */