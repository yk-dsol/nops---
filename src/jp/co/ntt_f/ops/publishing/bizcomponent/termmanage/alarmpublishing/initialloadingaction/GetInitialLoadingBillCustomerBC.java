package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] お客様端末の初期ロード対象ビル取得処理コンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2006/02/15 CWK2-0089SI3 対応。
 *            2006/02/27 CWK2-0136SI3 対応。
 *            2006/04/06 CWK2-0046SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/2/15 大藪 有理 CWK2-0089SI3 リソース改善
 * @author 2006/2/27 大藪 有理 CWK2-0136SI3 バグ修正
 * @author 2006/4/6 西田 淳 CWK2-0046SP 性能改善
 * @see AbstractGetInitialLoadingBillBC
 */
public final class GetInitialLoadingBillCustomerBC extends AbstractGetInitialLoadingBillBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetInitialLoadingBillCustomerBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(GetInitialLoadingBillCustomerBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "お客様端末初期ロード対象ビル取得処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public GetInitialLoadingBillCustomerBC(BusinessComponentContext context) {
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
        ISelectDataAccessObject selPreBillPrime;

        selLastBillPrime = new SelectOkKoareaPrimeOpcBilDAO(null);
        selPreBillPrime = new SelectOkKoareaSnapPrimeOpcBilDAO(null);

        try {
            initLoadBillInfo.setLastPrimeBillList((ArrayList)selLastBillPrime.select(conn, initLoadInfo));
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
        ISelectDataAccessObject selPreBillSecond;

        selLastBillSecond = new SelectOkKoareaPrimeOpcBilDAO(null);
        selPreBillSecond = new SelectOkKoareaSnapPrimeOpcBilDAO(null);

        try {
            initLoadBillInfo.setLastSecondBillList((ArrayList)selLastBillSecond.select(conn, initLoadInfo));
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

        ArrayList diffBillList;
        ISelectDataAccessObject selUpdBillPrime = new SelectTasSisengKaiPrimeOpcUpdBilDAO(null);

        try {
            diffBillList = (ArrayList)selUpdBillPrime.select(conn, initLoadInfo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 子ビルを検索
        ArrayList childBillList = new ArrayList();
        ISelectDataAccessObject selBillChild = new SelectPrimeBillTreeChildDAO(null);
        EngStrgbatInfoCollectBO selBillChildParam = new EngStrgbatInfoCollectBO();
        // 参照スキーマ名を設定
        selBillChildParam.setUseSchemaName(initLoadInfo.getUseSchemaName());

        // 更新監視ビルの子ビルを検索
        int diffBillListSize = diffBillList.size();
        //CWK2-0089SI3 修正開始
        //for (int i = 0; i < diffBillListSize; i++) {
        //    selBillChildParam.setBillId((String)diffBillList.get(i));
        //    try {
        //        childBillList.addAll(selBillChild.select(conn, selBillChildParam));

        //    } catch (SQLException e) {
        //        throw new BusinessComponentException(e.getMessage(), e);
        //    }
        //}
        try {

            for (int i = 0; i < diffBillListSize; i++) {

                selBillChildParam.setBillId((String)diffBillList.get(i));
                childBillList.addAll(selBillChild.select(conn, selBillChildParam));
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        //CWK2-0089SI3 修正終了

        ArrayList updBillList = new ArrayList();
        updBillList.addAll(diffBillList);

        // 監視している子ビルを抽出
        int childBillListSize = childBillList.size();
        for (int i = 0; i < childBillListSize; i++) {
            if (initLoadBillInfo.getLastPrimeBillList().contains(childBillList.get(i))
                    && !updBillList.contains(childBillList.get(i))) {
                updBillList.add(childBillList.get(i));
            }
        }

        initLoadBillInfo.setUpdPrimeBillList(updBillList);
    }

    /**
     * <p>[概 要] 他OPCの更新監視ビルを取得します。</p>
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

        ArrayList diffBillList;
        ISelectDataAccessObject selUpdBillSecond = new SelectTasSisengKaiPrimeOpcUpdBilDAO(null);

        try {
            diffBillList = (ArrayList)selUpdBillSecond.select(conn, initLoadInfo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 子ビルを検索
        ArrayList childBillList = new ArrayList();
        ISelectDataAccessObject selBillChild = new SelectPrimeBillTreeChildDAO(null);
        EngStrgbatInfoCollectBO selBillChildParam = new EngStrgbatInfoCollectBO();
        // 参照スキーマ名を設定
        selBillChildParam.setUseSchemaName(initLoadInfo.getUseSchemaName());

        // 更新監視ビルの子ビルを検索
        int diffBillListSize = diffBillList.size();
        //CWK2-0089SI3 修正開始
        //for (int i = 0; i < diffBillListSize; i++) {
        //    selBillChildParam.setBillId((String)diffBillList.get(i));
        //    try {
        //        childBillList.addAll(selBillChild.select(conn, selBillChildParam));

        //    } catch (SQLException e) {
        //        throw new BusinessComponentException(e.getMessage(), e);
        //    }
        //}
        try {

            for (int i = 0; i < diffBillListSize; i++) {

                selBillChildParam.setBillId((String)diffBillList.get(i));
                childBillList.addAll(selBillChild.select(conn, selBillChildParam));

            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        //CWK2-0089SI3 修正終了

        ArrayList updBillList = new ArrayList();
        updBillList.addAll(diffBillList);

        // 監視している子ビルを抽出
        int childBillListSize = childBillList.size();
        for (int i = 0; i < childBillListSize; i++) {
            if (initLoadBillInfo.getLastSecondBillList().contains(childBillList.get(i))
                    && !updBillList.contains(childBillList.get(i))) {
                    updBillList.add(childBillList.get(i));
            }
        }

        initLoadBillInfo.setUpdSecondBillList(updBillList);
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

        selSmjBillPrime = new SelectOkKoareaPrimeOpcSMJBilDAO(null);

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

        selSmjBillSecond = new SelectOkKoareaPrimeOpcSMJBilDAO(null);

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
            // お客様用個別区域スナップを更新
            IDeleteDataAccessObject delKoareaPrime = new DeleteOkKoareaSnapPrimeOpcDAO(null);
            delKoareaPrime.delete(conn, initLoadInfo);

            IInsertDataAccessObject insKoareaPrime = new InsertOkKoareaSnapPrimeOpcDAO(null);
            insKoareaPrime.insert(conn, initLoadInfo);


            // 更新監視ビルが存在する場合
            if (initLoadBillInfo.getUpdPrimeBillList().size() > 0) {
                // 他社資産エンジン設定解除スナップを更新
                IDeleteDataAccessObject delTasSisPrime = new DeleteTasSisengKaiSnapPrimeOpcDAO(null);
                delTasSisPrime.delete(conn, initLoadInfo);

                IInsertDataAccessObject insTasSisPrime = new InsertTasSisengKaiSnapPrimeOpcDAO(null);
                insTasSisPrime.insert(conn, initLoadInfo);
            }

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
            // お客様用個別区域スナップを更新
            IDeleteDataAccessObject delKoareaSecond = new DeleteOkKoareaSnapPrimeOpcDAO(null);
            delKoareaSecond.delete(conn, initLoadInfo);

            IInsertDataAccessObject insKoareaSecond = new InsertOkKoareaSnapPrimeOpcDAO(null);
            insKoareaSecond.insert(conn, initLoadInfo);


            // 更新監視ビルが存在する場合
            if (initLoadBillInfo.getUpdSecondBillList().size() > 0) {
                // 他社資産エンジン設定解除スナップを更新
                IDeleteDataAccessObject delTasSisSecond = new DeleteTasSisengKaiSnapPrimeOpcDAO(null);
                delTasSisSecond.delete(conn, initLoadInfo);

                IInsertDataAccessObject insTasSisSecond = new InsertTasSisengKaiSnapPrimeOpcDAO(null);
                insTasSisSecond.insert(conn, initLoadInfo);
            }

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
        ISelectDataAccessObject selExceptAreaDelBill = new SelectExceptOkKoareaBilDAO(null);

        try {
            exceptAreaDelBillList = (ArrayList)selExceptAreaDelBill.select(conn, initLoadInfo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 監視区域外ビルを設定
        initLoadBillInfo.getDelBillList().addAll(exceptAreaDelBillList);

    }
    //CWK2-0136SI3 修正終了

    /**
     * <p>[概 要] 基本監視削除対象ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] お客様端末が基本監視になることが
     *            無いため処理はありません。</p>
     * <p>[履 歴] CWK2-0046SP 修正により追加</p>
     * @param initLoadInfo 初期ロード情報
     * @param initLoadBillInfo 初期ロード対象ビル情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected void getBasicDeleteBill(InitialLoadingBO initLoadInfo, InitialLoadingBillBO initLoadBillInfo)
        throws BusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("お客様端末の場合は基本監視削除対象ビルはありません。");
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
 * $Log: GetInitialLoadingBillCustomerBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */