
package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.sql.SQLException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.snmp.base.InfoResponseBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 制御機能要求判定処理クラスです。</p>
 * <p>[詳 細] 要求管理テーブルを検索し、運転状態、定間隔計測、定時計測が要求中か否かを判定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1/p>
 * <p>[履 歴] 2017/09/25 CWIII-0127 SIバグ修正。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2017/09/25 陳 ろ CWIII-0127 SIバグ修正
 */
public class CtrlFuncReqJudgeBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlFuncReqJudgeBC.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "制御機能要求判定処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CtrlFuncReqJudgeBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public CtrlFuncReqJudgeBC(BusinessComponentContext context) {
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
     * <p>[履 歴] 2017/09/25 CWIII-0127 SIバグ修正。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {


        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // ＳＮＭＰ装置接続応答情報のBO作成
            InfoResponseBO response
            = (InfoResponseBO)context.get(SNMPInfoCollectMessage.RESPONSE_MESSAGE_KEY);

            // 要求管理検索
            ReqManageSrchBO reqManageSrchBO = new ReqManageSrchBO();
            reqManageSrchBO.setSotiId(response.getSotiId());
            ReqManageSrchDAO reqManageSrchDAO = new ReqManageSrchDAO(null);
            List lst = (List)reqManageSrchDAO.select(conn, reqManageSrchBO);

            for (int i = 0; i < lst.size(); i++) {
                ReqManageSrchBO item = (ReqManageSrchBO)lst.get(i);

                if (item.getYoukyuSbt() == YoukyuSbtConstants.REG_INT_MEASUREMENT) {
                    // 定間隔計測値送信処理クラスの実行
                    RegIntMeasValSendBC regIntMeasValSendBC = new RegIntMeasValSendBC(context);
                    regIntMeasValSendBC.action();
                } else if (item.getYoukyuSbt() == YoukyuSbtConstants.OPE_STATE_INFO_COLLECT) {
                    // 運転状態情報送信処理クラスの実行
                    OpeStatInfoSendBC opeStatInfoSendBC = new OpeStatInfoSendBC(context);
                    opeStatInfoSendBC.action();
                }
            }

            // 定時計測スケジュール
            // 定時計測スケジュール検索
            FixtimeMeasScdulSrchBO fixtimeMeasScdulSrchBO = new FixtimeMeasScdulSrchBO();
            fixtimeMeasScdulSrchBO.setSotiId(response.getSotiId());
            FixtimeMeasScdulSrchDAO fixtimeMeasScdulSrchDAO = new FixtimeMeasScdulSrchDAO(null);
            lst = (List)fixtimeMeasScdulSrchDAO.select(conn, fixtimeMeasScdulSrchBO);

            if ((lst != null) && (lst.size() > 0)) {
                FixtimeMeasScdulSrchBO fixtimeItem = (FixtimeMeasScdulSrchBO)lst.get(0);
                context.put(FixtimeMeasScdulSrchBO.FIXTIME_MSG_KEY, fixtimeItem);
                if (!fixtimeItem.getScheStrtMdt().before(response.getLastGetTime())) {
                    // 処理終了
                    return;
                }
                int i = 0;
                do {
                    int scheExe = fixtimeItem.getScheExe() * i;
                    // 日付計算
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(fixtimeItem.getScheStrtMdt());

                    cal.add(Calendar.SECOND, scheExe);        // 実行間隔の計算
                    Date result = cal.getTime();

                    if (!result.before(response.getLastGetTime())) {
                        // 実行間隔の計算
                        cal.add(Calendar.SECOND, -fixtimeItem.getScheExe());
                        // 近い送信タイミング
                        result = cal.getTime();
                        CommonMemoryHolder comMem = CommonMemoryHolder.getInstance(context);
                        // CWIII-0127 SI 修正行
                        //CommonMemorySotiInfo comSotiInfo = comMem.get(response.getSotiId());
                        CommonMemorySotiInfo comSotiInfo =
                                comMem.get(response.getSotiId(),
                                        new Integer(response.getOpcSbtCd()));
                        // 共有メモリの前回送信日付と比較する。
                        if (comSotiInfo == null || comSotiInfo.getFixtimeDate() == null
                                || !result.before(comSotiInfo.getFixtimeDate())) {
                            // 定時計測値情報情報送信処理クラスの実行
                            FixtimeMeasValSendBC fixtimeMeasValSendBC = new FixtimeMeasValSendBC(context);
                            fixtimeMeasValSendBC.action();
                            break;
                        } else {
                            // 電文を送信しない。
                            break;
                        }
                    }
                    // カウント
                    i++;
                } while(true);
            }

        } catch (SQLException e) {
             throw new BusinessComponentException(e.getMessage(), e);
        }


        if (MHH.isDebug()) {
            MHH.debug("End   " + this.getClass().getName());
        }

    }

}

/*
 * $Log: CtrlFuncReqJudgeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
