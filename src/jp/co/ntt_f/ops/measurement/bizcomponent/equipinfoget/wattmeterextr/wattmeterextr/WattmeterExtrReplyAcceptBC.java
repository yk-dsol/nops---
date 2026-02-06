package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.wattmeterextr.wattmeterextr;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.node.WattmeterMeasReplyResultInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.WattmeterMeasReplyResultInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 電力量採取応答受付処理クラスです。</p>
 * <p>[詳 細] 電力量採取応答受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 */
public class WattmeterExtrReplyAcceptBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterExtrReplyAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(WattmeterExtrReplyAcceptBC.class);

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "WattmeterExtrReplyAcceptBC";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WattmeterExtrReplyAcceptBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public WattmeterExtrReplyAcceptBC(BusinessComponentContext context) {

        super(context);
    }

    /**
     * <p>[概 要] 電力量採取応答受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 取得依頼受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 取得依頼受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 電力量計測応答結果電文を取得
        WattmeterMeasReplyResultInfoBO recvBO = (WattmeterMeasReplyResultInfoBO)
                                                   context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        try {
            if (MHH.isDebug()) {
                MHH.debug("電力量計測応答受付処理 開始");
            }

            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 東西OPC識別CDの取得
            String opc = recvBO.getOpcSbtCd().toString();

            // 汎用コードマスタから電力量採取起動開始時刻を取得
            int lostStartTime = MultipurpCodeManager.getTimerProperty(conn,
                            MultipurpCodeManager.WATTMETER_MEAS_SCHEDULE, opc,
                            MultipurpCodeManager.CODE_PROP1, WattmeterExtrConstants.TIMER_START);

            if (MHH.isDebug()) {
                MHH.debug("電力量採取起動開始時刻：" + lostStartTime);
            }

            String startTime = TimeSetUtil.editTimeIntToString(lostStartTime);

            // 前日電力計測値情報取得格納クラスの生成
            PrevidayWattmeterMeasValGetBO prevWattmeterBO = new PrevidayWattmeterMeasValGetBO();

            // 電力量情報記録更新格納クラスの生成
            WattmeterInfoRecUpdBO wattRecUpdBO = new WattmeterInfoRecUpdBO();

            // 監視装置IDを取得
            prevWattmeterBO.setSotiId(recvBO.getSotiId().getValue());
            wattRecUpdBO.setSotiId(recvBO.getSotiId().getValue());
            // 計測日時（前日）を設定
            prevWattmeterBO.setDenKeiMdt(WattmeterExtrConstants.LAST_TIME);
            wattRecUpdBO.setDenKeiMdt(startTime + WattmeterExtrConstants.ZERO_SECOND);
            if (MHH.isDebug()) {
                MHH.debug("電力量計測応答電文[" + recvBO.toString() + "]");
            }

            // 処理結果の判定
            if (ProcResult.ABNORMAL.getValue() == recvBO.getProcResult().getValue()) {
                // 「異常値」の場合

                // 計測値エラーコードを設定
                wattRecUpdBO.setKeisokuErrCd(setMeasErrCd(recvBO.getErrCd().getValue()));

                // 電力量情報記録異常更新オブジェクト
                WattmeterInfoRecTrblUpdDAO trblUpdDAO = new WattmeterInfoRecTrblUpdDAO(recvBO.getUserId());
                wattRecUpdBO.setRecUpdateId(WattmeterExtrConstants.FUNCTION_ID);

                if (MHH.isDebug()) {
                    MHH.debug("電力量情報記録異常更新処理 開始");
                }

                // 電力量情報記録異常更新処理
                trblUpdDAO.update(conn, wattRecUpdBO, true);

                if (MHH.isDebug()) {
                    MHH.debug("電力量情報記録異常更新処理 終了");
                }

                if (MHH.isDebug()) {
                    MHH.debug("電力量計測応答受付処理 異常終了");
                }
                // 処理を終了
                return;
            }

            // 前日電力計測値取得オブジェクト
            PrevidayWattmeterMeasValGetDAO prevWattDAO = new PrevidayWattmeterMeasValGetDAO(recvBO.getUserId());

            // センサーチャネル番号ごとに処理
            for (int i = 0; i < recvBO.getGroupList().size(); i++) {

                WattmeterMeasReplyResultInfoGroup group =
                    (WattmeterMeasReplyResultInfoGroup)recvBO.getGroupList().get(i);
                if (MHH.isDebug()) {
                    MHH.debug("電力量計測応答電文(繰返し部） [ " + i + "] 件目");
                    MHH.debug("電力量計測応答電文(繰返し部） [ " + group.toString() + "]");
                }
                // センサーチャネル番号
                prevWattmeterBO.setSensorChNo((new Integer(group.getSensorChNo().getValue())).intValue());
                wattRecUpdBO.setSensorChNo((new Integer(group.getSensorChNo().getValue())).intValue());
                wattRecUpdBO.setRecUpdateId(WattmeterExtrConstants.FUNCTION_ID);

                if (group.getKeisokuErrCd().getValue() == KeisokuErrCdConstants.NORMAL) {
                    // 計測値エラーコードが「正常」の場合

                    wattRecUpdBO.setDenryku(group.getDenryku().getValue());
                    // 前日電力計測値を取得
                    Iterator it = prevWattDAO.select(conn, prevWattmeterBO).iterator();

                    // 電力積載量（前日差分）の初期値に0を設定
                    BigDecimal adtiWatt = new BigDecimal(0);
                    if (it.hasNext()) {

                        PrevidayWattmeterMeasValGetBO prevWattmeterResutBO =
                                                (PrevidayWattmeterMeasValGetBO)it.next();

                        // 電力積載量（前日差分）を設定
                        adtiWatt = editPrevAdtionWattmeter(prevWattmeterResutBO.getDenryku(),
                                                                        group.getDenryku().getValue());
                    }
                    wattRecUpdBO.setSekisan(adtiWatt);

                }
                // 計測値エラーコードを設定
                wattRecUpdBO.setKeisokuErrCd(group.getKeisokuErrCd().getValue());
                WattmeterInfoRecUpdDAO wattRecUpdDAO = new WattmeterInfoRecUpdDAO(recvBO.getUserId());
                wattRecUpdDAO.update(conn, wattRecUpdBO, true);

            }
            if (MHH.isDebug()) {
                MHH.debug("電力量計測応答受付処理 終了");
            }
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
    *
    * <p>[概 要] 計測値エラーコードを返します。</p>
    * <p>[詳 細] エラーコードを編集し、計測値エラーコード返します。</p>
    * <p>[備 考] 特にありません。</p>
    * @param errCd エラーコード
    * @return 計測値エラーコード
    */
    private int setMeasErrCd(short errCd) {

        // エラーコードの判定
        if (errCd == Short.parseShort(ErrorCdConstants.SOTI_COMM_ERROR)
           || errCd == Short.parseShort(ErrorCdConstants.RE_COMM_ERROR)) {

            // 戻り値に「４：通信異常」を設定
            return KeisokuErrCdConstants.COMMUNICATION_TROUBLE;
        } else if (errCd == Short.parseShort(ErrorCdConstants.BIZ_RGLT)) {

            // 戻り値に「５：業務規制中」を設定
            return KeisokuErrCdConstants.REGULATION_DURING;
        } else {

            // 戻り値に「２：計測不能」を設定
            return KeisokuErrCdConstants.MEASUREMENT_BAD;
        }
    }

    /**
    *
    * <p>[概 要] 積算電力量（前日差分）を返します。</p>
    * <p>[詳 細] 電力計測値を基に積算電力量（前日差分）を計算し、返します。/p>
    * <p>[備 考] 特にありません。</p>
    * @param prevWattmeter 電力計測値（前日）
    * @param wattmeter 電力計測値
    * @return 積算電力量（前日差分）
    */
    private BigDecimal editPrevAdtionWattmeter(long prevWattmeter, long wattmeter) {


        BigDecimal prevAdtionWatt = null;
        long lngPrevAdtionWatt = 0;
        // 電力計測値 - 電力計測値（前日）
        lngPrevAdtionWatt = wattmeter - prevWattmeter;
        if (MHH.isDebug()) {
            MHH.debug("電力計測値（前日） [" + prevWattmeter + "]");
            MHH.debug("電力計測値（当日） [" + wattmeter + "]");
            MHH.debug("電力計測値 - 電力計測値（前日） [" + lngPrevAdtionWatt + "]");

        }

        // 積算電力量（前日差分）がマイナスの場合
        if (lngPrevAdtionWatt < 0) {
            // 積算電力量（前日差分）+ 電力計測値最大値
            lngPrevAdtionWatt += WattmeterExtrConstants.WATTMETER_MAX;
            if (MHH.isDebug()) {
                MHH.debug("積算電力量がマイナスになった場合");
                MHH.debug("電力計測値 - 電力計測値（前日）（変換後） [" + lngPrevAdtionWatt + "]");
            }
        }
        // 積算電力量（前日差分）* 計測倍率
        prevAdtionWatt = (new BigDecimal(lngPrevAdtionWatt));

        return prevAdtionWatt;
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {

        return WattmeterExtrConstants.FUNCTION_NAME_REPLY;
    }


}
/*
 * $Log: WattmeterExtrReplyAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */