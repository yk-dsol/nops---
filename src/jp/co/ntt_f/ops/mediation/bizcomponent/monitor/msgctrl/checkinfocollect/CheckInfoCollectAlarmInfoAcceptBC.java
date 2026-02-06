package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.DiAlarmNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.group.DiAlarmNoticeGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DiAlarmNoticeGroupList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 診断情報収集警報情報受付処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 診断情報収集警報情報受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 */
public final class CheckInfoCollectAlarmInfoAcceptBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectAlarmInfoAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1856";

    /**
     * 実行機能名（処理名）
     */
    private static final String FUNCTION_NAME = "診断情報収集警報情報受付処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CheckInfoCollectAlarmInfoAcceptBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "CheckInfoCollectAlarmInfoAcceptBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckInfoCollectAlarmInfoAcceptBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public CheckInfoCollectAlarmInfoAcceptBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        CheckInfoCollectLogUtil.writeStartLog(FUNCTION_NAME, req.getUserId());

    }

    /**
     * <p>[概 要] 診断情報収集警報情報受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException       診断情報収集警報情報受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 診断情報収集警報情報受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // DI発生警報通知電文電文取得
        DiAlarmNoticeBO recvBO = (DiAlarmNoticeBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            DiAlarmNoticeGroupList grouplist = recvBO.getGroupList();

            List reqGroupList = new ArrayList();
            List tmpGroupList = new ArrayList();

            // 取得した監視装置ID数分以下の処理を行う。
            for (int i = 0; i < grouplist.size(); i++) {

                DiAlarmNoticeGroup group = (DiAlarmNoticeGroup)grouplist.get(i);
                // 監視装置ID
                String sotiId = group.getSotiId().getValue();
                // 装置階層情報管理テーブルから対象親の監視装置 ID 取得
                String targetSotiId = getTargetSotiId(conn, sotiId);

                if (targetSotiId == null) {
                    // 装置階層情報管理テーブルに対象レコードが存在しない場合
                    // 監視装置テーブル存在チェック
                    if (!isExistSotiId(conn, sotiId)) {
                        //存在しないばあいはエラーログ出力
                        CheckInfoCollectLogUtil.writeDBErrorLog
                                (recvBO.getUserId(), "E_SOTI", "A_SOTI_ID = " + sotiId);
                        continue;
                    } else {
                        // 監視装置テーブルに存在する場合
                        targetSotiId = sotiId;
                    }
                }
                if (MHH.isDebug()) {
                    MHH.debug("対象監視装置ID：" + targetSotiId);
                }

                boolean flg = false;
                for (int j = 0; j < reqGroupList.size(); j++) {
                    // 対象監視装置 ID の重複をチェック
                    if (((CheckGetReqGroup)reqGroupList.get(j)).getSotiId().equals(targetSotiId)) {
                        flg = true;
                        if (isDtDi((DiAlarmNoticeGroup)tmpGroupList.get(j), group)) {
                            // 組み合わせがDT復旧/DI発生の場合
                            // DT/DIフラグを「DT復旧/DI発生」に上書き
                            ((CheckGetReqGroup)reqGroupList.get(j)).setDtDiFlg(CheckGetReqGroup.DTDI_FLG_ON);
                            if (MHH.isDebug()) {
                                MHH.debug("DT復旧/DI発生");
                            }
                        }
                        break;
                    }
                }
                if (!flg) {
                    // 重複でない対象監視装置 ID をリストに追加
                    CheckGetReqGroup reqGroup = new CheckGetReqGroup();
                    reqGroup.setSotiId(targetSotiId);
                    reqGroup.setDtDiFlg(CheckGetReqGroup.DTDI_FLG_OFF);
                    reqGroup.setDiHasseiMdt(group.getClockInfo().toDBValue());
                    reqGroup.setReqFlg(CheckGetReqGroup.REQ_FLG_OK);
                    reqGroupList.add(reqGroup);
                    // 繰り返し部を保持
                    tmpGroupList.add(group);
                }
            }

            // 診断取得要求作成
            CheckGetReqBO reqBO = new CheckGetReqBO();
            reqBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
            reqBO.setUserId(recvBO.getUserId());
            reqBO.setGroupList((CheckGetReqGroup[])reqGroupList.toArray(new CheckGetReqGroup[reqGroupList.size()]));
            // コンテキストに設定
            context.put(CheckGetReqBO.PARAM_KEY, reqBO);

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] DT復旧/DI発生を判定して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group1 重複している監視装置IDのDI発生警報通知電文繰り返し部
     * @param group2 重複している監視装置IDのDI発生警報通知電文繰り返し部
     * @return DT復旧/DI発生の場合はtrue、そうでない場合はfalse
     */
    private boolean isDtDi(DiAlarmNoticeGroup group1, DiAlarmNoticeGroup group2) {

        if ((group1.getKeihouSbtCd().isDT() && group1.getHeHuFlg().isRest()
             && group2.getKeihouSbtCd().isDI() && group2.getHeHuFlg().isGen())
           || (group1.getKeihouSbtCd().isDI() && group1.getHeHuFlg().isGen()
             && group2.getKeihouSbtCd().isDT() && group2.getHeHuFlg().isRest())) {
            // DT復旧/DI発生の場合
            return true;
        }

        return false;
    }


    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        CheckInfoCollectLogUtil.writeEndLog(FUNCTION_NAME, req.getUserId());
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
     * <p>[概 要] 監視装置存在チェックを行います。</p>
     * <p>[詳 細] 監視装置テーブルを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @return 監視装置IDが存在する場合はtrue、しない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isExistSotiId(DBConnection conn, String sotiId) throws SQLException {

        HintClause hintClauseSel = new HintClause();
        WhereClause where = new WhereClause();

        // ヒント句の設定
        hintClauseSel.setComment(HINT_SEL);

        // 検索条件
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.intColumn("A_SOTI_IF_CD").notEqual(SotiIfCdConstants.SNMP);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

        // SQL発行
        int count = SimpleSQLExecuter.selectCount(conn, "E_SOTI", where, hintClauseSel);

        return count > 0 ? true : false;

    }

    /**
     * <p>[概 要] 親監視装置 ID を取得します。</p>
     * <p>[詳 細] 装置階層情報管理テーブルを検索します。</p>
     * <p>[備 考] 装置階層情報管理テーブルから取得できない場合は明示的に null を返却
     *            します。</p>
     * @param conn データベースコネクション
     * @param sotiId 監視装置ID
     * @return 親監視装置 ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String getTargetSotiId(DBConnection conn, String sotiId) throws SQLException {

        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();

        // ヒント句の設定
        hintClauseSel.setComment(HINT_SEL);

        selClause.column("A_SOTI_ID");

        // 検索条件
        where.stringColumn("A_KO_SOTI_ID").equal(sotiId);

        // 処理実行
        Iterator souciIt = SimpleSQLExecuter.select(conn, "E_SOUCI_TREE",
                        selClause, where, hintClauseSel).iterator();
        String targetSotiId = null;
        if (souciIt.hasNext()) {
            HashMap data = (HashMap) souciIt.next();
            targetSotiId = ((String) data.get("A_SOTI_ID"));
        }
        return targetSotiId;
    }

}

/*
 * $Log: CheckInfoCollectAlarmInfoAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
