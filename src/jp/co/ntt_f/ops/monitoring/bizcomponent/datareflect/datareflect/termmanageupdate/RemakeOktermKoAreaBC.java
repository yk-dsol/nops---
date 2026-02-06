package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// 故障管理ID:0000634 削除行
//import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
// 故障管理ID:0000634 削除行
//import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
// 故障管理ID:0000634 削除開始
//import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
//import jp.co.ntt_f.ops.base.util.db.WhereClause;
// 故障管理ID:0000634 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.CustTerminalBO;
// 故障管理ID:0000634 削除開始
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertHaisinsakiCustTermDAO;
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertOppositeOkKoareaDAO;
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertSetupMonitorAreaCustTermOkkoNmlDAO;
//import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// 故障管理ID:0000634 削除終了
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] お客様端末の配信情報を更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2009/10/05 故障管理ID:0000634 対応。<br>
 *            2012/03/21 II-V1-5(mantis530,1099) 変更。<br>
 *            2017/06/08 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2009,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 戸谷 孝太郎
 * @author 2009/10/05 阿部 雄太 故障管理ID:0000634 対応
 * @author 2012/03/21 京谷 和浩 II-V1-5(mantis530,1099) 変更
 * @author 2017/06/08 陳 ろ III-V1-5-1 変更
 * @see AbstractTermManageUpdateBC
 */
public final class RemakeOktermKoAreaBC extends AbstractTermManageUpdateBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemakeOktermKoAreaBC.java,v 1.3 2017/06/26 07:41:05 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "お客様端末用配信情報更新機能";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RemakeOktermKoAreaBC.class);

    /**
     * コネクションです。
     */
    private DBConnection conn;
    
    // 故障管理ID:0000634 削除開始
    ///**
    // * ヒント句 (DELETE) です。
    // */
    //private String hintDel = DBUtil.createDelHintComment("RemakeOktermKoAreaBC");
    // 故障管理ID:0000634 削除終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemakeOktermKoAreaBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] お客様端末用配信情報更新処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/08 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始<<<<<<<<");
        }

        conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        AbstractNodeMessage reqMessage = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        CustTerminalBO param = (CustTerminalBO)context.get(CustTerminalBO.SETUP_CUST_TERMINAL);


        // 更新者IDを設定
        param.setRecUpdateId(FunctionConstants.TERM_MANAGE_UPDATE_ID);

        if (MHH.isDebug()) {
            MHH.debug(param.toString());
        }

        try {
            // 東の配信情報を更新
            updatePrimeData(reqMessage, param);
            
            // III-V1-5-1 変更開始
            // 激甚状態で無い場合
            //if (!param.getSvreStatFlg()) {
                //updateSecondData(reqMessage, param);
            //}
            // 西の配信情報を更新
            updateSecondData(reqMessage, param);
            // III-V1-5-1 変更終了

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 東センタの配信情報を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/08 III-V1-5-1 変更。</p>
     * @param reqMessage 要求電文
     * @param param 端末データ
     * @throws SQLException SQL例外
     */
    private void updatePrimeData(AbstractNodeMessage reqMessage, CustTerminalBO param) throws SQLException {

        // 故障管理ID:0000634 変更開始
        // お客様用個別区域を削除
        //DeleteOkKoareaPrimeDataDAO delTsKoarea
        //    = new DeleteOkKoareaPrimeDataDAO(reqMessage.getUserId());
        //delTsKoarea.delete(conn, param);
        //
        //// 警報配信先を削除
        //deleteData(param, "E_HAISINSAKI", true);
        //
        //
        //param.setDbLinkNm("");
        //param.setDbLinkNmInsert("");
        //
        //// お客様用個別区域を登録
        //InsertSetupMonitorAreaCustTermOkkoNmlDAO insKoarea
        //    = new InsertSetupMonitorAreaCustTermOkkoNmlDAO(FUNCTION_NAME, reqMessage.getUserId());
        //insKoarea.insert(conn, param);
        //
        //// 警報配信先を登録
        //InsertHaisinsakiCustTermDAO insHaisinsaki
        //    = new InsertHaisinsakiCustTermDAO(FUNCTION_NAME, reqMessage.getUserId());
        //insHaisinsaki.insert(conn, param);
        param.setDbLinkNm("");
        param.setDbLinkNmInsert("");

        // お客様用個別区域を削除（３－１）
        IDeleteDataAccessObject delTsKoarea
            = new DeleteOkKoareaDataDAO(reqMessage.getUserId());
        delTsKoarea.delete(conn, param);

        // 警報配信先を削除（３－３（１－４と共通））
        // II-V1-5(mantis530,1099) 変更開始
        //IDeleteDataAccessObject delHaisinsaki
        //    = new DeleteDataRefHaisinsakiDAO(reqMessage.getUserId());
        IDeleteDataAccessObject delHaisinsaki
            = new DeleteDataRefHaisinsakiCustTermDAO(reqMessage.getUserId());
        // II-V1-5(mantis530,1099) 変更終了

        delHaisinsaki.delete(conn, param);

        // お客様用個別区域を登録（３－２）
        IInsertDataAccessObject insKoarea
            = new InsertDataRefSetupMonitorAreaCustTermOkkoNmlDAO(FUNCTION_NAME, reqMessage.getUserId());
        insKoarea.insert(conn, param);

        // 警報配信先を登録（３－４）
        IInsertDataAccessObject insHaisinsaki
            = new InsertDataRefHaisinsakiCustTermDAO(FUNCTION_NAME, reqMessage.getUserId());
        insHaisinsaki.insert(conn, param);
        // 故障管理ID:0000634 変更終了
    }

    /**
     * <p>[概 要] 西センタの配信情報を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/08 III-V1-5-1 変更。</p>
     * @param reqMessage 要求電文
     * @param param 端末データ
     * @throws SQLException SQL例外
     */
    private void updateSecondData(AbstractNodeMessage reqMessage, CustTerminalBO param) throws SQLException {

        // 故障管理ID:0000634 変更開始
        //dblinkFlg = new Boolean(true);
        //
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //String dbLinkNm = dscProxy.getEastAndWestDbLinkName();
        //
        //// お客様用個別区域を削除
        //deleteData(param, "E_OK_KOAREA@" + dbLinkNm, false);
        //
        //// 警報配信先を削除
        //deleteData(param, "E_HAISINSAKI@" + dbLinkNm, true);
        //
        //
        //param.setDbLinkNm("");
        //param.setDbLinkNmInsert("@" + dbLinkNm);
        //
        //// お客様用個別区域を登録
        //InsertOppositeOkKoareaDAO insKoareaCopy
        //    = new InsertOppositeOkKoareaDAO(FUNCTION_NAME, reqMessage.getUserId());
        //insKoareaCopy.insert(conn, param);
        //
        //// 警報配信先を登録
        //InsertHaisinsakiCustTermDAO insHaisinsaki
        //    = new InsertHaisinsakiCustTermDAO(FUNCTION_NAME, reqMessage.getUserId());
        //insHaisinsaki.insert(conn, param);
        dblinkFlg = new Boolean(true);

        // III-V1-5-1 修正開始
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //String dbLinkNm = dscProxy.getEastAndWestDbLinkName();
        String dbLinkNm = conn.getDbLinkName();
        // III-V1-5-1 修正終了

        param.setDbLinkNm("@" + dbLinkNm);
        param.setDbLinkNmInsert("@" + dbLinkNm);

        // お客様用個別区域を削除（３－５（３－１と共有））
        IDeleteDataAccessObject delTsKoarea
            = new DeleteOkKoareaDataDAO(reqMessage.getUserId());
        delTsKoarea.delete(conn, param);

        // II-V1-5(mantis530,1099) 変更開始
        // 警報配信先を削除（３－７（１－４と共有））
        //IDeleteDataAccessObject delHaisinsaki
        //    = new DeleteDataRefHaisinsakiDAO(reqMessage.getUserId());
        //delHaisinsaki.delete(conn, param);

        // 警報配信先を削除（お客様端末）
        IDeleteDataAccessObject delHaisinsaki
            = new DeleteDataRefHaisinsakiCustTermDAO(reqMessage.getUserId());
        delHaisinsaki.delete(conn, param);
        // II-V1-5(mantis530,1099) 変更終了

        // お客様用個別区域を登録（３－６）
        IInsertDataAccessObject insKoareaCopy
            = new InsertDataRefOppositeOkKoareaDAO(FUNCTION_NAME, reqMessage.getUserId());
        insKoareaCopy.insert(conn, param);

        // 警報配信先を登録（３－８（３－４と共有））
        IInsertDataAccessObject insHaisinsaki
        = new InsertDataRefHaisinsakiCustTermDAO(FUNCTION_NAME, reqMessage.getUserId());
        insHaisinsaki.insert(conn, param);
        // 故障管理ID:0000634 変更終了
    }

    /**
     * <p>[概 要] 指定されたテーブルのデータを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/10/5 故障管理ID:0000634 削除</p>
     * @param param 端末データ
     * @param tableNm テーブル名称
     * @param mode 処理モード
     * @throws SQLException SQL例外
     */
    //private void deleteData(CustTerminalBO param, String tableNm, boolean mode) throws SQLException {
    //
    //    HintClause hint = new HintClause();
    //    hint.setComment(hintDel);
    //
    //    WhereClause where = new WhereClause();
    //    where.stringColumn("A_TERM_ID").equal(param.getTermId());
    //
    //    if (mode) {
    //        where.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.CUSTOMER_USER);
    //    }
    //
    //    SimpleSQLExecuter.delete(conn, tableNm, where, hint);
    //}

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
 * $Log: RemakeOktermKoAreaBC.java,v $
 * Revision 1.3  2017/06/26 07:41:05  t.tagashira
 * DBLink対応の戻し修正
 *
 */