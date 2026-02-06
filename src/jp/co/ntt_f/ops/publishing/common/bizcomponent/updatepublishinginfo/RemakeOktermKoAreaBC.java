package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
//III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.CustTerminalBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertHaisinsakiCustTermDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertOppositeOkKoareaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertSetupMonitorAreaCustTermOkkoGkjDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertSetupMonitorAreaCustTermOkkoNmlDAO;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] お客様端末用配信情報を更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/11/22 CWK2-0228PT 対応。<br>
 *            2017/06/27 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 上田 直樹
 * @author 2017/06/27 田頭 翼 III-V1-5-1 変更
 * @see AbstractPublishingBC
 */
public final class RemakeOktermKoAreaBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemakeOktermKoAreaBC.java,v 1.6 2017/07/18 02:05:44 t.tagashira Exp $";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "お客様端末用配信情報更新機能";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(RemakeOktermKoAreaBC.class);

    /**
     * コネクションです。
     */
    private DBConnection conn;

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "RemakeOktermKoAreaBC";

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
    public RemakeOktermKoAreaBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] お客様端末用配信情報を更新します。</p>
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
        SetupMonitorAreaCustTermBO bo = (SetupMonitorAreaCustTermBO)req;

        // 共通ＤＡＯ用パラメータ設定
        CustTerminalBO param = new CustTerminalBO();
        param.setTermId(bo.getTermManageId());            // 端末管理ＩＤ
        param.setOpcSbtCd(bo.getOpcSbtCd());        // 東西ＯＰＣ識別ＣＤ
        param.setRecUpdateId(req.getPersonalUserId());
        param.setDbLinkNmInsert("");

        // III-V1-5-1 修正開始
        //// 通常の場合ＤＢリンク名称を取得
        //if (!bo.isOperationFlg()) {
        //    // DBリンク名称を取得
        //    DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //    dbLinkNm = dscProxy.getEastAndWestDbLinkName();
        dbLinkNm = conn.getDbLinkName();
        // III-V1-5-1 修正終了
        // ＤＢリンク使用フラグを設定
        dblinkFlg = new Boolean(true);
        // 共通ＤＡＯ用パラメータにＤＢリンク名を設定
        param.setDbLinkNm("@" + dbLinkNm);
        // III-V1-5-1 削除行
        //}

        // お客様用個別区域を削除する
        deleteEntity(param, "E_OK_KOAREA", false);
        // 警報配信先を削除
        deleteEntity(param, "E_HAISINSAKI", true);

        // 登録ＤＡＯインターフェース
        IInsertDataAccessObject insDao;

        if (!bo.isOperationFlg()) {
            //全国で通常運用時(東西のセンタを参照)
            insDao = new InsertSetupMonitorAreaCustTermOkkoNmlDAO(FUNCTION_NAME, req.getPersonalUserId());

        } else {
            //全国で激甚運用時の場合(VIEWを参照)
            insDao = new InsertSetupMonitorAreaCustTermOkkoGkjDAO(FUNCTION_NAME, req.getPersonalUserId());
        }

        // 自センタのお客様用個別区域に登録する
        try {
            insDao.insert(conn, param);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 警報配信先を登録
        insDao = new InsertHaisinsakiCustTermDAO(FUNCTION_NAME, req.getPersonalUserId());
        try {
            insDao.insert(conn, param);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 通常運用時は、対向センタへ登録する
        if (!bo.isOperationFlg()) {
            // 登録先ＤＢリンク名称の設定
            param.setDbLinkNmInsert("@" + dbLinkNm);

            // お客様用個別区域を削除する
            deleteEntity(param, "E_OK_KOAREA@" + dbLinkNm, false);
            // 警報配信先を削除
            deleteEntity(param, "E_HAISINSAKI@" + dbLinkNm, true);

            // 対象設定用個別区域を自センタから、対向センタに登録する
            insDao = new InsertOppositeOkKoareaDAO(FUNCTION_NAME, req.getPersonalUserId());
            try {
                insDao.insert(conn, param);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

            // 警報配信先を登録
            insDao = new InsertHaisinsakiCustTermDAO(FUNCTION_NAME, req.getPersonalUserId());
            try {
                insDao.insert(conn, param);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] エンティティの削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo     ビジネスオブジェクト
     * @param entity エンティティ名
     * @param mode   処理モード
     * @throws BusinessComponentException SQLエラー
     */
    private void deleteEntity(CustTerminalBO bo, String entity, boolean mode)
                throws BusinessComponentException {

        where.clear();
        hint.clear();
        hint.setComment(hintDel);
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());

        if (mode) {
            where.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.CUSTOMER_USER);
        }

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
 * $Log: RemakeOktermKoAreaBC.java,v $
 * Revision 1.6  2017/07/18 02:05:44  t.tagashira
 * コメント誤りを修正
 *
 */