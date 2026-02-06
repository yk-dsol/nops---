package jp.co.ntt_f.ops.mediation.common.bizcomponent.measinfogetchg;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// CWK2-0154MA 修正開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWK2-0154MA 修正終了
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.util.misc.MeasValChgGet;
// CWK2-0154MA 削除行
//import jp.co.ntt_f.ops.message.eis.common.items.MeasInfo;
import jp.co.ntt_f.ops.message.eis.node.items.Hosei;
import jp.co.ntt_f.ops.message.eis.node.items.Keisoku;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuErrCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutaniCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutansisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.Kyokusei;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 計測情報取得変換ビジネスコンポーネントです。</p>
 * <p>[詳 細] 計測情報取得変換処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/13 CWK2-0015 PT3 対応。
 *            2006/09/06 CWK2-0154 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/07/13 伊藤 正顕 CWK2-0015 PT3 故障改修
 * @author 2006/09/06 野崎 啓史 CWK2-0154 MA 故障対応
 */
public class MeasInfoGetChgBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoGetChgBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "計測情報取得変換処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MeasInfoGetChgBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "MeasInfoGetChgBC";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * DB 検索結果なしのメッセージ ID です。
     */
    private static final String ERR_DB = "LZ00108";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasInfoGetChgBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MeasInfoGetChgBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 計測情報取得変換処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 計測情報取得変換処理に失敗した場合
     * @throws EscapeBusinessComponentException 計測情報取得変換処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 計測情報取得変換要求電文取得
        MeasInfoGetChgReqBO req = (MeasInfoGetChgReqBO) context.get(MeasInfoGetChgReqBO.PARAM_KEY);

        try {
            // DB コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 計測情報取得
            MeasInfoGetBO measInfoGetBO = new MeasInfoGetBO();
            measInfoGetBO.setXferId(req.getXferId());
            if (MHH.isDebug()) {
                MHH.debug("計測情報取得条件：" + measInfoGetBO.toString());
            }

            MeasInfoGetDAO measInfoGetDAO = new MeasInfoGetDAO(req.getUserId());

            // 検索結果は複数レコード
            List rsltList = (List) measInfoGetDAO.select(conn, measInfoGetBO);

            MeasInfoGetBO record = null;
            String measVal;
            BigDecimal chgaftermeasval; // 端子変換後の計測値
            byte keisokuErrCd = 0; // 計測値エラーコード

            // 計測内容繰り返し部のリスト
            MeasInfoGetChgReplyGroupList replyGroupList = new MeasInfoGetChgReplyGroupList();

            // 取得レコードが0件の場合
            if (rsltList.size() == 0) {
                // 該当データ無しの場合エラーログを出力
                writeDBErrorLog(FUNCTION_NAME,
                                req.getUserId(),
                                "E_KEISOKU",
                                "A_XFER_ID = " + req.getXferId());

                // EscapeBusinessComponentExceptionは、スローしません。
                // 処理を継続します。
            }
            // 検索結果レコードごと(計測端子番号ごと)の処理
            for (int i = 0; i < rsltList.size(); i++) {

                record = (MeasInfoGetBO) rsltList.get(i);
                if (MHH.isDebug()) {
                    MHH.debug("計測情報：" + record.toString());
                }

                // 計測情報取得変換応答電文編集
                MeasInfoGetChgReplyGroup replyGroup = new MeasInfoGetChgReplyGroup();

                String strChgaftermeasval = null;
                if (req.getProcResult().isNormal()) {
                    // 正常応答時

                    if (record.getKeisokuno() <= req.getMeasInfoList().size()) {
                        // 計測情報が通知された場合

                        measVal = req.getMeasInfoList().get(record.getKeisokuno() - 1).toString();
                        if (MHH.isDebug()) {
                            MHH.debug("計測端子番号： " + (record.getKeisokuno())
                                      + ", 計測情報： " + measVal);
                        }

                        // 計測端子変換取得
                        MeasValChgGet measValChg = new MeasValChgGet();
                        // 計測値エラーコード
                        keisokuErrCd = (byte) measValChg.chgMeasInfo(record
                                        .getKeisokutansisbtCd(), record.getBairitu(),
                                        record.getHosei(), record.getKyokusei(), measVal);
                        // 変換後計測値
                        chgaftermeasval = measValChg.getchgaftermeasval();
                        if (chgaftermeasval != null) {
                            strChgaftermeasval = chgaftermeasval.toString();
                        }

                        // 計測情報取得変換応答電文に項目を設定
                        // 計測値
                        replyGroup.setKeisoku(new Keisoku(strChgaftermeasval));
                        // 計測値エラーコード
                        replyGroup.setKeisokuErrCd(new KeisokuErrCd(keisokuErrCd));

                    } else {
                        // 計測情報が通知されなかった場合

                        if (MHH.isDebug()) {
                            MHH.debug("計測端子番号： " + (record.getKeisokuno())
                                                        + ", 計測情報通知なし");
                        }
                        // 計測情報取得変換応答電文に項目を設定
                        // 計測値
                        //CWK2-0015PT2 修正開始
                        //replyGroup.setKeisoku(new Keisoku("0"));
                        MeasValChgGet measValChg = new MeasValChgGet();
                        measValChg.chgMeasInfo(record
                                .getKeisokutansisbtCd(), record.getBairitu(),
                                record.getHosei(), record.getKyokusei(), "0");
                        chgaftermeasval = measValChg.getchgaftermeasval();
                        if (chgaftermeasval != null) {
                            strChgaftermeasval = chgaftermeasval.toString();
                        }
                        replyGroup.setKeisoku(new Keisoku(strChgaftermeasval));
                        //CWK2-0015PT2 修正終了
                        // 計測値エラーコード
                        replyGroup.setKeisokuErrCd(new KeisokuErrCd(
                                        (byte) KeisokuErrCdConstants.NORMAL));
                    }
                } else if (req.getProcResult().isAbnormal()) {
                    // NG 応答時

                    // 計測値エラーコード
                    replyGroup.setKeisokuErrCd(new KeisokuErrCd(
                                    (byte) KeisokuErrCdConstants.COMMUNICATION_TROUBLE));
                }

                // 監視装置 ID
                replyGroup.setSotiId(new SotiId(record.getSotiId()));
                // 計測内容 CD
                replyGroup.setKeisokuCd(new KeisokuCd(record.getKeisokuCd()));
                // 計測単位 CD
                replyGroup.setKeisokutaniCd(new KeisokutaniCd((short) record.getKeisokutaniCd()));
                // 計測端子種別 CD
                replyGroup.setKeisokutansisbtCd(new KeisokutansisbtCd((byte) record
                                .getKeisokutansisbtCd()));
                // 補正値
                replyGroup.setHosei(new Hosei(record.getHosei().toString()));
                // 極性
                replyGroup.setKyokusei(new Kyokusei(record.getKyokusei()));

                // リストに追加
                replyGroupList.add(replyGroup);
            }

            // 計測情報取得変換応答電文
            MeasInfoGetChgReplyBO reply = new MeasInfoGetChgReplyBO();
            reply.setGroupList(replyGroupList);

            // CWK2-0154MA 削除開始
            //// レコードが取得されたかどうかのチェック
            //for (int i = 0; i < req.getMeasInfoList().size(); i++) {
            //    boolean getFlg = false;
            //    int keisokuno = 0;
            //    if (((MeasInfo) req.getMeasInfoList().get(i)).isAvailable()) {
            //        for (int j = 0; j < rsltList.size(); j++) {
            //            keisokuno = ((MeasInfoGetBO) rsltList.get(j)).getKeisokuno();
            //            if ((i + 1) == keisokuno) {
            //                getFlg = true;
            //                break;
            //            }
            //        }
            //        if (!getFlg) {
            //            // 該当データ無しの場合エラーログを出力
            //            writeDBErrorLog(FUNCTION_NAME,
            //                            req.getUserId(),
            //                            "E_KEISOKU, E_KEISOKU_TANI",
            //                            "A_XFER_ID = " + req.getXferId()
            //                            + ", A_KEISOKU_NO = " + (i + 1));
            //            // EscapeBusinessComponentExceptionは、スローしません。
            //            // 処理を継続します。
            //        }
            //    }
            //}
            // CWK2-0154MA 削除終了

            if (MHH.isDebug()) {
                MHH.debug("計測情報取得変換応答電文：" + reply.toString());
            }
            // コンテキストにセット
            context.put(MeasInfoGetChgReplyBO.PARAM_KEY, reply);
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] DB検索結果がない場合のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザ ID
     * @param table テーブル名
     * @param key 検索キー
     */
    private static void writeDBErrorLog(String functionName, String userId, String table,
                    String key) {
        // CWK2-0154MA 修正開始
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        // CWK2-0154MA 修正終了
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_DB);
        logHelper.setMessageValues(new Object[] {table, key});
        logHelper.writeLog();
    }
    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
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
 * $Log: MeasInfoGetChgBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */