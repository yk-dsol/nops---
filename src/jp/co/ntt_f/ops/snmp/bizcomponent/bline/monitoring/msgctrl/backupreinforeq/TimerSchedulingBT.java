package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinforeq;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.IDataSourceController;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] タイマ登録処理のトランザクションです。</p>
 * <p>[詳 細] データベース接続の取得とタイマ登録処理を実行するためのクラスです。</p>
 * <p>[備 考] 全ノードで動作できるよう InitFinManager から実行されるように
 *            実装しています。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/5/29 CWK2-0154 SP 対応。<br>
 *            2017/04/27 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.8 $</p>
 * @author 兼子 英明
 * @author 2006/05/29 鈴木 加奈 CWK2-0154 SP 機能改善
 * @author 2017/04/27 陳 ろ III-V1-5-1 変更
 */
public final class TimerSchedulingBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerSchedulingBT.java,v 1.8 2017/06/29 05:31:07 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "タイマ登録処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TimerSchedulingBT.class);

    // III-V1-5-1 変更行
    /**
     * 東のコミット済みフラグ
     */
    //private boolean blnCommitted = false;
    private boolean eBlnCommitted = false;
    
    // III-V1-5-1 追加行
    /**
     * 西のコミット済みフラグ
     */
    private boolean wBlnCommitted = false;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimerSchedulingBT() {
        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public TimerSchedulingBT(BusinessComponentContext context) {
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
     * <p>[概 要] タイマ登録処理のトランザクションを管理します。</p>
     * <p>[詳 細] データベース接続の取得・解放とビジネスコンポーネントの起動を
     *            行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        // 開始ログを出力します。
        InformationLogHelper infoLogHelper = new InformationLogHelper();

        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId("LZ00106");
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();

        // DB障害によるリトライ時の場合
        if (dbProblemRetryFlg) {
            // リトライ不可の場合
            // III-V1-5-1 変更開始
            //if (blnCommitted) {
                //ErrorLogHelper logHelper = new ErrorLogHelper();
                //logHelper.setExecutorName(FUNCTION_NAME);
                //// CWK2-0154 SP 修正行
//                //logHelper.setMessageId("LZ00114");
                //logHelper.setMessageId("LA00014");
                //logHelper.writeLog();
                //throw new EscapeBusinessComponentException();
            //}
            if (eBlnCommitted && wBlnCommitted) {
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LA00014");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            // III-V1-5-1 変更終了
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            // CWK2-0154 SP 修正行
//            logHelper.setMessageId("LZ00113");
            logHelper.setMessageId("LA00013");
            logHelper.writeLog();
        }

        IDataSourceController dsc = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;
        // III-V1-5-1 追加開始
        Integer opcSbtCd = null;
        IBusinessComponent bc = null;
        // III-V1-5-1 追加終了

        try {
            // III-V1-5-1 追加開始
            if(!eBlnCommitted) {
                if (MHH.isDebug()) {
                    MHH.debug("東の処理を実行します。");
                }
            // III-V1-5-1 追加終了
                // 東の東西ＯＰＣ識別ＣＤとＤＢコネクションを取得
                conn = dsc.getDBConnection(dsc.getPrimaryOpcSbtCd());
                // III-V1-5-1 変更行
                //Integer opcSbtCd = new Integer(dsc.getPrimaryOpcSbtCd());
                opcSbtCd = new Integer(dsc.getPrimaryOpcSbtCd());

                context.put(IBusinessComponent.OPC_SBT_CD_KEY, opcSbtCd);

                if (conn == null) {
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(getFunctionName());
                    logHelper.setMessageId("LZ00112");
                    logHelper.writeLog();
                    throw new EscapeBusinessComponentException();
                }

                context.put(DB_CONNECTION_KEY, conn);

                // III-V1-5-1 変更行
                //IBusinessComponent bc = new TimerSchedulingBC(context);
                bc = new TimerSchedulingBC(context);
                bc.action();

                // トランザクションをコミット
                conn.commit();

                // III-V1-5-1 変更行
                // コミット済みフラグを設定
                //blnCommitted = true;
                eBlnCommitted = true;

                // III-V1-5-1 追加開始
                conn.close();
                conn = null;
            }
            
            if(!wBlnCommitted) {
                if (MHH.isDebug()) {
                    MHH.debug("西の処理を実行します。");
                }
                // 西の東西ＯＰＣ識別ＣＤとＤＢコネクションを取得
                opcSbtCd = new Integer(dsc.getSecondaryOpcSbtCd());
                conn = dsc.getDBConnection(dsc.getSecondaryOpcSbtCd());
                
                context.put(IBusinessComponent.OPC_SBT_CD_KEY, opcSbtCd);

                if (conn == null) {
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(getFunctionName());
                    logHelper.setMessageId("LZ00112");
                    logHelper.writeLog();
                    throw new EscapeBusinessComponentException();
                }

                context.put(DB_CONNECTION_KEY, conn);

                bc = new TimerSchedulingBC(context);
                bc.action();

                // トランザクションをコミット
                conn.commit();

                // コミット済みフラグを設定
                wBlnCommitted = true;
                
                conn.close();
                conn = null;
            }
            // III-V1-5-1 追加終了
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
                    throw new EscapeBusinessComponentException();
                }
            }
            throw escEx;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(closeEx);
                    logHelper.writeLog();
                }
            }

            // 終了ログを出力します。
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setMessageId("LZ00107");
            infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
            infoLogHelper.writeLog();
        }

    }

}

/*
 * $Log: TimerSchedulingBT.java,v $
 * Revision 1.8  2017/06/29 05:31:07  chin
 * III-V1-5-1 変更 CDレビュー反映（インデント合わせ）
 *
 */
