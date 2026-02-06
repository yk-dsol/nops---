package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 同時実行要求数チェック処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/10 CWK2-0011 SP 新規。</p>
 * <p>[履 歴] 2006/05/03 CWK2-0023 SP 対応。</p>
 * <p>[履 歴] 2006/05/30 CWK2-0097 PT2 対応。</p>
 * <p>[履 歴] 2007/11/05 v3_2-35 変更。</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/10 野崎 啓史 初版
 * @author 2006/05/03 野崎 啓史 CWK2-0023 SP 機能改善
 * @author 2006/05/30 野崎 啓史 CWK2-0097 PT2 バグ修正
 * @author 2007/11/05 野崎 啓史 v3_2-35 変更
 */

public class SimExeReqCheckBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SimExeReqCheckBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "同時実行要求数チェック処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SimExeReqCheckBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(SimExeReqCheckBC.class);

    /**
     * 定間隔計測同時実行数の汎用マスタコード値です。
     */
    private static final String REGINTMEAS = "1";

    /**
     * 定間隔計測同時実行数（遠隔制御）の汎用マスタコード値です。
     */
    private static final String REGINTMEAS_REM = "2";

    /**
     * 運転状態同時実行数の汎用マスタコード値です。
     */
    private static final String OPESTAT = "3";

    /**
     * 運転状態同時実行数（遠隔制御）の汎用マスタコード値です。
     */
    private static final String OPESTAT_REM = "4";

    /**
     * 定間隔計測同時実行数のデフォルト値です。
     */
    private static final String[] DEF_LIM_REGINTMEAS = {"200", "200"};

    /**
     * 定間隔計測同時実行数（遠隔制御）のデフォルト値です。
     */
    private static final String[] DEF_LIM_REGINTMEAS_REM = {"100", null};

    /**
     * 運転状態同時実行数のデフォルト値です。
     */
    private static final String[] DEF_LIM_OPESTAT = {"200", "200"};

    /**
     * 運転状態同時実行数（遠隔制御）のデフォルト値です。
     */
    private static final String[] DEF_LIM_OPESTAT_REM = {"200", null};

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SimExeReqCheckBC(BusinessComponentContext context) {
        super(context);

    }

    /**
     * <p>[概 要] 同時実行要求数チェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        SimExeReqCheckBO reqBo = (SimExeReqCheckBO)context.get(SimExeReqCheckBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("＿▲ " + FUNCTION_NAME + " 開始 ▲＿");
            MHH.debug("同時実行要求数チェック要求：" + reqBo);
        }

        try {
            // 激甚状態のチェックを行なう
            int gekijinFlg = OpcStateManager.getGekijinFlg(conn, reqBo.getOpcSbtCd());
            reqBo.setGekijinFlg(gekijinFlg);

            if (gekijinFlg == NullValueConstants.INT_NULL) {

                if (MHH.isDebug()) {
                    MHH.debug("[異常]激甚状態が取得できませんでした。" + gekijinFlg);
                }
                // チェック応答内容に異常を設定する
                reqBo.setChkResult(SimExeReqCheckBO.ERROR);
                return;
            }

            // 汎用コードマスタから制限値を取得する
            String[] codeProp = multipurpCodeGet(conn, reqBo);

            // 表示制限数に設定があり、同時実行要求数チェック・保守支援Web識別が"保守支援Web以外"の場合
            if (codeProp[1] != null
                    // v3_2-35 追加行
                    && reqBo.getDispLimChkFlg() == SimExeReqCheckBO.DISPLAY_LIMIT_CHECK
                    && reqBo.getHwebFlg() != HWebFlgConstants.FLAG_ON) {

                // 表示数制限チェックを行なう
                List lst = (List)new SimExeDispGetDAO(null).select(conn, reqBo);
                if (new Integer(codeProp[1]).intValue() < ((Integer)lst.get(0)).intValue() + 1) {

                    if (MHH.isDebug()) {
                        MHH.debug("[異常]表示数制限エラー：" + codeProp[1] + " < " + (((Integer)lst.get(0)).intValue() + 1));
                    }
                    // チェック内容に「10:表示数制限エラー」を設定する
                    reqBo.setChkResult(SimExeReqCheckBO.DISPLAY_LIMIT_ERROR);
                    return;
                }
            }

            // 要求制限数に設定がある場合
            if (codeProp[0] != null) {

                // 要求数制限チェックを行なう
                List lst = (List)new SimExeReqGetDAO(null).select(conn, reqBo);
                if (new Integer(codeProp[0]).intValue() < ((Integer)lst.get(0)).intValue() + 1) {

                    if (MHH.isDebug()) {
                        MHH.debug("[異常]要求制限エラー：" + codeProp[0] + " < " + (((Integer)lst.get(0)).intValue() + 1));
                    }
                    // チェック内容に「11:要求数制限エラー」を設定する
                    reqBo.setChkResult(SimExeReqCheckBO.REQUEST_LIMIT_ERROR);
                    return;
                }
            }

            // 正常を設定して処理を終了する
            if (MHH.isDebug()) {
                MHH.debug("[正常]正常終了");
            }
            reqBo.setChkResult(SimExeReqCheckBO.PROCRESULT_NORMAL);

        } catch (SQLException e) {
            // DBアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);

        } finally {

            if (MHH.isDebug()) {
                MHH.debug("応答内容：" + reqBo.getChkResult());
                MHH.debug("￣▼ " + FUNCTION_NAME + " 終了 ▼￣");
            }
        }
    }

    /**
     * <p>[概 要] 汎用コードマスタから制限数を取得します。</p>
     * <p>[詳 細] DBにデータが存在しない場合はデフォルト値を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo ビジネスオブジェクト
     * @return 要求制限数, 表示制限数
     * @throws SQLException DBアクセスエラー
     */
    private String[] multipurpCodeGet(DBConnection conn, SimExeReqCheckBO reqBo) throws SQLException {

        // 返却する制限数のリスト
        String[] limit = new String[2];

        String codeProp = null;

        // 汎用コードマスタ検索条件のコード値と制限数のデフォルト値を設定
        if (reqBo.getYoukyuSbt() == YoukyuSbtConstants.REG_INT_MEASUREMENT) {
            if (reqBo.getYoukyupId() == NullValueConstants.LONG_NULL) {
                codeProp = REGINTMEAS;
                limit = DEF_LIM_REGINTMEAS;
            } else {
                codeProp = REGINTMEAS_REM;
                limit = DEF_LIM_REGINTMEAS_REM;
            }
        } else if (reqBo.getYoukyuSbt() == YoukyuSbtConstants.OPE_STATE_INFO_COLLECT) {
            if (reqBo.getYoukyupId() == NullValueConstants.LONG_NULL) {
                codeProp = OPESTAT;
                limit = DEF_LIM_OPESTAT;
            } else {
                codeProp = OPESTAT_REM;
                limit = DEF_LIM_OPESTAT_REM;
            }
        }

        // 汎用コードマスタ管理クラスを使用してコード属性1,コード属性2を取得
        Iterator multiIt =
            MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.MAX_SIM_SCDUL, codeProp);
        if (multiIt != null && multiIt.hasNext()) {
            HashMap data = (HashMap) multiIt.next();
            limit[0] = (String) data.get(MultipurpCodeManager.CODE_PROP1);
            limit[1] = (String) data.get(MultipurpCodeManager.CODE_PROP2);
        }

        if (MHH.isDebug()) {
            MHH.debug("＊要求制限数 = " + limit[0] + ", 表示制限数 = " + limit[1]);
        }

        return limit;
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
 * $Log: SimExeReqCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */