package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.sql.SQLException;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.RemakeKtermKoAreaBC;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReqBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.KansipUnyoFlgConstants;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;

/**
 * <p>[概 要] 運用開始端末接続処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractTermConnectBC
 */
public final class TermConnectUseStartBC extends AbstractTermConnectBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermConnectUseStartBC.java,v 1.7 2017/06/19 09:20:30 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運用開始端末接続処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TermConnectUseStartBC.class);

    /**
     * コネクションです。
     */
    private DBConnection conn;

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "TermConnectUnyoStartBC";

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL =
        DBUtil.createDelHintComment(PGNAME);

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS =
        DBUtil.createInsHintComment(PGNAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD =
        DBUtil.createUpdHintComment(PGNAME);

    /**
     * 初期設定パターンのパターンCDです。
     */
    private static final String INIT_KANSIP_CD = "1";

    /**
     * 初期設定パターンのパターン名称です。
     */
    private static final String INIT_KANSIP_NM = "初期設定パターン";

    /**
     * 初期設定パターンの運用フラグです。
     */
    private static final int INIT_UNYO_FLG = 1;

    /**
     * 初期設定パターンの変更フラグです。
     */
    private static final int INIT_HENKO_FLG = 0;

    /**
     * 初期設定パターン（運用中）のパターンCDです。
     */
    private static final String INIT_KANSIP_CD_UNYO = "0";

    /**
     * 初期設定パターン（運用中）のパターン名称です。
     */
    private static final String INIT_KANSIP_NM_UNYO = "初期設定パターン";

    /**
     * 初期設定パターン（運用中）の運用フラグです。
     */
    private static final int INIT_UNYO_FLG_UNYO = 0;

    /**
     * 初期設定パターン（運用中）の変更フラグです。
     */
    private static final int INIT_HENKO_FLG_UNYO = 0;

    /**
     * 初期設定グループの端末グループ名称です。
     */
    private static final String INIT_TERM_GNM = "初期設定グループ";

    /**
     * 初期登録する統制端末の端末名称です。
     */
    private static final String INIT_TERM_NM = "初期設定統制端末";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public TermConnectUseStartBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 運用開始端末接続処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // コネクションの取得
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 電文を解析
        PublishingConnectReqBO reqMessage
                = (PublishingConnectReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 端末管理に端末を再登録
        remakeTerm(reqMessage);

        // 基表を削除
        deleteBaseEntity(reqMessage);

        // 基表を初期化
        insertBaseEntity(reqMessage);

        // 監視端末用配信情報更新機能
        RemakeKtermKoAreaBC initKobetuArea = new RemakeKtermKoAreaBC(context);
        initKobetuArea.action();

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] 端末管理に端末を再登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void remakeTerm(PublishingConnectReqBO reqMessage)
            throws BusinessComponentException {

        try {
            // 端末を削除
            DeleteTermDAO delTerm
                    = new DeleteTermDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());
            delTerm.delete(conn, reqMessage);


            // 登録情報を設定
            TerminalBO termInfo = new TerminalBO();

            termInfo.setTermId(PublishingUtil.getZeroFillIpaddress(reqMessage.getSenderIpAddress()));
            termInfo.setTermNm(INIT_TERM_NM);
            termInfo.setTermSbt(reqMessage.getUserKbnCd());
            termInfo.setKtermSbt(KTermSbtConstants.MONITORING);
            termInfo.setIpAddress(reqMessage.getSenderIpAddress());
            termInfo.setYobiTermId(PublishingConstants.DB_STRING_NULL);
            termInfo.setYobiTermSwId(PublishingConstants.DB_INT_NULL);
            termInfo.setInitLoadKbnCd(InitLoadKbnCdConstants.ALL);
            termInfo.setKansiFlg(KansiFlagConstants.INDIVIDUAL);
            termInfo.setTermPosCd(KansiFlagConstants.INDIVIDUAL);
            termInfo.setUserId(reqMessage.getUserId());
            termInfo.setRecUpdateId(reqMessage.getPersonalUserId());

            InsertTermDAO insTerm
                    = new InsertTermDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());

            // 接続OPCに端末を登録
            termInfo.setReverseOpcAccessFlg(false);
            insTerm.insert(conn, termInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 基表を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void deleteBaseEntity(PublishingConnectReqBO reqMessage)
            throws BusinessComponentException {

        try {
            // 監視パターンをパターン情報を削除
            DeleteKansiPtnDAO delKansiPtn
                    = new DeleteKansiPtnDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());
            delKansiPtn.delete(conn, reqMessage);


            HintClause hintClause = new HintClause();
            WhereClause where = new WhereClause();

            // 監視パターンの運用パターンを更新
            hintClause.setComment(HINT_UPD);

            UpdateClause updClause = new UpdateClause();
            updClause.stringColumn("A_KANSIP_NM").setValue(" ");
            updClause.intColumn("A_KANSIP_UNYO_FLG").setValue(KansipUnyoFlgConstants.FLAG_OFF);
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMessage.getPersonalUserId());
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();

            SimpleSQLExecuter.update(conn, "E_KANSI_PTN", updClause, where, hintClause, false);


            hintClause.clear();
            hintClause.setComment(HINT_DEL);

            // 端末グループを全て削除
            SimpleSQLExecuter.delete(conn, "E_TERM_GRP", where, hintClause);

            // 監視区域を全て削除
            SimpleSQLExecuter.delete(conn, "E_KANSI_AREA", where, hintClause);

            // 監視警報区分を全て削除
            SimpleSQLExecuter.delete(conn, "E_KNS_KEI_KBN", where, hintClause);

            // 監視パターン管理を全て削除
            SimpleSQLExecuter.delete(conn, "E_KANSI_PTN_M", where, hintClause);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 基表を初期化します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void insertBaseEntity(PublishingConnectReqBO reqMessage)
            throws BusinessComponentException {

        try {
            InsertClause insClause = new InsertClause();
            HintClause hintClause = new HintClause();
            WhereClause where = new WhereClause();

            hintClause.setComment(HINT_INS);
            where.clear();


            // 初期設定パターンを登録
            insClause.clear();
            insClause.stringColumn("A_KANSIP_CD").setValue(INIT_KANSIP_CD);
            insClause.stringColumn("A_KANSIP_NM").setValue(INIT_KANSIP_NM);
            insClause.intColumn("A_KANSIP_UNYO_FLG").setValue(INIT_UNYO_FLG);
            insClause.intColumn("A_KANSIP_HENKO_FLG").setValue(INIT_HENKO_FLG);
            insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMessage.getPersonalUserId());

            SimpleSQLExecuter.insert(conn, "E_KANSI_PTN", insClause, hintClause);

            // 初期設定パターン（運用中）を登録
            insClause.clear();
            insClause.stringColumn("A_KANSIP_CD").setValue(INIT_KANSIP_CD_UNYO);
            insClause.stringColumn("A_KANSIP_NM").setValue(INIT_KANSIP_NM_UNYO);
            insClause.intColumn("A_KANSIP_UNYO_FLG").setValue(INIT_UNYO_FLG_UNYO);
            insClause.intColumn("A_KANSIP_HENKO_FLG").setValue(INIT_HENKO_FLG_UNYO);
            insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMessage.getPersonalUserId());

            SimpleSQLExecuter.insert(conn, "E_KANSI_PTN", insClause, hintClause);


            // 端末グループを登録
            insClause.clear();
            insClause.longColumn("A_TERM_GID").setValue(
                    OracleSequenceGenerator.nextLongValue(conn, "A_TERM_GID_SEQ"));
            insClause.stringColumn("A_TERM_GNM").setValue(INIT_TERM_GNM);
            insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMessage.getPersonalUserId());

            SimpleSQLExecuter.insert(conn, "E_TERM_GRP", insClause, hintClause);


            // 監視パターン管理を初期化
            InsertKansiPtnMDAO insKnsPtnM
                    = new InsertKansiPtnMDAO(FUNCTION_NAME, reqMessage.getPersonalUserName());
            insKnsPtnM.insert(conn, reqMessage);


            // 監視区域を初期化
            InsertKansiAreaDAO insKansiArea
                    = new InsertKansiAreaDAO(FUNCTION_NAME, reqMessage.getPersonalUserName());
            insKansiArea.insert(conn, reqMessage);


            // 監視警報区分を初期化
            InsertKnsKeiKbnDAO insKnsKeiKbn
                    = new InsertKnsKeiKbnDAO(FUNCTION_NAME, reqMessage.getPersonalUserName());
            insKnsKeiKbn.insert(conn, reqMessage);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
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
 * $Log: TermConnectUseStartBC.java,v $
 * Revision 1.7  2017/06/19 09:20:30  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 端末接続処理関連（サーバ側）.xlsのNo.86の反映
 *
 */
