package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.AlarmInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IAlarmInfoGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IAlarmInfoGetRsltBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 警報情報取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/22 v2_2-28 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2007/01/22 v2_2-28 変更
 */
public class AlarmInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(AlarmInfoGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報情報取得処理ビジネスコンポネント";

    /**
     * 警報情報取得処理実行パラメータのバインドキーです。
     * <code>AlarmInfoGetBC</code> を実行する際は
     * <code>BusinessComponentContext</code> に
     * このバインドキーで必ず設定する必要があります。
     */
    static final String REQUEST_BO_KEY = "AlarmInfoGetBO";

    /**
     * 警報情報取得処理結果のバインドキーです。
     * <code>AlarmInfoGetBC</code> を実行する際は <code>BusinessComponentContext</code>
     * にこのバインドキーで必ず設定する必要があります。
     */
    static final String RESPONSE_BO_KEY = "AlarmInfoGetRsltBO";

    /**
     * 汎用コードマスタ「検出値編集文字列」のコード値です。
     */
    static final String CODE_VALUE = "1";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public AlarmInfoGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 警報情報取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        try {

            // 警報情報取得実行パラメータを取得
            IAlarmInfoGetBO requestBO = (IAlarmInfoGetBO)context.get(REQUEST_BO_KEY);

            // 警報情報取得処理結果を取得
            IAlarmInfoGetRsltBO responseBO = (IAlarmInfoGetRsltBO)context.get(RESPONSE_BO_KEY);

            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 警報情報取得
            AlarmInfoGetDAO alarmGetDAO = new AlarmInfoGetDAO(requestBO.getUserId());
            List alarmList = (List)alarmGetDAO.select(conn, requestBO);

            // 返却パラメータ設定
            // 警報情報
            AlarmInfoBO[] alarmInfoBO = new AlarmInfoBO[alarmList.size()];
            for (int i = 0; i < alarmInfoBO.length; i++) {

                // 警報情報取得結果
                AlarmInfoGetRsltBO result = (AlarmInfoGetRsltBO)alarmList.get(i);

                alarmInfoBO[i] = new AlarmInfoBO();
                // 監視装置ID
                alarmInfoBO[i].setDivId(result.getSotiId());
                // 警報ID
                alarmInfoBO[i].setKeihoId(result.getKeihoId());
                // 警報発生日時
                alarmInfoBO[i].setKhatuDt(result.getKhatuDt());
                // 警報内容CD
                alarmInfoBO[i].setKeihouCd(result.getKeihouCd());
                // 警報内容名称
                alarmInfoBO[i].setKeihouNm(result.getKeihouNm());
                // 警報種別CD
                alarmInfoBO[i].setKeihousbtCd(result.getKeihousbtCd());
                // 警報種別名称
                alarmInfoBO[i].setKeihousbtNm(result.getKeihousbtNm());
                // 警報日時識別
                alarmInfoBO[i].setKeihodtSbt(result.getKeihodtSbt());
                // 警報識別CD
                int keihoSibtCd = result.getKeihoSibtCd();
                alarmInfoBO[i].setKeihoSibtCd(keihoSibtCd);
                // 対応分類CD
                alarmInfoBO[i].setTaioubunruiCd(result.getTaioubunruiCd());
                // 対応分類名称
                alarmInfoBO[i].setTaioubunruiNm(result.getTaioubunruiNm());
                // 共有フラグ
                alarmInfoBO[i].setKyoyuFlg(result.getKyoyuFlg());
                // 共有フラグ名称
                alarmInfoBO[i].setKyoyuFlgNm(result.getKyoyuFlgNm());
                // 計測端子種別CD
                alarmInfoBO[i].setKeisokutansisbtCd(result.getKeisokutansisbtCd());
                // 検出値/設定値名称
                if (keihoSibtCd == KeihoSibtCdConstants.MEAS_THRESHOLD
                  || keihoSibtCd == KeihoSibtCdConstants.TIME_THRESHOLD) {
                    // 警報識別CDが「計測しきい値警報」または「時間しきい値警報」の場合
                    if (keihoSibtCd == KeihoSibtCdConstants.MEAS_THRESHOLD) {
                        // 警報識別CDが「計測しきい値警報」の場合
                        // 検出値編集文字列を取得
                        String setteisbtNm1 = MultipurpCodeManager.getMultipurpCode
                                              (conn, MultipurpCodeManager.DETECT_VALUE, CODE_VALUE,
                                              MultipurpCodeManager.CODE_PROP1);
                        result.setSetteisbtNm1(setteisbtNm1);
                    }
                    String setteisbtNm = result.getSetteisbtNm1() + "／" + result.getSetteisbtNm2();
                    alarmInfoBO[i].setSetteisbtNm(StringUtil.rightPadding(setteisbtNm, "　", 20));
                }
                // 検出値/設定値1
                alarmInfoBO[i].setSetteisbt1(result.getSetteisbt1());
                // 設定値/設定値2
                alarmInfoBO[i].setSetteisbt2(result.getSetteisbt2());
                // 計測単位CD
                alarmInfoBO[i].setKeisokutaniCd(result.getKeisokutaniCd());
                // 計測単位名称
                alarmInfoBO[i].setKeisokutaniNm(result.getKeisokutaniNm());
                // 極性
                alarmInfoBO[i].setKyokusei(result.getKyokusei());
                // 計測値エラーコード
                alarmInfoBO[i].setKeisokuErrCd(result.getKeisokuErrCd());
                // 計測値エラー名称
                alarmInfoBO[i].setKeisokuErrNm(result.getKeisokuErrNm());
                //v2_2-28 追加開始
                // 設定値状態識別CD
                alarmInfoBO[i].setSetteiJyotaiSbtCd(result.getSetteiJyotaiSbtCd());
                // 設定値状態識別名称
                alarmInfoBO[i].setSetteiJyotaiSbtNm(result.getSetteiJyotaiSbtNm());
                //v2_2-28 追加終了

            }
            // 警報情報設定
            responseBO.setAlarmInfoBO(alarmInfoBO);
            // 処理結果
            ((AbstractCsMessage)responseBO).setProcessResult(ProcessResultConstants.NORMAL);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }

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
 * $Log: AlarmInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */