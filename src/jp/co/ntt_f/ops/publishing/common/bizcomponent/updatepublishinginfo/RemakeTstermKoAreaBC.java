package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertHaisinsakiMesrTermDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertOppositeTsKoareaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertSetupMonitorAreaMesrInfoCustTermBilEntityDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO;
//III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertSetupMonitorAreaMesrInfoCustTermBilViewDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.MesrTerminalBO;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupmonitorareamesrinfocustterm.SetupMonitorAreaMesrInfoCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 全国系端末用配信情報を更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/05/02 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.10 $</p>
 * @author 上田 直樹
 * @author 2017/06/26 田頭 翼 III-V1-5-1 変更
 * @see AbstractPublishingBC
 */

public final class RemakeTstermKoAreaBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemakeTstermKoAreaBC.java,v 1.10 2017/06/28 00:38:16 t.tagashira Exp $";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "";

    /**
     * 実行機能名です。
     */
    // III-V1-5-1 修正行
    // private static final String FUNCTION_NAME = "災対系端末用配信情報更新機能";
    private static final String FUNCTION_NAME = "全国系端末用配信情報更新機能";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(RemakeTstermKoAreaBC.class);

    /**
     * コネクションです。
     */
    private DBConnection conn;

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "RemakeTstermKoAreaBC";

    /**
     * SELECTオブジェクトです。
     */
    private SelectClause select = new SelectClause();

    /**
     * INSERTオブジェクトです。
     */
    private InsertClause insert = new InsertClause();

    /**
     * HINTオブジェクトです。
     */
    private HintClause hint = new HintClause();

    /**
     * WHEREオブジェクトです。
     */
    private WhereClause where = new WhereClause();

    /**
     * ヒント句 (DELETE) です。
     */
    private String hintDel = DBUtil.createDelHintComment(PGNAME);

    /**
     * DBLINK名称です。
     */
    private String dbLinkNm = null;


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
     * <p>[概 要] 全国系端末用配信情報を更新します。</p>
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

        // コネクションの取得
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // ビジネスオブジェクトの取得
        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        SetupMonitorAreaMesrInfoCustTermBO bo = (SetupMonitorAreaMesrInfoCustTermBO)req;

        // 共通ＤＡＯ用パラメータ設定
        MesrTerminalBO param = new MesrTerminalBO();
        param.setTermId(bo.getTermId());            // 端末管理ＩＤ
        param.setUserKbnCd(bo.getUserKbnCd());      // ユーザ区分ＣＤ
        param.setOpcSbtCd(bo.getOpcSbtCd());        // 東西ＯＰＣ識別ＣＤ
        param.setSisnkaiSbt(bo.getSisnkaiSbt());    // 資産管理会社識別
        param.setSetteiCd(((SetupMonitorAreaMesrInfoCustTermBO)bo.getBildetail().get(0)).getSetteiCd()); // 設定状況ＣＤ
        param.setRecUpdateId(req.getPersonalUserId());
        param.setDbLinkNmInsert("");

        //III-V1-5-1 修正開始
        //// 通常の場合ＤＢリンク名称を取得
        //if (!bo.isSvreOperation()) {
        //    // DBリンク名称を取得
        //    DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //    dbLinkNm = dscProxy.getEastAndWestDbLinkName();
        dbLinkNm = conn.getDbLinkName();
        //III-V1-5-1 修正終了
        // ＤＢリンク使用フラグを設定
        dblinkFlg = new Boolean(true);
        // 共通ＤＡＯ用パラメータにＤＢリンク名を設定
        param.setDbLinkNm("@" + dbLinkNm);
        //III-V1-5-1 削除行
        //}

        // 対象設定用個別区域を削除する
        deleteEntity(param, "E_TS_KOAREA");
        // 警報配信先を削除
        deleteEntity(param, "E_HAISINSAKI");

        // 登録ＤＡＯインターフェース
        IInsertDataAccessObject insDao;

        // 全国端末の場合
        if (bo.isAllAreasClientFlg()) {

            // III-V1-5-1 修正開始
            //if (!bo.isSvreOperation()) {
            //    // 全国で通常運用時(東西のセンタを参照)
            //    insDao = new InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO(FUNCTION_NAME, req.getPersonalUserId());
            //
            //} else {
            //    // 全国で激甚運用時の場合(VIEWを参照)
            //    insDao = new InsertSetupMonitorAreaMesrInfoCustTermBilViewDAO(FUNCTION_NAME, req.getPersonalUserId());
            //}
            // 全国で通常運用時(東西のセンタを参照)
            insDao = new InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO(FUNCTION_NAME, req.getPersonalUserId());
            // III-V1-5-1 修正終了

        // 片足端末の場合
        } else {
            //全国以外(自センタを参照)
            insDao = new InsertSetupMonitorAreaMesrInfoCustTermBilEntityDAO(FUNCTION_NAME, req.getPersonalUserId());
        }

        // 自センタの対象設定用個別区域に登録する
        try {
            insDao.insert(conn, param);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 警報配信先を登録
        insDao = new InsertHaisinsakiMesrTermDAO(FUNCTION_NAME, req.getPersonalUserId());
        try {
            insDao.insert(conn, param);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // III-V1-5-1 削除開始
        //// 通常運用時のみ対向センタへ登録する
        //if (!bo.isSvreOperation()) {
        // III-V1-5-1 削除終了
        // 登録先ＤＢリンク名称の設定
        param.setDbLinkNmInsert("@" + dbLinkNm);

        // 対象設定用個別区域を削除する
        deleteEntity(param, "E_TS_KOAREA" + "@" + dbLinkNm);
        // 警報配信先を削除
        deleteEntity(param, "E_HAISINSAKI" + "@" + dbLinkNm);

        // 対象設定用個別区域を自センタから、対向センタに登録する
        insDao = new InsertOppositeTsKoareaDAO(FUNCTION_NAME, req.getPersonalUserId());
        try {
            insDao.insert(conn, param);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        //警報配信先を登録
        insDao = new InsertHaisinsakiMesrTermDAO(FUNCTION_NAME, req.getPersonalUserId());
        try {
            insDao.insert(conn, param);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        // III-V1-5-1 削除行
        //}

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] エンティティに対して削除処理を行います。</p>
     * <p>[詳 細] 端末管理ID、ユーザ区分CDの条件で削除する場合、このメソッドを使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo     ビジネスオブジェクト
     * @param entity エンティティ名
     * @throws BusinessComponentException SQLエラー
     */
    private void deleteEntity(MesrTerminalBO bo, String entity)
                throws BusinessComponentException {

        //削除処理を行う
        where.clear();
        hint.clear();
        hint.setComment(hintDel);
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());        //端末管理ID(電文共通ヘッダ)
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());     //ユーザ区分CD(電文共通ヘッダ)

        try {
            //DELETE
            SimpleSQLExecuter.delete(conn, entity, where, hint);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log: RemakeTstermKoAreaBC.java,v $
 * Revision 1.10  2017/06/28 00:38:16  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - DBLinkを2つにする対応.xls No15の対応
 *
 */