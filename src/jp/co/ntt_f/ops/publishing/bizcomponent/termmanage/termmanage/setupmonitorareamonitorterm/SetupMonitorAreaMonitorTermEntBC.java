package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorareamonitorterm;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareamonitorterm.SetupMonitorAreaMonitorTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.DRChangeExclusCtrlUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域設定機能登録処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 直樹
 * @see AbstractPublishingBC
 */
public final class SetupMonitorAreaMonitorTermEntBC
extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaMonitorTermEntBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_MONITOR_AREA_MONITOR_TERM_ENT_BC";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "SetupMonitorAreaMonitorTermEntBC";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PGNAME);

    /**
     * パターンが設定されている場合のメッセージ ID です。
     */
    private static final String C_PATTERN_SET_ERROR = "CZ00106";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaMonitorTermEntBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupMonitorAreaMonitorTermEntBC(BusinessComponentContext context) {
        super(context);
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

        try {

            if (MHH.isDebug()) {
                MHH.debug("Start:" + FUNCTION_NAME);
            }

            //コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            //リクエストメッセージを取得
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            //BOを作成
            SetupMonitorAreaMonitorTermBO resMessage = new SetupMonitorAreaMonitorTermBO();
            resMessage = (SetupMonitorAreaMonitorTermBO)req;

            // 激甚切替画面からの処理との排他制御をおこなうため、監視パターンＣＤが運用中かを確認します。
            // 運用中の場合は、EscapeBusinessComponentException がスローされます。
            DRChangeExclusCtrlUtil.checkUnyoKansipCd(
                    context,
                    resMessage,
                    resMessage.getMonitorPtnCd(),
                    DRChangeExclusCtrlUtil.UNYO_KANSIP_INSERT_ERR_MSG_ID);

            ArrayList workDetail = (ArrayList)resMessage.getDetailTree();

            //更新対象のグループ名称を取得する
            SetupMonitorAreaMonitorTermBO workBo;
            String updGrpNm = null;
            ArrayList updGrpList = new ArrayList();

            for (int arrayLoop = 0; arrayLoop < workDetail.size(); arrayLoop++) {
                workBo = (SetupMonitorAreaMonitorTermBO)workDetail.get(arrayLoop);

                SelectSetupMonitorAreaMonitorTermUpdGrpNmDAO dao
                    = new SelectSetupMonitorAreaMonitorTermUpdGrpNmDAO(req.getPersonalUserId());

                ArrayList resultGnm = (ArrayList)dao.select(conn, workBo);

                for (int innerLoop = 0; innerLoop < resultGnm.size(); innerLoop++) {
                    // 端末グループ名称を取得
                    updGrpNm = resultGnm.get(innerLoop).toString();
                    // 配列に存在しなければ追加
                    if (updGrpList.indexOf(updGrpNm) == -1) {
                        updGrpList.add(updGrpNm);
                    }
                }
            }

            //結果をコンテキストに設定
            context.put("GRP_NAME", updGrpList);

            //SimpleSQLExecuter準備
            int arraySize = workDetail.size();
            Calendar calendar = Calendar.getInstance();

            int count = 0;
            UpdateClause updClause  = new UpdateClause();
            WhereClause whereClause = new WhereClause();
            HintClause hintClause   = new HintClause();

            /*
             * UPDATE : 修正フラグ更新
             */
            if (resMessage.getMonitorPtnCd().equals(KansipCdConstants.USINGPATTERN)) { //パターンが運用中の場合
                //初期化
                updClause.clear();
                whereClause.clear();
                hintClause.clear();
                //更新する値を設定
                updClause.intColumn("A_KANSIP_HENKO_FLG").setValue(1);
                //ヒント句を設定
                hintClause.setComment(PGNAME);
                //条件を設定
                whereClause.stringColumn("A_KANSIP_CD").equal(resMessage.getMonitorPtnCd());
                //更新処理実行
                count = SimpleSQLExecuter.update(conn, "E_KANSI_PTN", updClause, whereClause, hintClause, false);
            }

            /*
             * UPDATE : 監視区域更新
             */
            count = 0;

            for (int arrayLoop = 0; arrayLoop < arraySize; arrayLoop++) {
                //ノード情報の取得
                SetupMonitorAreaMonitorTermBO row =
                    (SetupMonitorAreaMonitorTermBO)(workDetail.get(arrayLoop));
                //初期化
                updClause.clear();
                whereClause.clear();
                hintClause.clear();
                //更新する値を設定
                updClause.longColumn("A_TERM_GID").setValue(row.getTermGroupId());
                updClause.timestampColumn("A_REC_TIMESTAMP").setValue(new Timestamp(calendar.getTimeInMillis()));
                updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
                //ヒント句を設定
                hintClause.setComment(PGNAME);
                //条件を設定
                whereClause.stringColumn("A_KANSIP_CD").equal(row.getMonitorPtnCd()); //監視パターンCD
                whereClause.intColumn("A_SITEN_CD").equal(row.getBlockCd());          //ブロック支店CD
                whereClause.intColumn("A_EIGYO_CD").equal(row.getPrefCd());           //県域支店CD
                whereClause.intColumn("A_SC_CD").equal(row.getScCd());                //サービスセンタCD
                //更新処理実行
                count += SimpleSQLExecuter.update(conn, "E_KANSI_AREA", updClause, whereClause, hintClause, false);

                MHH.debug(count + ":" + row.getTermGroupId());
            }

            //コンテキストに結果をセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

            if (MHH.isDebug()) {
                MHH.debug("End  :" + FUNCTION_NAME);
            }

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
 * $Log: SetupMonitorAreaMonitorTermEntBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */