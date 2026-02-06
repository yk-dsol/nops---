package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

import java.sql.SQLException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SystemAlarmTestInitInfoGetReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SknjisNmInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SknKekkaNmInfoBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 画面初期情報取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/25 CWK2-0131 SI4 対応。</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/04/25 梅崎 聡 CWK2-0131 SI4 故障対応
 * @author 2007/11/08 原口 雅則 v3_1-56 変更
 */
public class SystemAlarmTestInitInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestInitInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SystemAlarmTestInitInfoGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "画面初期情報取得処理ビジネスコンポネント";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SystemAlarmTestInitInfoGetBC";

    /**
     * 試験結果取得タイマ時間が該当データなしの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CE01004 = "CE01004";

    /**
     * 試験結果待ちタイマ時間が該当データなしの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CE01005 = "CE01005";

    // CWK2-0131 SI4 追加開始
    /**
     * 旧B系結果確認待ちタイマ時間が該当データなしの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CE01010 = "CE01010";
    // CWK2-0131 SI4 追加終了

    // v3_1-56 追加開始
    /**
     * 日付有効範囲設定値が該当データなしの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CE01011 = "CE01011";
    // v3_1-56 追加終了

    /**
     * 試験結果取得のコード値です。
     */
    private static final String CODE_VALUE_TESTRSLTGET = "51";

    /**
     * 試験結果待ちのコード値です。
     */
    private static final String CODE_VALUE_TESTRSLTWAIT = "52";

    // CWK2-0131 SI4 追加開始
    /**
     * 旧Ｂ系結果確認待ちのコード値です。
     */
    private static final String CODE_VALUE_OLDBRSLTWAIT = "53";
    // CWK2-0131 SI4 追加終了

    // v3_1-56 追加開始
    /**
     * 日付有効範囲設定値のコード値です。
     */
    private static final String CODE_DATE_EFFECTIVE_RANGE = "1";
    // v3_1-56 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public SystemAlarmTestInitInfoGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 画面初期情報取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        try {

            if (MHH.isDebug()) {
                MHH.debug("画面初期情報取得処理ビジネスコンポネント開始");
            }

            // 画面初期情報取得応答電文取得
            SystemAlarmTestInitInfoGetReplyMsgBO responseBO = (SystemAlarmTestInitInfoGetReplyMsgBO) context
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context
                            .get(DB_CONNECTION_KEY);


            int timerTm;
            // 汎用コードマスタから試験結果取得タイマ時間を取得
            timerTm = MultipurpCodeManager.getTimerProperty(conn,
                            MultipurpCodeManager.CONTROL_FUNC_GET_INTERVAL,
                            CODE_VALUE_TESTRSLTGET,
                            MultipurpCodeManager.CODE_PROP1,
                            -1);

            if (MHH.isDebug()) {
                MHH.debug("試験結果取得タイマ時間取得 結果 [" + timerTm + "]");
            }

            if (timerTm == -1) {
                // 試験結果取得タイマ時間取得結果が整数値以外の場合

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CE01004);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CE01004));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }

            // 試験結果取得タイマ時間を設定
            responseBO.setSknKekkaGetTimerTm(timerTm);


            // 汎用コードマスタから試験結果待ちタイマ時間を取得
            timerTm = MultipurpCodeManager.getTimerProperty(conn,
                            MultipurpCodeManager.CONTROL_FUNC_GET_INTERVAL,
                            CODE_VALUE_TESTRSLTWAIT,
                            MultipurpCodeManager.CODE_PROP1,
                            -1);

            if (MHH.isDebug()) {
                MHH.debug("試験結果待ちタイマ時間取得 結果 [" + timerTm + "]");
            }

            if (timerTm == -1) {
                // 試験結果待ちタイマ時間取得結果が整数値以外の場合

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CE01005);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CE01005));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }

            // 試験結果待ちタイマ時間を設定
            responseBO.setSknKekkaMatiTimerTm(timerTm);


            // CWK2-0131 SI4 追加開始
            // 汎用コードマスタから旧B系結果確認待ちタイマ時間を取得
            timerTm = MultipurpCodeManager.getTimerProperty(conn,
                            MultipurpCodeManager.CONTROL_FUNC_GET_INTERVAL,
                            CODE_VALUE_OLDBRSLTWAIT,
                            MultipurpCodeManager.CODE_PROP1,
                            -1);

            if (MHH.isDebug()) {
                MHH.debug("旧B系結果確認待ちタイマ時間取得 結果 [" + timerTm + "]");
            }

            if (timerTm == -1) {
                // 旧B系結果確認待ちタイマ時間取得結果が整数値以外の場合

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CE01010);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CE01010));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }

            // 旧B系結果確認待ちタイマ時間を設定
            responseBO.setOldBKekkaMatiTimerTm(timerTm);
            // CWK2-0131 SI4 追加終了

            // v3_1-56 追加開始
            // 汎用コードマスタから日付有効範囲設定値を取得
            timerTm = MultipurpCodeManager.getTimerProperty(conn,
                    MultipurpCodeManager.DATE_EFFECTIVE_RANGE_SETUP_VAL,
                    CODE_DATE_EFFECTIVE_RANGE,
                    MultipurpCodeManager.CODE_PROP1,
                    -1);

            if (MHH.isDebug()) {
                MHH.debug("日付有効範囲設定値取得 結果 [" + timerTm + "]");
            }

            if (timerTm == -1) {
                // 日付有効範囲設定値が整数値以外の場合

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CE01011);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CE01011));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }

            // 日付有効範囲設定値を設定
            responseBO.setDateEffectiveRangeSetupVal(timerTm);
            // v3_1-56 追加終了

            // 試験結果名称情報 取得
            Collection result = selectNameInfo(conn, MultipurpCodeManager.TEST_RESULT);

            // 試験結果名称情報件数を設定
            responseBO.setSknKekkaNmInfoNum(result.size());

            SknKekkaNmInfoBO[] sknKekkaNmInfoBO;
            if (result.size() > 0) {
                sknKekkaNmInfoBO = new SknKekkaNmInfoBO[result.size()];
                Iterator it = result.iterator();
                int i = 0;
                while (it.hasNext()) {
                    HashMap data = (HashMap) it.next();
                    SknKekkaNmInfoBO bo = new SknKekkaNmInfoBO();
                    try {
                        bo.setSknKekkaCd(Integer.parseInt((String)data.get("A_CODE_PROP")));
                    } catch (NumberFormatException e) {
                        bo.setSknKekkaCd(NullValueConstants.INT_NULL);
                    }
                    bo.setMnSknKekkaNm((String)data.get("A_CODE_PROP1"));
                    bo.setMjSknKekkaNm((String)data.get("A_CODE_PROP2"));
                    sknKekkaNmInfoBO[i++] = bo;
                }
                // 試験結果名称情報を設定
                responseBO.setSknKekkaNmInfoBO(sknKekkaNmInfoBO);
            }


            // 試験状態名称情報 取得
            result = selectNameInfo(conn, MultipurpCodeManager.TEST_STATUS);

            // 試験状態名称情報件数を設定
            responseBO.setSknjisNmInfoNum(result.size());

            SknjisNmInfoBO[] sknjisNmInfoBO;
            if (result.size() > 0) {
                sknjisNmInfoBO = new SknjisNmInfoBO[result.size()];
                Iterator it = result.iterator();
                int i = 0;
                while (it.hasNext()) {
                    HashMap data = (HashMap) it.next();
                    SknjisNmInfoBO bo = new SknjisNmInfoBO();
                    bo.setSknjisCd((String)data.get("A_CODE_PROP"));
                    bo.setSknjisNm((String)data.get("A_CODE_PROP1"));
                    sknjisNmInfoBO[i++] = bo;
                }
                // 試験状態名称情報を設定
                responseBO.setSknjisNmInfoBO(sknjisNmInfoBO);
            }

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException("SQLException", e);
        }

        if (MHH.isDebug()) {
            MHH.debug("画面初期情報取得処理ビジネスコンポネント終了");
        }
    }


    /**
     * <p>[概 要] 名称情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param multcodeId 汎用コードＩＤ
     * @return Collection オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Collection selectNameInfo(DBConnection conn, String multcodeId) throws SQLException {

        HintClause hint = new HintClause();
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause ordClause = new OrderByClause();

        // ヒント句の設定
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        // 項目
        selClause.column("A_CODE_PROP");
        selClause.column("A_CODE_PROP1");
        selClause.column("A_CODE_PROP2");

        // 検索条件
        where.stringColumn("A_MULTCODE_ID").equal(multcodeId);
        where.timestampColumn("A_YUKO_FROM_DT").lessThanEqualSysdate();
        where.timestampColumn("A_YUKO_END_DT").greaterThanSysdate();

        // ソート順
        ordClause.column("A_CODE_PROP").asc();

        // 処理実行
        return SimpleSQLExecuter.select(conn, "E_MULTIPURP_CODE",
                                selClause, where, ordClause, hint);

    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }
}

/*
 * $Log: SystemAlarmTestInitInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */