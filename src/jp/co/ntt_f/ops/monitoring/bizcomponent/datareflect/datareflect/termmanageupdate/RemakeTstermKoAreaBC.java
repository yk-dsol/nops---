package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.SQLException;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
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
// 故障管理ID:0000634 追加開始
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
// 故障管理ID:0000634 追加終了
// 故障管理ID:0000634 削除開始
//import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
//import jp.co.ntt_f.ops.base.util.db.WhereClause;
// 故障管理ID:0000634 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// 故障管理ID:0000634 削除開始
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertHaisinsakiMesrTermDAO;
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertOppositeTsKoareaDAO;
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertSetupMonitorAreaMesrInfoCustTermBilEntityDAO;
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO;
// 故障管理ID:0000634 削除終了
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.MesrTerminalBO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;

/**
 * <p>[概 要] 対象設定端末の配信情報を更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2009/10/05 故障管理ID:0000634 対応。<br>
 *            2012/03/21 II-V1-5(mantis530,1099) 変更。<br>
 *            2017/06/08 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 戸谷 孝太郎
 * @author 2009/10/05 阿部 雄太 故障管理ID:0000634 対応
 * @author 2012/03/21 京谷 和浩 II-V1-5(mantis530,1099) 変更
 * @author 2017/06/08 陳 ろ III-V1-5-1 変更
 * @see AbstractTermManageUpdateBC
 */
public final class RemakeTstermKoAreaBC extends AbstractTermManageUpdateBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemakeTstermKoAreaBC.java,v 1.3 2017/06/26 07:41:05 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対象設定端末用配信情報更新処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RemakeTstermKoAreaBC.class);

    /**
     * コネクションです。
     */
    private DBConnection conn;

    // 故障管理ID:0000634 削除開始
    ///**
    // * ヒント句 (DELETE) です。
    // */
    //private String hintDel = DBUtil.createDelHintComment("RemakeTstermKoAreaBC");
    // 故障管理ID:0000634 削除終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemakeTstermKoAreaBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 対象設定端末用配信情報更新処理を実行します。</p>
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
        MesrTerminalBO param = (MesrTerminalBO)context.get(MesrTerminalBO.MESR_TERMINAL);


        // 更新者IDを設定
        param.setRecUpdateId(FunctionConstants.TERM_MANAGE_UPDATE_ID);

        if (MHH.isDebug()) {
            MHH.debug(param.toString());
        }


        try {
            // 東の配信情報を更新
            updatePrimeData(reqMessage, param);

            // III-V1-5-1 変更開始
            //// 激甚状態で無い場合
            //if (!param.getSvreStatFlg()) {
                //// 対向センタの配信情報を更新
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
    private void updatePrimeData(AbstractNodeMessage reqMessage, MesrTerminalBO param) throws SQLException {

        // 故障管理ID:0000634 変更開始
        //// 対象設定用個別区域を削除
        //DeleteTsKoareaPrimeDataDAO delTsKoarea
        //    = new DeleteTsKoareaPrimeDataDAO(reqMessage.getUserId());
        //delTsKoarea.delete(conn, param);
        //
        //// 警報配信先を削除
        //deleteData(param, "E_HAISINSAKI");
        //
        //
        //param.setDbLinkNm("");
        //param.setDbLinkNmInsert("");
        //
        //// 全国監視端末の場合
        //if (param.getAllAreasClientFlg()) {
        //    // 対象設定用個別区域を登録
        //    InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO insKoarea
        //        = new InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO(FUNCTION_NAME, reqMessage.getUserId());
        //    insKoarea.insert(conn, param);
        //
        //// 全国監視端末以外の場合
        //} else {
        //    // 対象設定用個別区域を登録
        //    InsertSetupMonitorAreaMesrInfoCustTermBilEntityDAO insKoarea
        //        = new InsertSetupMonitorAreaMesrInfoCustTermBilEntityDAO(FUNCTION_NAME, reqMessage.getUserId());
        //    insKoarea.insert(conn, param);
        //}
        //
        //// 警報配信先を登録
        //InsertHaisinsakiMesrTermDAO insHaisinsaki
        //    = new InsertHaisinsakiMesrTermDAO(FUNCTION_NAME, reqMessage.getUserId());
        //insHaisinsaki.insert(conn, param);

        param.setDbLinkNm("");
        param.setDbLinkNmInsert("");

        // 故障管理ID:0000634 追加開始
        // 対象設定用個別区域を削除（１－１）
        IDeleteDataAccessObject delTsKoarea
            = new DeleteTsKoareaDataDAO(reqMessage.getUserId());
        delTsKoarea.delete(conn, param);

        // 警報配信先を削除（１－４）
        IDeleteDataAccessObject delHaisinsaki
        = new DeleteDataRefHaisinsakiDAO(reqMessage.getUserId());
        delHaisinsaki.delete(conn, param);

        IInsertDataAccessObject insKoarea = null;
        // II-V1-5(mantis530,1099) 削除開始
        //if (param.getAllAreasClientFlg()) {
        // II-V1-5(mantis530,1099) 削除終了

        // 対象設定用個別区域を登録（１－２）
        insKoarea
            = new InsertDataRefSetupMonitorAreaMesrInfoCustTermBilNmlDAO(
                  FUNCTION_NAME, reqMessage.getUserId());

        // II-V1-5(mantis530,1099) 削除開始
        // 全国監視端末以外の場合
        //} else {
        //    // 対象設定用個別区域を登録（１－３）
        //    insKoarea
        //        = new InsertDataRefSetupMonitorAreaMesrInfoCustTermBilEntityDAO(FUNCTION_NAME, reqMessage.getUserId());
        //}
        // II-V1-5(mantis530,1099) 削除終了

        insKoarea.insert(conn, param);

        // 警報配信先を登録（１－５）
        IInsertDataAccessObject insHaisinsaki
            = new InsertDataRefHaisinsakiMesrTermDAO(FUNCTION_NAME, reqMessage.getUserId());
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
    private void updateSecondData(AbstractNodeMessage reqMessage, MesrTerminalBO param) throws SQLException {

        // 故障管理ID:0000634 変更開始
        //dblinkFlg = new Boolean(true);
        //
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //String dbLinkNm = dscProxy.getEastAndWestDbLinkName();
        //
        //
        //// 対象設定用個別区域を削除
        //deleteData(param, "E_TS_KOAREA" + "@" + dbLinkNm);
        //
        //// 警報配信先を削除
        //deleteData(param, "E_HAISINSAKI" + "@" + dbLinkNm);
        //
        //
        //param.setDbLinkNm("");
        //param.setDbLinkNmInsert("@" + dbLinkNm);
        //
        //// 対象設定用個別区域を登録
        //InsertOppositeTsKoareaDAO insKoareaCopy
        //    = new InsertOppositeTsKoareaDAO(FUNCTION_NAME, reqMessage.getUserId());
        //insKoareaCopy.insert(conn, param);
        //
        //// 警報配信先を登録
        //InsertHaisinsakiMesrTermDAO insHaisinsaki
        //    = new InsertHaisinsakiMesrTermDAO(FUNCTION_NAME, reqMessage.getUserId());
        //insHaisinsaki.insert(conn, param);

        dblinkFlg = new Boolean(true);

        // III-V1-5-1 変更開始
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //String dbLinkNm = dscProxy.getEastAndWestDbLinkName();
        String dbLinkNm = conn.getDbLinkName();
        // III-V1-5-1 変更終了

        param.setDbLinkNm("@" + dbLinkNm);
        param.setDbLinkNmInsert("@" + dbLinkNm);

        // 対象設定用個別区域を削除（１－６（１－１と共通））
        IDeleteDataAccessObject delKoarea
            = new DeleteTsKoareaDataDAO(reqMessage.getUserId());
        delKoarea.delete(conn, param);

        // 警報配信先を削除（１－８（１－４と共通））
        IDeleteDataAccessObject delHaisinsaki
        = new DeleteDataRefHaisinsakiDAO(reqMessage.getUserId());
        delHaisinsaki.delete(conn, param);

        // III-V1-5-1 変更開始
        // 対象設定用個別区域を登録（１－７）
        IInsertDataAccessObject insKoareaCopy
            = new InsertDataRefOppositeTsKoareaDAO(FUNCTION_NAME, reqMessage.getUserId());
        insKoareaCopy.insert(conn, param);

        // 警報配信先を登録（１－９（１－５と共通））
        IInsertDataAccessObject insHaisinsaki
            = new InsertDataRefHaisinsakiMesrTermDAO(FUNCTION_NAME, reqMessage.getUserId());
        insHaisinsaki.insert(conn, param);
        // 故障管理ID:0000634 変更終了
    }

    /**
     * <p>[概 要] 指定されたテーブルのデータを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *  <p>[履 歴] 2009/10/5 故障管理ID:0000634 削除</p>
     * @param param 端末データ
     * @param tableNm テーブル名称
     * @throws SQLException SQL例外
     */
    //private void deleteData(MesrTerminalBO param, String tableNm) throws SQLException {
    //
    //    HintClause hint = new HintClause();
    //    hint.setComment(hintDel);
    //
    //    WhereClause where = new WhereClause();
    //    where.stringColumn("A_TERM_ID").equal(param.getTermId());
    //    where.intColumn("A_USERKBN_CD").equal(param.getUserKbnCd());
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
 * $Log: RemakeTstermKoAreaBC.java,v $
 * Revision 1.3  2017/06/26 07:41:05  t.tagashira
 * DBLink対応の戻し修正
 *
 */