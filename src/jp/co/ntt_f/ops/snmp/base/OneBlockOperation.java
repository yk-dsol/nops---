package jp.co.ntt_f.ops.snmp.base;

import java.util.Date;
import java.util.regex.Pattern;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import com.adventnet.snmp.snmp2.SnmpAPI;
import com.adventnet.snmp.snmp2.SnmpException;
import com.adventnet.snmp.snmp2.SnmpOID;
import com.adventnet.snmp.snmp2.SnmpPDU;
import com.adventnet.snmp.snmp2.SnmpSession;
import com.adventnet.snmp.snmp2.UDPProtocolOptions;

/**
 * <p>[概 要] SNMP送受信クラスです。</p>
 * <p>[詳 細] GetRequest、GetNextRequest、Trapの処理を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, AdventNet SNMP API 4</p>
 * <p>[履 歴] 2006/01/26 CWK2-0084PT, CWK2-0087PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class OneBlockOperation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OneBlockOperation.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * .N.N.N 形式を示すパターンです。
     */
    private static final Pattern OID_PATTERN = Pattern.compile("^(?:\\.\\d+){3,}");

    /**
     * デバッグログ出力用の MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(OneBlockOperation.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス生成を抑止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private OneBlockOperation() {
    }

    /**
     * <p>[概 要] GetRequestを実行して、結果にセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] GetRequestはBlocking処理です。</p>
     * @param snmpSession SnmpSession オブジェクト
     * @param request SNMP 送受信要求オブジェクト
     * @param requestDetail SNMP 送受信要求詳細オブジェクト
     * @param response SNMP 送受信結果オブジェクト
     */
    public static void getOperation(
        SnmpSession snmpSession,
        InfoRequestBO request,
        InfoRequestDetailBO requestDetail,
        InfoResponseBO response
    ) {

        // 一時格納用Response詳細
        InfoResponseDetailBO tmpDetail = new InfoResponseDetailBO();
        // SNMP警報ID
        tmpDetail.setSnmpId(requestDetail.getSnmpId());
        // OID種別
        tmpDetail.setOidType(requestDetail.getOidType());
        // OID
        tmpDetail.setOid(requestDetail.getOid());
        // PDUタイプ
        tmpDetail.setPduType(requestDetail.getPduType());

        UDPProtocolOptions opts = new UDPProtocolOptions();
        opts.setRemoteHost(request.getIpAddress());
        opts.setRemotePort(request.getPort());

        // 送受信処理
        SnmpPDU pdu = new SnmpPDU();
        pdu.setProtocolOptions(opts);
        pdu.setCommunity(request.getCommunity());
        pdu.setVersion(SnmpAPI.SNMP_VERSION_1);
        pdu.setCommand(SnmpAPI.GET_REQ_MSG);
        pdu.addNull(new SnmpOID("." + requestDetail.getOid()));

        SnmpPDU resPdu = null;

        try {
            //送受信
            resPdu = blockOperation(snmpSession, pdu);
        } catch (SnmpException snmpEx) {
            //時計情報
            response.setLastGetTime(new Date());
            //例外
            response.setStackException(snmpEx);
            //_ErrorStatus -> その他異常
            tmpDetail.setSnmpErrorStatus(SnmpConfigMap.get(SnmpConfigMap.OTHER_ERROR));
            //SNMP送受信結果に追加
            response.setDetail(tmpDetail);
            return;
        }

        //時計情報
        response.setLastGetTime(new Date());

        // タイムアウトが発生した場合はresPduがnullとなる
        if (resPdu == null) {
            //_ErrorStatus -> 通信異常
            tmpDetail.setSnmpErrorStatus(
                SnmpConfigMap.get(SnmpConfigMap.COMMUNICATION_ERROR));
        } else {
            //_ErrorStatus -> PDU の ErrorStatus
            int errStat = resPdu.getErrstat();
            tmpDetail.setSnmpErrorStatus(Integer.toString(errStat));

            if ((errStat == SnmpAPI.SNMP_ERR_NOERROR)) {
                //_OID Value
                tmpDetail.setOidValue(resPdu.getVariable(0).toString());
            }
        }

        //SNMP送受信結果に追加
        response.setDetail(tmpDetail);

    }

    /**
     * <p>[概 要] GetNextRequestを実行して、結果にセットします。</p>
     * <p>[詳 細] No such name errorになるまで、GetNextRequestを繰り返します。</p>
     * <p>[備 考] GetNextRequestはBlocking処理です。</p>
     * @param snmpSession SnmpSession オブジェクト
     * @param request SNMP 送受信要求オブジェクト
     * @param requestDetail SNMP 送受信要求詳細オブジェクト
     * @param response SNMP 送受信結果オブジェクト
     */
    public static void getNextOperation(
        SnmpSession snmpSession,
        InfoRequestBO request,
        InfoRequestDetailBO requestDetail,
        InfoResponseBO response
    ) {

        UDPProtocolOptions opts = new UDPProtocolOptions();
        opts.setRemoteHost(request.getIpAddress());
        opts.setRemotePort(request.getPort());

        String community = request.getCommunity();
        String oid = requestDetail.getOid();
        String oidPrefix = oid + ".";
        int count = 0;

        while (true) {
            //一時格納用Response詳細
            InfoResponseDetailBO tmpDetail = new InfoResponseDetailBO();
            //_SNMP警報ID
            tmpDetail.setSnmpId(requestDetail.getSnmpId());
            //_OID種別
            tmpDetail.setOidType(requestDetail.getOidType());
            //_PDUタイプ
            tmpDetail.setPduType(requestDetail.getPduType());

            //送受信処理
            SnmpPDU pdu = new SnmpPDU();
            pdu.setProtocolOptions(opts);
            pdu.setCommunity(community);
            pdu.setVersion(SnmpAPI.SNMP_VERSION_1);
            pdu.setCommand(SnmpAPI.GETNEXT_REQ_MSG);
            pdu.addNull(new SnmpOID("." + oid));

            SnmpPDU resPdu = null;

            try {
                resPdu = blockOperation(snmpSession, pdu);
            } catch (SnmpException snmpEx) {
                //時計情報
                response.setLastGetTime(new Date());
                //例外
                response.setStackException(snmpEx);
                //_ErrorStatus -> その他異常
                tmpDetail.setSnmpErrorStatus(SnmpConfigMap.get(SnmpConfigMap.OTHER_ERROR));
                //SNMP送受信結果に追加
                response.setDetail(tmpDetail);
                //異常が発生した場合はそれ以降のGetNextRequestは行わない
                break;
            }

            // タイムアウトが発生した場合はresPduがnullとなる
            if (resPdu == null) {
                //時計情報
                response.setLastGetTime(new Date());
                //_ErrorStatus -> 通信異常
                tmpDetail.setSnmpErrorStatus(SnmpConfigMap.get(SnmpConfigMap.COMMUNICATION_ERROR));
                //SNMP送受信結果に追加
                response.setDetail(tmpDetail);
                //異常が発生した場合はそれ以降のGetNextRequestは行わない
                break;
            } else {
                //時計情報
                response.setLastGetTime(new Date());

                int errStat = resPdu.getErrstat();

                if ((errStat == SnmpAPI.SNMP_ERR_NOERROR)) {
                    //次のリクエストのOIDとして格納
                    oid = resPdu.getObjectID(0).toString().substring(1);

                    //OID配下のOIDかチェックする
                    if (oid.startsWith(oidPrefix)) {
                        //_OID
                        tmpDetail.setOid(oid);
                        //_OID Value
                        String oidValue = resPdu.getVariable(0).toString();

                        // OID Value が OID だった場合は .N.N.N 形式から N.N.N 形式への変換を行う
                        if (OID_PATTERN.matcher(oidValue).matches()) {
                            oidValue = oidValue.substring(1);
                        }

                        tmpDetail.setOidValue(oidValue);
                        //_ErrorStatus
                        tmpDetail.setSnmpErrorStatus(Integer.toString(errStat));
                        //SNMP送受信結果に追加
                        response.setDetail(tmpDetail);
                        count++;
                    } else {
                        if (count == 0) {
                            // Requestで指定されたOIDの配下がない場合のみ、noSuchNameを設定し終了
                            tmpDetail.setSnmpErrorStatus(
                                SnmpConfigMap.get(SnmpConfigMap.SNMP_ERR_STATUS_2));
                            //SNMP送受信結果に追加
                            response.setDetail(tmpDetail);
                        }
                        //これ以上GetNextRequestを行う必要はない
                        break;
                    }
                } else if (errStat == SnmpAPI.SNMP_ERR_NOSUCHNAME) {
                    if (count == 0) {
                        // Requestで指定されたOIDの配下がない場合は、noSuchNameを設定し終了
                        tmpDetail.setSnmpErrorStatus(
                            SnmpConfigMap.get(SnmpConfigMap.SNMP_ERR_STATUS_2));
                        //SNMP送受信結果に追加
                        response.setDetail(tmpDetail);
                        break;
                    } else {
                        // 配下最後の場合は破棄
                        break;
                    }
                } else {
                    //_ErrorStatus -> PDU の ErrorStatus
                    tmpDetail.setSnmpErrorStatus(Integer.toString(errStat));
                    //SNMP送受信結果に追加
                    response.setDetail(tmpDetail);
                    //異常が発生した場合はそれ以降のGetNextRequestは行わない
                    break;
                }
            }
        }

    }

    /**
     * <p>[概 要] Trapの結果をResponseの詳細情報にセットします。</p>
     * <p>[詳 細] Trapの結果なので、要求をそのまま結果にセットします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param trapResponseDetail Trap情報の詳細
     * @param response SNMP送受信結果
     */
    public static void trapSetOperation(InfoResponseDetailBO trapResponseDetail
                                        , InfoResponseBO response) {
        //一時格納用Response詳細
        InfoResponseDetailBO tmpDetail = new InfoResponseDetailBO();
        //_SNMP警報ID
        tmpDetail.setSnmpId(trapResponseDetail.getSnmpId());
        //_OID種別
        tmpDetail.setOidType(trapResponseDetail.getOidType());
        //_OID
        tmpDetail.setOid(trapResponseDetail.getOid());
        //_PDUタイプ
        tmpDetail.setPduType(trapResponseDetail.getPduType());
        //_Enterprize
        tmpDetail.setEnterprize(trapResponseDetail.getEnterprize());
        //_Generic Trap type
        tmpDetail.setGenericTrapType(trapResponseDetail.getGenericTrapType());
        //_Specific Trap type
        tmpDetail.setSpecificTrapType(trapResponseDetail.getSpecificTrapType());
        //_Timestamp
        tmpDetail.setTimeStamp(trapResponseDetail.getTimeStamp());
        //_処理結果
        tmpDetail.setSnmpErrorStatus(trapResponseDetail.getSnmpErrorStatus());
        //_取得内容
        tmpDetail.setOidValue(trapResponseDetail.getOidValue());
        //SNMP送受信結果に追加
        response.setDetail(tmpDetail);
    }

    /**
     * <p>[概 要] 異常以降の送受信要求はすべて異常で返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestDetail   SNMP要求オブジェクト
     * @param response        SNMP送受信結果
     * @param snmpErrorStatus 処理結果
     */
    public static void escapeOperation(InfoRequestDetailBO requestDetail
                                        , InfoResponseBO response
                                        , String snmpErrorStatus) {
        //一時格納用Response詳細
        InfoResponseDetailBO tmpDetail = new InfoResponseDetailBO();
        //_SNMP警報ID
        tmpDetail.setSnmpId(requestDetail.getSnmpId());
        //_OID種別
        tmpDetail.setOidType(requestDetail.getOidType());
        //_OID
        tmpDetail.setOid(requestDetail.getOid());
        //_PDUタイプ
        tmpDetail.setPduType(requestDetail.getPduType());
        //_処理結果
        tmpDetail.setSnmpErrorStatus(snmpErrorStatus);
        //_取得内容
        tmpDetail.setOidValue(null);
        //SNMP送受信結果に追加
        response.setDetail(tmpDetail);
    }

    /**
     * <p>[概 要] 指定されたリトライ回数 Get(Next)Request の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param snmpSession SnmpSession オブジェクト
     * @param pdu PDU オブジェクト
     * @return 受信した PDU オブジェクト
     * @throws SnmpException 送受信に失敗した場合
     */
    private static SnmpPDU blockOperation(SnmpSession snmpSession, SnmpPDU pdu)
        throws SnmpException
    {

        //リトライ指定回数
        int appointedRetryTimes = Integer.parseInt(
            SnmpConfigMap.get(SnmpConfigMap.SNMP_RETRY_TIMES));

        // リトライ間隔
        int retryInterval = Integer.parseInt(
            SnmpConfigMap.get(SnmpConfigMap.SNMP_RETRY_INTERVAL));

        SnmpPDU resPdu = null;

        // 成功するまで指定回数送受信を行う
        for (int i = 0; i <= appointedRetryTimes; i++) {
            try {
                // 送受信処理
                resPdu = snmpSession.syncSend(pdu);

                if (resPdu == null) {
                    // 送受信タイムアウト
                    if (i == appointedRetryTimes) {
                        break;
                    }

                    try {
                        // リトライ間隔、停止
                        Thread.sleep(retryInterval);
                    } catch (InterruptedException irEx) {
                        // スレッド割り込みが発生することはないものとする。
                        // 万が一スレッド割り込みが発生しても無視して処理を継続する
                    }
                } else {
                    // 送受信成功
                    break;
                }
            } catch (SnmpException snmpEx) {
                if (i == appointedRetryTimes) {
                    throw snmpEx;
                }

                try {
                    // リトライ間隔、停止
                    Thread.sleep(retryInterval);
                } catch (InterruptedException irEx) {
                    // スレッド割り込みが発生することはないものとする。
                    // 万が一スレッド割り込みが発生しても無視して処理を継続する
                }
            }
        }

        return resPdu;

    }

}

/*
 * $Log: OneBlockOperation.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
