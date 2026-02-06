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
// 故障管理ID:0000634 削除開始
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// 故障管理ID:0000634 削除開始
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertOppositeTsKaareaDAO;
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertSetupAlarmConfirmMesrInfoCustTermBilNmlDAO;
// 故障管理ID:0000634 削除終了
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.MesrTerminalBO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対象設定用個別確認区域のデータを更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2009/10/5 故障管理ID:0000634 対応。<br>
 *            2017/06/08 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 戸谷 孝太郎
 * @author 2009/10/5 阿部 雄太 故障管理ID:0000634 対応
 * @author 2017/06/08 陳 ろ III-V1-5-1 変更
 * @see AbstractTermManageUpdateBC
 */
public final class RemakeTstermKakuKoAreaBC extends AbstractTermManageUpdateBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemakeTstermKakuKoAreaBC.java,v 1.3 2017/06/26 07:41:05 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対象設定用個別確認区域更新処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RemakeTstermKakuKoAreaBC.class);

    /**
     * コネクションです。
     */
    private DBConnection conn;
    
    // 故障管理ID:0000634 削除開始
    ///**
    // * ヒント句 (DELETE) です。
    // */
    //private String hintDel = DBUtil.createDelHintComment("RemakeTstermKakuKoAreaBC");
    // 故障管理ID:0000634 削除終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemakeTstermKakuKoAreaBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 対象設定用個別確認区域更新処理を実行します。</p>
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

        // III-V1-5-1 修正開始
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //String dbLinkNm = dscProxy.getEastAndWestDbLinkName();
        String dbLinkNm = conn.getDbLinkName();
        // III-V1-5-1 修正終了

        // 更新者IDを設定
        param.setRecUpdateId(FunctionConstants.TERM_MANAGE_UPDATE_ID);

        if (MHH.isDebug()) {
            MHH.debug(param.toString());
        }

        // 故障管理ID:0000634 変更開始
        //try {
        //    param.setDbLinkNm("");
        //    param.setDbLinkNmInsert("");
        //
        //    // 自センタの対象設定用個別区域を削除
        //    DeleteTsKaareaPrimeDataDAO delTsKaarea
        //        = new DeleteTsKaareaPrimeDataDAO(reqMessage.getUserId());
        //    delTsKaarea.delete(conn, param);
        //
        //    // 自センタの対象設定用個別確認区域を登録
        //    InsertSetupAlarmConfirmMesrInfoCustTermBilNmlDAO insKoarea
        //        = new InsertSetupAlarmConfirmMesrInfoCustTermBilNmlDAO(FUNCTION_NAME, reqMessage.getUserId());
        //    insKoarea.insert(conn, param);
        //
        //
        //    // 激甚状態で無い場合
        //    if (!param.getSvreStatFlg()) {
        //        dblinkFlg = new Boolean(true);
        //
        //        param.setDbLinkNm("");
        //        param.setDbLinkNmInsert("@" + dbLinkNm);
        //
        //        // 対向センタの対象設定用個別確認区域を削除
        //        deleteEntity(param, "E_TS_KAAREA" + "@" + dbLinkNm);
        //
        //        // 対向センタの対象設定用個別確認区域を登録
        //        InsertOppositeTsKaareaDAO insDao
        //            = new InsertOppositeTsKaareaDAO(FUNCTION_NAME, reqMessage.getUserId());
        //        insDao.insert(conn, param);
        //    }
        //
        //} catch (SQLException e) {
        //    throw new BusinessComponentException(e.getMessage(), e);
        //}
        try {

            param.setDbLinkNm("");
            param.setDbLinkNmInsert("");

            // 東の対象設定用個別確認区域を削除（２－１）
            IDeleteDataAccessObject delTsKaarea
                = new DeleteTsKaareaDataDAO(reqMessage.getUserId());
            delTsKaarea.delete(conn, param);

            // 東の対象設定用個別確認区域を登録（２－２）
            IInsertDataAccessObject insKoarea
                = new InsertDataRefSetupAlarmConfirmMesrInfoCustTermBilNmlDAO(FUNCTION_NAME, reqMessage.getUserId());
            insKoarea.insert(conn, param);

            // III-V1-5-1 変更開始
            //// 激甚状態で無い場合
            //if (!param.getSvreStatFlg()) {
                //dblinkFlg = new Boolean(true);

                //param.setDbLinkNm("@" + dbLinkNm);
                //param.setDbLinkNmInsert("@" + dbLinkNm);

                //// 対向センタの対象設定用個別確認区域を削除（２－３（２－１と共通））
                //IDeleteDataAccessObject delDao
                //= new DeleteTsKaareaDataDAO(reqMessage.getUserId());
                //delDao.delete(conn, param);

                //// 対向センタの対象設定用個別確認区域を登録（２－４）
                //IInsertDataAccessObject insDao
                    //= new InsertDataRefOppositeTsKaareaDAO(FUNCTION_NAME, reqMessage.getUserId());
                //insDao.insert(conn, param);
            //}
            // 西の対象設定用個別確認区域を削除（２－３（２－１と共通））
            dblinkFlg = new Boolean(true);

            param.setDbLinkNm("@" + dbLinkNm);
            param.setDbLinkNmInsert("@" + dbLinkNm);

            // 西の対象設定用個別確認区域を削除（２－３（２－１と共通））
            IDeleteDataAccessObject delDao
                    = new DeleteTsKaareaDataDAO(reqMessage.getUserId());
                delDao.delete(conn, param);

            // 西の対象設定用個別確認区域を登録（２－４）
            IInsertDataAccessObject insDao
                    = new InsertDataRefOppositeTsKaareaDAO(FUNCTION_NAME, reqMessage.getUserId());
                insDao.insert(conn, param);
            // III-V1-5-1 削除行
            //}

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        // 故障管理ID:0000634 変更終了

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 指定されたテーブルのデータを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/10/5 故障管理ID:0000634 削除</p>
     * @param param 端末データ
     * @param tableNm テーブル名称
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    //private void deleteEntity(MesrTerminalBO param, String tableNm) throws BusinessComponentException {
    //
    //    HintClause hint = new HintClause();
    //    hint.setComment(hintDel);
    //
    //    WhereClause where = new WhereClause();
    //    where.stringColumn("A_TERM_ID").equal(param.getTermId());
    //    where.intColumn("A_USERKBN_CD").equal(param.getUserKbnCd());
    //
    //    try {
    //        SimpleSQLExecuter.delete(conn, tableNm, where, hint);
    //
    //    } catch (SQLException e) {
    //        throw new BusinessComponentException(e.getMessage(), e);
    //    }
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
 * $Log: RemakeTstermKakuKoAreaBC.java,v $
 * Revision 1.3  2017/06/26 07:41:05  t.tagashira
 * DBLink対応の戻し修正
 *
 */