package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.UserInfoUtil;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReqBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReplyBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.AlarmPublisherBC;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.healthcheck.HealthCheckManagerInitBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.InitLoadBilAlarmAccumulaterManager;

/**
 * <p>[概 要] 共通端末接続処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/04/06 CWK2-0047SP 対応。</p>
 * <p>        2012/09/13 故障管理ID:0001433 対応。</p>
 * <p>        2017/06/07 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.10 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/4/6 西田 淳 CWK2-0047SP 性能改善
 * @author 2012/09/13 舘洞 道雄 故障管理ID:0001433 故障対応
 * @author 2017/06/07 田頭 翼 III-V1-5-1 変更
 * @see AbstractPublishingBC
 */
public final class TermConnectCommonBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermConnectCommonBC.java,v 1.10 2017/06/26 03:57:45 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共通端末接続処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(TermConnectCommonBC.class);

    /**
     * コネクションです。
     */
// CWK2-0047SP 修正行
//    private DBConnection conn;
    private DBConnection conn = null;

    // III-V1-5-1 追加開始
    /**
     * 東西OPC識別コードです。
     */
    private int opcSbtCd;
    // III-V1-5-1 追加終了

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "TermConnectCommonBC";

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
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL =
        DBUtil.createSelHintComment(PGNAME);

    /**
     * 逆OPCアクセス有無フラグです。
     */
    private boolean reverseAccessFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TermConnectCommonBC(BusinessComponentContext context) {

        super(context);
        reverseAccessFlg = ((Boolean)context.get(AbstractTermConnectBC.REVERSE_ACCESS_FLG)).booleanValue();
    }

    /**
     * <p>[概 要] 全端末共通の端末接続処理を行います。</p>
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
        // III-V1-5-1 追加開始
        opcSbtCd = ((Integer)context.get(OPC_SBT_CD_KEY)).intValue();
        if (MHH.isDebug()) {
            MHH.debug("東西OPC識別コード = " + opcSbtCd);
        }
        // III-V1-5-1 追加終了
        // 電文を解析
        PublishingConnectReqBO reqMessage = (PublishingConnectReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 接続要求端末のデータを検索
        TerminalBO paramSelTerm = new TerminalBO();

        paramSelTerm.setIpAddress(reqMessage.getSenderIpAddress());
        paramSelTerm.setTermSbt(reqMessage.getUserKbnCd());

        ArrayList resultAl = new ArrayList();
        SelectTermDAO selTerm = new SelectTermDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());
        try {
            paramSelTerm.setReverseOpcAccessFlg(false);
            resultAl = (ArrayList)selTerm.select(conn, paramSelTerm);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        TerminalBO termInfo;
        if (resultAl.size() > 0) {
            termInfo = (TerminalBO)resultAl.get(0);

            // 要求電文に端末管理IDを設定
            reqMessage.setTermId(termInfo.getTermId());

        // 端末管理に接続要求端末が登録されていない場合
        } else {
            throw new BusinessComponentException(null);
        }

        // 端末状態CDを更新
        updateTermPosCd(reqMessage, termInfo);

        // 配信サーバ・接続管理に端末を再登録
        remakeDelyTerm(reqMessage);

        // 個人ユーザを削除
        deletePersonalUser(reqMessage);

        // 個人ユーザを登録
        if (UserInfoUtil.isPersonalized(reqMessage.getPersonalUserName())) {
            insertPersonalUser(reqMessage);
        }

        // 再接続で無い場合
        if (!reqMessage.getReconnectFlg()) {
            // ユーザに基本監視区域を再登録
            reqMessage.setReverseOpcAccessFlg(false);
            PublishingUtil.remakeUser(reqMessage, conn);

            // 多発警報設定を削除
            deleteChattering(reqMessage);
        }

        // ヘルスチェック管理機能に登録
        context.put(HealthCheckManagerInitBC.HEALTHCHAECK_TERM_ID, reqMessage.getTermId());
        // 故障管理ID:0001433 追加開始
        // コンテキストから電文を取り出しダイアログメッセージIDをコンテキストに追加する
        context.put(HealthCheckManagerInitBC.INDIVIDUAL_INACTIVITY_TIMEOUT, reqMessage.getDialogMessageId());
        // 故障管理ID:0001433 追加終了

        HealthCheckManagerInitBC healthCheckManagerInit = new HealthCheckManagerInitBC(context);
        healthCheckManagerInit.action();

        // 端末配信機能を生成
        AlarmPublisherBC publisher = new AlarmPublisherBC(context);
        AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();

        publisherManager.addAlarmPublisher(
                termInfo.getTermId(),
                reqMessage.getSenderIpAddress(),
                termInfo.getTermSbt(),
                publisher,
                reqMessage.getFunctionNo(),
                // III-V1-5-1 追加行
                opcSbtCd
        );

        // 初期ロード中ビル警報蓄積管理機能に登録
        InitLoadBilAlarmAccumulaterManager accumulaterManager = InitLoadBilAlarmAccumulaterManager.getInstance();
        accumulaterManager.put(termInfo.getTermId());

        // 応答電文を作成
        setResMessage(reqMessage, termInfo);

// CWK2-0047SP 追加開始
        context.put(TerminalBO.TERM_INFO, termInfo);
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "：端末情報格納：" + termInfo);
        }
// CWK2-0047SP 追加終了

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] 端末状態CDを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param termInfo 端末情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void updateTermPosCd(PublishingConnectReqBO reqMessage, TerminalBO termInfo)
            throws BusinessComponentException {

        try {
            termInfo.setRecUpdateId(reqMessage.getPersonalUserId());

            UpdateTermPosCdDAO updTermPosCd
                    = new UpdateTermPosCdDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());

            termInfo.setReverseOpcAccessFlg(false);
            updTermPosCd.update(conn, termInfo);

            if (reverseAccessFlg) {
                // 逆側OPCの対象設定用監視設定を削除
                dblinkFlg = new Boolean(true);

                termInfo.setReverseOpcAccessFlg(true);
                updTermPosCd.update(conn, termInfo);
            }
                
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 配信サーバ・接続管理に端末を再登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void remakeDelyTerm(PublishingConnectReqBO reqMessage)
            throws BusinessComponentException {

        try {
            // 接続情報を削除
            HintClause hintClause = new HintClause();
            WhereClause where = new WhereClause();
            hintClause.setComment(HINT_DEL);
            where.clear();

            where.stringColumn("A_TERM_ID").equal(reqMessage.getTermId());
            SimpleSQLExecuter.delete(conn, "E_DELY_TERM", where, hintClause);


            // 接続情報を登録
            InsertDelyTermDAO insDelyTerm
                    = new InsertDelyTermDAO(getFunctionName(), reqMessage.getPersonalUserId());
            // III-V1-5-1 追加行
            reqMessage.setReverseOpcAccessFlg(false);
            insDelyTerm.insert(conn, reqMessage);

            // III-V1-5-1 追加開始
            if (reverseAccessFlg) {
                // 逆側OPCの接続情報を削除
                SimpleSQLExecuter.delete(conn, "E_DELY_TERM@" + conn.getDbLinkName(), where, hintClause);

                // 接続情報を登録
                reqMessage.setReverseOpcAccessFlg(true);
                insDelyTerm.insert(conn, reqMessage);
            }
            // III-V1-5-1 追加終了
            
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 個人ユーザを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void deletePersonalUser(PublishingConnectReqBO reqMessage)
            throws BusinessComponentException {

        try {
            HintClause hintClause = new HintClause();
            WhereClause where = new WhereClause();
            hintClause.setComment(HINT_DEL);
            where.clear();

            where.stringColumn("A_TERM_ID").equal(reqMessage.getTermId());
            SimpleSQLExecuter.delete(conn, "E_KOJIN_USER", where, hintClause);
            
            // III-V1-5-1 追加開始
            if (reverseAccessFlg) {
                // 逆側の個人ユーザを削除
                SimpleSQLExecuter.delete(conn, "E_KOJIN_USER@" + conn.getDbLinkName(), where, hintClause);
            }
            // III-V1-5-1 追加終了

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 個人ユーザを登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void insertPersonalUser(PublishingConnectReqBO reqMessage)
        throws BusinessComponentException {

        try {
            HintClause hintClause = new HintClause();
            InsertClause insClause = new InsertClause();
            hintClause.setComment(HINT_INS);
            insClause.clear();

                insClause.longColumn("A_KOJIN_USER_KAN_ID").setValue(
                    OracleSequenceGenerator.nextLongValue(conn, "A_KOJIN_USER_KAN_ID_SEQ"));
            insClause.stringColumn("A_TERM_ID").setValue(reqMessage.getTermId());
            insClause.stringColumn("A_KOJIN_USER_ID").setValue(reqMessage.getPersonalUserId());
            insClause.stringColumn("A_KOJIN_USER_NM").setValue(reqMessage.getPersonalUserName());
            // 個人ユーザ名称は登録不要
            insClause.stringColumn("A_USER_COMP_NM").setValue(reqMessage.getCompanyNm());
            insClause.stringColumn("A_USER_BUMN_NM").setValue(reqMessage.getBusyoNm());
            insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMessage.getPersonalUserId());

            SimpleSQLExecuter.insert(conn, "E_KOJIN_USER", insClause, hintClause);

            // III-V1-5-1 追加開始
            if (reverseAccessFlg) {
                // 逆側の個人ユーザを登録
                SimpleSQLExecuter.insert(conn, "E_KOJIN_USER@" + conn.getDbLinkName(), insClause, hintClause);
            }
            // III-V1-5-1 追加終了

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 多発警報設定を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void deleteChattering(PublishingConnectReqBO reqMessage)
            throws BusinessComponentException {

        try {
            HintClause hintClause = new HintClause();
            WhereClause where = new WhereClause();
            hintClause.setComment(HINT_DEL);
            where.clear();

            where.stringColumn("A_TERM_ID").equal(reqMessage.getTermId());
            SimpleSQLExecuter.delete(conn, "E_CHATTERING", where, hintClause);

            // III-V1-5-1 追加開始
            if (reverseAccessFlg) {
                // 逆側の多発警報設定を削除
                SimpleSQLExecuter.delete(conn, "E_CHATTERING@" + conn.getDbLinkName(), where, hintClause);
            }
            // III-V1-5-1 追加終了
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 応答電文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param termInfo 端末情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setResMessage(PublishingConnectReqBO reqMessage, TerminalBO termInfo)
        throws BusinessComponentException {

        // 端末種別名称を検索
        SelectClause selClause = new SelectClause();
        HintClause hintClause = new HintClause();
        WhereClause where = new WhereClause();

        selClause.clear();
        hintClause.setComment(HINT_SEL);
        where.clear();

        selClause.column("A_USERKBN_NM");
        where.intColumn("A_USERKBN_CD").equal(reqMessage.getUserKbnCd());

        String userKbnNm = "";
        try {
            Iterator it = SimpleSQLExecuter.select(
                    conn, "E_USERKBN", selClause, where, hintClause).iterator();
            while (it.hasNext()) {
                userKbnNm = (String)(((HashMap)it.next()).get("A_USERKBN_NM"));
            }
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        PublishingConnectReplyBO resMessage
                = (PublishingConnectReplyBO)getBusinessComponentContext().get(ICsMessage.RESPONSE_MESSAGE_KEY);

        resMessage.setTermId(termInfo.getTermId());
        resMessage.setTermSbtNm(userKbnNm);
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
 * $Log: TermConnectCommonBC.java,v $
 * Revision 1.10  2017/06/26 03:57:45  t.tagashira
 * インデント修正
 *
 */
