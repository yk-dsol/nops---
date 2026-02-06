package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.battmeasinfoget;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
// III-V1-5-1 追加開始
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
// III-V1-5-1 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.OpeChgUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 蓄電池計測情報取得スケジュール登録処理のトランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/11/01 v3_1-437 新規。<br>
 *            2017/06/21 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2007,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 2007/11/01 野崎 啓史 初版
 * @author 2017/06/21 陳 ろ III-V1-5-1 変更
 */
public class BattMeasInfoGetScdulEntryBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BattMeasInfoGetScdulEntryBT.java,v 1.6 2017/06/28 04:21:03 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池計測情報取得スケジュール登録処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(BattMeasInfoGetScdulEntryBT.class);

    // III-V1-5-1 追加開始
    /**
     * 東のコミット済みフラグ
     */
    private boolean eBlnCommitted = false;

    /**
     * 西のコミット済みフラグ
     */
    private boolean wBlnCommitted = false;
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BattMeasInfoGetScdulEntryBT() {
    }

    /**
     * <p>[概 要] 蓄電池計測情報取得スケジュール登録処理のトランザクションを管理します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/21 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        OpeChgUtil.writeDebugLog(MHH, "▲" + FUNCTION_NAME + " 開始▲");

        // III-V1-5-1 追加開始
        // DB障害によるリトライ時の場合
        if (dbProblemRetryFlg) {
            // リトライ不可の場合
            if (eBlnCommitted && wBlnCommitted) {
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LA00014");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setMessageId("LA00013");
            logHelper.writeLog();
        }
        // III-V1-5-1 追加終了

        // III-V1-5-1 削除開始
        //Integer opcSbtCd =
            //(Integer)context.get(IBusinessComponent.OPC_SBT_CD_KEY);

        //OpeChgUtil.writeDebugLog(MHH, "◇東西OPC識別CD◇OpcSbtCd = " + opcSbtCd.intValue());
        // III-V1-5-1 削除終了

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        // III-V1-5-1 追加開始
        int opcSbtCd = NullValueConstants.INT_NULL;
        IBusinessComponent bc = null;
        // III-V1-5-1 追加終了
        try {
            // III-V1-5-1 追加開始
            if(!eBlnCommitted) {
                if (MHH.isDebug()) {
                    MHH.debug("東の処理を実行します。");
                }
                // 東の東西ＯＰＣ識別ＣＤとＤＢコネクションの取得
                opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
                OpeChgUtil.writeDebugLog(MHH, "◇東西OPC識別CD◇OpcSbtCd = " + opcSbtCd);
                context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(opcSbtCd));
                // III-V1-5-1 追加終了
                // III-V1-5-1 変更行
                //conn = dscProxy.getDBConnection(opcSbtCd.intValue());
                conn = dscProxy.getDBConnection(opcSbtCd);

                if (conn == null) {
                    OpeChgUtil.writeConnErrLog(FUNCTION_NAME, null);
                    throw new EscapeBusinessComponentException();
                }
                context.put(DB_CONNECTION_KEY, conn);

                // 東の蓄電池計測情報取得スケジュール登録処理
                // III-V1-5-1 変更行
                //IBusinessComponent bc = new BattMeasInfoGetScdulEntryBC(context);
                bc = new BattMeasInfoGetScdulEntryBC(context);
                bc.action();

                conn.commit();
                // III-V1-5-1 追加開始
                // コミット済みフラグを設定
                eBlnCommitted = true;
                conn.close();
                conn = null;
            }

            if(!wBlnCommitted) {
                if (MHH.isDebug()) {
                    MHH.debug("西の処理を実行します。");
                }
                // 西の東西ＯＰＣ識別ＣＤとＤＢコネクションの取得
                opcSbtCd = dscProxy.getSecondaryOpcSbtCd();
                OpeChgUtil.writeDebugLog(MHH, "◇東西OPC識別CD◇OpcSbtCd = " + opcSbtCd);
                context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(opcSbtCd));
                conn = dscProxy.getDBConnection(opcSbtCd);
                
                if (conn == null) {
                    OpeChgUtil.writeConnErrLog(FUNCTION_NAME, null);
                    throw new EscapeBusinessComponentException();
                }
                context.put(DB_CONNECTION_KEY, conn);

                // 西の蓄電池計測情報取得スケジュール登録処理
                bc = new BattMeasInfoGetScdulEntryBC(context);
                bc.action();

                conn.commit();
                // コミット済みフラグを設定
                wBlnCommitted = true;

                conn.close();
                conn = null;
            }
            // III-V1-5-1 追加終了
            OpeChgUtil.writeDebugLog(MHH, "▼" + FUNCTION_NAME + " 終了▼");

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    OpeChgUtil.writeReleaseFailLog(FUNCTION_NAME, null, e);
                }
            }
        }
    }

    /**
     * <p>[概 要] 実行機能名を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}
/*
 * $Log: BattMeasInfoGetScdulEntryBT.java,v $
 * Revision 1.6  2017/06/28 04:21:03  chin
 * III-V1-5-1 変更 CDレビュー反映（debuglog追加）
 *
 */
