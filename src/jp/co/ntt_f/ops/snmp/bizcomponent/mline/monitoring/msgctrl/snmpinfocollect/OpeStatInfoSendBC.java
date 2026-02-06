
package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.OIDSbtConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.opestatinfoget.OpeStatInfoReplyAcceptBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.opestatinfoget.SNMPOpeStatInfoReplyBO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.snmp.base.InfoResponseBO;
import jp.co.ntt_f.ops.snmp.base.InfoResponseDetailBO;
import jp.co.ntt_f.ops.snmp.common.constants.SNMPErrStatConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 運転状態情報送信処理クラスです。</p>
 * <p>[詳 細] 運転状態情報要求中の場合、計測値情報を運転状態情報を通信サーバ・
 *            運転状態情報取得機能に送信する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class OpeStatInfoSendBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoSendBC.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態情報送信処理";

    /**
     * 運転状態情報の桁数を表します。
     */
    public static final int OPEINFO_LEN = 80;
    /**
     * テキスト管理番号最大値
     */
    private static final int TEXT_MAX_NO = 9;

    /**
     * 運転状態情報応答電文 識別フラグの固定値です。
     */
    private static final int SIKIBETU_FLG = 0;
    /**
     * 運転状態情報応答電文 装置番号の固定値です。
     */
    private static final String SOUCHI_NO = "00";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(OpeStatInfoSendBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public OpeStatInfoSendBC(BusinessComponentContext context) {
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
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("|" + FUNCTION_NAME + "| 処理開始");
        }

        long nomalCnt = 0;
        long nullCnt = 0;

        // ＳＮＭＰ装置接続応答情報のBO作成
        InfoResponseBO response
        = (InfoResponseBO)context.get(SNMPInfoCollectMessage.RESPONSE_MESSAGE_KEY);

        // ＳＮＭＰ装置接続応答情報よりＯＩＤ毎の情報リストを取得します。
        List detailLst = response.getDetail();

        boolean clockDataFlg = false;                     // 時計データ作成フラグです。
        String procResult = SNMPOpeStatInfoReplyBO.NORMAL_KEKKA;  // 送信用処理結果です
        int textIndex = 0;                                 // テキスト管理番号です

        if ((detailLst != null) && (detailLst.size() > 0)) {

            // 処理結果の異常検出を行います。(送信電文の処理結果を決定する為です)
            for (int i = 0; i < detailLst.size(); i++) {
                InfoResponseDetailBO rowDetail = (InfoResponseDetailBO)detailLst.get(i);
                // ＯＩＤ種別が運転状態のデータのみ対象とします。
                if (rowDetail.getOidType().equals(OIDSbtConstants.OPESTAT)) {
                    if (rowDetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR)) {
                        // 処理結果の異常値を発見した場合、送信用処理結果に「0001：異常」を設定し繰返し処理を抜けます。
                        procResult = SNMPOpeStatInfoReplyBO.ABNORMAL_KEKKA;
                        break;
                    } else if (rowDetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOMAL)) {
                        if (rowDetail.getOidValue().length() == 0) {
                            nullCnt++;
                        }
                        nomalCnt++;
                    }
                }
            }

            if (procResult.equals(SNMPOpeStatInfoReplyBO.ABNORMAL_KEKKA)) {
                // 処理結果に正常値以外が存在する場合の処理です。

                // テキスト管理番号が繰上げます
                textIndex++;
                // テキスト番号が最大値(9)を超えたの場合、初期値(1)に戻します
                if (textIndex > TEXT_MAX_NO) {
                    textIndex = 1;
                }

                // 送信電文(エラーデータ)を作成
                SNMPOpeStatInfoReplyBO opeStatErrData = new SNMPOpeStatInfoReplyBO();
                opeStatErrData.setOpcSbtCd(response.getOpcSbtCd());
                opeStatErrData.setSotiId(response.getSotiId());
                opeStatErrData.setClockInfo(new Timestamp(response.getLastGetTime().getTime()));
                opeStatErrData.setProcResult(procResult);
                opeStatErrData.setErrorCd(ErrorCdConstants.SOTI_COMM_ERROR);
                opeStatErrData.setTextNo(textIndex);

                // 送信処理を行います。
                if (MHH.isDebug()) {
                    MHH.debug("|" + FUNCTION_NAME + "| 通信異常電文 >>>" + opeStatErrData.toString());
                }
                context.put(SNMPOpeStatInfoReplyBO.PARAM_KEY, opeStatErrData);
                OpeStatInfoReplyAcceptBC oreStatBC = new OpeStatInfoReplyAcceptBC(context);
                oreStatBC.action();
            } else {
                // 処理結果が全て正常値の場合の処理です。

                // 取得リストが１件以上の場合、取得件数処理を繰り返します。
                for (int i = 0; i < detailLst.size(); i++) {
                    InfoResponseDetailBO rowDetail = (InfoResponseDetailBO)detailLst.get(i);
                    // ＯＩＤ種別が運転状態のデータのみ対象とします。
                    if (rowDetail.getOidType().equals(OIDSbtConstants.OPESTAT)) {

                        if (!clockDataFlg) {
                            // 時計データ作成フラグが「false：１件目の運転状態データ(時計データ未作成)」の場合、時計データを送信します。

                            // テキスト管理番号が繰上げます
                            textIndex++;

                            // 送信用運転状態情報の時計データを作成します。
                            SimpleDateFormat sdf = new SimpleDateFormat("yyMMddHHmm");
                            String opeStatInfo = "1" + sdf.format(response.getLastGetTime());

                            // 送信電文(時計データ)を作成
                            SNMPOpeStatInfoReplyBO opeStatClockData = new SNMPOpeStatInfoReplyBO();
                            opeStatClockData.setOpcSbtCd(response.getOpcSbtCd());
                            opeStatClockData.setSotiId(response.getSotiId());
                            opeStatClockData.setClockInfo(new Timestamp(response.getLastGetTime().getTime()));
                            opeStatClockData.setProcResult(procResult);
                            opeStatClockData.setErrorCd(ErrorCdConstants.NORMAL);
                            opeStatClockData.setTextNo(textIndex);
                            if (nomalCnt == nullCnt) {
                                opeStatClockData.setKizokuFlg(KizokuFlgConstants.FLAG_OFF);
                            } else {
                                opeStatClockData.setKizokuFlg(KizokuFlgConstants.FLAG_ON);
                            }
                            opeStatClockData.setSikibetuFlg(SIKIBETU_FLG);
                            opeStatClockData.setSouchiNo(SOUCHI_NO);
                            opeStatClockData.setOpeStatInfo(opeStatInfo);

                            // 送信処理を行います。
                            if (MHH.isDebug()) {
                                MHH.debug("|" + FUNCTION_NAME + "| 時計電文     >>>" + opeStatClockData.toString());
                            }
                            context.put(SNMPOpeStatInfoReplyBO.PARAM_KEY, opeStatClockData);
                            OpeStatInfoReplyAcceptBC oreStatBC = new OpeStatInfoReplyAcceptBC(context);
                            oreStatBC.action();

                            clockDataFlg = true; // 時計データ作成フラグを「true：時計データ作成済」に設定します。
                        }

                        if (rowDetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOMAL)) {
                            // 処理結果が正常値の場合の処理です。

                            // 作成電文数を求めます(取得内容を80バイト単位で作成する為です)
                            int sizeLoop = rowDetail.getOidValue().length();
                            if (sizeLoop % OPEINFO_LEN != 0) {
                                sizeLoop = sizeLoop / OPEINFO_LEN + 1;
                            } else {
                                sizeLoop = sizeLoop / OPEINFO_LEN;
                            }

                            // 送信電文(時計データ)の共通部分を設定します
                            SNMPOpeStatInfoReplyBO opeStatData = new SNMPOpeStatInfoReplyBO();
                            opeStatData.setOpcSbtCd(response.getOpcSbtCd());
                            opeStatData.setSotiId(response.getSotiId());
                            opeStatData.setClockInfo(new Timestamp(response.getLastGetTime().getTime()));
                            opeStatData.setProcResult(procResult);
                            opeStatData.setErrorCd(ErrorCdConstants.NORMAL);
                            opeStatData.setSikibetuFlg(SIKIBETU_FLG);
                            opeStatData.setSouchiNo(SOUCHI_NO);

                            for (int j = 0; j < sizeLoop; j++) {
                                // テキスト管理番号が繰上げます
                                textIndex++;
                                // テキスト番号が最大値(9)を超えたの場合、初期値(1)に戻します
                                if (textIndex > TEXT_MAX_NO) {
                                    textIndex = 1;
                                }

                                // 設定する運転状態情報を作成します
                                String opeStatInfo;
                                if ((rowDetail.getOidValue().length() - (OPEINFO_LEN * j)) < OPEINFO_LEN) {
                                    // 取得する残りが80未満の場合です
                                    DecimalFormat suffixFormatter = new DecimalFormat("00");
                                    opeStatInfo = "4"
                                                  + suffixFormatter.format(rowDetail.getOidValue()
                                                                                    .substring(j * OPEINFO_LEN).length())
                                                  + rowDetail.getOidValue().substring(j * OPEINFO_LEN);
                                } else {
                                    // 取得する残りが80以上の場合です
                                    opeStatInfo = "4"
                                                  + rowDetail.getOidValue().substring(j * OPEINFO_LEN,
                                                                                     (OPEINFO_LEN * (j + 1))).length()
                                                  + rowDetail.getOidValue().substring(j * OPEINFO_LEN,
                                                                                      (OPEINFO_LEN * (j + 1)));
                                }

                                // テキスト管理番号と運転状態情報を設定します
                                opeStatData.setTextNo(textIndex);
                                opeStatData.setOpeStatInfo(opeStatInfo);

                                if ((detailLst.size() - 1) == i && (sizeLoop - 1) == j
                                    && procResult.equals(ProcessResultConstants.NORMAL)) {
                                    opeStatData.setKizokuFlg(KizokuFlgConstants.FLAG_OFF);
                                } else {
                                    opeStatData.setKizokuFlg(KizokuFlgConstants.FLAG_ON);
                                }

                                // 送信処理を行います。
                                if (MHH.isDebug()) {
                                    MHH.debug("|" + FUNCTION_NAME + "| 運転状態電文 >>>" + opeStatData.toString());
                                }
                                context.put(SNMPOpeStatInfoReplyBO.PARAM_KEY, opeStatData);
                                OpeStatInfoReplyAcceptBC oreStatBC = new OpeStatInfoReplyAcceptBC(context);
                                oreStatBC.action();
                            }
                        }
                    }
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("|" + FUNCTION_NAME + "| 処理終了");
        }
    }

}

/*
 * $Log: OpeStatInfoSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
