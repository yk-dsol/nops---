package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.AbstractLogHelper;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報履歴情報を取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/09/06 CWK2-0144MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/09/06 内海 淳 CWK2-0144MA 対応
 */
public class SComWarningHistoryBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComWarningHistoryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴情報取得";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * メッセージ出力です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComWarningHistoryBC.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHintComment("SComWarningHistoryBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComWarningHistoryBC(BusinessComponentContext componentContext) {
            super(componentContext);
    }

    /**
     * <p>[概 要] 警報履歴情報を取得するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // BO定義
        SComWarningHistoryBO reqBO = null;
        SComWarningHistoryBO resBO = null;

        List result = null;

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);

            // 電文からリクエストBOを取得
            reqBO = (SComWarningHistoryBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // レスポンスBOのインスタンスを作成
            resBO = new SComWarningHistoryBO(reqBO);

            // 警報履歴テーブル検索をします。
            result = select(conn, reqBO);
            if (result.size() < 1) {
                // 検索結果が0件だったら、エラー
                // エラー電文
                resBO.setDialogMessageId(SEARCH_RESULT_ZERO);
                resBO.setProcessResult(ProcessResultConstants.ERROR);

                // エラー電文セット(コンポーネントコンテキスト)
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
                // 終了
                return;
            }

            // 結果をBOに設定します。
            setResult(resBO, result);
            // BusinessComponentContextにBOを登録します。
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 警報履歴情報を検索するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   DBコネクション
     * @param reqbo ビジネスオブジェクト
     * @return コレクション
     * @throws SQLException データベースアクセスエラー
     */
    private List select(DBConnection conn, SComWarningHistoryBO reqbo) throws SQLException {

        // SQLの戻り値を格納します。
        List result = null;

        // ヒント句の設定をします。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT);

        // where節です。
        WhereClause whereClause = new WhereClause();
        whereClause.clear();
        whereClause.longColumn("A_KEIHO_ID").equal(reqbo.getKeihoId());

        // select節です。
        SelectClause selClause = new SelectClause();
        selClause.clear();
        // SELECT文の項目です。
        selClause.column("A_KEIHO_ID");
        selClause.column("A_HE_HU_FLG");
        selClause.column("A_KHAFU_DT");
        selClause.column("A_SITEN_CD");
        selClause.column("A_SITEN_RID");
        selClause.column("A_EIGYO_CD");
        selClause.column("A_EIGYO_RID");
        selClause.column("A_SC_CD");
        selClause.column("A_SC_RID");
        selClause.column("A_BILL_ID");
        selClause.column("A_BILL_RID");
        selClause.column("A_BLRANK_CD");
        selClause.column("A_FLOOR_CD");
        selClause.column("A_FLOOR_NM");
        selClause.column("A_SOTI_ID");
        selClause.column("A_KSOUCHI_RID");
        selClause.column("A_SISNKAI_BK_RID");
        selClause.column("A_SISNKAI_SO_CD");
        selClause.column("A_SISNKAI_SO_RID");
        selClause.column("A_SISNJGHB_CD");
        selClause.column("A_SISNJGBU_CD");
        selClause.column("A_SISNJGSH_CD");
        selClause.column("A_SISNJGSH_RID");
        selClause.column("A_MB_FLG");
        selClause.column("A_KEIHOU_CD");
        selClause.column("A_KEIHOU_NM");
        selClause.column("A_KEIHOUSBT_CD");
        selClause.column("A_KEIHOUSBT_NM");
        selClause.column("A_TIKITANSISBT_CD");
        selClause.column("A_KEIHODT_SBT");
        selClause.column("A_KEIHO_SIBT_CD");
        selClause.column("A_KEIHO_SIST_CD");
        selClause.column("A_TAIOUBUNRUI_CD");
        selClause.column("A_TAIOUBUNRUI_NM");
        selClause.column("A_TIDENMSK_FLG");
        selClause.column("A_TIDENMATI_FLG");
        selClause.column("A_TIDENMSKC_FLG");
        selClause.column("A_KEIHO_MSK_FLG");
        selClause.column("A_KEIHO_MSKC_FLG");
        selClause.column("A_BKEI_FLG");
        selClause.column("A_SINSETU_FLG");
        selClause.column("A_RESIKEN_FLG");
        selClause.column("A_SIKEN_FLG");
        selClause.column("A_ENSIKEN_FLG");
        selClause.column("A_TUSHINC_FLG");
        selClause.column("A_HOUDENMATI_FLG");
        selClause.column("A_HOUDEN_FLG");
        selClause.column("A_TAIOCYU_FLG");
        selClause.column("A_YOKUKAISBT_CD");
        selClause.column("A_YOKUKAI_MDT");
        selClause.column("A_UNIT_SU");
        selClause.column("A_KYOYU_FLG");
        selClause.column("A_MIKAKU_FLG");
        selClause.column("A_GEN_ID");
        selClause.column("A_RECV_ID");
        selClause.column("A_SHINDAN_G");
        selClause.column("A_KEISOKU_GID");
        selClause.column("A_REC_TIMESTAMP");
        selClause.column("A_REC_UPDATE_ID");

        // 検索を実行します。
        result = (List)SimpleSQLExecuter.select(conn, "E_KEIHOR", selClause, whereClause, hintClauseSel);

        return result;
    }

    /**
     * <p>[概 要] 警報履歴情報を検索するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resbo レスポンスBO
     * @param result 検索結果のリスト
     */
    private void setResult(SComWarningHistoryBO resbo, List result) {

        // 検索結果結果を取得します。
        Iterator it = result.iterator();
        // 検索結果の詳細を格納します。
        HashMap data = null;

        while (it.hasNext()) {
            data = (HashMap)it.next();
            if (data.get("A_KEIHO_ID") != null) {
                resbo.setKeihoId(Long.parseLong(String.valueOf(data.get("A_KEIHO_ID"))));
            }
            if (data.get("A_HE_HU_FLG") != null) {
                resbo.setHeHuFlg(Integer.parseInt(String.valueOf(data.get("A_HE_HU_FLG"))));
            }
            if (data.get("A_KHAFU_DT") != null) {
                resbo.setKhafuDt((Timestamp)data.get("A_KHAFU_DT"));
            }
            if (data.get("A_SITEN_CD") != null) {
                resbo.setSitenCd(Integer.parseInt(String.valueOf(data.get("A_SITEN_CD"))));
            }
            if (data.get("A_SITEN_RID") != null) {
                resbo.setSitenRid(Long.parseLong(String.valueOf(data.get("A_SITEN_RID"))));
            }
            if (data.get("A_EIGYO_CD") != null) {
                resbo.setEigyoCd(Integer.parseInt(String.valueOf(data.get("A_EIGYO_CD"))));
            }
            if (data.get("A_EIGYO_RID") != null) {
                resbo.setEigyoRid(Long.parseLong(String.valueOf(data.get("A_EIGYO_RID"))));
            }
            if (data.get("A_SC_CD") != null) {
                resbo.setScCd(Integer.parseInt(String.valueOf(data.get("A_SC_CD"))));
            }
            if (data.get("A_SC_RID") != null) {
                resbo.setScRid(Long.parseLong(String.valueOf(data.get("A_SC_RID"))));
            }
            resbo.setBillId((String)data.get("A_BILL_ID"));
            if (data.get("A_BILL_RID") != null) {
                resbo.setBillRid(Long.parseLong(String.valueOf(data.get("A_BILL_RID"))));
            }
            if (data.get("A_BLRANK_CD") != null) {
                resbo.setBlrankCd(Integer.parseInt(String.valueOf(data.get("A_BLRANK_CD"))));
            }
            if (data.get("A_FLOOR_CD") != null) {
                resbo.setFloorCd(Integer.parseInt(String.valueOf(data.get("A_FLOOR_CD"))));
            }
            resbo.setFloorNm((String)data.get("A_FLOOR_NM"));
            resbo.setSotiId((String)data.get("A_SOTI_ID"));
            if (data.get("A_KSOUCHI_RID") != null) {
                resbo.setKsouchiRid(Long.parseLong(String.valueOf(data.get("A_KSOUCHI_RID"))));
            }
            if (data.get("A_SISNKAI_BK_RID") != null) {
                resbo.setSisnkaiBkRid(Long.parseLong(String.valueOf(data.get("A_SISNKAI_BK_RID"))));
            }
            if (data.get("A_SISNKAI_SO_CD") != null) {
                resbo.setSisnkaiSoCd(Integer.parseInt(String.valueOf(data.get("A_SISNKAI_SO_CD"))));
            }
            if (data.get("A_SISNKAI_SO_RID") != null) {
                resbo.setSisnkaiSoRid(Long.parseLong(String.valueOf(data.get("A_SISNKAI_SO_RID"))));
            }
            if (data.get("A_SISNJGHB_CD") != null) {
                resbo.setSisnjghbCd(Integer.parseInt(String.valueOf(data.get("A_SISNJGHB_CD"))));
            }
            if (data.get("A_SISNJGBU_CD") != null) {
                resbo.setSisnjgbuCd(Integer.parseInt(String.valueOf(data.get("A_SISNJGBU_CD"))));
            }
            if (data.get("A_SISNJGSH_CD") != null) {
                resbo.setSisnjgshCd(Integer.parseInt(String.valueOf(data.get("A_SISNJGSH_CD"))));
            }
            if (data.get("A_SISNJGSH_RID") != null) {
                resbo.setSisnjgshRid(Long.parseLong(String.valueOf(data.get("A_SISNJGSH_RID"))));
            }
            //CWK2-0144MA 修正開始
            //if (data.get("A_SISNJGSH_RID") != null) {
            //    resbo.setMbFlg(Integer.parseInt(String.valueOf(data.get("A_SISNJGSH_RID"))));
            //}
            if (data.get("A_MB_FLG") != null) {
                resbo.setMbFlg(Integer.parseInt(String.valueOf(data.get("A_MB_FLG"))));
            }
            //CWK2-0144MA 修正終了
            if (data.get("A_KEIHOU_CD") != null) {
                resbo.setKeihouCd(Integer.parseInt(String.valueOf(data.get("A_KEIHOU_CD"))));
            }
            resbo.setKeihouNm((String)data.get("A_KEIHOU_NM"));
            if (data.get("A_KEIHOUSBT_CD") != null) {
                resbo.setKeihousbtCd(Integer.parseInt(String.valueOf(data.get("A_KEIHOUSBT_CD"))));
            }
            resbo.setKeihousbtNm((String)data.get("A_KEIHOUSBT_NM"));
            if (data.get("A_TIKITANSISBT_CD") != null) {
                resbo.setTikitansisbtCd(Integer.parseInt(String.valueOf(data.get("A_TIKITANSISBT_CD"))));
            }
            if (data.get("A_KEIHODT_SBT") != null) {
                resbo.setKeihodtSbt(Integer.parseInt(String.valueOf(data.get("A_KEIHODT_SBT"))));
            }
            if (data.get("A_KEIHO_SIBT_CD") != null) {
                resbo.setKeihoSibtCd(Integer.parseInt(String.valueOf(data.get("A_KEIHO_SIBT_CD"))));
            }
            if (data.get("A_KEIHO_SIST_CD") != null) {
                resbo.setKeihoSistCd(Integer.parseInt(String.valueOf(data.get("A_KEIHO_SIST_CD"))));
            }
            if (data.get("A_TAIOUBUNRUI_CD") != null) {
                resbo.setTaioubunruiCd(Integer.parseInt(String.valueOf(data.get("A_TAIOUBUNRUI_CD"))));
            }
            resbo.setTaioubunruiNm((String)data.get("A_TAIOUBUNRUI_NM"));
            if (data.get("A_TIDENMSK_FLG") != null) {
                resbo.setTidenmskFlg(Integer.parseInt(String.valueOf(data.get("A_TIDENMSK_FLG"))));
            }
            if (data.get("A_TIDENMATI_FLG") != null) {
                resbo.setTidenmatiFlg(Integer.parseInt(String.valueOf(data.get("A_TIDENMATI_FLG"))));
            }
            if (data.get("A_TIDENMSKC_FLG") != null) {
                resbo.setTidenmskcFlg(Integer.parseInt(String.valueOf(data.get("A_TIDENMSKC_FLG"))));
            }
            if (data.get("A_KEIHO_MSK_FLG") != null) {
                resbo.setKeihoMskFlg(Integer.parseInt(String.valueOf(data.get("A_KEIHO_MSK_FLG"))));
            }
            if (data.get("A_KEIHO_MSKC_FLG") != null) {
                resbo.setKeihoMskcFlg(Integer.parseInt(String.valueOf(data.get("A_KEIHO_MSKC_FLG"))));
            }
            if (data.get("A_BKEI_FLG") != null) {
                resbo.setBkeiFlg(Integer.parseInt(String.valueOf(data.get("A_BKEI_FLG"))));
            }
            if (data.get("A_SINSETU_FLG") != null) {
                resbo.setSinsetuFlg(Integer.parseInt(String.valueOf(data.get("A_SINSETU_FLG"))));
            }
            if (data.get("A_RESIKEN_FLG") != null) {
                resbo.setResikenFlg(Integer.parseInt(String.valueOf(data.get("A_RESIKEN_FLG"))));
            }
            if (data.get("A_SIKEN_FLG") != null) {
                resbo.setSikenFlg(Integer.parseInt(String.valueOf(data.get("A_SIKEN_FLG"))));
            }
            if (data.get("A_ENSIKEN_FLG") != null) {
                resbo.setEnsikenFlg(Integer.parseInt(String.valueOf(data.get("A_ENSIKEN_FLG"))));
            }
            if (data.get("A_TUSHINC_FLG") != null) {
                resbo.setTushincFlg(Integer.parseInt(String.valueOf(data.get("A_TUSHINC_FLG"))));
            }
            if (data.get("A_HOUDENMATI_FLG") != null) {
                resbo.setHoudenmatiFlg(Integer.parseInt(String.valueOf(data.get("A_HOUDENMATI_FLG"))));
            }
            if (data.get("A_HOUDEN_FLG") != null) {
                resbo.setHoudenFlg(Integer.parseInt(String.valueOf(data.get("A_HOUDEN_FLG"))));
            }
            if (data.get("A_TAIOCYU_FLG") != null) {
                resbo.setTaiocyuFlg(Integer.parseInt(String.valueOf(data.get("A_TAIOCYU_FLG"))));
            }
            if (data.get("A_YOKUKAISBT_CD") != null) {
                resbo.setYokukaisbtCd(Integer.parseInt(String.valueOf(data.get("A_YOKUKAISBT_CD"))));
            }
            if (data.get("A_YOKUKAI_MDT") != null) {
                resbo.setYokukaiMdt((Timestamp)data.get("A_YOKUKAI_MDT"));
            }
            if (data.get("A_UNIT_SU") != null) {
                resbo.setUnitSu(Integer.parseInt(String.valueOf(data.get("A_UNIT_SU"))));
            }
            if (data.get("A_KYOYU_FLG") != null) {
                resbo.setKyoyuFlg(Integer.parseInt(String.valueOf(data.get("A_KYOYU_FLG"))));
            }
            if (data.get("A_MIKAKU_FLG") != null) {
                resbo.setMikakuFlg(Integer.parseInt(String.valueOf(data.get("A_MIKAKU_FLG"))));
            }
            if (data.get("A_GEN_ID") != null) {
                resbo.setGenId(Long.parseLong(String.valueOf(data.get("A_GEN_ID"))));
            }
            if (data.get("A_RECV_ID") != null) {
                resbo.setGenId(Long.parseLong(String.valueOf(data.get("A_RECV_ID"))));
            }
            resbo.setShindanG((String)data.get("A_SHINDAN_G"));
            if (data.get("A_KEISOKU_GID") != null) {
                resbo.setGenId(Long.parseLong(String.valueOf(data.get("A_KEISOKU_GID"))));
            }
            if (data.get("A_REC_TIMESTAMP") != null) {
                resbo.setRecTimestamp((Timestamp)data.get("A_REC_TIMESTAMP"));
            }
            resbo.setRecUpdateId((String)data.get("A_REC_UPDATE_ID"));
        }
    }

    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     * @param msgValues ログ出力編集パラメータ
     */
    private void writeLog(BusinessComponentContext context, int logLevel, String msgId, Object[] msgValues) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        AbstractLogHelper logHelper = null;
        if (logLevel == MessageHandler.FATAL) {
            logHelper = new FatalErrorLogHelper();
        } else if (logLevel == MessageHandler.ERROR) {
            logHelper = new ErrorLogHelper();
        } else if (logLevel == MessageHandler.WARNING) {
            logHelper = new WarningLogHelper();
        } else if (logLevel == MessageHandler.INFO) {
            logHelper = new InformationLogHelper();
        } else {
            return;
        }
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        if (msgValues != null) {
            logHelper.setMessageValues(msgValues);
        }
        logHelper.writeLog();
    }
    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     */
    private void writeLog(BusinessComponentContext context, int logLevel, String msgId) {
        writeLog(context, logLevel, msgId, null);
    }
}

/*
 * $Log: SComWarningHistoryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
