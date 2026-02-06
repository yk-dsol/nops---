package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.bizcomponent.rmi.RmiCommonHeaderCheckBC;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;

/**
 * <p>[概 要] 定時計測採取スケジュール削除要求処理のトランザクションを管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/7/20 CWK2-0061 PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/7/20 野崎 啓史 CWK2-0061 PT3 故障対応
 */
public final class FixtimeMeasExtrScdulDeleteReqBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrScdulDeleteReqBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FixtimeMeasExtrConstants.FUNCTION_NAME_DELETE;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrScdulDeleteReqBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FixtimeMeasExtrScdulDeleteReqBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 定時計測採取スケジュール削除要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        AbstractRmiRequestMessage reqMsg = (AbstractRmiRequestMessage)
                                            context.get(IRmiMessage.REQUEST_MESSAGE_KEY);

        try {

            // ヘッダ項目チェック
            IBusinessComponent bc = new RmiCommonHeaderCheckBC(context);
            bc.action();

            // 個別項目チェック
            bc = new MainteSupportMsgConfirmBC(context);
            bc.action();

            conn = dscProxy.getDBConnection(Integer.parseInt(reqMsg.getOpcSbtCd()));

            if (conn == null) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setUserId(reqMsg.getUserId());
                logHelper.setExecutorName(getFunctionName());
                logHelper.setMessageId("LZ00112");
                logHelper.writeLog();
                // 応答電文がシステム異常発生を示すよう編集する
                AbstractRmiResponseMessage resMsg = (AbstractRmiResponseMessage)
                                                     context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
                resMsg.editAsFatalErrorMessage();
                throw new EscapeBusinessComponentException();
            }

            context.put(DB_CONNECTION_KEY, conn);

            // CWK2-0061PT3 追加開始
            try {
                bc = new FixtimeMeasEventHistoryManageItemGetBC(context);
                bc.action();
            } catch (BusinessComponentException e) {
                throw e;
            } finally {
            // CWK2-0061PT3 追加終了

            // 定時計測採取スケジュール削除要求処理
            bc = new FixtimeMeasExtrScdulDeleteReqBC(context);
            bc.action();

            conn.commit();

            // イベント履歴登録
            EventHistoryManageBO bo = new EventHistoryManageBO();
            bo.setMessageId(FixtimeMeasExtrConstants.EVENT_MESSAGE_ID);
            bo.setOpcSbtCd(Integer.parseInt(reqMsg.getOpcSbtCd()));
            bo.setUserId(reqMsg.getUserId());
            bo.setPersonalUserName(reqMsg.getUserName());
            if (reqMsg.getCompanyNm() != null) {
                bo.setCompanyNm(reqMsg.getCompanyNm());
            }
            if (reqMsg.getBusyoNm() != null) {
                bo.setBusyoNm(reqMsg.getBusyoNm());
            }
            bo.setSenderIpAddress(reqMsg.getIpAddress());
            bo.setItemNumId(FixtimeMeasExtrConstants.EVENT_ITEM_ID_DELETE);
            // CWK2-0061PT3 追加開始
            bo.setBillId((String)context.get(FixtimeMeasEventHistoryManageItemGetBC.BILLIDKEY));
            // CWK2-0061PT3 追加終了

            EventHistoryUtil.addEventHistory(bo);

            // CWK2-0061PT3 追加開始
            }
            // CWK2-0061PT3 追加終了

        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (BusinessComponentException bcEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw bcEx;
        } catch (EscapeBusinessComponentException escEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw escEx;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setUserId(reqMsg.getUserId());
                    logHelper.setExecutorName(getFunctionName());
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(closeEx);
                    logHelper.writeLog();
                }
            }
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
 * $Log: FixtimeMeasExtrScdulDeleteReqBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
