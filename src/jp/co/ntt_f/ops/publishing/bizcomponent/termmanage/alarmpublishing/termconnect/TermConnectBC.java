package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.sql.SQLException;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0168MA 削除行
//import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0168MA 追加行
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.LockTermBO;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReqBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
// 故障管理ID:0000578 削除行
//import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.LockTermBC;
// 故障管理ID:0000578 追加行
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.LockTermNoWaitBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;

/**
 * <p>[概 要] 端末接続処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/04/21 CWK2-0134SP 対応。
 *            2006/09/07 CWK2-0168MA 対応。
 *            2009/03/09 故障管理ID:0000578 対応。
 *            2017/06/06 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/4/21 西田 淳 CWK2-0134SP 性能改善
 * @author 2006/9/7 西田 淳 CWK2-0168MA 機能改善
 * @author 2009/3/9 山田 直樹 故障管理ID:0000578 修正
 * @author 2017/06/06 田頭 翼 III-V1-5-1 変更
 * @see AbstractPublishingBC
 */
public final class TermConnectBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermConnectBC.java,v 1.7 2017/06/26 00:11:28 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末接続処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TermConnectBC.class);

    /**
     * コネクションです。
     */
    private DBConnection conn;

    // III-V1-5-1 追加開始
    /**
     * 東西OPC識別コードです。
     */
    private int opcSbtCd;
    // III-V1-5-1 追加終了

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "TermConnectBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL =
        DBUtil.createSelHintComment(PGNAME);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public TermConnectBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 端末接続処理を行います。</p>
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
        // III-V1-5-1 追加行
        opcSbtCd = ((Integer)context.get(OPC_SBT_CD_KEY)).intValue();

        // 電文を解析
        PublishingConnectReqBO reqMessage = (PublishingConnectReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

// CWK2-0168MA 追加開始
        int userKbn = reqMessage.getUserKbnCd();
        // 東西端末管理ロック処理条件を設定
        LockTermBO lockBO = new LockTermBO();
        lockBO.setTermId(PublishingUtil.getZeroFillIpaddress(reqMessage.getSenderIpAddress()));
        lockBO.setUserkbnCd(LockTermBO.ALL_USERKBN_CD);
        lockBO.setReverseLockFlg(
                userKbn != UserDivCdConstants.REGULATION_TERMINAL_USER
                && userKbn != UserDivCdConstants.MONITORING_TERMINAL_USER);
        lockBO.setContinueFlg(true);
        context.put(LockTermBO.LOCK_INFO, lockBO);
// CWK2-0168MA 追加終了

        // 東西端末管理ロック処理
// CWK2-0168MA 修正開始
//        TermConnectLockTermBC lockTerm = new TermConnectLockTermBC(context);
        // 故障管理ID:0000578 変更開始
        //LockTermBC lockTerm = new LockTermBC(context);
        LockTermNoWaitBC lockTerm = new LockTermNoWaitBC(context);
        // 故障管理ID:0000578 変更終了
        lockTerm.action();

        if (MHH.isDebug()) {
            LockTermBO lockResult = (LockTermBO)context.get(LockTermBO.LOCK_INFO);
            MHH.debug("dbLinkErrorFlg = " + lockResult.getReverseLockFlg());
        }
// CWK2-0168MA 修正終了

// CWK2-0168MA 削除開始
//        // 端末管理ロック処理
//        ISelectDataAccessObject selTermLock = new SelectTermLockDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());
//        try {
//            selTermLock.select(conn, reqMessage);
//
//        } catch (SQLException sqlEx) {
//            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
//        }
// CWK2-0168MA 削除終了

        IBusinessComponent bc;
// CWK2-0134SP 削除開始
//        // 再接続時で無い場合
//        if (!reqMessage.getReconnectFlg()) {
//            bc = new DeleteChatteringBC(context);
//            bc.action();
//        }
// CWK2-0134SP 削除終了
// CWK2-0168MA 削除行
//        int userKbn = reqMessage.getUserKbnCd();
        if (userKbn == UserDivCdConstants.RESCUE_TERMINAL_USER
                || userKbn == UserDivCdConstants.INFO_TERMINAL_USER
                || userKbn == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
            // 災対、情報表示、お客様監視端末接続処理
            bc = new TermConnectWholeCountryBC(context);

        } else if (userKbn == UserDivCdConstants.CUSTOMER_USER) {
            // お客様端末接続処理
            bc = new TermConnectCustomerBC(context);

        } else if (userKbn == UserDivCdConstants.REGULATION_TERMINAL_USER && getUnyoStartFlg()) {
            // 運用開始端末接続処理
            bc = new TermConnectUseStartBC(context);

        } else {
            // 監視端末接続処理
            bc = new TermConnectMonitoringBC(context);
        }

        // 端末固有接続処理
        bc.action();


        // 共通端末接続処理
        bc = new TermConnectCommonBC(context);
        bc.action();

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] 運用開始時かどうかを判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @return 運用開始有無フラグ
     */
    private boolean getUnyoStartFlg() throws BusinessComponentException {

        try {
            int count = 0;

            HintClause hintClause = new HintClause();
            WhereClause where = new WhereClause();
            hintClause.setComment(HINT_SEL);
            where.clear();

            count = SimpleSQLExecuter.selectCount(conn, "E_KANSI_AREA", hintClause);
            if (MHH.isDebug()) {
                MHH.debug("E_KANSI_AREA_COUNT=" + count);
            }

            if (count > 0) {
                return false;
            }
            // 監視区域にデータが無い場合、「運用開始時」と判断
            return true;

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
 * $Log: TermConnectBC.java,v $
 * Revision 1.7  2017/06/26 00:11:28  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 端末接続処理関連（サーバ側）.xls No50の対応
 *
 */
