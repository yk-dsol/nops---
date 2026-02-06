package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.util.List;
import java.util.ArrayList;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
//III-V1-5-1 追加開始
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
//III-V1-5-1 追加終了
// CWK2-0007S後 追加行
// CWK2-0025S後 削除行
//import jp.co.ntt_f.ops.publishing.common.constants.InitialLoadingModeConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
//CWK2-0049PT3 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingTermInfo;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;

/**
 * <p>[概 要] 初期ロード対象ビル取得抽象処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290 PT 対応。
 *            2006/02/27 CWK2-0136 SI3 対応。
 *            2006/04/06 CWK2-0046 SP 対応。
 *            2006/08/21 CWK2-0049 PT3 対応。
 *            2006/11/15 CWK2-0007 S後 対応。
 *            2006/12/22 CWK2-0025 S後 対応。
 *            2007/03/15 CW22-0148 SIバグ修正。
 *            2007/03/29 CW22-0251 SIバグ修正
 *            2017/06/06 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/02/27 大藪 有理 CWK2-0136 SI3 バグ修正
 * @author 2006/04/06 西田 淳 CWK2-0046 SP 性能改善
 * @author 2006/08/21 上間 祐芳 CWK2-0049 PT3 バグ修正
 * @author 2006/08/24 西田 淳 CWK2-0100 MA バグ修正
 * @author 2006/11/15 上間 祐芳 CWK2-0007 S後 バグ修正
 * @author 2006/12/22 野崎 啓史 CWK2-0025 S後 故障対応
 * @author 2007/03/15 山田 直樹 CW22-0148 SIバグ修正
 * @author 2007/03/29 山田 直樹 CW22-0251 SIバグ修正 
 * @author 2017/06/06 田頭 翼 III-V1-5-1 変更
 * @see AbstractPublishingBC
 */
public abstract class AbstractGetInitialLoadingBillBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractGetInitialLoadingBillBC.java,v 1.6 2017/06/26 01:06:50 t.tagashira Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AbstractGetInitialLoadingBillBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード対象ビル取得抽象処理";

    /**
     * DBコネクションです。
     */
    protected final DBConnection conn;

    /**
     * プライマリスキーマ名です。
     */
    protected final String primeSchemaName;

    /**
     * セカンダリスキーマ名です。
     */
    protected final String secondSchemaName;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AbstractGetInitialLoadingBillBC(BusinessComponentContext context) {
        super(context);
        conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        primeSchemaName = dscProxy.getPrimarySchema() + ".";
        secondSchemaName = dscProxy.getSecondarySchema() + ".";
    }

    /**
     * <p>[概 要] 初期ロード対象ビル取得抽象処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始<<<<<<<<");
        }

        // 初期ロード情報を取得
        InitialLoadingBO initLoadInfo = (InitialLoadingBO)context.get(InitialLoadingManager.LOAD_BO);


        InitialLoadingBillBO initLoadBillInfo = new InitialLoadingBillBO();

        // III-V1-5-1 削除開始
        // // 参照スキーマ名を設定(プライマリ)
        // initLoadInfo.setUseSchemaName(primeSchemaName);
        // // 自OPCの更新後、更新前の監視ビルを取得
        // getMonitorBillPrime(initLoadInfo, initLoadBillInfo);
        // 
        // // 激甚状態をチェック
        // if (PublishingUtil.isSvreOpretion()) {
        //     if (MHH.isDebug()) {
        //         MHH.debug("激甚時の為、他OPCの監視ビル取得処理を行います");
        //     }
        //     // 参照スキーマ名を設定(セカンダリ)
        //     initLoadInfo.setUseSchemaName(secondSchemaName);
        //     // 他OPCの更新後、更新前の監視ビルを取得
        //     getMonitorBillSecond(initLoadInfo, initLoadBillInfo);
        // }
        // III-V1-5-1 削除終了

        // III-V1-5-1 追加開始
        // 端末配信機能を取得する。
        AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();
        int opcSbtCd = publisherManager.getOpcSbtCd(initLoadInfo.getTermId());

        if(OpsSbtCdConstants.OTHERS == opcSbtCd) {
            // 参照スキーマ名を設定(プライマリ)
            initLoadInfo.setUseSchemaName(primeSchemaName);
            // 自OPCの更新後、更新前の監視ビルを取得
            getMonitorBillPrime(initLoadInfo, initLoadBillInfo);

            if (MHH.isDebug()) {
                MHH.debug("他OPCの監視ビル取得処理を行います");
            }
            // 参照スキーマ名を設定(セカンダリ)
            initLoadInfo.setUseSchemaName(secondSchemaName);
            // 他OPCの更新後、更新前の監視ビルを取得
            getMonitorBillSecond(initLoadInfo, initLoadBillInfo);

        }else if (OpsSbtCdConstants.EAST == opcSbtCd) {
            // 参照スキーマ名を設定(プライマリ)
            initLoadInfo.setUseSchemaName(primeSchemaName);
            // 自OPCの更新後、更新前の監視ビルを取得
            getMonitorBillPrime(initLoadInfo, initLoadBillInfo);

        }else {
            // 参照スキーマ名を設定(セカンダリ)
            initLoadInfo.setUseSchemaName(secondSchemaName);
            // 他OPCの更新後、更新前の監視ビルを取得
            getMonitorBillPrime(initLoadInfo, initLoadBillInfo);
        }
        // III-V1-5-1 追加終了
        
        // 削除、更新監視ビルを取得
        getDelUpdBill(initLoadBillInfo);

        //CWK2-0136SI3 修正開始
        // 引き継いだ削除ビルをマージ
        mergeDelBill(initLoadInfo, initLoadBillInfo);

        // 再接続契機の初期ロードの場合、監視区域外の全ビルを削除ビルとして取得
        if (initLoadInfo.getReconnectFlg()) {

            // 参照スキーマ名を設定(プライマリ)
            // III-V1-5-1 削除開始
            // initLoadInfo.setUseSchemaName(primeSchemaName);
            // getExceptAreaDelBill(initLoadInfo, initLoadBillInfo);
            //
            //// 激甚状態をチェック
            //if (PublishingUtil.isSvreOpretion()) {
            //
            //    if (MHH.isDebug()) {
            //        MHH.debug("激甚時の為、他OPCの監視区域外削除ビル取得処理を行います");
            //    }
            //
            //    // 参照スキーマ名を設定(セカンダリ)
            //    initLoadInfo.setUseSchemaName(secondSchemaName);
            //    getExceptAreaDelBill(initLoadInfo, initLoadBillInfo);
            //}
            // III-V1-5-1 削除終了

            // III-V1-5-1 追加開始
            if(OpsSbtCdConstants.OTHERS == opcSbtCd) {
                // 参照スキーマ名を設定(プライマリ)
                initLoadInfo.setUseSchemaName(primeSchemaName);
                getExceptAreaDelBill(initLoadInfo, initLoadBillInfo);
                
                if (MHH.isDebug()) {
                    MHH.debug("他OPCの監視区域外削除ビル取得処理を行います");
                }
                // 参照スキーマ名を設定(セカンダリ)
                initLoadInfo.setUseSchemaName(secondSchemaName);
                getExceptAreaDelBill(initLoadInfo, initLoadBillInfo);
            }else if (OpsSbtCdConstants.EAST == opcSbtCd) {
                // 参照スキーマ名を設定(プライマリ)
                initLoadInfo.setUseSchemaName(primeSchemaName);
                getExceptAreaDelBill(initLoadInfo, initLoadBillInfo);
            }else {
                // 参照スキーマ名を設定(セカンダリ)
                initLoadInfo.setUseSchemaName(secondSchemaName);
                getExceptAreaDelBill(initLoadInfo, initLoadBillInfo);
            }
            // III-V1-5-1 追加終了
            
        }
        //CWK2-0136SI3 修正終了

        // 追加監視ビルを取得
        getAddBill(initLoadBillInfo);

        // 初期ロード区分CDが差分初期ロードの場合
        if (initLoadInfo.getInitLoadKbnCd() == InitLoadKbnCdConstants.DIFFERENCE) {
            if (MHH.isDebug()) {
                MHH.debug("<<更新監視ビル取得処理>> " + initLoadInfo.getTermId());
            }

            // 更新監視ビルを初期化
            initLoadBillInfo.setUpdPrimeBillList(new ArrayList());
            initLoadBillInfo.setUpdSecondBillList(new ArrayList());

            // III-V1-5-1 削除開始
            // // 参照スキーマ名を設定(プライマリ)
            // initLoadInfo.setUseSchemaName(primeSchemaName);
            // // 自OPCの更新監視ビルを取得
            // getUpdBillPrime(initLoadInfo, initLoadBillInfo);
            //
            //// 激甚状態をチェック
            //if (PublishingUtil.isSvreOpretion()) {
            //    if (MHH.isDebug()) {
            //        MHH.debug("激甚時の為、他OPCの更新監視ビル取得処理を行います");
            //    }
            //    // 参照スキーマ名を設定(セカンダリ)
            //    initLoadInfo.setUseSchemaName(secondSchemaName);
            //    // 他OPCの更新監視ビルを取得
            //    getUpdBillSecond(initLoadInfo, initLoadBillInfo);
            //}
            // III-V1-5-1 削除終了

            // III-V1-5-1 追加開始
            if(OpsSbtCdConstants.OTHERS == opcSbtCd) {
                // 参照スキーマ名を設定(プライマリ)
                initLoadInfo.setUseSchemaName(primeSchemaName);
                // 自OPCの更新監視ビルを取得
                getUpdBillPrime(initLoadInfo, initLoadBillInfo);

                if (MHH.isDebug()) {
                    MHH.debug("他OPCの更新監視ビル取得処理を行います");
                }
                // 参照スキーマ名を設定(セカンダリ)
                initLoadInfo.setUseSchemaName(secondSchemaName);
                // 他OPCの更新監視ビルを取得
                getUpdBillSecond(initLoadInfo, initLoadBillInfo);
            }else if (OpsSbtCdConstants.EAST == opcSbtCd) {
                // 参照スキーマ名を設定(プライマリ)
                initLoadInfo.setUseSchemaName(primeSchemaName);
                // 自OPCの更新監視ビルを取得
                getUpdBillPrime(initLoadInfo, initLoadBillInfo);
            }else {
                // 参照スキーマ名を設定(セカンダリ)
                initLoadInfo.setUseSchemaName(secondSchemaName);
                // 自OPCの更新監視ビルを取得
                getUpdBillPrime(initLoadInfo, initLoadBillInfo);
            }
            // III-V1-5-1 追加終了

            //CWK2-0049PT3 追加行
            // 引き継いだSMJ未発生ビルをマージ
            mergeInitLoadBill(initLoadInfo, initLoadBillInfo);

            // データ反映ビルを初期ロード対象ビルリストに追加
            addDataRefBuild(initLoadBillInfo, initLoadInfo.getDataRefBuildList());
        }

        //CWK2-0007S後 修正開始
//        //CWK2-0100MA 追加開始
//        // 取得した初期ロード情報内の予備端末切替情報リスト分を初期ロード管理へ追加
//        addSpareInfo(initLoadInfo);
//        //CWK2-0100MA 追加終了
        // 取得した初期ロード情報内の予備端末切替情報リスト分を初期ロード管理へ追加
        // ランク１（ＳＭＪ）からランク１（ＳＭＪ以外）への引渡し時のみ
        // CWK2-0025S後 修正開始
        //if (InitialLoadingModeConstants.SPARE.equals(initLoadInfo.getLoadMode())
        if (!initLoadInfo.getSpareInfoList().isEmpty()
        // CWK2-0025S後 修正終了
                && initLoadInfo.isFirstLoadRank()) {
            addSpareInfo(initLoadInfo);
        }
        //CWK2-0007S後 修正終了

        // III-V1-5-1 削除開始
        // // 参照スキーマ名を設定(プライマリ)
        // initLoadInfo.setUseSchemaName(primeSchemaName);
        // // 自OPCのSMJ発生中ビルを取得
        // getSmjBillPrime(initLoadInfo, initLoadBillInfo);
        //
        //// 激甚状態をチェック
        //if (PublishingUtil.isSvreOpretion()) {
        //
        //    if (MHH.isDebug()) {
        //        MHH.debug("激甚時の為、他OPCのSMJ発生中ビル取得処理を行います");
        //    }
        //
        //    // 参照スキーマ名を設定(セカンダリ)
        //    initLoadInfo.setUseSchemaName(secondSchemaName);
        //    // 他OPCのSMJ発生中ビルを取得
        //    getSmjBillSecond(initLoadInfo, initLoadBillInfo);
        //
        //}
        // III-V1-5-1 削除終了

        // III-V1-5-1 追加開始
        if(OpsSbtCdConstants.OTHERS == opcSbtCd) {
            // 参照スキーマ名を設定(プライマリ)
            initLoadInfo.setUseSchemaName(primeSchemaName);
            // 自OPCのSMJ発生中ビルを取得
            getSmjBillPrime(initLoadInfo, initLoadBillInfo);

            // 参照スキーマ名を設定(セカンダリ)
            initLoadInfo.setUseSchemaName(secondSchemaName);
            // 他OPCのSMJ発生中ビルを取得
            getSmjBillSecond(initLoadInfo, initLoadBillInfo);
        }else if (OpsSbtCdConstants.EAST == opcSbtCd) {
            // 参照スキーマ名を設定(プライマリ)
            initLoadInfo.setUseSchemaName(primeSchemaName);
            // 自OPCのSMJ発生中ビルを取得
            getSmjBillPrime(initLoadInfo, initLoadBillInfo);
        }else {
            // 参照スキーマ名を設定(セカンダリ)
            initLoadInfo.setUseSchemaName(secondSchemaName);
            // 自OPCのSMJ発生中ビルを取得
            getSmjBillPrime(initLoadInfo, initLoadBillInfo);
        }
        // III-V1-5-1 追加終了

        // 差分以外を除いたSMJ発生中ビルを取得
        getSmjBill(initLoadBillInfo);

        // 初期ロード対象ビル情報をコンテキストに設定
        context.put(InitialLoadingBillBO.INIT_LOAD_BILL, initLoadBillInfo);

        if (MHH.isDebug()) {
            MHH.debug("初期ロード対象ビル = " + initLoadBillInfo.toString());
        }

// CWK2-0046SP 追加開始
        // 基本監視削除対象ビル取得処理を実行します。
        getBasicDeleteBill(initLoadInfo, initLoadBillInfo);
// CWK2-0046SP 追加終了

        if (initLoadBillInfo.getAddPrimeBillList().size() > 0
                || initLoadBillInfo.getUpdPrimeBillList().size() > 0
                || initLoadBillInfo.getDelBillList().size() > 0) {
            // III-V1-5-1 削除開始
            // // 参照スキーマ名を設定(プライマリ)
            // initLoadInfo.setUseSchemaName(primeSchemaName);
            // // 自OPCの監視設定スナップを更新
            // updateSnapPrime(initLoadInfo, initLoadBillInfo);
            // III-V1-5-1 削除終了

            // III-V1-5-1 追加開始
            if(OpsSbtCdConstants.OTHERS == opcSbtCd || OpsSbtCdConstants.EAST == opcSbtCd) {
                // 参照スキーマ名を設定(プライマリ)
                initLoadInfo.setUseSchemaName(primeSchemaName);
                // 自OPCの監視設定スナップを更新
                updateSnapPrime(initLoadInfo, initLoadBillInfo);
            }else {
                // 参照スキーマ名を設定(プライマリ)
                initLoadInfo.setUseSchemaName(secondSchemaName);
                // 自OPCの監視設定スナップを更新
                updateSnapPrime(initLoadInfo, initLoadBillInfo);
            }
            // III-V1-5-1 追加終了
        }

        // III-V1-5-1 削除開始
        // 激甚状態をチェック
        //if (PublishingUtil.isSvreOpretion()) {
        //    if (MHH.isDebug()) {
        //        MHH.debug("激甚時の為、他OPCの監視設定スナップ更新処理を行います");
        //    }
        //    if (initLoadBillInfo.getAddSecondBillList().size() > 0
        //            || initLoadBillInfo.getUpdSecondBillList().size() > 0
        //            || initLoadBillInfo.getDelBillList().size() > 0) {
        //        // 参照スキーマ名を設定(セカンダリ)
        //        initLoadInfo.setUseSchemaName(secondSchemaName);
        //        // 他OPCの監視設定スナップを更新
        //        updateSnapSecond(initLoadInfo, initLoadBillInfo);
        //    }
        //}
        // III-V1-5-1 削除終了

        // III-V1-5-1 追加開始
        if (MHH.isDebug()) {
            MHH.debug("他OPCの監視設定スナップ更新処理を行います");
        }
        if (initLoadBillInfo.getAddSecondBillList().size() > 0
                || initLoadBillInfo.getUpdSecondBillList().size() > 0
                || initLoadBillInfo.getDelBillList().size() > 0) {
            if(OpsSbtCdConstants.OTHERS == opcSbtCd) {
                // 参照スキーマ名を設定(セカンダリ)
                initLoadInfo.setUseSchemaName(secondSchemaName);
                // 他OPCの監視設定スナップを更新
                updateSnapSecond(initLoadInfo, initLoadBillInfo);
            }
        }
        // III-V1-5-1 追加終了

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 自OPCの更新後、更新前の監視ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード対象ビル情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected abstract void getMonitorBillPrime(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException;

    /**
     * <p>[自概 要] 他OPCの更新後、更新前の監視ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード対象ビル情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected abstract void getMonitorBillSecond(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 自OPCの更新監視ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected abstract void getUpdBillPrime(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 他OPCの更新監視ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected abstract void getUpdBillSecond(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 自OPCのSMJ発生中ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected abstract void getSmjBillPrime(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 他OPCのSMJ発生中ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected abstract void getSmjBillSecond(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 自他OPCの更新後、更新前のビル情報を元に、自他OPCの削除、更新監視ビルを取得します。</p>
     * <p>[詳 細] 更新前の監視区域内のビルID格納リストにのみ存在する場合、
     *            そのビルは削除されたとみなします。
     *            更新前、更新後どちらにも存在する場合は、更新対象のビルとします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadBillInfo 初期ロード対象ビル情報
     */
    private void getDelUpdBill(InitialLoadingBillBO initLoadBillInfo) {

        ArrayList prePrimeBillList = initLoadBillInfo.getPrePrimeBillList();
        ArrayList lastPrimeBillList = initLoadBillInfo.getLastPrimeBillList();

        ArrayList preSecondBillList = initLoadBillInfo.getPreSecondBillList();
        ArrayList lastSecondBillList = initLoadBillInfo.getLastSecondBillList();


        ArrayList updPrimeBillList = new ArrayList();
        ArrayList updSecondBillList = new ArrayList();

        ArrayList delBillList = new ArrayList();


        String preBuildId;

        // 自OPCの削除、更新監視ビルを取得
        int prePrimeBillListCount = prePrimeBillList.size();
        for (int i = 0; i < prePrimeBillListCount; i++) {
            preBuildId = (String)prePrimeBillList.get(i);

            if (!lastPrimeBillList.contains(preBuildId)) {
                delBillList.add(preBuildId);

            } else {
                updPrimeBillList.add(preBuildId);
            }
        }

        // 他OPCの削除、更新監視ビルを取得
        int preSecondBillListCount = preSecondBillList.size();
        for (int i = 0; i < preSecondBillListCount; i++) {
            preBuildId = (String)preSecondBillList.get(i);

            if (!lastSecondBillList.contains(preBuildId)) {
                delBillList.add(preBuildId);

            } else {
                updSecondBillList.add(preBuildId);
            }
        }

        // 初期ロード対象ビル情報に自他OPCの削除、更新監視ビルを設定
        initLoadBillInfo.setUpdPrimeBillList(updPrimeBillList);
        initLoadBillInfo.setUpdSecondBillList(updSecondBillList);

        initLoadBillInfo.setDelBillList(delBillList);
    }

    /**
     * <p>[概 要] 自他OPCの更新後と更新前のビル情報を元に、追加監視ビルを取得します。</p>
     * <p>[詳 細] 更新後の監視区域内のビルID格納リストにのみ存在する場合、
     *            そのビルは追加されたとみなします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadBillInfo 初期ロード対象ビル情報
     */
    private void getAddBill(InitialLoadingBillBO initLoadBillInfo) {

        ArrayList prePrimeBillList = initLoadBillInfo.getPrePrimeBillList();
        ArrayList lastPrimeBillList = initLoadBillInfo.getLastPrimeBillList();

        ArrayList preSecondBillList = initLoadBillInfo.getPreSecondBillList();
        ArrayList lastSecondBillList = initLoadBillInfo.getLastSecondBillList();


        ArrayList addPrimeBillList = new ArrayList();
        ArrayList addSecondBillList = new ArrayList();


        String lastBuildId;

        // 自OPCの追加監視ビルを取得
        int lastPrimeBillListCount = lastPrimeBillList.size();
        for (int i = 0; i < lastPrimeBillListCount; i++) {
            lastBuildId = (String)lastPrimeBillList.get(i);

            if (!prePrimeBillList.contains(lastBuildId)) {
                addPrimeBillList.add(lastBuildId);
            }
        }

        // 他OPCの追加監視ビルを取得
        int lastSecondBillListCount = lastSecondBillList.size();
        for (int i = 0; i < lastSecondBillListCount; i++) {
            lastBuildId = (String)lastSecondBillList.get(i);

            if (!preSecondBillList.contains(lastBuildId)) {
                addSecondBillList.add(lastBuildId);
            }
        }

        // 初期ロード対象ビル情報に自他OPCの追加監視ビルを設定
        initLoadBillInfo.setAddPrimeBillList(addPrimeBillList);
        initLoadBillInfo.setAddSecondBillList(addSecondBillList);
    }

    /**
     * <p>[概 要] 自他OPCの更新後と更新前のビル情報を元に、追加監視ビルを取得します。</p>
     * <p>[詳 細] 更新後の監視区域内のビルID格納リストにのみ存在する場合、
     *            そのビルは追加されたとみなします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadBillInfo 初期ロード対象ビル情報
     */
    private void getSmjBill(InitialLoadingBillBO initLoadBillInfo) {

        ArrayList addPrimeBillList = initLoadBillInfo.getAddPrimeBillList();
        ArrayList addSecondBillList = initLoadBillInfo.getAddSecondBillList();

        ArrayList updPrimeBillList = initLoadBillInfo.getUpdPrimeBillList();
        ArrayList updSecondBillList = initLoadBillInfo.getUpdSecondBillList();

        ArrayList smjPrimeBillList = initLoadBillInfo.getSmjAlarmPrimeBillList();
        ArrayList smjSecondBillList = initLoadBillInfo.getSmjAlarmSecondBillList();

        ArrayList newSmjPrimeBillList = new ArrayList();
        ArrayList newSmjSecondBillList = new ArrayList();

        // 自OPCの全初期ロードビルを設定
        ArrayList allPrimeBillList = new ArrayList(addPrimeBillList);
        allPrimeBillList.addAll(updPrimeBillList);

        // 他OPCの全初期ロードビルを設定
        ArrayList allSecondBillList = new ArrayList(addSecondBillList);
        allSecondBillList.addAll(updSecondBillList);

        String smjBuildId;

        // 自OPCのSMJ発生中ビルを取得
        int smjPrimeBillListCount = smjPrimeBillList.size();
        for (int i = 0; i < smjPrimeBillListCount; i++) {
            smjBuildId = (String)smjPrimeBillList.get(i);

            if (allPrimeBillList.contains(smjBuildId)) {
                newSmjPrimeBillList.add(smjBuildId);
            }
        }

        // 他OPCのSMJ発生中ビルを取得
        int smjSecondBillListCount = smjSecondBillList.size();
        for (int i = 0; i < smjSecondBillListCount; i++) {
            smjBuildId = (String)smjSecondBillList.get(i);

            if (allSecondBillList.contains(smjBuildId)) {
                newSmjSecondBillList.add(smjBuildId);
            }
        }

        // 初期ロード対象ビル情報に自他OPCのSMJ発生中ビルを設定
        initLoadBillInfo.setSmjAlarmPrimeBillList(newSmjPrimeBillList);
        initLoadBillInfo.setSmjAlarmSecondBillList(newSmjSecondBillList);

        // 全初期ロードビルからSMJ発生中ビルを除いたビルを、SMJ未発生ビルとして設定
        ArrayList otherPrimeBillList = new ArrayList(allPrimeBillList);
        otherPrimeBillList.removeAll(newSmjPrimeBillList);
        ArrayList otherSecondBillList = new ArrayList(allSecondBillList);
        otherSecondBillList.removeAll(newSmjSecondBillList);

        // 初期ロード対象ビル情報に自他OPCのSMJ未発生ビルを設定
        initLoadBillInfo.setOtherAlarmPrimeBillList(otherPrimeBillList);
        initLoadBillInfo.setOtherAlarmSecondBillList(otherSecondBillList);

    }

    /**
     * <p>[概 要] 自OPCの監視設定スナップを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード対象ビル情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected abstract void updateSnapPrime(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 他OPCの監視設定スナップを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード対象ビル情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected abstract void updateSnapSecond(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException;

    /**
     * <p>[概 要] ビルリストから、個別監視区域内のビルを抽出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billList ビルリスト
     * @param lastBillList 個別監視ビルリスト
     * @return ビルリスト
     */
    protected ArrayList getMonitorBillList(ArrayList billList, ArrayList lastBillList) {

        ArrayList resultAl = new ArrayList();

        int size = billList.size();
        for (int i = 0; i < size; i++) {
            if (lastBillList.contains(billList.get(i))) {
                resultAl.add(billList.get(i));
            }
        }

        return resultAl;
    }

    /**
     * <p>[概 要] データ反映ビルを初期ロード対象ビルリストに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadBillInfo 初期ロード対象ビル情報
     * @param dataRefBuildList データ反映ビルリスト
     */
    private void addDataRefBuild(InitialLoadingBillBO initLoadBillInfo, List dataRefBuildList) {

        if (MHH.isDebug()) {
            MHH.debug("<<データ反映ビル追加処理>>");
        }

        // 自OPCの初期ロードビルリスト
        ArrayList primeInitLoadBillList = new ArrayList();
        primeInitLoadBillList.addAll(initLoadBillInfo.getAddPrimeBillList());
        primeInitLoadBillList.addAll(initLoadBillInfo.getUpdPrimeBillList());

        // 他OPCの初期ロードビルリスト
        ArrayList secondInitLoadBillList = new ArrayList();
        secondInitLoadBillList.addAll(initLoadBillInfo.getAddSecondBillList());
        secondInitLoadBillList.addAll(initLoadBillInfo.getUpdSecondBillList());


        // データ反映ビルが監視ビルであり、且つ初期ロードビルリストに存在しない場合
        int dataRefBuildCount = dataRefBuildList.size();
        for (int i = 0; i < dataRefBuildCount; i++) {
            String initLoadBillId = (String)dataRefBuildList.get(i);

            if (initLoadBillInfo.getLastPrimeBillList().contains(initLoadBillId)
                    && !primeInitLoadBillList.contains(initLoadBillId)) {
                initLoadBillInfo.getUpdPrimeBillList().add(initLoadBillId);

                if (MHH.isDebug()) {
                    MHH.debug("add primeBillList " + initLoadBillId);
                }
            }

            if (initLoadBillInfo.getLastSecondBillList().contains(initLoadBillId)
                    && !secondInitLoadBillList.contains(initLoadBillId)) {
                initLoadBillInfo.getUpdSecondBillList().add(initLoadBillId);

                if (MHH.isDebug()) {
                    MHH.debug("add secondBillList " + initLoadBillId);
                }
            }

        }
        
        // CW22-0148 SI追加開始
        // 初期ロードビル情報にデータ反映リストを設定
        // CW22-0251 SI変更開始
        //initLoadBillInfo.getDataRefBillList().add(dataRefBuildList);
        if (MHH.isDebug()) {
            MHH.debug("データ反映リスト設定");
        }
        initLoadBillInfo.getDataRefBillList().addAll(dataRefBuildList);
        if (MHH.isDebug()) {
            MHH.debug("データ反映リスト " + initLoadBillInfo.getDataRefBillList());
        }
        // CW22-0251 SI変更終了
        // CW22-0148 SI追加終了
    }

    /**
     * <p>[概 要] 今回取得した削除ビルと引き継いだ削除ビルをマージします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0136SI3 修正により追加</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード対象ビル情報
     */
    private void mergeDelBill(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo) {

        if (MHH.isDebug()) {
            MHH.debug("<<引継ぎ削除ビルマージ処理>>");
        }

        // 引き継いだ削除ビルが監視ビルになっている場合、削除ビルリストから削除
        ArrayList storeDelBuildList = initLoadInfo.getStoredBillBO().getDelBillList();
        ArrayList checkDelBuildList = new ArrayList(initLoadInfo.getStoredBillBO().getDelBillList());
        int checkDelBuildCount = storeDelBuildList.size();

        for (int i = 0; i < checkDelBuildCount; i++) {

            String delBillId = (String)checkDelBuildList.get(i);

            if (initLoadBillInfo.getLastPrimeBillList().contains(delBillId)
                    || initLoadBillInfo.getLastSecondBillList().contains(delBillId)) {
                storeDelBuildList.remove(delBillId);

                if (MHH.isDebug()) {
                    MHH.debug(delBillId + "は監視ビルのため、引継いだ削除ビルから除外されました");
                }
            }
        }

        initLoadBillInfo.getDelBillList().addAll(storeDelBuildList);

    }

    /**
     * <p>[概 要] 今回取得した初期ロードビルと引き継いだSMJ未発生ビルをマージします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0049PT3 修正により追加</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード対象ビル情報
     */
    private void mergeInitLoadBill(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo) {

        if (MHH.isDebug()) {
            MHH.debug("<<引継ぎSMJ未発生ビルマージ処理>>");
        }

        // 引き継いだSMJ未発生ビル
        ArrayList storePrimeBillList = initLoadInfo.getStoredBillBO().getOtherAlarmPrimeBillList();
        ArrayList storeSecondBillList = initLoadInfo.getStoredBillBO().getOtherAlarmSecondBillList();

        // 自OPCの初期ロードビルリスト
        ArrayList primeInitLoadBillList = new ArrayList();
        primeInitLoadBillList.addAll(initLoadBillInfo.getAddPrimeBillList());
        primeInitLoadBillList.addAll(initLoadBillInfo.getUpdPrimeBillList());

        // 他OPCの初期ロードビルリスト
        ArrayList secondInitLoadBillList = new ArrayList();
        secondInitLoadBillList.addAll(initLoadBillInfo.getAddSecondBillList());
        secondInitLoadBillList.addAll(initLoadBillInfo.getUpdSecondBillList());

        // 最新の監視ビル
        ArrayList lastPrimeBillList = initLoadBillInfo.getLastPrimeBillList();
        ArrayList lastSecondBillList = initLoadBillInfo.getLastSecondBillList();


        String storeBillId = null;

        // 自OPCの引継ぎビルをマージ
        int storePrimeBillCount = storePrimeBillList.size();
        for (int i = 0; i < storePrimeBillCount; i++) {
            storeBillId = (String)storePrimeBillList.get(i);
            // 引継ビルが監視対象で、マージ処理が完了していないビルの場合
            if (lastPrimeBillList.contains(storeBillId) && !primeInitLoadBillList.contains(storeBillId)) {
                initLoadBillInfo.getUpdPrimeBillList().add(storeBillId);

                if (MHH.isDebug()) {
                    MHH.debug("add primeBillList " + storeBillId);
                }
            }
        }


        // 他OPCの引継ぎビルをマージ
        int storeSecondBillCount = storeSecondBillList.size();
        for (int i = 0; i < storeSecondBillCount; i++) {
            storeBillId = (String)storeSecondBillList.get(i);
            // 引継ビルが監視対象で、マージ処理が完了していないビルの場合
            if (lastSecondBillList.contains(storeBillId) && !secondInitLoadBillList.contains(storeBillId)) {
                initLoadBillInfo.getUpdSecondBillList().add(storeBillId);

                if (MHH.isDebug()) {
                    MHH.debug("add SecondBillList " + storeBillId);
                }
            }
        }
    }

    /**
     * <p>[概 要] 今回取得した初期ロードビルから予備端末切替分を 初期ロード端末情報へ格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0100MA 修正により追加</p>
     * @param initLoadInfo 初期ロード情報
     */
    private void addSpareInfo(InitialLoadingBO initLoadInfo) {
        if (MHH.isDebug()) {
            MHH.debug("<<予備端末切替分の登録処理>>");
        }

        List spareInfoList = initLoadInfo.getSpareInfoList();
        InitialLoadingManager initialLoadingManager = InitialLoadingManager.getInstance();
        InitialLoadingTermInfo initialLoadingTermInfo = initialLoadingManager.getInitialLoadingTermInfo(initLoadInfo.getTermId());
        for (int i = 0; i < spareInfoList.size(); i++) {
            initialLoadingTermInfo.addSpareInfo((InitialLoadingBO) spareInfoList.get(i));
        }
    }

    /**
     * <p>[概 要] 監視区域外の全ビルを削除ビルとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0136SI3 修正により追加</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード対象ビル情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected abstract void getExceptAreaDelBill(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo)
        throws BusinessComponentException;

    /**
     * <p>[概 要] 基本監視削除対象ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0046SP対応により追加。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード対象ビル情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected abstract void getBasicDeleteBill(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo)
        throws BusinessComponentException;

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: AbstractGetInitialLoadingBillBC.java,v $
 * Revision 1.6  2017/06/26 01:06:50  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 初期ロード関連.xls No41-42の対応
 *
 */