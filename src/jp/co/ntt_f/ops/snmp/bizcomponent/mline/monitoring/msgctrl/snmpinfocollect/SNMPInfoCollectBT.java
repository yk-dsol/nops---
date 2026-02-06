package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.snmp.base.InfoResponseBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＳＮＭＰ情報収集機能トランザクションです。</p>
 * <p>[詳 細] データベース接続の取得・解放とビジネスコンポーネントの起動を
     *            行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/5/29 CWK2-0156 SP 対応。<br>
 *            2006/08/30 CWK2-0090FC2 対応。<br>
 *            2017/09/25 CWIII-0127 SIバグ修正。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2006/05/29 鈴木 加奈 CWK2-0156 SP 機能改善
 * @author 2006/08/30 広瀬 直之 CWK2-0090 FC2
 * @author 2017/09/25 陳 ろ CWIII-0127 SIバグ修正
 */
public class SNMPInfoCollectBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPInfoCollectBT.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FunctionConstants.SNMP_COLLECT_NM;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SNMPInfoCollectBT.class);

    /**
     * コミット済みフラグ
     */
    private boolean blnCommitted = false;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SNMPInfoCollectBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SNMPInfoCollectBT(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] データベース接続の取得とビジネスコンポーネントの実行を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/09/25 CWIII-0127 SIバグ修正。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        // CWK2-0090FC2 削除開始
        // 開始ログを出力します。
        //InformationLogHelper infoLogHelper = new InformationLogHelper();
        //
        //infoLogHelper.setExecutorName(FUNCTION_NAME);
        //infoLogHelper.setMessageId("LZ00106");
        //infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        //infoLogHelper.writeLog();
        // CWK2-0090FC2 削除終了

        // DB障害によるリトライ時の場合
        if (dbProblemRetryFlg) {
            // リトライ不可の場合
            if (blnCommitted) {
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                // CWK2-0156 SP 修正行
//                logHelper.setMessageId("LZ00114");
                logHelper.setMessageId("LA00014");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            // CWK2-0156 SP 修正行
//            logHelper.setMessageId("LZ00113");
            logHelper.setMessageId("LA00013");
            logHelper.writeLog();
        }

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        CommonMemoryHolder comMem = null;
        InfoResponseBO response = null;
        try {
            // ＳＮＭＰ装置接続応答情報
            response = (InfoResponseBO)context.get(SNMPInfoCollectMessage.RESPONSE_MESSAGE_KEY);
            // データベース接続を取得します。
            // ＳＮＭＰ装置接続応答情報で設定されている東西 OPC 識別 CD を使用することになります。
            conn = dscProxy.getDBConnection(response.getOpcSbtCd());
            // 共有メモリクラスを生成します。
            comMem = CommonMemoryHolder.getInstance(context);

            // データベース接続の取得に失敗することはまずありえないのですが
            // 念のため、取得できたかどうかをチェックします。
            if (conn == null) {
                // データベース接続の取得に失敗した場合はログ出力を行い、
                // 業務処理を終了します。ログ出力を行っているので正常終了
                // しなければならない点に注意して下さい。
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(getFunctionName());
                logHelper.setMessageId("LZ00112");
                logHelper.writeLog();
            }
            context.put(DB_CONNECTION_KEY, conn);

            // 警報情報送信処理を実行します。
            IBusinessComponent bc = new AlarmInfoSendBC(context);
            bc.action();
            // 日報情報送信処理を実行します。
            bc = new DayReptInfoSendBC(context);
            bc.action();
            // 制御機能要求判定処理を実行します。
            bc = new CtrlFuncReqJudgeBC(context);
            bc.action();

            conn.commit();
            // コミット済みフラグを設定
            blnCommitted = true;
        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                    // CWIII-0127 SI 修正行
                    //comMem.removeSotiId(response.getSotiId());
                    comMem.removeSotiId(response.getSotiId(),
                            new Integer(response.getOpcSbtCd()));
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (BusinessComponentException bcEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                    // CWIII-0127 SI 修正行
                    //comMem.removeSotiId(response.getSotiId());
                    comMem.removeSotiId(response.getSotiId(),
                            new Integer(response.getOpcSbtCd()));
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw bcEx;
        } catch (EscapeBusinessComponentException escEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                    // CWIII-0127 SI 修正行
                    //comMem.removeSotiId(response.getSotiId());
                    comMem.removeSotiId(response.getSotiId(),
                            new Integer(response.getOpcSbtCd()));
                } catch (SQLException rbEx) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw escEx;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    // リソースの解放に失敗した場合は警告ログを出力しなければ
                    // ならない点に注意して下さい。
                    // また、リソースの解放に失敗した場合のみ例外を上位にスロー
                    // してはならない点にも注意して下さい。
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(getFunctionName());
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(closeEx);
                    logHelper.writeLog();
                }
            }

            // CWK2-0090FC2 削除開始
            //// 終了ログを出力します。
            //infoLogHelper.setExecutorName(FUNCTION_NAME);
            //infoLogHelper.setMessageId("LZ00107");
            //infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
            //infoLogHelper.writeLog();
            // CWK2-0090FC2 削除終了
        }

    }

}

/*
 * $Log: SNMPInfoCollectBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

