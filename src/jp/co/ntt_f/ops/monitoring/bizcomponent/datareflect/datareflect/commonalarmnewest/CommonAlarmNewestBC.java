package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.commonalarmnewest;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.DataSakbnCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.initloadrequest.BillIdGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0057PT2 追加開始
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.common.KeihoKyoyuFlgUpdateBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.common.KeihoKyoyuFlgUpdateDAO;
// CWK2-0057PT2 追加終了
// CWK2-0048MA 追加開始
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.rgltmsgmkng.WkXferInfoBO;
// CWK2-0048MA 追加終了

/**
 * <p>[概 要] 共有警報最新化機能ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/27 CWK2-0048MA 対応。</p>
 * <p>        2006/08/10 CWK2-0048MA SI時故障対応。</p>
 * <p>        2006/08/28 CWK2-0114PT2 故障対応。</p>
 * <p>        2024/02/22 CWIII-2248 故障対応。</p>
 * <p>Copyright(c) 2006,2023 Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 梅崎 聡
 * @author 2006/06/28 広瀬 直之 CWK2-0057PT2
 * @author 2006/07/27 野崎 啓史 CWK2-0048MA 故障対応
 * @author 2006/08/10 津崎 真一 CWK2-0048MA SI時故障対応
 * @author 2006/08/28 津崎 真一 CWK2-0114PT2 故障対応
 * @author 2024/02/22 鈴木 蒼也 CWIII-2248 故障対応
 */
public class CommonAlarmNewestBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CommonAlarmNewestBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共有警報最新化処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "CommonAlarmNewestBC";

    /**
     * DBコネクションです。
     */
    private DBConnection conn = null;

//  CWK2-0114PT2 追加開始
    /**
     * 通信経路共有削除ビル情報保持用マップです。
     */
    private Map delBilIdMap = new HashMap();
// CWK2-0114PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CommonAlarmNewestBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▲" + FUNCTION_NAME + " 開始▲");
        }

        DataSakuseiBO dsBo = null;
        // CWK2-0048MA 修正開始
        // CenterDivIdGetBO cdiBo = null;
        WkXferInfoBO wkXferInfoBo = null;
        // CWK2-0048MA 修正終了

// CWK2-0114PT2 追加開始
        BillIdGetBO billReq = (BillIdGetBO) context.get(BillIdGetBO.PARAM_KEY);
        // 通信経路共有削除ビル情報
        delBilIdMap = billReq.getDelBillId();
// CWK2-0114PT2 追加終了

        try {
            if (conn == null) {
                conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            }

            // データ作成BOを取得します。
            dsBo = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);
            // CWK2-0048MA 削除開始
            // // センタ接続装置ID取得BOを取得します。
            // cdiBo = (CenterDivIdGetBO)context.get(CenterDivIdGetBO.PARAM_KEY);
            // CWK2-0048MA 削除終了

            // ユーザID
            String userId = dsBo.getUserId();
            // データ作成要求管理ID
            long dataSakuseiId = dsBo.getDataSakuseiId();
            // CWK2-0048MA 削除開始
            // // データ作成対象ID
            // String dataSatblId = dsBo.getDataSatblId();
            // // センタ接続装置ID(WORK)
            // String centerDivId = cdiBo.getCenterDivId();
            // CWK2-0048MA 削除終了

            List list = selectDataReflectUpdateEvent(dataSakuseiId);

            for (int i = 0; i < list.size(); i++) {

                Object[] obj = (Object[])list.get(i);
                String billId = "";
                String xferId = "";
                String sotiId = "";

                // ビルID
                if (obj[0] != null) {
                    billId = obj[0].toString();
                }
                // 情報転送装置ID
                if (obj[1] != null) {
                    xferId = obj[1].toString();
                }
                // 監視装置ID
                if (obj[2] != null) {
                    sotiId = obj[2].toString();
                }

                // CWK2-0057PT2 修正開始

                //// SIRU収容情報の削除
                //List lst = delSIRUReceptInfo(userId, billId, xferId, sotiId);
                //
                //// 取得したビルIDを初期ロード対象ビル情報に登録します
                //BillIdGetBO billReq = (BillIdGetBO)context.get(BillIdGetBO.PARAM_KEY);
                //Map initLdbilIdMap = billReq.getInitLdbillId();
                //for (int k = 0; lst.size() > k; k++) {
                //    String initLoadBillId = (String)lst.get(k);
                //    initLdbilIdMap.put(initLoadBillId, initLoadBillId);
                //}
                //billReq.setInitLdbillId(initLdbilIdMap);
                //context.put(BillIdGetBO.PARAM_KEY, billReq);

                // SIRU収容情報の削除
                delSIRUReceptInfo(userId, billId, xferId, sotiId);

                // CWK2-0057PT2 修正終了
            }

            // CWK2-0048MA 修正開始
            // int count = selectCountDataReflectUpdateEvent(dataSakuseiId);
            List wkXferInfoList = ((WkXferInfoBO)context.get(WkXferInfoBO.PARAM_KEY)).getWkXferInfoList();

// CWK2-0048MA 追加開始
            if (wkXferInfoList == null) {
                return;
            }
// CWK2-0048MA 追加終了

            for (int i = 0; i < wkXferInfoList.size(); i++) {

                String[] wkXferInfo = (String[])wkXferInfoList.get(i);
                String centerDivId = wkXferInfo[0];
                String dataSatblId = wkXferInfo[1];
                int count = selectCountDataReflectUpdateEvent(dataSakuseiId, dataSatblId);
            // CWK2-0048MA 修正終了

            if (count > 0) {

                // 通信異常共有警報の削除処理
                delCommTrbl(userId, centerDivId, dataSatblId);

                // CWK2-0057PT2 修正開始

                //// B系共有警報の削除処理
                //List lst = delBkUp(userId, dataSatblId);
                //
                //// 取得したビルIDを初期ロード対象ビル情報に登録します
                //BillIdGetBO billReq = (BillIdGetBO)context.get(BillIdGetBO.PARAM_KEY);
                //Map initLdbilIdMap = billReq.getInitLdbillId();
                //for (int k = 0; lst.size() > k; k++) {
                //    String initLoadBillId = (String)lst.get(k);
                //    initLdbilIdMap.put(initLoadBillId, initLoadBillId);
                //}
                //billReq.setInitLdbillId(initLdbilIdMap);
                //context.put(BillIdGetBO.PARAM_KEY, billReq);

                // B系共有警報の削除処理
                delBkUp(userId, dataSatblId);

                // CWK2-0057PT2 修正終了
            }

            // CWK2-0048MA 追加開始
            }
            // CWK2-0048MA 追加終了

// CWK2-0114PT2 追加開始
            // 通信経路共有削除ビル情報
            billReq.setDelBillId(delBilIdMap);
// CWK2-0114PT2 追加終了

        } catch (SQLException e) {

            throw new BusinessComponentException(e.getMessage(), e);

        } finally {

            if (MHH.isDebug()) {
                // CWK2-0057PT2 修正開始
                //MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
                MHH.debug("▼" + FUNCTION_NAME + " 終了▼");
                // CWK2-0057PT2 修正終了
            }
        }
    }

    // CWK2-0057PT2 追加開始
    /**
     * <p>[概 要] 共有フラグを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kanRow KeihoKanrenBO オブジェクト
     * @param userId ユーザID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void keihoKyoyuFlgUpdateMain(KeihoKanrenBO kanRow, String userId) throws SQLException {

        // 発生中警報ビルID(＆発生中関連警報の有無)の検索
        KeihoKanrenExistDAO dao = new KeihoKanrenExistDAO(userId);
        ArrayList list = (ArrayList) dao.select(conn, kanRow);
        if (list.size() > 0) {

            KeihoKanrenBO row = (KeihoKanrenBO) list.get(0);
            if (row.getKeihoId() == NullValueConstants.LONG_NULL) {

                // 共有フラグの更新(⇒一般)
                KeihoKyoyuFlgUpdateBO updBo = new KeihoKyoyuFlgUpdateBO();
                KeihoKyoyuFlgUpdateDAO updDao = new KeihoKyoyuFlgUpdateDAO(userId);

                updBo.setKeihoId(kanRow.getKeihoId());
                updBo.setKyoyuFlg(KyoyuFlgConstants.NONE);
                updDao.update(conn, updBo, true);

                // 初期ロード対象ビル情報に登録
                addInitLoadBillList(row.getBillId());
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("想定外！発生中警報がある為ゼロレコードになることはない！");
            }
        }
    }

    /**
     * <p>[概 要] 初期ロード対象ビル情報に登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルID
     */
    private void addInitLoadBillList(String billId) {
        ArrayList list = new ArrayList();
        KeihoKanrenBO bo = new KeihoKanrenBO();
        bo.setBillId(billId);
        list.add(bo);
        addInitLoadBillList(list);
    }

    /**
     * <p>[概 要] 初期ロード対象ビル情報に登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billList KeihoKanrenBO オブジェクトを格納した List オブジェクト
     */
    private void addInitLoadBillList(List billList) {

        if (billList.size() == 0) {
            return;
        }

        BusinessComponentContext context = this.getBusinessComponentContext();

        BillIdGetBO bo = (BillIdGetBO) context.get(BillIdGetBO.PARAM_KEY);
        Map billMap = bo.getInitLdbillId();

        for (int i = 0; billList.size() > i; i++) {
            KeihoKanrenBO row = (KeihoKanrenBO) billList.get(i);
            billMap.put(row.getBillId(), row.getBillId());
        }
        // 明示的に返還
        bo.setInitLdbillId(billMap);
        context.put(BillIdGetBO.PARAM_KEY, bo);

    }
    // CWK2-0057PT2 追加終了

// CWK2-0114PT2 追加開始
    /**
     * <p>[概 要] 通信経路共有削除対象ビル情報登録を処理します。</p>
     * <p>[詳 細] ビルIDをデータ反映更新イベントデータに登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId ビルID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void addDelTargetBillInfo(String bilId) throws SQLException {

        // 初期ロード対象ビル情報
        delBilIdMap.put(bilId, bilId);
    }
// CWK2-0114PT2 追加終了

    /**
     * <p>[概 要] SIRU収容情報削除を処理します。</p>
     * <p>[詳 細] 削除対象SIRU収容情報のSIRUの発生中関連警報のビルIDを</p>
     * <p>        検索し、発生中関連警報を削除します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param billId ビルID
     * @param xferId 情報転送装置ID
     * @param sotiId 監視装置ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    // CWK2-0057PT2 修正開始
    //private List delSIRUReceptInfo(String userId, String billId, String xferId, String sotiId) throws SQLException {
    //
    //    DataReflectUpdateEventBO bo = new DataReflectUpdateEventBO();
    //    // ビルID
    //    bo.setBillId(billId);
    //    // 情報転送装置ID
    //    bo.setXferId(xferId);
    //    // 監視装置ID
    //    bo.setSotiId(sotiId);
    //
    //    List lst = (List)new InitLoadBillSelect1DAO(userId).select(conn, bo);
    //
    //    // 初期ロード対象ビル情報に登録する
    //    // 呼び出し元で登録する
    //
    //    // 取得した収容ビルに存在するB系警報の共有警報を削除する
    //    if (!lst.isEmpty()) {
    //        int count = 0;
    //        for (int i = 0; lst.size() > i; i++) {
    //            String delBillId = null;
    //            delBillId = (String)lst.get(i);
    //            int delCnt = deleteUdgenRelatedAlarm2(delBillId, bo.getSotiId());
    //            count = count + delCnt;
    //        }
    //        MHH.debug("SIRU収容削除件数：" + count);
    //    }
    //
    //    return lst;
    //}
    private void delSIRUReceptInfo(String userId, String billId, String xferId, String sotiId) throws SQLException {

        DataReflectUpdateEventBO bo = new DataReflectUpdateEventBO();
        // ビルID
        bo.setBillId(billId);
        // 情報転送装置ID
        bo.setXferId(xferId);
        // 監視装置ID
        bo.setSotiId(sotiId);

        List diffBill = (List) new InitLoadBillSelect1DAO(userId).select(conn, bo);

        int count = 0;
        for (int i = 0; diffBill.size() > i; i++) {

            KeihoKanrenBO row = (KeihoKanrenBO) diffBill.get(i);

            // 取得した収容ビルに存在するB系警報の共有警報を削除
            count += deleteUdgenRelatedAlarm2(row.getBillId(), bo.getSotiId());

            // 共有フラグを更新
            keihoKyoyuFlgUpdateMain(row, userId);

        }
        // 初期ロード対象ビルに登録
        addInitLoadBillList(diffBill);

        if (MHH.isDebug()) {
            MHH.debug("SIRU収容削除件数：" + count);
        }
    }
    // CWK2-0057PT2 修正終了

    /**
     * <p>[概 要] 通信異常共有警報削除を処理します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param centerDivId センタ接続装置ID(WORK)
     * @param dataSatblId データ作成対象ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    // CWK2-0057PT2 修正開始
    //private void delCommTrbl(String userId, String centerDivId, String dataSatblId) throws SQLException {
    //
    //    CommtrblMURESelectDAO selMureDao = null;
    //    CommtrblRESelectDAO   selReDao   = null;
    //    CommtrblUnitSelectDAO selUnitDao = null;
    //
    //    DataReflectUpdateEventBO bo = new DataReflectUpdateEventBO();
    //    // センタ接続装置ID(WORK)
    //    bo.setCenterDivId(centerDivId);
    //    // データ作成対象ID
    //    bo.setDataSatblId(dataSatblId);
    //
    //    selMureDao = new CommtrblMURESelectDAO(userId);
    //    List lst1 = (List)selMureDao.select(conn, bo);
    //
    //    if (!lst1.isEmpty()) {
    //        int count1 = 0;
    //        // 共有警報を削除
    //        for (int i = 0; lst1.size() > i; i++) {
    //            String billId = null;
    //            billId = (String)lst1.get(i);
    //            int delCnt = deleteUdgenRelatedAlarm1(billId, centerDivId);
    //            count1 = count1 + delCnt;
    //        }
    //        MHH.debug("センタ接続装置共有警報削除件数：" + count1);
    //    }
    //
    //    selReDao = new CommtrblRESelectDAO(userId);
    //    List lst2 = (List)selReDao.select(conn, bo);
    //
    //    if (!lst2.isEmpty()) {
    //        int count2 = 0;
    //        // 共有警報を削除
    //        for (int i = 0; lst2.size() > i; i++) {
    //            String billId = null;
    //            billId = (String)lst2.get(i);
    //            int delCnt = deleteUdgenRelatedAlarm1(billId, dataSatblId);
    //            count2 = count2 + delCnt;
    //        }
    //        MHH.debug("情報転送装置共有警報削除件数：" + count2);
    //    }
    //
    //    List list3 = selectXferunit(bo.getDataSatblId());
    //
    //    for (int i = 0; i < list3.size(); i++) {
    //
    //        Object[] obj = (Object[])list3.get(i);
    //
    //        bo = new DataReflectUpdateEventBO();
    //        // ビルID
    //        bo.setBillId(obj[0].toString());
    //        // 情報転送装置ユニットID
    //        bo.setXferunitId(obj[1].toString());
    //
    //        selUnitDao = new CommtrblUnitSelectDAO(userId);
    //        List lst4 = (List)selUnitDao.select(conn, bo);
    //
    //        if (!lst4.isEmpty()) {
    //            int count3 = 0;
    //            // 共有警報を削除
    //            for (int j = 0; lst4.size() > j; j++) {
    //                String delBillId = null;
    //                delBillId = (String)lst4.get(j);
    //                int delCnt = deleteUdgenRelatedAlarm1(delBillId, bo.getXferunitId());
    //                count3 = count3 + delCnt;
    //            }
    //            MHH.debug("情報転送装置ユニット共有警報削除件数：" + count3);
    //        }
    //    }
    //}
    private void delCommTrbl(String userId, String centerDivId, String dataSatblId) throws SQLException {

        CommtrblMURESelectDAO selMureDao = null;
        CommtrblRESelectDAO   selReDao   = null;
        CommtrblUnitSelectDAO selUnitDao = null;
        List diffList = null;
        int count = 0;

        DataReflectUpdateEventBO bo = new DataReflectUpdateEventBO();
        // センタ接続装置ID(WORK)
        bo.setCenterDivId(centerDivId);
        // データ作成対象ID
        bo.setDataSatblId(dataSatblId);

        selMureDao = new CommtrblMURESelectDAO(userId);
        diffList = (List)selMureDao.select(conn, bo);

        count = 0;
        for (int i = 0; diffList.size() > i; i++) {

            KeihoKanrenBO row = (KeihoKanrenBO) diffList.get(i);

            // 共有警報を削除
            count += deleteUdgenRelatedAlarm1(row.getBillId(), centerDivId);

            // 共有フラグを更新
            keihoKyoyuFlgUpdateMain(row, userId);

// CWK2-0114PT2 追加開始
            // 通信経路共有削除ビル情報登録(発生中関連警報・ビルID)
            addDelTargetBillInfo(row.getBillId());
// CWK2-0114PT2 追加終了
        }
        if (MHH.isDebug()) {
            MHH.debug("センタ接続装置共有警報削除件数：" + count);
        }

        selReDao = new CommtrblRESelectDAO(userId);
        diffList = (List)selReDao.select(conn, bo);

        count = 0;
        for (int i = 0; diffList.size() > i; i++) {

            KeihoKanrenBO row = (KeihoKanrenBO) diffList.get(i);

            // 共有警報を削除
            count += deleteUdgenRelatedAlarm1(row.getBillId(), dataSatblId);

            // 共有フラグを更新
            keihoKyoyuFlgUpdateMain(row, userId);

// CWK2-0114PT2 追加開始
            // 通信経路共有削除ビル情報登録(発生中関連警報・ビルID)
            addDelTargetBillInfo(row.getBillId());
// CWK2-0114PT2 追加終了
        }
        if (MHH.isDebug()) {
            MHH.debug("情報転送装置共有警報削除件数：" + count);
        }

        List unitList = selectXferunit(bo.getDataSatblId());
        for (int i = 0; i < unitList.size(); i++) {

            Object[] obj = (Object[])unitList.get(i);

            bo = new DataReflectUpdateEventBO();
            // ビルID
            bo.setBillId(obj[0].toString());
            // 情報転送装置ユニットID
            bo.setXferunitId(obj[1].toString());

            selUnitDao = new CommtrblUnitSelectDAO(userId);
            diffList = (List) selUnitDao.select(conn, bo);

            count = 0;
            for (int j = 0; diffList.size() > j; j++) {

                // CWIII-2248 修正行
                //KeihoKanrenBO row = (KeihoKanrenBO) diffList.get(i);
                KeihoKanrenBO row = (KeihoKanrenBO) diffList.get(j);

                // 共有警報を削除
                count += deleteUdgenRelatedAlarm1(row.getBillId(), bo.getXferunitId());

                // 共有フラグを更新
                keihoKyoyuFlgUpdateMain(row, userId);

// CWK2-0114PT2 追加開始
                // 通信経路共有削除ビル情報登録(発生中関連警報・ビルID)
                addDelTargetBillInfo(row.getBillId());
// CWK2-0114PT2 追加終了
            }
            if (MHH.isDebug()) {
                MHH.debug("情報転送装置ユニット共有警報削除件数：" + count);
            }
        }
    }
    // CWK2-0057PT2 修正終了

    /**
     * <p>[概 要] B系共有警報削除を処理します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param dataSatblId データ作成対象ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    // CWK2-0057PT2 修正開始
    //private List delBkUp(String userId, String dataSatblId) throws SQLException {
    //
    //    List lst1 = new ArrayList();
    //    List lst2 = new ArrayList();
    //
    //    DataReflectUpdateEventBO bo = new DataReflectUpdateEventBO();
    //    // データ作成対象ID
    //    bo.setDataSatblId(dataSatblId);
    //
    //    lst1 = (List)new InitLoadBillSelect2DAO(userId).select(conn, bo);
    //
    //    // B系警報の対象となるSIRUより対象ビルIDを検索する
    //    for (int i = 0; lst1.size() > i; i++) {
    //
    //        Map resultMap = (Map)lst1.get(i);
    //        // ビルID
    //        bo.setBillId(resultMap.get("billId").toString());
    //        // 簡易RE
    //        bo.setKannireId(resultMap.get("kannireId").toString());
    //
    //        lst2 = (List)new InitLoadBillSelect3DAO(userId).select(conn, bo);
    //
    //        // 初期ロード対象ビル情報に登録する
    //        // 呼び出し元で登録する
    //
    //        if (!lst2.isEmpty()) {
    //            int count = 0;
    //            // 取得した収容ビルに存在するB系警報の共有警報を削除する
    //            for (int j = 0; lst2.size() > j; j++) {
    //                String billId = null;
    //                billId = (String)lst2.get(j);
    //                int delCnt = deleteUdgenRelatedAlarm2(billId, bo.getKannireId());
    //                count = count + delCnt;
    //            }
    //            MHH.debug("B系共有警報削除件数：" + count);
    //        }
    //    }
    //
    //    return lst2;
    //}
    private void delBkUp(String userId, String dataSatblId) throws SQLException {

        List siruList = new ArrayList();
        List diffList = new ArrayList();

        DataReflectUpdateEventBO bo = new DataReflectUpdateEventBO();
        // データ作成対象ID
        bo.setDataSatblId(dataSatblId);

        // B系警報の対象となるSIRUより対象ビルIDを検索(抽出件数 = 0 or 1)
        siruList = (List) new InitLoadBillSelect2DAO(userId).select(conn, bo);
        for (int i = 0; siruList.size() > i; i++) {

            Map resultMap = (Map)siruList.get(i);
            // ビルID
            bo.setBillId(resultMap.get("billId").toString());
            // 簡易RE
            bo.setKannireId(resultMap.get("kannireId").toString());

            diffList = (List)new InitLoadBillSelect3DAO(userId).select(conn, bo);

            int count = 0;
            for (int j = 0; diffList.size() > j; j++) {

                KeihoKanrenBO row = (KeihoKanrenBO) diffList.get(j);

                // 取得した収容ビルに存在するB系警報の共有警報を削除
                count += deleteUdgenRelatedAlarm2(row.getBillId(), bo.getKannireId());

                // 共有フラグを更新
                keihoKyoyuFlgUpdateMain(row, userId);

            }
            if (MHH.isDebug()) {
                MHH.debug("B系共有警報削除件数：" + count);
            }

            // 初期ロード対象ビルに登録
            addInitLoadBillList(diffList);
        }
    }
    // CWK2-0057PT2 修正終了

    /**
     * <p>[概 要] データ反映更新イベントを検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiId データ作成要求管理ID
     * @return 検索結果リスト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private List selectDataReflectUpdateEvent(long dataSakuseiId) throws SQLException {

        List resList = new ArrayList();

        int dataSaKbnCd = DataSakbnCdConstants.DEL_BKUPRERECEPT;        // SIRU収容情報の削除

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        SelectClause select = new SelectClause();
        // データ反映区分CD
        select.column("A_DATA_SAKBN_CD");
        // ビルID
        select.column("A_BILL_ID");
        // 情報転送装置ID
        select.column("A_XFER_ID");
        // 監視装置ID
        select.column("A_SOTI_ID");

        WhereClause where = new WhereClause();
        // データ作成要求管理ID
        where.longColumn("A_DATA_SAKUSEI_ID").equal(dataSakuseiId);
        // データ反映区分CD
        where.intColumn("A_DATA_SAKBN_CD").equal(dataSaKbnCd);

        List list = (List)SimpleSQLExecuter.select(conn, "E_DATA_SA_EVENT", select, where, hint);

        if (!list.isEmpty()) {

            for (int i = 0; i < list.size(); i++) {

                Object[] obj = new Object[3];

                int j = 0;
                // ビルID
                obj[j++] = ((HashMap)list.get(i)).get("A_BILL_ID");
                // 情報転送装置ID
                obj[j++] = ((HashMap)list.get(i)).get("A_XFER_ID");
                // 監視装置ID
                obj[j++] = ((HashMap)list.get(i)).get("A_SOTI_ID");

                resList.add(obj);
            }
        }

        return resList;
    }

    /**
     * <p>[概 要] データ反映更新イベントを検索します。</p>
     * <p>[詳 細] データ反映更新イベントの検索件数を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiId データ作成要求管理ID
     * @param dataSatblId データ作成対象ID
     * @return 検索件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    // CWK2-0048MA 修正開始
    // private int selectCountDataReflectUpdateEvent(long dataSakuseiId) throws SQLException {
    private int selectCountDataReflectUpdateEvent(long dataSakuseiId, String dataSatblId) throws SQLException {
    // CWK2-0048MA 修正終了

        int[] dataSaKbnCd = {DataSakbnCdConstants.DEL_MONITOREQUIP,         // 監視装置の削除
                             DataSakbnCdConstants.DEL_INFOTRANSEQUIP,       // 情報転送装置の削除
                             DataSakbnCdConstants.DEL_INFOTRANSEQUIPUNIT};  // 情報転送装置ユニットの削除

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        WhereClause where = new WhereClause();
        // データ作成要求管理ID
        where.longColumn("A_DATA_SAKUSEI_ID").equal(dataSakuseiId);
// CWK2-0048MA 削除開始
        //// CWK2-0048MA 追加開始
        //where.stringColumn("A_DATA_SATBL_ID").equal(dataSatblId);
        //// CWK2-0048MA 追加終了
// CWK2-0048MA 削除終了
        // データ反映区分CD
        where.intColumn("A_DATA_SAKBN_CD").in(dataSaKbnCd);

        int count = SimpleSQLExecuter.selectCount(conn, "E_DATA_SA_EVENT", where, hint);

        return count;
    }

    /**
     * <p>[概 要] 情報転送装置ユニットを検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSatblId データ作成対象ID
     * @return 検索結果リスト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private List selectXferunit(String dataSatblId) throws SQLException {

        List resList = new ArrayList();

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        SelectClause select = new SelectClause();
        // ビルID
        select.column("A_BILL_ID");
        // 情報転送装置ユニットID
        select.column("A_XFERUNIT_ID");

        WhereClause where = new WhereClause();
        // データ作成要求管理ID
        where.stringColumn("A_XFER_ID").equal(dataSatblId);
        // 現用フラグ
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

        List list = (List)SimpleSQLExecuter.select(conn, "E_XFERUNIT", select, where, hint);

        if (!list.isEmpty()) {

            for (int i = 0; i < list.size(); i++) {

                Object[] obj = new Object[2];

                int j = 0;
                // ビルID
                obj[j++] = ((HashMap)list.get(i)).get("A_BILL_ID");
                // 情報転送装置ユニットID
                obj[j++] = ((HashMap)list.get(i)).get("A_XFERUNIT_ID");

                resList.add(obj);
            }
        }

        return resList;
    }

    /**
     * <p>[概 要] 発生中関連警報を削除します。</p>
     * <p>[詳 細] M系・簡易RE識別フラグ＝M系を削除します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルID
     * @param sotiId 監視装置ID
     * @return 削除件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int deleteUdgenRelatedAlarm1(String billId, String sotiId) throws SQLException {

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createDelHintComment(PG_NAME));

        WhereClause where = new WhereClause();
        // ビルID
        where.stringColumn("A_BILL_ID").equal(billId);
        // 監視装置ID
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        // M系・簡易RE識別フラグ
        where.intColumn("A_MB_FLG").equal(MbFlgConstants.M);

        int count = SimpleSQLExecuter.delete(conn, "E_KEIHO_KANREN", where, hint);

        return count;
    }

    /**
     * <p>[概 要] 発生中関連警報を削除します。</p>
     * <p>[詳 細] M系・簡易RE識別フラグ＝簡易REを削除します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルID
     * @param sotiId 監視装置ID
     * @return 削除件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int deleteUdgenRelatedAlarm2(String billId, String sotiId) throws SQLException {

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createDelHintComment(PG_NAME));

        WhereClause where = new WhereClause();
        // ビルID
        where.stringColumn("A_BILL_ID").equal(billId);
        // 監視装置ID
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        // M系・簡易RE識別フラグ
        where.intColumn("A_MB_FLG").equal(MbFlgConstants.BKUPRE);

        int count = SimpleSQLExecuter.delete(conn, "E_KEIHO_KANREN", where, hint);

        return count;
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
 * $Log$
 */
