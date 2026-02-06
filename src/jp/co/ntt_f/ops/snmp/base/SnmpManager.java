package jp.co.ntt_f.ops.snmp.base;

import java.util.Date;

import com.adventnet.snmp.snmp2.SnmpException;
import com.adventnet.snmp.snmp2.SnmpSession;

import jp.co.nttcom.parts.concurrent.ThreadWork;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;

/**
 * <p>[概 要] SNMP送受信管理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, AdventNet SNMP API 4</p>
 * <p>[履 歴] 2006/01/26 CWK2-0084PT, CWK2-0087PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class SnmpManager implements ThreadWork {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SnmpManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SnmpManager.class);

    /**
     * SNMP送受信要求の情報です。
     */
    private InfoRequestBO request;

    /**
     * SNMP送受信結果の情報です。
     */
    private InfoResponseBO response = new InfoResponseBO();

    /**
     * SNMP集計処理クラスです。
     */
    private ISnmpDisposer disposer;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] SNMP集計クラスとSNMP送受信要求を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDisposer SNMP集計クラスのインスタンス
     * @param newRequest SNMP送受信要求
     */
    public SnmpManager(ISnmpDisposer newDisposer, InfoRequestBO newRequest) {
        super();
        this.disposer = newDisposer;
        this.request = newRequest;
    }

    /**
     * <p>[概 要] SNMP送受信処理を実行します。</p>
     * <p>[詳 細] SNMP送受信要求を送信し、受信結果をSNMP集計プロキシに渡します。</p>
     * <p>[備 考] {@link jp.co.nttcom.parts.concurrent.ThreadWork ThreadWork}
     *            の実装メソッドです。</p>
     */
    public void execute() {

        // 監視装置ID
        response.setSotiId(request.getSotiId());
        // 東西OPC識別CD
        response.setOpcSbtCd(request.getOpcSbtCd());
        // IPアドレス
        response.setIpAddress(request.getIpAddress());

        try {
            // SnmpSession を取得する
            SnmpSessionFactory factory = SnmpSessionFactory.getInstance();
            SnmpSession snmpSession = factory.getSnmpSession();

            // Trap情報のある場合
            if (request.getTrapResponse() != null) {
                InfoResponseBO trapResponse = request.getTrapResponse();
                InfoResponseDetailBO trapResponseDetail =
                                (InfoResponseDetailBO) trapResponse.getDetail().get(0);
                // Trap情報の詳細をそのまま結果の詳細に格納
                OneBlockOperation.trapSetOperation(trapResponseDetail, response);
            }

            // PDUタイプによって、SNMP送受信
            for (int i = 0; i != request.getDetail().size(); i++) {
                // Request詳細
                InfoRequestDetailBO requestDetail =
                                    (InfoRequestDetailBO) request.getDetail().get(i);
                // 一度異常がおこれば以降はすべて異常で返す
                if (i > 0) {
                    // 一つ前の結果の詳細
                    InfoResponseDetailBO preResponseDetail = (InfoResponseDetailBO)
                                response.getDetail().get(response.getDetail().size() - 1);
                    // 一つ前の結果が異常なら異常
                    if (preResponseDetail.getSnmpErrorStatus().equals(
                            SnmpConfigMap.get(SnmpConfigMap.COMMUNICATION_ERROR))) {
                        OneBlockOperation.escapeOperation(requestDetail
                                , response
                                , SnmpConfigMap.get(SnmpConfigMap.COMMUNICATION_ERROR));
                        continue;
                    } else if (preResponseDetail.getSnmpErrorStatus().equals(
                            SnmpConfigMap.get(SnmpConfigMap.VERSION_ERROR))) {
                        OneBlockOperation.escapeOperation(requestDetail
                                , response
                                , SnmpConfigMap.get(SnmpConfigMap.VERSION_ERROR));
                        continue;
                    } else if (preResponseDetail.getSnmpErrorStatus().equals(
                            SnmpConfigMap.get(SnmpConfigMap.OTHER_ERROR))) {
                        OneBlockOperation.escapeOperation(requestDetail
                                , response
                                , SnmpConfigMap.get(SnmpConfigMap.OTHER_ERROR));
                        continue;
                    }
                }
                // GetRequestの場合
                if (requestDetail.getPduType().equals(
                        SnmpConfigMap.get(SnmpConfigMap.PDUTYPE_GETREQUEST))) {
                    OneBlockOperation.getOperation(snmpSession, request, requestDetail, response);
                // GetNextRequestの場合
                } else if (requestDetail.getPduType().equals(
                        SnmpConfigMap.get(SnmpConfigMap.PDUTYPE_GETNEXTREQUEST))) {
                    OneBlockOperation.getNextOperation(snmpSession, request, requestDetail, response);
                }
            }

            // SNMP集計のスレッドプールProxyにSNMP送受信結果を渡します
            SnmpDisposerProxy dsProxy = SnmpDisposerProxy.getInstace();
            // 集計クラスにレスポンスをセット
            disposer.setResponse(response);
            dsProxy.setWork(disposer);
        } catch (SnmpException snmpEx) {
            // SnmpSession のオープンで失敗->すべて異常
            response.setLastGetTime(new Date());
            // 例外
            response.setStackException(snmpEx);
            for (int i = 0; i != request.getDetail().size(); i++) {
                // Request詳細
                InfoRequestDetailBO requestDetail =
                                (InfoRequestDetailBO) request.getDetail().get(i);
                OneBlockOperation.escapeOperation(
                                        requestDetail
                                        , response
                                        , SnmpConfigMap.get(SnmpConfigMap.OTHER_ERROR));
            }

            // SNMP集計のスレッドプールProxyにSNMP送受信結果を渡します
            SnmpDisposerProxy dsProxy = SnmpDisposerProxy.getInstace();
            disposer.setResponse(response);
            dsProxy.setWork(disposer);
        }

    }

}

/*
 * $Log: SnmpManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
