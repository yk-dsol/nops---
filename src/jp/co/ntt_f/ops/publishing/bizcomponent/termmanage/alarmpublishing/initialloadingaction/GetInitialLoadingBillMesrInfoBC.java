package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0046SP 追加行
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 災対・情報表示・お客様監視端末の初期ロード対象ビル取得処理コンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2006/02/27 CWK2-0136SI3 対応。
 *            2006/04/06 CWK2-0046SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/2/27 大藪 有理 CWK2-0136SI3 バグ修正
 * @author 2006/4/6 西田 淳 CWK2-0046SP 性能改善
 * @see AbstractGetInitialLoadingBillBC
 */
public final class GetInitialLoadingBillMesrInfoBC extends AbstractGetInitialLoadingBillBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetInitialLoadingBillMesrInfoBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(GetInitialLoadingBillMesrInfoBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "災対・情報表示・お客様監視端末初期ロード対象ビル取得処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public GetInitialLoadingBillMesrInfoBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 自OPCの更新後、更新前の監視ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード対象ビル情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public void getMonitorBillPrime(
            InitialLoadingBO initLoadInfo,
            InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException {

        ISelectDataAccessObject selLastBillPrime;

        // 個別監視フラグの値が「個別」の場合
        if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {

            selLastBillPrime = new SelectTsKoareaPrimeOpcBilDAO(null);
            try {
                // 自OPCの更新後の監視ビルを取得
                initLoadBillInfo.setLastPrimeBillList((ArrayList)selLastBillPrime.select(conn, initLoadInfo));

            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

        // 個別監視フラグの値が「基本」の場合
        } else {
            // 検索パラメータを設定
            PublisherParameterBO param = new PublisherParameterBO();
            param.setTermId(initLoadInfo.getTermId());
            param.setTermSbt(initLoadInfo.getUserkbnCd());
            // 参照スキーマ名を設定
            param.setUseSchemaName(initLoadInfo.getUseSchemaName());

            selLastBillPrime = new SelectUserPrimeBilDAO(null);
            try {
                // 自OPC、他OPCの更新後の監視ビルを取得
                initLoadBillInfo.setLastPrimeBillList((ArrayList)selLastBillPrime.select(conn, param));

            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        }


        ISelectDataAccessObject selPreBillPrime;
        selPreBillPrime = new SelectTsKoareaSnapPrimeOpcBilDAO(null);

        try {
            // 自OPCの更新前の監視ビルを取得
            initLoadBillInfo.setPrePrimeBillList((ArrayList)selPreBillPrime.select(conn, initLoadInfo));

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 他OPCの更新後、更新前の監視ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード対象ビル情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public void getMonitorBillSecond(
            InitialLoadingBO initLoadInfo,
            InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException {

        ISelectDataAccessObject selLastBillSecond;

        // 個別監視フラグの値が「個別」の場合
        if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {

            selLastBillSecond = new SelectTsKoareaPrimeOpcBilDAO(null);
            try {
                // 他OPCの更新後の監視ビルを取得
                initLoadBillInfo.setLastSecondBillList((ArrayList)selLastBillSecond.select(conn, initLoadInfo));

            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

        // 個別監視フラグの値が「基本」の場合
        } else {
            // 検索パラメータを設定
            PublisherParameterBO param = new PublisherParameterBO();
            param.setTermId(initLoadInfo.getTermId());
            param.setTermSbt(initLoadInfo.getUserkbnCd());
            // 参照スキーマ名を設定
            param.setUseSchemaName(initLoadInfo.getUseSchemaName());

            selLastBillSecond = new SelectUserPrimeBilDAO(null);
            try {
                // 他OPCの更新後の監視ビルを取得
                initLoadBillInfo.setLastSecondBillList((ArrayList)selLastBillSecond.select(conn, param));

            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        }


        ISelectDataAccessObject selPreBillSecond;
        selPreBillSecond = new SelectTsKoareaSnapPrimeOpcBilDAO(null);

        try {
            // 他OPCの更新前の監視ビルを取得
            initLoadBillInfo.setPreSecondBillList((ArrayList)selPreBillSecond.select(conn, initLoadInfo));

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 自OPCの更新監視ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public void getUpdBillPrime(
            InitialLoadingBO initLoadInfo,
            InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException {

        ISelectDataAccessObject selUpdBillPrime;
        selUpdBillPrime = new SelectTsSinSetPrimeOpcUpdBilDAO(null);

        try {
            initLoadBillInfo.setUpdPrimeBillList((ArrayList)selUpdBillPrime.select(conn, initLoadInfo));

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 自他OPCの更新監視ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public void getUpdBillSecond(
            InitialLoadingBO initLoadInfo,
            InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException {

        ISelectDataAccessObject selUpdBillSecond;
        selUpdBillSecond = new SelectTsSinSetPrimeOpcUpdBilDAO(null);

        try {
            initLoadBillInfo.setUpdSecondBillList((ArrayList)selUpdBillSecond.select(conn, initLoadInfo));

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 自OPCのSMJ発生中ビルとSMJ未発生ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public void getSmjBillPrime(
            InitialLoadingBO initLoadInfo,
            InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException {

        // ＳＭＪ発生中ビルを検索
        ArrayList smjBillList;
        ISelectDataAccessObject selSmjBillPrime;
        int kansiFlg = initLoadInfo.getKansiFlg();

        // 個別監視の場合
        if (kansiFlg == KansiFlagConstants.INDIVIDUAL) {
            selSmjBillPrime = new SelectTsKoareaPrimeOpcSMJBilDAO(null);
        // 基本監視の場合
        } else {
            selSmjBillPrime = new SelectUserPrimeSMJBilDAO(null);
        }

        try {
            smjBillList = (ArrayList)selSmjBillPrime.select(conn, initLoadInfo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // ＳＭＪ発生中ビルを設定
        initLoadBillInfo.setSmjAlarmPrimeBillList(smjBillList);

    }

    /**
     * <p>[概 要] 他OPCのSMJ発生中ビルとSMJ未発生ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public void getSmjBillSecond(
            InitialLoadingBO initLoadInfo,
            InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException {

        // ＳＭＪ発生中ビルを検索
        ArrayList smjBillList;
        ISelectDataAccessObject selSmjBillSecond;
        int kansiFlg = initLoadInfo.getKansiFlg();

        // 個別監視の場合
        if (kansiFlg == KansiFlagConstants.INDIVIDUAL) {
            selSmjBillSecond = new SelectTsKoareaPrimeOpcSMJBilDAO(null);
        // 基本監視の場合
        } else {
            selSmjBillSecond = new SelectUserPrimeSMJBilDAO(null);
        }

        try {
            smjBillList = (ArrayList)selSmjBillSecond.select(conn, initLoadInfo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // ＳＭＪ発生中ビルを設定
        initLoadBillInfo.setSmjAlarmSecondBillList(smjBillList);

    }

    /**
     * <p>[概 要] 自OPCの監視設定スナップを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード対象ビル情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public void updateSnapPrime(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException {

        try {
            // 対象設定用個別区域スナップを更新
            IDeleteDataAccessObject delKoareaPrime = new DeleteTsKoareaSnapPrimeOpcDAO(null);
            delKoareaPrime.delete(conn, initLoadInfo);

            IInsertDataAccessObject insKoareaPrime;
            if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                insKoareaPrime = new InsertTsKoareaSnapPrimeOpcDAO(null);

            } else {
                insKoareaPrime = new InsertTsKoareaSnapPrimeOpcBasicDAO(null);
            }
            insKoareaPrime.insert(conn, initLoadInfo);


            // 対象設定用新設中設備監視設定スナップを更新
            IDeleteDataAccessObject delSinsetuPrime = new DeleteTsSinsetKanSnapPrimeOpcDAO(null);
            delSinsetuPrime.delete(conn, initLoadInfo);

            IInsertDataAccessObject insSinsetuPrime = new InsertTsSinsetKanSnapPrimeOpcDAO(null);
            insSinsetuPrime.insert(conn, initLoadInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 他OPCの監視設定スナップを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード対象ビル情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    public void updateSnapSecond(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException {

        try {
            // 対象設定用個別区域スナップを更新
            IDeleteDataAccessObject delKoareaSecond = new DeleteTsKoareaSnapPrimeOpcDAO(null);
            delKoareaSecond.delete(conn, initLoadInfo);

            IInsertDataAccessObject insKoareaSecond;
            if (initLoadInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                insKoareaSecond = new InsertTsKoareaSnapPrimeOpcDAO(null);

            } else {
                insKoareaSecond = new InsertTsKoareaSnapPrimeOpcBasicDAO(null);
            }
            insKoareaSecond.insert(conn, initLoadInfo);


            // 対象設定用新設中設備監視設定スナップを更新
            IDeleteDataAccessObject delSinsetuSecond = new DeleteTsSinsetKanSnapPrimeOpcDAO(null);
            delSinsetuSecond.delete(conn, initLoadInfo);

            IInsertDataAccessObject insSinsetuSecond = new InsertTsSinsetKanSnapPrimeOpcDAO(null);
            insSinsetuSecond.insert(conn, initLoadInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    //CWK2-0136SI3 修正開始
    /**
     * <p>[概 要] 監視区域外の全ビルを削除ビルとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード対象ビル情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected void getExceptAreaDelBill(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo)
            throws BusinessComponentException {

        // 監視区域外ビルを検索
        ArrayList exceptAreaDelBillList;
        ISelectDataAccessObject selExceptAreaDelBill;
        int kansiFlg = initLoadInfo.getKansiFlg();

        // 個別監視の場合
        if (kansiFlg == KansiFlagConstants.INDIVIDUAL) {

            selExceptAreaDelBill = new SelectExceptTsKoareaBilDAO(null);

            try {
                exceptAreaDelBillList = (ArrayList)selExceptAreaDelBill.select(conn, initLoadInfo);

            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

            // 監視区域外ビルを設定
            initLoadBillInfo.getDelBillList().addAll(exceptAreaDelBillList);

        }

    }

    /**
     * <p>[概 要] 基本監視削除対象ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0046SP 修正により追加</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード対象ビル情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected void getBasicDeleteBill(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo)
        throws BusinessComponentException {

        // 基本監視削除対象ビルリストです。
        ArrayList basicDelBillList = new ArrayList();
        // 基本監視でない場合
        if (initLoadInfo.getKansiFlg() != KansiFlagConstants.BASIC) {
            if (MHH.isDebug()) {
                MHH.debug("基本監視ではないので基本監視削除対象ビルはありません。");
                MHH.debug("個別監視フラグ：" + initLoadInfo.getKansiFlg());
            }
            return;
        }
        // 全初期ロードでない場合
        if (initLoadInfo.getInitLoadKbnCd() != InitLoadKbnCdConstants.ALL) {
            if (MHH.isDebug()) {
                MHH.debug("全初期ロードではないので基本監視削除対象ビルはありません。");
                MHH.debug("初期ロード区分CD：" + initLoadInfo.getInitLoadKbnCd());
            }
            return;
        }
        // 全国端末でない場合
        if (!initLoadInfo.getAllLoadFlg()) {
            if (MHH.isDebug()) {
                MHH.debug("全国端末ではないので基本監視削除対象ビルはありません。");
                MHH.debug("全国端末フラグ：" + initLoadInfo.getAllLoadFlg());
            }
            return;
        }
        try {
            if (MHH.isDebug()) {
                MHH.debug("災対・情報表示・お客様監視端末基本監視削除対象ビル取得を実行します。");
            }
            ISelectDataAccessObject dao = new SelectBasicDeleteBillMesrInfoDAO(null);
            basicDelBillList = (ArrayList)dao.select(conn, initLoadInfo);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        // 削除ビルリストに基本監視削除対象ビルIDを追加します。
        for (int i = 0; i < basicDelBillList.size(); i++) {
            Object basicDelBillId = basicDelBillList.get(i);
            if (!initLoadBillInfo.getDelBillList().contains(basicDelBillId)) {
                initLoadBillInfo.getDelBillList().add(basicDelBillId);
                if (MHH.isDebug()) {
                    MHH.debug("[基本監視削除対象ビルID に追加]" + basicDelBillId);
                }
            }
        }
    }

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
 * $Log: GetInitialLoadingBillMesrInfoBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */