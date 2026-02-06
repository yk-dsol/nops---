package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 排他用テーブル作成処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/03 広瀬 直之 初版
 */
final class ExclusBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ExclusBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "ExclusBC";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "排他用テーブル作成処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ExclusBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    ExclusBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 排他テーブル作成処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務処理に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // データ作成要求管理テーブル格納電文の取得
            DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

            // ビル
            if (dataSakuseiBO.getDataSasbtCd() == DataSasbtCdConstants.BILL_EN) {
                doMainBill(conn, context);
            }

            // RE
            if (dataSakuseiBO.getDataSasbtCd() == DataSasbtCdConstants.RE_EN) {
                doMainRe(conn, context);
            }

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] ビル肩たたき時のメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースエラーが発生した場合
     */
    private void doMainBill(DBConnection conn, BusinessComponentContext context) throws SQLException {

        // 排他制御
        lockBillgrpMngBill(conn, context);

        // ビルグループ管理の追加
        insBillgrpMngBill(conn, context);

        // ビルグループ管理の削除
        int cnt = delBillgrpMngBill(conn, context);
        if (cnt > 0) {
            return;
        }

        // ビルグループ管理の更新
        updBillgrpMngBill(conn, context);
    }

    /**
     * <p>[概 要] RE肩たたき時のメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースエラーが発生した場合
     */
    private void doMainRe(DBConnection conn, BusinessComponentContext context) throws SQLException {

        // 排他制御
        lockBillgrpMngRe(conn, context);

        // ビルグループ管理の更新
        updBillgrpMngRe(conn, context);
    }

    /**
     * <p>[概 要] 排他制御用を行います。</p>
     * <p>[詳 細] SQLにより待機が発生場合があります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースエラーが発生した場合
     */
    private void lockBillgrpMngBill(DBConnection conn, BusinessComponentContext context) throws SQLException {

        // データ作成要求管理テーブル格納電文の取得
        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        ExclusBO lockBo = new ExclusBO(dataSakuseiBO);
        ExclusLockBillDAO lockDao = new ExclusLockBillDAO(dataSakuseiBO.getUserId());
        if (lockDao.select(conn, lockBo).size() == 0) {
            MHH.debug("◆ビルグループ管理 ロックしたレコードはゼロ件です。05C14C7F-B2F5-4867-A2F2-9EF4E8BFCD5C");
        }
    }

    /**
     * <p>[概 要] 排他制御用を行います。</p>
     * <p>[詳 細] SQLにより待機が発生場合があります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースエラーが発生した場合
     */
    private void lockBillgrpMngRe(DBConnection conn, BusinessComponentContext context) throws SQLException {

        // データ作成要求管理テーブル格納電文の取得
        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        ExclusBO lockBo = new ExclusBO(dataSakuseiBO);
        ExclusLockReDAO lockDao = new ExclusLockReDAO(dataSakuseiBO.getUserId());
        if (lockDao.select(conn, lockBo).size() == 0) {
            MHH.debug("◆ビルグループ管理 ロックしたレコードはゼロ件です。2FEE1D6E-5DAF-460d-9FCB-C14B21B09A3C");
        }
    }

    /**
     * <p>[概 要] ビルグループ管理の追加を行います。</p>
     * <p>[詳 細] ビルで肩たたきされた場合の処理です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースエラーが発生した場合
     */
    private void insBillgrpMngBill(DBConnection conn, BusinessComponentContext context) throws SQLException {

        // データ作成要求管理テーブル格納電文の取得
        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        ExclusBO chkBo = new ExclusBO(dataSakuseiBO);
        ExclusEsKikibillAddSelectDAO chkDao = new ExclusEsKikibillAddSelectDAO(dataSakuseiBO.getUserId());
        ArrayList billList = (ArrayList) chkDao.select(conn, chkBo);

        if (MHH.isDebug()) {
            if (billList.size() > 1) {
                /*
                 * (1)ビル階層のレコードもワークビルに出力
                 * (2)差分比較時にデータ作成対象IDを条件に含めている
                 * ∴ビル階層の親もしくは子も新規作成されて肩たたきされた場合でも
                 * 差分に含まれることはありえず、ここで複数のビルが取得されることはない。(作成時点)
                 */
                MHH.debug("◆ビルが複数件取得されました。F4DA33E8-8B72-4ada-8967-55EA6FF5535F");
            }
        }

        for (int i = 0; i < billList.size(); i++) {

            // 差分ビル(追加)
            ExclusBO rec = (ExclusBO)billList.get(i);

            // パラメータの作成
            ExclusBO paramBo = new ExclusBO(dataSakuseiBO);
            paramBo.setBillId(rec.getBillId());
            paramBo.setHaitagrpId(rec.getBillId());

            // ビルグループ管理の追加
            ExclusEBillgrpMngInsertDAO insDao = new ExclusEBillgrpMngInsertDAO(dataSakuseiBO.getUserId());
            insDao.insert(conn, paramBo);
        }
    }

    /**
     * <p>[概 要] ビルグループ管理の追加を行います。</p>
     * <p>[詳 細] ビルで肩たたきされた場合の処理です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @return 削除件数
     * @throws SQLException データベースエラーが発生した場合
     */
    private int delBillgrpMngBill(DBConnection conn, BusinessComponentContext context) throws SQLException {

        int cnt = 0;

        // データ作成要求管理テーブル格納電文の取得
        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        ExclusBO chkBo = new ExclusBO(dataSakuseiBO);
        ExclusEKikibillSelectDAO chkDao = new ExclusEKikibillSelectDAO(dataSakuseiBO.getUserId());
        if (chkDao.select(conn, chkBo).size() == 0) {

            // ビルグループ管理の削除
            ExclusEBillgrpMngDeleteDAO delDao = new ExclusEBillgrpMngDeleteDAO(dataSakuseiBO.getUserId());
            cnt = delDao.delete(conn, chkBo);
        }
        return cnt;
    }

    /**
     * <p>[概 要] ビルグループ管理の更新を行います。</p>
     * <p>[詳 細] ビルで肩たたきされた場合の処理です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースエラーが発生した場合
     */
    private void updBillgrpMngBill(DBConnection conn, BusinessComponentContext context) throws SQLException {

        // データ作成要求管理テーブル格納電文の取得
        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        String userId = dataSakuseiBO.getUserId();
        ExclusBO paramBo = new ExclusBO(dataSakuseiBO);

        // ■排他グループID(自ビル)の取得■

        ExclusEBillgrpMngSelectDAO chkDao = new ExclusEBillgrpMngSelectDAO(userId);
        ArrayList haitaGrpList = (ArrayList) chkDao.select(conn, paramBo);

        if (MHH.isDebug()) {
            if (haitaGrpList.size() != 1) {
                // 削除された場合は当処理に入ってこない。ゆえに
                // ビルID：排他グループ管理 = 1：1 なので未取得はありえない。
                MHH.debug("◆ビルグループ管理 未取得です。FB3C7474-90FA-4c17-B199-DAE0E7EBA253");
                MHH.debug("データ作成対象ID(ビルID) = " + dataSakuseiBO.getDataSatblId());
                final String sql =
                    "確認 ⇒ SELECT 1, A_BILL_ID FROM E_BILLGRP_MNG "
                    + "MINUS "
                    + "SELECT 1 AS SBT, A_BILL_ID FROM E_KIKIBILL WHERE A_GENYOU_FLG = 1 "
                    + "UNION "
                    + "SELECT 2 AS SBT, A_BILL_ID FROM E_KIKIBILL WHERE A_GENYOU_FLG = 1 "
                    + "MINUS "
                    + "SELECT 2 AS SBT, A_BILL_ID FROM E_BILLGRP_MNG";
                MHH.debug(sql);
            }
        }

        ExclusBO recOwn = (ExclusBO)haitaGrpList.get(0);
        String haitagrpId = recOwn.getHaitagrpId();

        // ■排他グループID(ビル階層)の取得■
        ExclusEBillTreeSelectDAO treeDao = new ExclusEBillTreeSelectDAO(userId);
        ArrayList haitaGrpTreeList = (ArrayList) treeDao.select(conn, paramBo);

        // ■排他グループIDの更新■

        // パラメータの作成
        ExclusBO updBo = new ExclusBO(dataSakuseiBO);

        for (int i = 0; i < haitaGrpTreeList.size(); i++) {

            ExclusBO recTree = (ExclusBO)haitaGrpTreeList.get(i);
            String haitagrpIdTree = recTree.getHaitagrpId();

            // 排他グループID(自ビル) <> 排他グループ(ビル階層)
            if (!haitagrpId.equals(haitagrpIdTree)) {

                // パラメータの設定
                updBo.setHaitagrpIdAft(haitagrpId);
                updBo.setHaitagrpIdBef(haitagrpIdTree);

                // ビルグループ管理の更新
                ExclusEBillgrpMngUpdateDAO updDao = new ExclusEBillgrpMngUpdateDAO(userId);
                updDao.update(conn, updBo, true);
            }
        }
    }

    /**
     * <p>[概 要] ビルグループ管理の更新を行います。</p>
     * <p>[詳 細] REで肩たたきされた場合の処理です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースエラーが発生した場合
     */
    private void updBillgrpMngRe(DBConnection conn, BusinessComponentContext context) throws SQLException {

        // データ作成要求管理テーブル格納電文の取得
        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        String userId = dataSakuseiBO.getUserId();
        ExclusBO paramBo = new ExclusBO(dataSakuseiBO);

        // ■排他グループID(設備・上位設備)の取得■

        ExclusEachEquipBillIdSelectDAO chkDao = new ExclusEachEquipBillIdSelectDAO(userId);
        ArrayList haitaGrpList = (ArrayList) chkDao.select(conn, paramBo);

        for (int i = 0; i < haitaGrpList.size(); i++) {

            ExclusBO rec = (ExclusBO)haitaGrpList.get(i);

            // 排他グループID(設備) <> 排他グループ(上位設備)
            if (!rec.getHaitagrpIdBef().equals(rec.getHaitagrpIdAft())) {

                // ■排他グループIDの更新■

                // ビルグループ管理の更新
                ExclusEBillgrpMngUpdateDAO updDao = new ExclusEBillgrpMngUpdateDAO(userId);
                updDao.update(conn, rec, true);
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
 * $Log: ExclusBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
