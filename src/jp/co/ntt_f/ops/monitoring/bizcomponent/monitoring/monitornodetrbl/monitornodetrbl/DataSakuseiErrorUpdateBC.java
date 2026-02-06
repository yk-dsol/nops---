package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitornodetrbl.monitornodetrbl;

import java.sql.SQLException;
// CWK2-0258SI4 削除開始
//import java.util.HashMap;
//import java.util.Iterator;
//import java.util.List;
//import java.util.Map;
// CWK2-0258SI4 削除終了

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0258SI4 削除行
//import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0258SI4 削除行
//import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成要求管理異常更新処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/17 CWK2-0258SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西田 淳
 * @author 2006/05/17 西田 淳 CWK2-0258SI4 バグ修正
 */
final class DataSakuseiErrorUpdateBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakuseiErrorUpdateBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(DataSakuseiErrorUpdateBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成要求管理異常更新処理";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DataSakuseiErrorUpdateBC(BusinessComponentContext context) {
        super(context);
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

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始");
        }

        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

// CWK2-0258SI4 修正開始
//        // コンテキストから対象通信サーバのリストを取り出します。
//        List mediationList = (List)context.get(TrblNodeInfoBO.NODE_BO_LIST_KEY);
//        if (MHH.isDebug()) {
//            MHH.debug("対象通信サーバリスト = " + mediationList.toString());
//        }
        // 障害ノード情報を取り出します。
        TrblNodeInfoBO bo = (TrblNodeInfoBO)context.get(TrblNodeInfoBO.NODE_BO_KEY);
        if (MHH.isDebug()) {
            MHH.debug("障害ノード情報 = " + bo.toString());
        }
// CWK2-0258SI4 修正終了

        try {
// CWK2-0258SI4 修正開始
//            // ビルＩＤが重複しないようにビル一覧(Map)を作成します。
//            Map bilMap = new HashMap();
//            for (int i = 0; i < mediationList.size(); i++) {
//                // 監視サーバ担当ビル取得処理です。
//                AbstractSelectDAO bilGetDAO = new MonitorServerBuildingGetDAO();
//                TrblNodeInfoBO param = (TrblNodeInfoBO)mediationList.get(i);
//                List billList = (List)bilGetDAO.select(conn, param);
//                for (int j = 0; j < billList.size(); j++) {
//                    MonitorServerBuildingBO bo
//                        = (MonitorServerBuildingBO)billList.get(j);
//                    bilMap.put(bo.getBillId(), bo);
//                }
//            }
//
//            if (MHH.isDebug()) {
//                MHH.debug("ビル一覧" + bilMap.toString());
//            }
//
//            // データ作成要求管理異常更新（ビル）処理です。
//            AbstractUpdateDAO billDAO = new DataSakuseiErrorUpdateBillDAO();
//            // データ作成要求管理異常更新（ＲＥ）処理です。
//            AbstractUpdateDAO reDAO = new DataSakuseiErrorUpdateReDAO();
//            // データ作成要求管理異常更新（ＳＮＭＰ）処理です。
//            AbstractUpdateDAO snmpDAO = new DataSakuseiErrorUpdateSnmpDAO();
//
//            // ビル一覧(Map)の全件に対して更新します。
//            int count = 0;
//            for(Iterator i = bilMap.values().iterator(); i.hasNext();) {
//                IBusinessObject billBO = (IBusinessObject)i.next();
//                count += billDAO.update(conn, billBO, true)
//                    + reDAO.update(conn, billBO, true)
//                    + snmpDAO.update(conn, billBO, true);
//            }
//            if (MHH.isDebug()) {
//                MHH.debug("データ作成要求管理: " + count + "件更新しました。");
//            }
// CWK2-0258SI4 修正終了
            // データ作成要求管理異常更新処理です。
            AbstractUpdateDAO dao = new DataSakuseiErrorUpdateDAO();
            int count = dao.update(conn, bo, true);
            if (MHH.isDebug()) {
                MHH.debug("データ作成要求管理: " + count + "件更新しました。");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + " 終了");
            }
        }
    }

}

/*
 * $Log: DataSakuseiErrorUpdateBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
