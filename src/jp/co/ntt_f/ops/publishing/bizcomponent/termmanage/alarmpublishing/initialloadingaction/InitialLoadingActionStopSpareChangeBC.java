package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.SelectMonitorTermForUpdateDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.constants.YobiTermSwCdConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.messagenotice.MessageNoticeBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.messagenotice.MessageNoticeRequestBC;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 予備端末切替失敗通知送信処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5, Oracle JDBC Driver 11.2.0.2.0</p>
 * <p>[履 歴] 2006/12/13 CWK2-0025 S後 対応。
 *            2012/02/16 II－V1－5(mantis598)変更。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宮田 幸姫
 * @author 2006/12/13 野崎 啓史 CWK2-0025 S後 故障対応
 * @author 2012/02/16 山田 直樹 II－V1－5(mantis598)変更
 * @see AbstractInitialLoadingActionBC
 */
public final class InitialLoadingActionStopSpareChangeBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingActionStopSpareChangeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(InitialLoadingActionStopSpareChangeBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "予備端末切替失敗通知送信処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected InitialLoadingActionStopSpareChangeBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 予備端末切替失敗通知送信処理を実行します。</p>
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

        MessageNoticeBO messageInfo = null;
        MessageNoticeRequestBC messageNoticeReq = null;
        InitialLoadingBO troubleInfo = null;

        InitialLoadingBO initLoadInfo = (InitialLoadingBO)context.get(InitialLoadingManager.LOAD_BO);
        // CWK2-0025S後 修正開始
        //List spareInfoList = initLoadInfo.getSpareInfoList();

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        List spareInfoList = selectTroubleTermList(conn, initLoadInfo.getTermId());
        if (MHH.isDebug()) {
            for (int i = 0; i < spareInfoList.size(); i++) {
                MHH.debug("故障端末[" + i + "] " + spareInfoList.get(i));
            }
            if (spareInfoList.isEmpty()) {
                MHH.debug("切り替え中の故障端末はありません。");
            }
        }
        // CWK2-0025S後 修正終了

        for (int i = 0; i < spareInfoList.size(); i++) {

            //II－V1－5(mantis598)更新開始
            //// 通知メッセージを設定
            //messageInfo = new MessageNoticeBO();

            //messageInfo.setNoticeMessageId("CB23005");

            // 故障端末の情報を取得
            //troubleInfo = (InitialLoadingBO)spareInfoList.get(i);

            //messageInfo.setNoticeMessageValues(new String[]{
            //        troubleInfo.getTroubleTermNm(),
            //        troubleInfo.getTroubleIpAddress()
            //});

            //context.put(MessageNoticeBO.NOTICE_MESSAGE_KEY, messageInfo);

            //// 配信SVメッセージ通知機能
            //messageNoticeReq = new MessageNoticeRequestBC(context);
            //messageNoticeReq.action();

            troubleInfo = (InitialLoadingBO)spareInfoList.get(i);
            //II－V1－5(mantis598)更新終了

            // CWK2-0025S後 追加開始
            TerminalBO termInfo = new TerminalBO();
            termInfo.setTermId(troubleInfo.getTroubleTermId());
            termInfo.setTermSbt(troubleInfo.getTroubleUserkbnCd());
            termInfo.setYobiTermSwId(YobiTermSwCdConstants.DURING_TROUBLE);
            termInfo.setRecUpdateId(PublishingFunctionIdConstants.LOADER_ACTION);

            IUpdateDataAccessObject updYobiTermSw = new UpdateYobiTermSwCdDAO(null);
            try {
                int updCnt = updYobiTermSw.update(conn, termInfo);

                if (MHH.isDebug()) {
                    MHH.debug("UpdateYobiTermSwCdDAO更新件数 : " + updCnt);
                }
            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }
            // CWK2-0025S後 追加終了
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 切替中故障監視端末検索処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/12/25 CWK2-0025 S後 対応により追加。</p>
     * @param conn DBコネクション
     * @param termId 予備端末ID
     * @return 切替中の監視端末IDリスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private List selectTroubleTermList(DBConnection conn, String termId) throws BusinessComponentException {

        SelectMonitorTermForUpdateDAO lockDAO = new SelectMonitorTermForUpdateDAO(FUNCTION_NAME, null);
        try {
            lockDAO.select(conn, null);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        List lst = new ArrayList();

        SelectClause sel = new SelectClause();
        sel.column("A_TERM_NM");
        sel.column("A_USERKBN_CD");
        sel.column("A_TERM_ID");
        sel.column("A_IP_ADDRESS");

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment("InitialLoadingActionStopSpareChangeBC"));

        WhereClause where = new WhereClause();
        where.intColumn("A_USERKBN_CD").in(
                new int[]{UserDivCdConstants.MONITORING_TERMINAL_USER, UserDivCdConstants.REGULATION_TERMINAL_USER});
        where.stringColumn("A_YOBI_TERM_ID").equal(termId);
        where.intColumn("A_YOBI_TERM_SW_CD").equal(YobiTermSwCdConstants.DURING_CHANGE);
        where.intColumn("A_TERM_POS_CD").equal(TermPosCdConstants.TROUBLE);

        try {
            Iterator it = SimpleSQLExecuter.select(conn, "E_TERM", sel, where, hint).iterator();
            HashMap data = new HashMap();
            while (it.hasNext()) {
                InitialLoadingBO initLoadBo = new InitialLoadingBO();
                data = (HashMap)it.next();
                initLoadBo.setTroubleTermNm((String)data.get("A_TERM_NM"));
                initLoadBo.setTroubleUserkbnCd(((BigDecimal)data.get("A_USERKBN_CD")).intValue());
                initLoadBo.setTroubleTermId((String)data.get("A_TERM_ID"));
                initLoadBo.setTroubleIpAddress((String)data.get("A_IP_ADDRESS"));
                lst.add(initLoadBo);
            }
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
        return lst;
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
 * $Log: InitialLoadingActionStopSpareChangeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
