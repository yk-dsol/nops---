package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.groundchg;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisListItem;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.CalcMeasVal;
import jp.co.ntt_f.ops.mediation.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.message.eis.common.items.MeasInfo;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.MeasValAlarmInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 計測情報編集処理クラスです。</p>
 * <p>[詳 細] ＭＵＲＥ／ＩＭＲＥから電文の計測情報を基に計測値を算出後、算出結果
 *            を警報情報(計測値)に設定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/7/24 CWK2-0014 PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/7/24 野崎 啓史 CWK2-0014 PT3 故障対応
 */
final class MeasInfoEditBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測値情報リストをコンテキストにマッピングする際のキーです。
     */
    public static final String MEAS_INFO_MSG_KEY = "MEAS_INFO_MSG_KEY";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測情報編集処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MeasInfoEditBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MeasInfoEditBC(BusinessComponentContext context) {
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
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // BOの作成
        MeasInfoSelectBO measInfoSelectBO = (MeasInfoSelectBO)context.get(MEAS_INFO_MSG_KEY);

        // 電文の計測値情報を取得する。
        IEisListItem recvMeasInfoList = measInfoSelectBO.getMeasInfoList();

        // CWK2-0014PT3 削除開始
        // // 電文の計測情報がない場合は処理を終了
        // if (recvMeasInfoList.size() <= 0) {
        //     return;
        // }
        // CWK2-0014PT3 削除終了

        // 計測情報取得処理
        MeasInfoSelectDAO measInfoSelectDAO = new MeasInfoSelectDAO(null);

        // 警報情報（計測値）を取得する。
        MsgAlarmInfoBO msgAlarmInfoBO = (MsgAlarmInfoBO)context.get(SendMessageKeyConstants.SEND_MSG_KEY);
        IEisListItem measValAlarmInfoList = msgAlarmInfoBO.getMeasValAlarmInfoList();

        List lstDBMeasInfo;
        try {
            lstDBMeasInfo = (List)measInfoSelectDAO.select(conn, measInfoSelectBO);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // ＤＢの計測情報がない場合は処理を終了
        if (lstDBMeasInfo.isEmpty()) {
            return;
        }

        short keisokuNo = 0;            // ＤＢの計測端子番号
        short recvKeisokuNo = 0;        // 電文の計測端子番号

        int lstDBMeasInfoPos = 0;

        MeasWorkInfoBO measWorkInfoBO = (MeasWorkInfoBO)lstDBMeasInfo.get(lstDBMeasInfoPos);
        keisokuNo = measWorkInfoBO.getKeisokuNo();

        // 電文の件数分、処理を行う
        for (int i = 0; i < recvMeasInfoList.size(); i++) {

            recvKeisokuNo = (short)(i + 1);

            // ＤＢに存在する場合
            if (recvKeisokuNo == keisokuNo) {

                // 計測値の設定
                MeasInfo measInfo = (MeasInfo)recvMeasInfoList.get(i);

                // 計測値警報情報リストに警報情報（計測値）を追加
                setMeasValAlarmInfo(measValAlarmInfoList, measInfo, measWorkInfoBO);

                // データが存在すれば次の情報を取得する
                if (++lstDBMeasInfoPos < lstDBMeasInfo.size()) {
                    measWorkInfoBO = (MeasWorkInfoBO)lstDBMeasInfo.get(lstDBMeasInfoPos);
                    keisokuNo = measWorkInfoBO.getKeisokuNo();

                // データが存在しなければ処理を終了する
                } else {
                    break;
                }
            }
        }


        // ＤＢにのみデータが存在していた場合
        for (; lstDBMeasInfoPos < lstDBMeasInfo.size();  lstDBMeasInfoPos++) {

            measWorkInfoBO = (MeasWorkInfoBO)lstDBMeasInfo.get(lstDBMeasInfoPos);
            keisokuNo = measWorkInfoBO.getKeisokuNo();

            // 計測値警報情報リストに警報情報（計測値）を追加
            setMeasValAlarmInfo(measValAlarmInfoList, MeasInfo.NULL, measWorkInfoBO);
        }

    }

    /**
     * <p>[概 要] 計測値警報情報リストに警報情報（計測値）を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param measValAlarmInfoList 計測値警報情報リスト
     * @param measInfo 計測情報
     * @param measWorkInfoBO 計測作業情報
     */
    private void setMeasValAlarmInfo(
            IEisListItem measValAlarmInfoList,
            MeasInfo measInfo,
            MeasWorkInfoBO measWorkInfoBO
            ) {

        // 警報情報（計測値）取得
        MeasValAlarmInfoBO measValAlarmInfoBO = measWorkInfoBO.getMeasValAlarmInfoBO();

        CalcMeasVal calcMeasVal = new CalcMeasVal(
                                    measInfo,
                                    measValAlarmInfoBO.getKeisokutansisbtCd().getValue(),
                                    measWorkInfoBO.getBairitu(),
                                    measWorkInfoBO.getHosei(),
                                    measWorkInfoBO.getKyokusei()
                                    );
        measValAlarmInfoBO.setKeisoku(calcMeasVal.getKeisoku());             // 計測値
        measValAlarmInfoBO.setKeisokuErrCd(calcMeasVal.getKeisokuErrCd());   // 計測値エラーコード(計測不能)

        // 計測値警報情報リストに設定する
        measValAlarmInfoList.add(measValAlarmInfoBO);
    }
}

/*
 * $Log: MeasInfoEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
