package jp.co.ntt_f.ops.client.base.net;

// 故障管理ID:0001852 追加行
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// 故障管理ID:0001852 追加行
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.control.ICsMessageDispatcher;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.exception.SevereDestructionException;
// 故障管理ID:0001852 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.ConnectExceptionKindCdConstants;
// 故障管理ID:0001852 追加行
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// II-V1-5-2 追加行
import jp.co.ntt_f.ops.client.common.gui.StartUpErrorFrame;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.OperatingSiteFlgConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.severedestruction.SvreFlagStateBO;
// II-V1-5-2 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.INotificationData;
import jp.co.nttcom.raspberry.common.connection.IResponse;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareAlreadyConnectedException;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationClientException;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationClientTimeoutException;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;
import jp.co.nttcom.raspberry.services.clientnotification.DisconnectEvent;
import jp.co.nttcom.raspberry.services.clientnotification.ICsDisconnectListener;
import jp.co.nttcom.raspberry.services.clientnotification.INotificationDataListener;
import jp.co.nttcom.raspberry.services.clientnotification.socket.SocketCommunicationClient;

/**
 * <p>[概 要] クライアント／サーバ間の通信管理を行います。</p>
 * <p>[詳 細] 常駐パス及び非常駐パスの制御を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/29 CWK2-0039SP  対応。</p>
 * <p>[履 歴] 2006/04/28 CWK2-0162SI4 対応。</p>
 * <p>[履 歴] 2006/05/29 CWK2-0072PT2 対応。</p>
 * <p>[履 歴] 2006/07/04 CWK2-0067PT2 対応。</p>
 * <p>[履 歴] 2006/08/14 CWK2-0102MA  対応。</p>
 * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応。</p>
 * <p>[履 歴] 2012/03/08 II-V1-5-2 変更。</p>
 * <p>[履 歴] 2013/04/05 故障管理ID:0001852 対応。</p>
 * <p>[履 歴] 2014/11/04 N111 対応。</p>
 * <p>[履 歴] 2017/06/05 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.11 $</p>
 * @author 西村 正英
 * @author 2006/03/29 重井 真 CWK2-0039SP  ログ改善
 * @author 2006/04/28 重井 真 CWK2-0162SI4 バグ対応
 * @author 2006/05/29 重井 真 CWK2-0072PT2 バグ対応
 * @author 2006/07/04 重井 真 CWK2-0067PT2 バグ対応
 * @author 2006/08/14 重井 真 CWK2-0102MA  バグ対応
 * @author 2006/12/12 重井 真 CWK2-0037S後 故障対応
 * @author 2012/03/08 林 範そく II-V1-5-2 変更
 * @author 2013/04/05 林 範そく 故障管理ID:0001852 故障対応
 * @author 2014/11/04 金 デュルハナ N111 ログ改善
 * @author 2017/06/05 田頭 翼 III-V1-5-1 変更
 */
public final class CommunicationClient {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommunicationClient.java,v 1.11 2017/06/15 08:20:24 t.tagashira Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(CommunicationClient.class);

    /**
     * クライアント基底の機能 ID です。
     */
    private static final String FUNCTION_ID = "J0101";

    /**
     * クライアント基底の機能名です。
     */
    private static final String FUNCTION_NAME = "クライアント基底機能";

    /**
     * Hashtable から配信サーバポート番号を取得するためのキーです。
     */
    private static final String KEY_PUBLISH_SERVER_PORT = "PUBLISH_SERVER_PORT";

    /**
     * Hashtable から東 OPC 配信サーバ IP アドレスを取得するためのキーです。
     */
    private static final String EAST_OPC_PUBLISH_SERVER_IP_ADDRESS = "EAST_OPC_PUBLISH_SERVER_IP_ADDRESS";

    /**
     * Hashtable から西 OPC 配信サーバ IP アドレスを取得するためのキーです。
     */
    private static final String WEST_OPC_PUBLISH_SERVER_IP_ADDRESS = "WEST_OPC_PUBLISH_SERVER_IP_ADDRESS";

    /**
     * Hashtable から常駐パス接続要求時のレスポンスタイムアウト時間を取得するためのキーです。
     */
    public static final String STATIONED_PATH_TIMEOUT = "STATIONED_PATH_TIMEOUT";

    /**
     * Hashtable から常駐パス接続要求時のリトライ回数を取得するためのキーです。
     */
    public static final String STATIONED_PATH_RETRY = "STATIONED_PATH_RETRY";

    /**
     * Hashtable から業務サーバポート番号を取得するためのキーです。
     */
    private static final String KEY_OPERATION_SERVER_PORT = "OPERATION_SERVER_PORT";

    /**
     * Hashtable から東 OPC 業務サーバ IP アドレスを取得するためのキーです。
     */
    private static final String EAST_OPC_OPERATION_SERVER_IP_ADDRESS = "EAST_OPC_OPERATION_SERVER_IP_ADDRESS";

    /**
     * Hashtable から西 OPC 業務サーバ IP アドレスを取得するためのキーです。
     */
    private static final String WEST_OPC_OPERATION_SERVER_IP_ADDRESS = "WEST_OPC_OPERATION_SERVER_IP_ADDRESS";

    /**
     * Hashtable から非常駐パス接続要求時のレスポンスタイムアウト時間を取得するためのキーです。
     */
    public static final String TEMPORARY_PATH_TIMEOUT = "TEMPORARY_PATH_TIMEOUT";

    // II-V1-5-2 追加開始
    /**
     * 配信サーバ端末要求処理同時実行数制限による激甚フラグ取得失敗時のメッセージです。
     */
    public static final String GEKIJIN_FLAG_FAILED_MESSAGE = "Get opcSvreFlag failed";
    // II-V1-5-2 追加終了

    // 故障管理ID:0001852 追加開始
    /**
     * 配信サーバ端末要求処理同時実行数制限による再接続失敗時のメッセージです。
     */
    public static final String TERM_RECONNECT_REQUEST_FAIL = "Reconnect failed";
    // 故障管理ID:0001852 追加終了

    // N111 追加開始
    /**
     * システム異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";
    // N111 追加終了

    /**
     * OPC の区分が「東」であることを示します。
     */
    private static final int OPC_DIVISION_EAST = OpsSbtCdConstants.EAST;

    /**
     * OPC の区分が「西」であることを示します。
     */
    private static final int OPC_DIVISION_WEST = OpsSbtCdConstants.WEST;

    /**
     * OPC の区分が「全国」であることを示します。
     */
    private static final int OPC_DIVISION_OTHERS = OpsSbtCdConstants.OTHERS;

    /**
     * OPC の区分が「接続異常」であることを示します。
     */
    private static final int OPC_DIVISION_TRBL = 3;

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static CommunicationClient thisInstance = new CommunicationClient();

    /**
     * 東 OPC 常駐パスを管理するためのプライベートロックです。
     */
    private final Object eastOpcPathLock = new Object();

    /**
     * 西 OPC 常駐パスを管理するためのプライベートロックです。
     */
    private final Object westOpcPathLock = new Object();

    /**
     * 配信サーバポート番号です。
     */
    private int publishServerPort;

    /**
     * 東 OPC 配信サーバ IP アドレスです。
     */
    private String eastOpcPublishServerIpAddress;

    /**
     * 西 OPC 配信サーバ IP アドレスです。
     */
    private String westOpcPublishServerIpAddress;

    /**
     * 常駐パス接続要求時のレスポンスタイムアウト時間です。
     */
    private int stationedPathTimeOut;

    /**
     * 常駐パス接続要求時のリトライ回数です。
     */
    private int stationedPathRetry;

    /**
     * 業務サーバポート番号です。
     */
    private int operationServerPort;

    /**
     * 東 OPC 業務サーバ IP アドレスです。
     */
    private String eastOpcOperationServerIpAddress;

    /**
     * 西 OPC 業務サーバ IP アドレスです。
     */
    private String westOpcOperationServerIpAddress;

    /**
     * 非常駐パス接続要求時のレスポンスタイムアウト時間です。
     */
    private int temporaryPathTimeOut;

    /**
     * 東 OPC パスです。(常駐)
     */
    private SocketCommunicationClient eastOpcPath;

    /**
     * 西 OPC パスです。(常駐)
     */
    private SocketCommunicationClient westOpcPath;

    /**
     * 東 OPC パスの CS 間切断通知リスナーです。
     */
    private CsDisconnectListener eastCsDiscnctListener = new CsDisconnectListener(OPC_DIVISION_EAST);

    /**
     * 西 OPC パスの CS 間切断通知リスナーです。
     */
    private CsDisconnectListener westCsDiscnctListener = new CsDisconnectListener(OPC_DIVISION_WEST);

    /**
     * 東 OPC パスの再接続を行うスレッドです。
     */
    private EastOpcPathReconnector eastOpcPathReconnector;

    /**
     * 西 OPC パスの再接続を行うスレッドです。
     */
    private WestOpcPathReconnector westOpcPathReconnector;

    /**
     * ディスパッチパターンです。
     */
    private List dispatchPattern = new ArrayList();

    /**
     * 常駐パスの切断通知リスナーのリストです。
     */
    private List disconnectListenerList = Collections.synchronizedList(new ArrayList());

    /**
     * 常駐パスの再接続通知リスナーのリストです。
     */
    private List reconnectListenerList = Collections.synchronizedList(new ArrayList());

    //CWK2-0037S後 追加開始
    /**
     * 東 OPC 常駐パスにおける直近の電文受信時間です。
     */
    private long eastLastMsgArrivalTime = 0L;

    /**
     * 西 OPC 常駐パスにおける直近の電文受信時間です。
     */
    private long westLastMsgArrivalTime = 0L;
    //CWK2-0037S後 追加終了

    // III-V1-5-1 追加開始
    /**
     * 運用中サイトフラグです。
     */
    private int osflg;

    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private CommunicationClient() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static CommunicationClient getInstance() {
        return thisInstance;
    }

    /**
     * <p>[概 要] 常駐パスの初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に与えられたパラメータを格納した Hashtable
     * @throws ConnectException           接続に失敗した場合
     * @throws SevereDestructionException 激甚フラグに起因した場合
     */
    void initializeStationedPath(Hashtable args) throws ConnectException, SevereDestructionException {

        // 配信サーバポート番号を設定
        publishServerPort = Integer.parseInt(String.valueOf(args.get(KEY_PUBLISH_SERVER_PORT)));
        // 東OPC配信サーバIPアドレスを設定
        eastOpcPublishServerIpAddress = String.valueOf(args.get(EAST_OPC_PUBLISH_SERVER_IP_ADDRESS));
        // 西OPC配信サーバIPアドレスを設定
        westOpcPublishServerIpAddress = String.valueOf(args.get(WEST_OPC_PUBLISH_SERVER_IP_ADDRESS));
        // 常駐パス接続要求時のレスポンスタイムアウト時間を設定
        stationedPathTimeOut = Integer.parseInt(String.valueOf(args.get(STATIONED_PATH_TIMEOUT)));
        // 常駐パス接続要求時のリトライ回数を設定
        stationedPathRetry = Integer.parseInt(String.valueOf(args.get(STATIONED_PATH_RETRY)));

        // III-V1-5-1 削除開始
        // // 端末共通情報を取得
        // ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        // 
        // // 東西激甚フラグの例外
        // String eandwErrorMsg = "eastOpcSvreFlag and westOpcSvreFlag of initializeStationedPath.";
        // // 東激甚フラグの例外
        // String eastErrorMsg = "eastOpcSvreFlag of initializeStationedPath.";
        // // 西激甚フラグの例外
        // String westErrorMsg = "westOpcSvreFlag of initializeStationedPath.";
        // III-V1-5-1 削除終了

        // III-V1-5-1 修正開始
        // // 全国監視端末かどうかを判定
        // if (clientInfo.isCommunicationAllAreasClient()) {
        // 
        //     // デバック出力の場合
        //     if (MHH.isDebug()) {
        // 
        //         MHH.debug("東西OPCに対して常駐パスを接続します。");
        //     }
        // 
        //     try {
        // 
        //         // 東OPCパスを接続
        //         connectEastOpcPath();
        // 
        //         // II-V1-5-2 変更開始
        //         //// 東OPC激甚フラグを取得
        //         //getEastOpcSvreFlag();
        //         try {
        //             // 東OPC激甚フラグを取得します。
        //             getEastOpcSvreFlag();
        // 
        //         } catch (SevereDestructionException sdEx) {
        //             // 配信サーバの端末要求処理同時実行数制限により、
        //             // 激甚フラグ取得に失敗した場合の処理です。
        //             StartUpErrorFrame.showFrame(
        //                                 FUNCTION_NAME,
        //                                 TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID);
        //             throw new ConnectException(GEKIJIN_FLAG_FAILED_MESSAGE);
        //         }
        //         // II-V1-5-2 変更終了
        // 
        //         try {
        // 
        //             // 西OPCパスを接続
        //             connectWestOpcPath();
        // 
        //             // II-V1-5-2 変更開始
        //             //// 西OPC激甚フラグを取得
        //             //getWestOpcSvreFlag();
        //             try {
        //                 // 西OPC激甚フラグを取得します。
        //                 getWestOpcSvreFlag();
        // 
        //             } catch (SevereDestructionException sdEx) {
        //                 // 配信サーバの端末要求処理同時実行数制限により、
        //                 // 激甚フラグ取得に失敗した場合の処理です。
        //                 StartUpErrorFrame.showFrame(
        //                                 FUNCTION_NAME,
        //                                 TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID);
        //                 throw new ConnectException(GEKIJIN_FLAG_FAILED_MESSAGE);
        //             }
        //             // II-V1-5-2 変更終了
        // 
        //             // 全国監視端末の接続パターンを取得
        //             int pattern = getConnectPattern();
        //             // 全国監視端末の接続パターンを判定
        //             switch (pattern) {
        //             // 東OPCに接続の場合
        //             case OPC_DIVISION_EAST:
        //                 // 西OPCパスを切断
        //                 closeWestOpcPath(true);
        //                 break;
        //             // 西OPCに接続の場合
        //             case OPC_DIVISION_WEST:
        //                 // 東OPCパスを切断
        //                 closeEastOpcPath(true);
        //                 break;
        //             // 接続異常の場合
        //             case OPC_DIVISION_TRBL:
        // 
        //                 // デバック出力の場合
        //                 if (MHH.isDebug()) {
        // 
        //                     MHH.debug("接続パターンを判定した結果が異常です。");
        //                 }
        // 
        //                 // 激甚フラグに起因した場合の異常
        //                 throw new SevereDestructionException(eandwErrorMsg);
        //             default:
        //                 break;
        //             }
        // 
        //         } catch (ConnectException e) {
        // 
        //             // 東OPC激甚フラグが通常運用中｢0｣又は激甚運用中｢1｣以外の場合
        //             if (isTroublePattern(true, clientInfo.getEastOpcSvreFlag())) {
        // 
        //                 // デバック出力の場合
        //                 if (MHH.isDebug()) {
        // 
        //                     MHH.debug("東OPC激甚フラグに起因した異常が発生しました。");
        //                 }
        // 
        //                 // 激甚フラグに起因した場合の異常
        //                 throw new SevereDestructionException(eastErrorMsg);
        //             }
        // 
        //         }
        // 
        //     } catch (ConnectException e) {
        // 
        //         // 西OPCパスを接続
        //         connectWestOpcPath();
        //         // 西OPC激甚フラグを取得
        //         getWestOpcSvreFlag();
        // 
        //         // 西OPC激甚フラグが通常運用中｢0｣又は激甚運用中｢1｣以外の場合
        //         if (isTroublePattern(true, clientInfo.getWestOpcSvreFlag())) {
        // 
        //             // デバック出力の場合
        //             if (MHH.isDebug()) {
        // 
        //                 MHH.debug("西OPC激甚フラグに起因した異常が発生しました。");
        //             }
        // 
        //             // 激甚フラグに起因した場合の異常
        //             throw new SevereDestructionException(westErrorMsg);
        //         }
        // 
        //     }
        // 
        // } else {
        // 
        //     // 接続先OPC区分を判定
        //     if (clientInfo.getConnOpcKbn().equals(String.valueOf(OPC_DIVISION_EAST))) {
        // 
        //         // デバック出力の場合
        //         if (MHH.isDebug()) {
        // 
        //             MHH.debug("東OPCに対して常駐パスを接続します。");
        //         }
        // 
        //         try {
        // 
        //             // 東OPCパスを接続
        //             connectEastOpcPath();
        // 
        //             // II-V1-5-2 変更開始
        //             //// 東OPC激甚フラグを取得
        //             // getEastOpcSvreFlag();
        //             try {
        //                 // 東OPC激甚フラグを取得します。
        //                 getEastOpcSvreFlag();
        // 
        //             } catch (SevereDestructionException sdEx) {
        //                 // 配信サーバの端末要求処理同時実行数制限により、
        //                 // 激甚フラグ取得に失敗した場合はAPを停止します。
        //                 throw new SevereDestructionException(GEKIJIN_FLAG_FAILED_MESSAGE);
        //             }
        //             // II-V1-5-2 変更終了
        // 
        //             // 東OPC激甚フラグが切替・引渡中｢3｣の場合
        //             if (clientInfo.getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY) {
        // 
        //                 // デバック出力の場合
        //                 if (MHH.isDebug()) {
        // 
        //                     MHH.debug("東OPC激甚フラグに起因した異常が発生しました。");
        //                 }
        // 
        //                 // 激甚フラグに起因した場合の異常
        //                 throw new SevereDestructionException(eastErrorMsg);
        //             }
        //         } catch (ConnectException e) {
        // 
        //             // 西OPCパスを接続
        //             connectWestOpcPath();
        // 
        //             // II-V1-5-2 変更開始
        //             //// 西OPC激甚フラグを取得
        //             //getWestOpcSvreFlag();
        //             try {
        //                 // 西OPC激甚フラグを取得します。
        //                 getWestOpcSvreFlag();
        // 
        //             } catch (SevereDestructionException sdEx) {
        //                 // 配信サーバの端末要求処理同時実行数制限により、
        //                 // 激甚フラグ取得に失敗した場合はAPを停止します。
        //                 throw new SevereDestructionException(GEKIJIN_FLAG_FAILED_MESSAGE);
        //             }
        //             // II-V1-5-2 変更終了
        // 
        //             // 西OPC激甚フラグが激甚運用中｢1｣以外の場合
        //             if (isTroublePattern(false, clientInfo.getWestOpcSvreFlag())) {
        // 
        //                 // デバック出力の場合
        //                 if (MHH.isDebug()) {
        // 
        //                     MHH.debug("西OPC激甚フラグに起因した異常が発生しました。");
        //                 }
        // 
        //                 // 激甚フラグに起因した場合の異常
        //                 throw new SevereDestructionException(westErrorMsg);
        //             }
        // 
        //         }
        // 
        //     } else {
        // 
        //         // デバック出力の場合
        //         if (MHH.isDebug()) {
        // 
        //             MHH.debug("西OPCに対して常駐パスを接続します。");
        //         }
        // 
        //         try {
        // 
        //             // 西OPCパスを接続
        //             connectWestOpcPath();
        // 
        //             // II-V1-5-2 変更開始
        //             //// 西OPC激甚フラグを取得
        //             //getWestOpcSvreFlag();
        //             try {
        //                 // 西OPC激甚フラグを取得します。
        //                 getWestOpcSvreFlag();
        // 
        //             } catch (SevereDestructionException sdEx) {
        //                 // 配信サーバの端末要求処理同時実行数制限により、
        //                 // 激甚フラグ取得に失敗した場合はAPを停止します。
        //                 throw new SevereDestructionException(GEKIJIN_FLAG_FAILED_MESSAGE);
        //             }
        //             // II-V1-5-2 変更終了
        // 
        //             // 西OPC激甚フラグが切替・引渡中｢3｣の場合
        //             if (clientInfo.getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY) {
        // 
        //                 // デバック出力の場合
        //                 if (MHH.isDebug()) {
        // 
        //                     MHH.debug("西OPC激甚フラグに起因した異常が発生しました。");
        //                 }
        // 
        //                 // 激甚フラグに起因した場合の異常
        //                 throw new SevereDestructionException(westErrorMsg);
        //             }
        // 
        //         } catch (ConnectException e) {
        // 
        //             // 東OPCパスを接続
        //             connectEastOpcPath();
        // 
        //             // II-V1-5-2 変更開始
        //             //// 東OPC激甚フラグを取得
        //             //getEastOpcSvreFlag();
        //             try {
        //                 // 東OPC激甚フラグを取得します。
        //                 getEastOpcSvreFlag();
        // 
        //             } catch (SevereDestructionException sdEx) {
        //                 // 配信サーバの端末要求処理同時実行数制限により、
        //                 // 激甚フラグ取得に失敗した場合はAPを停止します。
        //                 throw new SevereDestructionException(GEKIJIN_FLAG_FAILED_MESSAGE);
        //             }
        //             // II-V1-5-2 変更終了
        // 
        //             // 東OPC激甚フラグが激甚運用中｢1｣以外の場合
        //             if (isTroublePattern(false, clientInfo.getEastOpcSvreFlag())) {
        // 
        //                 // デバック出力の場合
        //                 if (MHH.isDebug()) {
        // 
        //                     MHH.debug("東OPC激甚フラグに起因した異常が発生しました。");
        //                 }
        // 
        //                 // 激甚フラグに起因した場合の異常
        //                 throw new SevereDestructionException(eastErrorMsg);
        //             }
        // 
        //         }
        // 
        //     }
        // }
        boolean connectFlg = false;
        try {
            // 東OPCパスを接続
            connectEastOpcPath();
            connectFlg = true;
        } catch (Exception e) {
            connectFlg = false;
        }

        if (connectFlg) {
            try {
                // 東OPC激甚フラグ、運用中サイトフラグを取得します。
                getEastOpcSvreFlag();
                if (MHH.isDebug()) {
                    MHH.debug("現用サイトのosflg = " + osflg);
                }
            } catch (SevereDestructionException sdEx) {
                // 配信サーバの端末要求処理同時実行数制限により、
                // 激甚フラグ取得に失敗した場合はAPを停止します。
                throw new SevereDestructionException(GEKIJIN_FLAG_FAILED_MESSAGE,sdEx);
            }

            // 現用サイト 運用中サイトフラグの判定
            if (osflg != OperatingSiteFlgConstants.GENYOU_SITE_OPERATING) {
                // デバック出力の場合
                if (MHH.isDebug()) {
                    MHH.debug("現用サイトが運用中以外のため東OPCに対して常駐パスを切断します。");
                }
                // 東OPCパスを切断
                closeEastOpcPath(true);

                // 予備サイト 運用中サイトフラグの判定
                if (osflg == OperatingSiteFlgConstants.YOBI_SITE_OPERATING) {

                    // 西OPCパスを接続
                    connectWestOpcPath();

                    try {
                        // 西OPC激甚フラグを取得します。
                        getWestOpcSvreFlag();
                        if (MHH.isDebug()) {
                            MHH.debug("予備サイトのosflg = " + osflg);
                        }
                    } catch (SevereDestructionException sdEx) {
                        // 配信サーバの端末要求処理同時実行数制限により、
                        // 激甚フラグ取得に失敗した場合はAPを停止します。
                        throw new SevereDestructionException(GEKIJIN_FLAG_FAILED_MESSAGE,sdEx);
                    }

                    // 予備サイト 運用中サイトフラグの判定
                    if (osflg != OperatingSiteFlgConstants.YOBI_SITE_OPERATING) {
                        // デバック出力の場合
                        if (MHH.isDebug()) {
                            MHH.debug("予備サイトが運用中以外のためシステム異常発生（CJ01002）");
                            MHH.debug("西OPCに対して常駐パスを切断します。");
                        }
                        // 西OPCパスを切断
                        closeWestOpcPath(true);

                        // 運用サイトフラグチェックエラーである事を通知
                        StartUpErrorFrame.showFrame(FUNCTION_NAME, "CJ01002");
                        
                    }
                }else {
                    if (MHH.isDebug()) {
                        MHH.debug("現用サイトまたは予備サイト運用中以外のためシステム異常発生（CJ01002）");
                    }
                    // 運用サイトフラグチェックエラーである事を通知
                    StartUpErrorFrame.showFrame(FUNCTION_NAME, "CJ01002");
                }
            }
        }else {
            if (MHH.isDebug()) {
                MHH.debug("現用サイトが接続異常のため、西OCPに対して常駐パスを接続します。");
            }

            // 西OPCパスを接続
            connectWestOpcPath();

            try {
                // メッセージ送信先の設定
                osflg = OperatingSiteFlgConstants.YOBI_SITE_OPERATING;
                // 西OPC激甚フラグを取得します。
                getWestOpcSvreFlag();
                if (MHH.isDebug()) {
                    MHH.debug("予備サイトのosflg = " + osflg);
                }
            } catch (SevereDestructionException sdEx) {
                // 配信サーバの端末要求処理同時実行数制限により、
                // 激甚フラグ取得に失敗した場合はAPを停止します。
                throw new SevereDestructionException(GEKIJIN_FLAG_FAILED_MESSAGE,sdEx);
            }

            // 予備サイト 運用中サイトフラグの判定
            if (osflg != OperatingSiteFlgConstants.YOBI_SITE_OPERATING) {
                // デバック出力の場合
                if (MHH.isDebug()) {
                    MHH.debug("予備サイトが運用中以外のためシステム異常発生（CJ01002）");
                    MHH.debug("西OPCに対して常駐パスを切断します。");
                }
                // 西OPCパスを切断
                closeWestOpcPath(true);

                // 運用サイトフラグチェックエラーである事を通知
                StartUpErrorFrame.showFrame(FUNCTION_NAME, "CJ01002");

            }

        }
        // III-V1-5-1 修正終了
    }

    /**
     * <p>[概 要] 非常駐パスの初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に与えられたパラメータを格納した Hashtable
     */
    void initializeTempraryPath(Hashtable args) {

        // 業務サーバポート番号を設定
        operationServerPort = Integer.parseInt(String.valueOf(args.get(KEY_OPERATION_SERVER_PORT)));
        // 東OPC業務サーバIPアドレスを設定
        eastOpcOperationServerIpAddress = String.valueOf(args.get(EAST_OPC_OPERATION_SERVER_IP_ADDRESS));
        // 西OPC業務サーバIPアドレスを設定
        westOpcOperationServerIpAddress = String.valueOf(args.get(WEST_OPC_OPERATION_SERVER_IP_ADDRESS));
        // 非常駐パス接続要求時のレスポンスタイムアウト時間を設定
        temporaryPathTimeOut = Integer.parseInt(String.valueOf(args.get(TEMPORARY_PATH_TIMEOUT)));
    }

    /**
     * <p>[概 要] 常駐パスの終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void finalizeStationedPath() {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("常駐パスの終了処理を実行します。");
        }

        // 東OPCパスをプライベートロック
        synchronized (eastOpcPathLock) {
            if (eastOpcPathReconnector != null) {
                // 東OPCパスの再接続を行うスレッドを中断
                eastOpcPathReconnector.interruption();
            }
        }
        // 東OPCパスを切断
        closeEastOpcPath(true);

        // 西OPCパスをプライベートロック
        synchronized (westOpcPathLock) {
            if (westOpcPathReconnector != null) {
                // 西OPCパスの再接続を行うスレッドを中断
                westOpcPathReconnector.interruption();
            }
        }
        // 西OPCパスを切断
        closeWestOpcPath(true);
    }

    /**
     * <p>[概 要] ディスパッチパターンに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dispatcher  ディスパッチャー
     * @param patternList パターンリスト
     */
    public void addDispatchPattern(ICsMessageDispatcher dispatcher,
                                   List patternList) {

        // ディスパッチパターンBeenを生成
        DispatchPatternBeen been = new DispatchPatternBeen(dispatcher, patternList);
        // ディスパッチパターンに登録
        dispatchPattern.add(been);
    }

    /**
     * <p>[概 要] 常駐パスの切断通知リスナーを登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param listener 常駐パスの切断通知リスナー
     */
    public void addStationedPathDisconnectListener(IStationedPathDisconnectListener listener) {

        // 常駐パスの切断通知リスナーリストに登録
        disconnectListenerList.add(listener);
    }

    /**
     * <p>[概 要] 常駐パスの再接続通知リスナーを登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param listener 常駐パスの再接続通知リスナー
     */
    public void addStationedPathReconnectListener(IStationedPathReconnectListener listener) {

        // 常駐パスの再接続通知リスナーリストに登録
        reconnectListenerList.add(listener);
    }

    /**
     * <p>[概 要] 常駐パスの切断通知リスナーを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param listener 常駐パスの切断通知リスナー
     */
    public void removeStationedPathDisconnectListener(IStationedPathDisconnectListener listener) {

        // 常駐パスの切断通知リスナーリストから削除
        disconnectListenerList.remove(listener);
    }

    /**
     * <p>[概 要] 常駐パスの再接続通知リスナーを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param listener 常駐パスの再接続通知リスナー
     */
    public void removeStationedPathReconnectListener(IStationedPathReconnectListener listener) {

        // 常駐パスの再接続通知リスナーリストから削除
        reconnectListenerList.remove(listener);
    }

    /**
     * <p>[概 要] 接続異常パターンかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param allAreasClientFlag 全国監視端末フラグ
     * @param eandwOpcSvreFlag   東西 OPC 激甚フラグ
     * @return 全国監視端末の接続異常パターンなら true、そうでなければ false
     */
    private boolean isTroublePattern(boolean allAreasClientFlag, int eandwOpcSvreFlag) {

        // 東西OPC激甚フラグを判定
        switch (eandwOpcSvreFlag) {
        // 激甚運用中｢1｣の場合
        case GekijinFlgConstants.SEVERE_OPERATION:

            return false;
        // 通常運用中｢0｣の場合
        case GekijinFlgConstants.USUALLY_OPERATION:

            // 全国監視端末の場合
            if (allAreasClientFlag) {

                return false;
            }
        default:

            return true;
        }
    }

    /**
     * <p>[概 要] 全国監視端末の接続パターンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全国監視端末の接続パターン
     */
    public int getConnectPattern() {

        // 端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        // 東が｢0｣で西が｢0｣の場合
        if (clientInfo.getEastOpcSvreFlag() == GekijinFlgConstants.USUALLY_OPERATION
            && clientInfo.getWestOpcSvreFlag() == GekijinFlgConstants.USUALLY_OPERATION) {
            return OPC_DIVISION_OTHERS;
        // 東が｢0｣で西が｢4｣の場合
        } else if (clientInfo.getEastOpcSvreFlag() == GekijinFlgConstants.USUALLY_OPERATION
                   && clientInfo.getWestOpcSvreFlag() == GekijinFlgConstants.RETURN_DELIVERY) {
            return OPC_DIVISION_OTHERS;
        // 東が｢4｣で西が｢0｣の場合
        } else if (clientInfo.getEastOpcSvreFlag() == GekijinFlgConstants.RETURN_DELIVERY
                   && clientInfo.getWestOpcSvreFlag() == GekijinFlgConstants.USUALLY_OPERATION) {
            return OPC_DIVISION_OTHERS;
        // 東が｢5｣で西が｢1｣の場合
        } else if (clientInfo.getEastOpcSvreFlag() == GekijinFlgConstants.RETURN_RECEIPT
                   && clientInfo.getWestOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION) {
            return OPC_DIVISION_WEST;
        // 東が｢1｣で西が｢5｣の場合
        } else if (clientInfo.getEastOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION
                   && clientInfo.getWestOpcSvreFlag() == GekijinFlgConstants.RETURN_RECEIPT) {
            return OPC_DIVISION_EAST;
        // 東が｢5｣で西が｢4｣の場合
        } else if (clientInfo.getEastOpcSvreFlag() == GekijinFlgConstants.RETURN_RECEIPT
                   && clientInfo.getWestOpcSvreFlag() == GekijinFlgConstants.RETURN_DELIVERY) {
            return OPC_DIVISION_OTHERS;
        // 東が｢4｣で西が｢5｣の場合
        } else if (clientInfo.getEastOpcSvreFlag() == GekijinFlgConstants.RETURN_DELIVERY
                   && clientInfo.getWestOpcSvreFlag() == GekijinFlgConstants.RETURN_RECEIPT) {
            return OPC_DIVISION_OTHERS;
        // 東が｢2｣で西が｢3｣の場合
        } else if (clientInfo.getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_RECEIPT
                   && clientInfo.getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY) {
            return OPC_DIVISION_EAST;
        // 東が｢3｣で西が｢2｣の場合
        } else if (clientInfo.getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY
                   && clientInfo.getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_RECEIPT) {
            return OPC_DIVISION_WEST;
        // 上記以外の場合
        } else {
            return OPC_DIVISION_TRBL;
        }
    }

    /**
     * <p>[概 要] 送信パターンを返します。</p>
     * <p>[詳 細] 送信パターンは、東西 OPC 激甚フラグで判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sendDivision 送信区分
     * @return 送信パターン
     */
    private int getSendPattern(int sendDivision) {

        // 端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        // 送信区分を判定
        if (sendDivision == OPC_DIVISION_EAST) {

            // 西OPC激甚フラグが｢1｣の場合
            if (clientInfo.getWestOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION) {
                return OPC_DIVISION_WEST;
            // 上記以外の場合
            } else {
                return OPC_DIVISION_EAST;
            }
        } else {

            // 東OPC激甚フラグが｢1｣の場合
            if (clientInfo.getEastOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION) {
                return OPC_DIVISION_EAST;
            // 上記以外の場合
            } else {
                return OPC_DIVISION_WEST;
            }
        }
    }

    /**
     * <p>[概 要] 東 OPC パスを切断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param isInitialFlg 初期化フラグ
     */
    void closeEastOpcPath(boolean isInitialFlg) {

        //CWK2-0162SI4 追加開始
        StationedPathInactivityMonitor monitor = StationedPathInactivityMonitor.getInstance();
        monitor.stopEastOpcPathMonitoring();
        //CWK2-0162SI4 追加終了

        // 東OPCパスをプライベートロック
        synchronized (eastOpcPathLock) {

            // 東OPCパスがある場合
            if (eastOpcPath != null) {

                // 東OPCパスが接続状態の場合
                if (eastOpcPath.isConnected()) {

                    // 東OPCパスのCS間切断通知リスナーを削除
                    eastOpcPath.removeCsDisconnectListener(eastCsDiscnctListener);
                    // 東OPCパスを切断
                    //CWK2-0067PT2 修正開始
                    //eastOpcPath.close();
                    try {
                        eastOpcPath.close();
                    } catch (NullPointerException npEx) {
                        // N111 変更開始
                        //// Raspberry内部での排他制御の関係で稀にNPEがスローされるが
                        //// ソケットは正常にクローズされているので無視して構わない、
                        // パス残存事象のRaspberry内の解析のため、NullPointerException発生時にWARNログを出力
                        WarningLogHelper logHelper = new WarningLogHelper();
                        logHelper.setExecutorName(FUNCTION_NAME);
                        logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                        logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
                        logHelper.setException(npEx);
                        logHelper.writeLog();
                        // N111 変更終了
                    }
                    //CWK2-0067PT2 修正終了

                    // デバック出力の場合
                    if (MHH.isDebug()) {

                        MHH.debug("東OPCパスを切断しました。");
                    }
                }

                // 初期化フラグを判定
                if (isInitialFlg) {

                    // 東OPCパスを初期化
                    eastOpcPath = null;
                }
            }
        }
    }

    /**
     * <p>[概 要] 西 OPC パスを切断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param isInitialFlg 初期化フラグ
     */
    void closeWestOpcPath(boolean isInitialFlg) {

        //CWK2-0162SI4 追加開始
        StationedPathInactivityMonitor monitor = StationedPathInactivityMonitor.getInstance();
        monitor.stopWestOpcPathMonitoring();
        //CWK2-0162SI4 追加終了

        // 西OPCパスをプライベートロック
        synchronized (westOpcPathLock) {

            // 西OPCパスがある場合
            if (westOpcPath != null) {

                // 西OPCパスが接続状態の場合
                if (westOpcPath.isConnected()) {

                    // 西OPCパスのCS間切断通知リスナーを削除
                    westOpcPath.removeCsDisconnectListener(westCsDiscnctListener);
                    // 西OPCパスを切断
                    //CWK2-0067PT2 修正開始
                    //westOpcPath.close();
                    try {
                        westOpcPath.close();
                    } catch (NullPointerException npEx) {
                        // N111 変更開始
                        //// Raspberry内部での排他制御の関係で稀にNPEがスローされるが
                        //// ソケットは正常にクローズされているので無視して構わない
                        // パス残存事象のRaspberry内の解析のため、NullPointerException発生時にWARNログを出力
                        WarningLogHelper logHelper = new WarningLogHelper();
                        logHelper.setExecutorName(FUNCTION_NAME);
                        logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                        logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
                        logHelper.setException(npEx);
                        logHelper.writeLog();
                        // N111 変更終了
                    }
                    //CWK2-0067PT2 修正終了

                    // デバック出力の場合
                    if (MHH.isDebug()) {

                        MHH.debug("西OPCパスを切断しました。");
                    }
                }

                // 初期化フラグを判定
                if (isInitialFlg) {

                    // 西OPCパスを初期化
                    westOpcPath = null;
                }
            }
        }
    }

    /**
     * <p>[概 要] 東 OPC パスを接続します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ConnectException 接続に失敗した場合
     */
    private void connectEastOpcPath() throws ConnectException {

        // 東OPCパスを切断
        closeEastOpcPath(true);

        try {

            // 東OPCパスをプライベートロック
            synchronized (eastOpcPathLock) {
                // 東OPCパスを生成(東OPC配信サーバIPアドレス, 配信サーバポート番号)
                eastOpcPath = new SocketCommunicationClient(eastOpcPublishServerIpAddress, publishServerPort);
            }

            // 東OPCパスの受信通知リスナーを登録
            //CWK2-0162SI4 修正行
            //eastOpcPath.addNotificationDataListener(new NotificationDataListener());
            eastOpcPath.addNotificationDataListener(new NotificationDataListener(OPC_DIVISION_EAST));

            // 東OPCパスのレスポンスタイムアウト時間を設定
            eastOpcPath.setResponseTime(stationedPathTimeOut);

            // 東OPCパスのCS間切断通知リスナーを登録
            eastOpcPath.addCsDisconnectListener(eastCsDiscnctListener);

            // パス接続要求時のリトライ回数分ループする
            for (int i = 0; i <= stationedPathRetry; i++) {
                try {

                    // 端末共通情報を取得
                    ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

                    // デバック出力の場合
                    if (MHH.isDebug()) {

                        MHH.debug("東OPCパスに接続を開始します。");
                    }

                    // 東OPCパスを接続(端末IPアドレス)
                    eastOpcPath.connect(clientInfo.getTermIpAddrss());

                    // デバック出力の場合
                    if (MHH.isDebug()) {

                        MHH.debug("東OPCパスの接続に成功しました。");
                    }

                    break;

                } catch (ComwareCommunicationClientTimeoutException e) {

                    // リトライ回数を判定
                    if (i == stationedPathRetry) {

                        // デバック出力の場合
                        if (MHH.isDebug()) {

                            MHH.debug("東OPCパス接続でタイムアウトが発生しました。");
                        }

                        // 東OPCパスを切断
                        closeEastOpcPath(true);
                        // CS間通信で、タイムアウトが発生した場合の異常
                        throw new ConnectException(e);
                    } else {
                        // 東OPCパスを切断
                        closeEastOpcPath(false);
                    }

                }
            }

        } catch (ComwareCommunicationClientException e) {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("東OPCパスの接続で、クライアント側で異常が発生しました。");
            }
            // 東OPCパスを切断
            closeEastOpcPath(true);
            // CS間通信で、クライアント側の異常
            throw new ConnectException(e);

        } catch (ComwareAlreadyConnectedException e) {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("東OPCパスの接続で、既に接続されている異常が発生しました。");
            }

            // 東OPCパスを切断
            closeEastOpcPath(true);
            // CS間通信で、既に接続されている異常
            throw new ConnectException(e);

        } catch (Exception e) {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("東OPCパスの接続で、予期出来ない異常が発生しました。");
            }

            // 東OPCパスを切断
            closeEastOpcPath(true);
            // CS間通信で、予期出来ない異常
            throw new ConnectException(e);

        }
    }

    /**
     * <p>[概 要] 西 OPC パスを接続します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ConnectException 接続に失敗した場合
     */
    private void connectWestOpcPath() throws ConnectException {

        // 西OPCパスを切断
        closeWestOpcPath(true);

        try {

            // 西OPCパスをプライベートロック
            synchronized (westOpcPathLock) {
                // 西OPCパスを生成(西OPC配信サーバIPアドレス, 配信サーバポート番号)
                westOpcPath = new SocketCommunicationClient(westOpcPublishServerIpAddress, publishServerPort);
            }

            // 西OPCパスの受信通知リスナーを登録
            //CWK2-0162SI4 修正行
            //westOpcPath.addNotificationDataListener(new NotificationDataListener());
            westOpcPath.addNotificationDataListener(new NotificationDataListener(OPC_DIVISION_WEST));

            // 西OPCパスのレスポンスタイムアウト時間を設定
            westOpcPath.setResponseTime(stationedPathTimeOut);

            // 西OPCパスのCS間切断通知リスナーを登録
            westOpcPath.addCsDisconnectListener(westCsDiscnctListener);

            // パス接続要求時のリトライ回数分ループする
            for (int i = 0; i <= stationedPathRetry; i++) {
                try {

                    // 端末共通情報を取得
                    ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

                    // デバック出力の場合
                    if (MHH.isDebug()) {

                        MHH.debug("西OPCパスに接続を開始します。");
                    }

                    // 西OPCパスを接続(端末IPアドレス)
                    westOpcPath.connect(clientInfo.getTermIpAddrss());

                    // デバック出力の場合
                    if (MHH.isDebug()) {

                        MHH.debug("西OPCパスの接続に成功しました。");
                    }

                    break;

                } catch (ComwareCommunicationClientTimeoutException e) {

                    // リトライ回数を判定
                    if (i == stationedPathRetry) {

                        // デバック出力の場合
                        if (MHH.isDebug()) {

                            MHH.debug("西OPCパス接続でタイムアウトが発生しました。");
                        }

                        // 西OPCパスを切断
                        closeWestOpcPath(true);
                        // CS間通信で、タイムアウトが発生した場合の異常
                        throw new ConnectException(e);
                    } else {
                        // 西OPCパスを切断
                        closeWestOpcPath(false);
                    }

                }
            }

        } catch (ComwareCommunicationClientException e) {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("西OPCパスの接続で、クライアント側で異常が発生しました。");
            }

            // 西OPCパスを切断
            closeWestOpcPath(true);
            // CS間通信で、クライアント側の異常
            throw new ConnectException(e);

        } catch (ComwareAlreadyConnectedException e) {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("西OPCパスの接続で、既に接続されている異常が発生しました。");
            }

            // 西OPCパスを切断
            closeWestOpcPath(true);
            // CS間通信で、既に接続されている異常
            throw new ConnectException(e);

        } catch (Exception e) {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("西OPCパスの接続で、予期出来ない異常が発生しました。");
            }

            // 西OPCパスを切断
            closeWestOpcPath(true);
            // CS間通信で、予期出来ない異常
            throw new ConnectException(e);

        }
    }

    /**
     * <p>[概 要] 東 OPC 激甚フラグ、運用中サイトフラグを取得します。</p>
     * <p>[詳 細] サーバに激甚フラグ状態応答電文を要求して東 OPC 激甚フラグを設定します。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ConnectException       接続に失敗した場合
     * @throws SevereDestructionException 激甚状態取得に失敗した場合
     */
    private void getEastOpcSvreFlag() throws ConnectException, SevereDestructionException {

        // 端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        // 激甚フラグ状態要求・応答を生成
        SvreFlagStateBO messege = new SvreFlagStateBO();
        // 送信元機能IDを設定
        messege.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名を設定
        messege.setSenderFunctionName(FUNCTION_NAME);
        // 東西OPC識別CDを設定
        messege.setOpcSbtCd(OPC_DIVISION_EAST);

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("東OPC激甚フラグを取得します。");
        }

        try {

            // 常駐パスの同期処理(東西OPC激甚フラグを取得していない場合)
            messege = (SvreFlagStateBO) sendReceiveByStationedPath(messege, false);
        } catch (ClientTimeoutException e) {

            // CS間通信で、タイムアウトが発生した場合の異常
            throw new ConnectException(e);
        }

        // II-V1-5-2 追加開始
        if (messege != null
                && TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID.equals(
                                                        messege.getDialogMessageId())) {
            // 配信サーバの端末要求処理同時実行数制限により、
            // 激甚フラグ取得に失敗した場合の処理です。
            throw new SevereDestructionException(GEKIJIN_FLAG_FAILED_MESSAGE);
        }
        // II-V1-5-2 追加終了

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("東OPC激甚フラグの取得に成功しました。");
        }

        // 東OPC激甚フラグを設定
        clientInfo.setEastOpcSvreFlag(messege.getGekijinFlg());
        // III-V1-5-1 追加開始
        osflg = messege.getOperatingSiteFlg();
        // III-V1-5-1 追加終了
    }

    /**
     * <p>[概 要] 西 OPC 激甚フラグ、運用中サイトフラグを取得します。</p>
     * <p>[詳 細] サーバに激甚フラグ状態応答電文を要求して西 OPC 激甚フラグを設定します。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ConnectException       接続に失敗した場合
     * @throws SevereDestructionException 激甚状態取得に失敗した場合
     */
    private void getWestOpcSvreFlag() throws ConnectException, SevereDestructionException {

        // 端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        // 激甚フラグ状態要求・応答を生成
        SvreFlagStateBO messege = new SvreFlagStateBO();
        // 送信元機能IDを設定
        messege.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名を設定
        messege.setSenderFunctionName(FUNCTION_NAME);
        // 東西OPC識別CDを設定
        messege.setOpcSbtCd(OPC_DIVISION_WEST);

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("西OPC激甚フラグを取得します。");
        }

        try {

            // 常駐パスの同期処理(東西OPC激甚フラグを取得していない場合)
            messege = (SvreFlagStateBO) sendReceiveByStationedPath(messege, false);
        } catch (ClientTimeoutException e) {

            // CS間通信で、タイムアウトが発生した場合の異常
            throw new ConnectException(e);
        }

        // II-V1-5-2 追加開始
        if (messege != null
                && TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID.equals(
                                                        messege.getDialogMessageId())) {
            // 配信サーバの端末要求処理同時実行数制限により、
            // 処理が受付けられなかった場合の処理です。
            throw new SevereDestructionException(GEKIJIN_FLAG_FAILED_MESSAGE);
        }
        // II-V1-5-2 追加終了

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("西OPC激甚フラグの取得に成功しました。");
        }

        // 西OPC激甚フラグを設定
        clientInfo.setWestOpcSvreFlag(messege.getGekijinFlg());
        // III-V1-5-1 追加開始
        osflg = messege.getOperatingSiteFlg();
        // III-V1-5-1 追加終了
    }

    /**
     * <p>[概 要] 常駐パスを使用してサーバに応答電文を要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 同期処理です。</p>
     * @param  requestMessage 要求電文
     * @return サーバに要求した応答電文
     * @throws ConnectException       接続に失敗した場合
     * @throws ClientTimeoutException タイムアウトの場合
     */
    public ICsMessage sendReceiveByStationedPath(AbstractCsMessage requestMessage)
        throws ClientTimeoutException, ConnectException {
        return sendReceiveByStationedPath(requestMessage, true);
    }

    /**
     * <p>[概 要] 常駐パスを使用してサーバに応答電文を要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 同期処理です。</p>
     * @param  requestMessage      要求電文
     * @param  hasEandwOpcSvreFlag 東西 OPC 激甚フラグを取得済みなら true、そうでなければ false
     * @return サーバに要求した応答電文
     * @throws ConnectException       接続に失敗した場合
     * @throws ClientTimeoutException タイムアウトの場合
     */
    private ICsMessage sendReceiveByStationedPath(AbstractCsMessage requestMessage, boolean hasEandwOpcSvreFlag)
        throws ClientTimeoutException, ConnectException {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("常駐パスを使用してサーバに応答電文を要求します。");
        }

        // 端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        // 常駐パスの格納領域
        SocketCommunicationClient opcPath;
        // 常駐パスの再接続中フラグを初期化
        boolean reconnectingFlag = false;
        // III-V1-5-1 修正開始
        // // 送信パターン
        // int pattern;
        // 
        // // 東西OPC激甚フラグを取得済みの場合
        // if (hasEandwOpcSvreFlag) {
        //     // 全国監視端末かどうかを判定
        //     if (clientInfo.isCommunicationAllAreasClient()) {
        //         // 東西OPC識別CDを判定
        //         if (requestMessage.getOpcSbtCd() == OPC_DIVISION_EAST
        //             || requestMessage.getOpcSbtCd() == OPC_DIVISION_WEST) {
        //             // 東西OPC識別CDより送信パターンを取得
        //             pattern = getSendPattern(requestMessage.getOpcSbtCd());
        //         } else {
        // 
        //             // デバック出力の場合
        //             if (MHH.isDebug()) {
        // 
        //                 MHH.debug("要求電文に東西OPC識別CDが設定されていません。");
        //             }
        // 
        //             // 東西OPC識別CDの異常
        //             throw new ConnectException("getOpcSbtCd of sendReceiveByStationedPath.",
        //                                        ConnectExceptionKindCdConstants.SEVERE_REGULATED);
        //         }
        //     } else {
        //         // 接続先OPC区分より送信パターンを取得
        //         pattern = getSendPattern(Integer.parseInt(clientInfo.getConnOpcKbn()));
        //     }
        // // 上記以外の場合
        // } else {
        //     // 東西OPC識別CDを判定
        //     if (requestMessage.getOpcSbtCd() == OPC_DIVISION_EAST) {
        //         // 送信パターンに東OPCを設定
        //         pattern = OPC_DIVISION_EAST;
        //     } else if (requestMessage.getOpcSbtCd() == OPC_DIVISION_WEST) {
        //         // 送信パターンに西OPCを設定
        //         pattern = OPC_DIVISION_WEST;
        //     } else {
        // 
        //         // デバック出力の場合
        //         if (MHH.isDebug()) {
        // 
        //             MHH.debug("要求電文に東西OPC識別CDが設定されていません。");
        //         }
        // 
        //         // 東西OPC識別CDの異常
        //         throw new ConnectException("getOpcSbtCd of sendReceiveByStationedPath.",
        //                                    ConnectExceptionKindCdConstants.SEVERE_REGULATED);
        //     }
        // }
        // 
        // // 東OPCに送信の場合
        // if (pattern == OPC_DIVISION_EAST) {
        // 
        //             // デバック出力の場合
        //             if (MHH.isDebug()) {
        // 
        //                 MHH.debug("要求電文に東西OPC識別CDが設定されていません。");
        //             }
        // 
        //             // 東西OPC識別CDの異常
        //             throw new ConnectException("getOpcSbtCd of sendReceiveByStationedPath.",
        //                                        ConnectExceptionKindCdConstants.SEVERE_REGULATED);
        //         }
        //     } else {
        //         // 接続先OPC区分より送信パターンを取得
        //         pattern = getSendPattern(Integer.parseInt(clientInfo.getConnOpcKbn()));
        //     }
        // // 上記以外の場合
        // } else {
        //     // 東西OPC識別CDを判定
        //     if (requestMessage.getOpcSbtCd() == OPC_DIVISION_EAST) {
        //         // 送信パターンに東OPCを設定
        //         pattern = OPC_DIVISION_EAST;
        //     } else if (requestMessage.getOpcSbtCd() == OPC_DIVISION_WEST) {
        //         // 送信パターンに西OPCを設定
        //         pattern = OPC_DIVISION_WEST;
        //     } else {
        // 
        //         // デバック出力の場合
        //         if (MHH.isDebug()) {
        // 
        //             MHH.debug("要求電文に東西OPC識別CDが設定されていません。");
        //         }
        // 
        //         // 東西OPC識別CDの異常
        //         throw new ConnectException("getOpcSbtCd of sendReceiveByStationedPath.",
        //                                    ConnectExceptionKindCdConstants.SEVERE_REGULATED);
        //     }
        // }
        // 東OPCに送信の場合
        // if (pattern == OPC_DIVISION_EAST) {
        // 現用サイトが運用中の場合
        if (osflg == OperatingSiteFlgConstants.GENYOU_SITE_OPERATING) {
        // III-V1-5-1 修正終了

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("東OPCパスで要求電文を送信します。");
            }

            // III-V1-5-1 削除開始
            // // 激甚業務規制管理を取得
            // SevereRegulationManager manager = SevereRegulationManager.getInstance();
            // // 要求電文の電文IDが激甚業務規制中の電文IDパターンの場合
            // if (manager.isRegulatedPattern(clientInfo.getEastOpcSvreFlag(), requestMessage.getMessageId())) {
            // 
            //     // 警告ログを出力
            //     WarningLogHelper warningLogHelper = new WarningLogHelper();
            //     warningLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
            //     warningLogHelper.setMessageId("CJ01011");
            //     warningLogHelper.setMessageValues(new String[]{requestMessage.getMessageId(),
            //                                                    String.valueOf(OPC_DIVISION_EAST),
            //                                                    String.valueOf(clientInfo.getEastOpcSvreFlag())});
            //     warningLogHelper.writeLog();
            // 
            //     throw new ConnectException("【ID:" + requestMessage.getMessageId() + "】 is regulated.",
            //                                ConnectExceptionKindCdConstants.SEVERE_REGULATED);
            // }
            // III-V1-5-1 削除終了

            // 東OPCパスをプライベートロック
            synchronized (eastOpcPathLock) {
                // 東OPCパスを設定
                opcPath = eastOpcPath;

                // 東OPCパスの再接続を行うスレッドを判定
                if (eastOpcPathReconnector != null) {
                    // 東OPCパスが再接続中かどうかを設定
                    reconnectingFlag = eastOpcPathReconnector.isReconnecting();
                }
            }
        // 西OPCに送信の場合
        } else {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("西OPCパスで要求電文を送信します。");
            }

            // III-V1-5-1 削除開始
            // // 激甚業務規制管理を取得
            // SevereRegulationManager manager = SevereRegulationManager.getInstance();
            // // 要求電文の電文IDが激甚業務規制中の電文IDパターンの場合
            // if (manager.isRegulatedPattern(clientInfo.getWestOpcSvreFlag(), requestMessage.getMessageId())) {
            // 
            //     // 警告ログを出力
            //     WarningLogHelper warningLogHelper = new WarningLogHelper();
            //     warningLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
            //     warningLogHelper.setMessageId("CJ01011");
            //     warningLogHelper.setMessageValues(new String[]{requestMessage.getMessageId(),
            //                                                    String.valueOf(OPC_DIVISION_WEST),
            //                                                    String.valueOf(clientInfo.getWestOpcSvreFlag())});
            //     warningLogHelper.writeLog();
            // 
            //     throw new ConnectException("【ID:" + requestMessage.getMessageId() + "】 is regulated.",
            //                                ConnectExceptionKindCdConstants.SEVERE_REGULATED);
            // }
            // III-V1-5-1 削除終了

            // 西OPCパスをプライベートロック
            synchronized (westOpcPathLock) {
                // 西OPCパスを設定
                opcPath = westOpcPath;

                // 西OPCパスの再接続を行うスレッドを判定
                if (westOpcPathReconnector != null) {
                    // 西OPCパスが再接続中かどうかを設定
                    reconnectingFlag = westOpcPathReconnector.isReconnecting();
                }
            }
        }

        // 東西OPC激甚フラグを取得済みの場合及び常駐パスが再接続中の場合
        if (hasEandwOpcSvreFlag && reconnectingFlag) {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("常駐パスが再接続中です。");
            }

            // CS間通信の再接続中の異常
            throw new ConnectException("sendByStationedPath is being reconnecting now of stationedPath.",
                                       ConnectExceptionKindCdConstants.SEVERE_REGULATED);
        }

        // 要求電文の共通ヘッダ項目を設定
        requestMessage.setClientId(clientInfo.getTermIpAddrss());
        requestMessage.setUserId(clientInfo.getUserId());
        requestMessage.setPersonalUserId(clientInfo.getPersonalUserId());

        // 個人ユーザとして識別されているかどうかを判定
        if (ClientCommonInfo.getInstance().isPersonalized()) {
            requestMessage.setPersonalUserName(clientInfo.getPersonalUserName());
        } else {
            requestMessage.setPersonalUserName(clientInfo.getUserName());
        }

        requestMessage.setCompanyNm(clientInfo.getCompanyNm());
        requestMessage.setBusyoNm(clientInfo.getBusyoNm());
        requestMessage.setTermId(clientInfo.getTermId());
        requestMessage.setUserKbnCd(clientInfo.getUserKbnCd());
        requestMessage.setSenderIpAddress(clientInfo.getTermIpAddrss());
        //CWK2-0039SP 追加行
        requestMessage.setLogTraceKey(createLogTraceKey(clientInfo.getTermIpAddrss()));

        //CWK2-0162SI4 追加行
        //CWK2-0102MA  削除行
        //StationedPathInactivityMonitor monitor = StationedPathInactivityMonitor.getInstance();

        try {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("【電文ID：" + requestMessage.getMessageId() + "】要求電文の送信を開始します。");
            }

            //CWK2-0162SI4 追加開始
            //CWK2-0102MA  削除開始
            //if (pattern == OPC_DIVISION_EAST) {
            //    monitor.resetEastOpcPathMonitoring();
            //} else {
            //    monitor.resetWestOpcPathMonitoring();
            //}
            //CWK2-0162SI4 追加終了
            //CWK2-0102MA  削除終了

            // サーバから受信通知データを取得
            INotificationData notificationData = opcPath.sendMessage(requestMessage);

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("【電文ID：" + requestMessage.getMessageId() + "】要求電文の送信に成功し、応答電文を取得しました。");
            }

            // 受信通知データから取得したレスポンスデータを設定
            IResponse responce = notificationData.getResponse();

            // レスポンスデータより応答電文を取得
            ICsMessage responseMessage = (ICsMessage) responce.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // 応答電文を返す
            return responseMessage;
        } catch (ComwareCommunicationClientTimeoutException e) {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("常駐パスのCS間通信で、タイムアウトが発生しました。");
            }

            // CS間通信で、タイムアウトが発生した場合の異常
            throw new ClientTimeoutException(e);

        } catch (ComwareCommunicationClientException e) {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("常駐パスのCS間通信で、クライアント側で異常が発生しました。");
            }

            // CS間通信のクライアント側で異常
            throw new ConnectException(e);

        } catch (ComwareCommunicationManagerException e) {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("常駐パスのCS間通信で、サーバ側で異常が発生しました。");
            }

            // CS間通信のサーバ側で異常
            throw new ConnectException(e);

        }
    }
    
    // III-V1-5-1追加開始
    /**
     * <p>[概 要] 非常駐パスを張り、サーバに応答電文を要求します。</p>
     * <p>[詳 細] 引数の値で運用中サイトフラグを更新し、任意のサイトに電文を送る。</p>
     * <p>[備 考] 同期処理です。</p>
     * @param  requestMessage 要求電文
     * @param osflg 運用中サイトフラグ
     * @return サーバに要求した応答電文
     * @throws ConnectException       接続に失敗した場合
     * @throws ClientTimeoutException タイムアウトの場合
     */
    public ICsMessage sendReceiveByTempraryPath(AbstractCsMessage requestMessage,
            int osflg) throws ClientTimeoutException, ConnectException {
        this.osflg = osflg;
        return sendReceiveByTempraryPath(requestMessage);
    }
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] 非常駐パスを張り、サーバに応答電文を要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 同期処理です。</p>
     * @param  requestMessage 要求電文
     * @return サーバに要求した応答電文
     * @throws ConnectException       接続に失敗した場合
     * @throws ClientTimeoutException タイムアウトの場合
     */
    public ICsMessage sendReceiveByTempraryPath(AbstractCsMessage requestMessage)
        throws ClientTimeoutException, ConnectException {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("非常駐パスを張り、サーバに応答電文を要求します。");
        }

        // 端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        // 非常駐パスを生成
        SocketCommunicationClient opcPath = null;
        // 受信通知データを生成
        INotificationData notificationData = null;
        // 送信パターン
        // III-V1-5-1 削除行
        // int pattern;
        // 送信先OPCIPアドレス
        String sendIpAddrss;

        // III-V1-5-1 修正開始
        // // 全国監視端末または統制措置端末かどうかを判定
        // /*
        //  * ▼ 統制措置端末を条件に入れる理由について ▼
        //  * 統制端末からお客様端末の設定を行う際に、ビル検索を使用します。
        //  * お客様端末は全国端末なので、ビル検索の表示範囲が全国になるからです。
        //  */
        // if (clientInfo.isCommunicationAllAreasClient() || clientInfo.isRegulationTerminalUser()) {
        //     // 東西OPC識別CDを判定
        //     if (requestMessage.getOpcSbtCd() == OPC_DIVISION_EAST
        //         || requestMessage.getOpcSbtCd() == OPC_DIVISION_WEST) {
        //         // 東西OPC識別CDより送信パターンを取得
        //         pattern = getSendPattern(requestMessage.getOpcSbtCd());
        //     } else {
        // 
        //         // デバック出力の場合
        //         if (MHH.isDebug()) {
        // 
        //             MHH.debug("要求電文に東西OPC識別CDが設定されていません。");
        //         }
        // 
        //         // 東西OPC識別CDの異常
        //         throw new ConnectException("getOpcSbtCd of sendReceiveByTemporaryPath.",
        //                                    ConnectExceptionKindCdConstants.SEVERE_REGULATED);
        //     }
        // } else {
        //     // 接続先OPC区分より送信パターンを取得
        //     pattern = getSendPattern(Integer.parseInt(clientInfo.getConnOpcKbn()));
        // }
        // 
        // // 東OPCに送信の場合
        // if (pattern == OPC_DIVISION_EAST) {
        if (osflg == OperatingSiteFlgConstants.GENYOU_SITE_OPERATING) {
        // III-V1-5-1 修正終了
            
            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("東OPCパスで要求電文を送信します。");
            }

            // III-V1-5-1 削除開始
            // // 激甚業務規制管理を取得
            // SevereRegulationManager manager = SevereRegulationManager.getInstance();
            // // 要求電文の電文IDが激甚業務規制中の電文IDパターンの場合
            // if (manager.isRegulatedPattern(clientInfo.getEastOpcSvreFlag(), requestMessage.getMessageId())) {
            // 
            //     // 警告ログを出力
            //     WarningLogHelper warningLogHelper = new WarningLogHelper();
            //     warningLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
            //     warningLogHelper.setMessageId("CJ01011");
            //     warningLogHelper.setMessageValues(new String[]{requestMessage.getMessageId(),
            //                                                    String.valueOf(OPC_DIVISION_EAST),
            //                                                    String.valueOf(clientInfo.getEastOpcSvreFlag())});
            //     warningLogHelper.writeLog();
            // 
            //     throw new ConnectException("【ID:" + requestMessage.getMessageId() + "】 is regulated.",
            //                                ConnectExceptionKindCdConstants.SEVERE_REGULATED);
            // }
            // III-V1-5-1 削除終了

            // 東OPC業務サーバIPアドレスを設定
            sendIpAddrss = eastOpcOperationServerIpAddress;
        // 西OPCに送信の場合
        } else {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("西OPCパスで要求電文を送信します。");
            }

            // III-V1-5-1 削除開始
            // // 激甚業務規制管理を取得
            // SevereRegulationManager manager = SevereRegulationManager.getInstance();
            // // 要求電文の電文IDが激甚業務規制中の電文IDパターンの場合
            // if (manager.isRegulatedPattern(clientInfo.getWestOpcSvreFlag(), requestMessage.getMessageId())) {
            // 
            //     // 警告ログを出力
            //     WarningLogHelper warningLogHelper = new WarningLogHelper();
            //     warningLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
            //     warningLogHelper.setMessageId("CJ01011");
            //     warningLogHelper.setMessageValues(new String[]{requestMessage.getMessageId(),
            //                                                    String.valueOf(OPC_DIVISION_WEST),
            //                                                    String.valueOf(clientInfo.getWestOpcSvreFlag())});
            //     warningLogHelper.writeLog();
            // 
            //     throw new ConnectException("【ID:" + requestMessage.getMessageId() + "】 is regulated.",
            //                                ConnectExceptionKindCdConstants.SEVERE_REGULATED);
            // }
            // III-V1-5-1 削除終了

            // 西OPC業務サーバIPアドレスを設定
            sendIpAddrss = westOpcOperationServerIpAddress;
        }

        // 要求電文の共通ヘッダ項目を設定
        requestMessage.setClientId(clientInfo.getTermIpAddrss() + ClientUtil.getSequence());
        requestMessage.setUserId(clientInfo.getUserId());
        requestMessage.setPersonalUserId(clientInfo.getPersonalUserId());

        // 個人ユーザとして識別されているかどうかを判定
        if (ClientCommonInfo.getInstance().isPersonalized()) {
            requestMessage.setPersonalUserName(clientInfo.getPersonalUserName());
        } else {
            requestMessage.setPersonalUserName(clientInfo.getUserName());
        }

        requestMessage.setCompanyNm(clientInfo.getCompanyNm());
        requestMessage.setBusyoNm(clientInfo.getBusyoNm());
        requestMessage.setTermId(clientInfo.getTermId());
        requestMessage.setUserKbnCd(clientInfo.getUserKbnCd());
        requestMessage.setSenderIpAddress(clientInfo.getTermIpAddrss());
        //CWK2-0039SP 追加行
        requestMessage.setLogTraceKey(createLogTraceKey(clientInfo.getTermIpAddrss()));

        try {

            // 非常駐パスを生成(送信先OPCIPアドレス, 業務サーバポート番号)
            opcPath = new SocketCommunicationClient(sendIpAddrss, operationServerPort);
            // 非常駐パスのレスポンスタイムアウト時間を設定
            opcPath.setResponseTime(temporaryPathTimeOut);

            // デバック出力の場合
            if (MHH.isDebug()) {
                //CWK2-0072PT2 修正行
                //MHH.debug("非常駐パスに接続を開始します。");
                MHH.debug("非常駐パスに接続を開始します。"
                    + "(タイムアウト時間：" + opcPath.getResponseTime() + "秒)");
            }

            // 非常駐パスを接続(端末IPアドレス + 現在時間のミリ秒)
            opcPath.connect(requestMessage.getClientId());

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("非常駐パスの接続に成功しました。");
            }

            //CWK2-0072PT2 追加開始
            TemporaryPathTimeoutConfig timeoutConfig = TemporaryPathTimeoutConfig.getInstance();
            int responseTime = timeoutConfig.get(requestMessage.getMessageId());
            opcPath.setResponseTime(responseTime);
            //CWK2-0072PT2 追加終了

            // デバック出力の場合
            if (MHH.isDebug()) {
                //CWK2-0072PT2 修正行
                //MHH.debug("【電文ID：" + requestMessage.getMessageId() + "】要求電文の送信を開始します。");
                MHH.debug("【電文ID：" + requestMessage.getMessageId() + "】要求電文の送信を開始します。"
                    + "(タイムアウト時間：" + opcPath.getResponseTime() + "秒)");
            }

            // サーバから取得した受信通知データを設定
            notificationData = opcPath.sendMessage(requestMessage);

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("【電文ID：" + requestMessage.getMessageId() + "】要求電文の送信に成功し、応答電文を取得しました。");
            }

            //CWK2-0072PT2 削除開始
            // 非常駐パスがあり、接続状態の場合
            //if (opcPath != null && opcPath.isConnected()) {
                // 非常駐パスの切断
            //    opcPath.close();
            //}
            //CWK2-0072PT2 削除終了

            // 受信通知データから取得したレスポンスデータを設定
            IResponse responce = notificationData.getResponse();

            // レスポンスデータより応答電文を取得
            ICsMessage responseMessage = (ICsMessage) responce.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // 応答電文を返す
            return responseMessage;
        } catch (ComwareCommunicationClientTimeoutException e) {
            //CWK2-0072PT2 削除開始
            // 非常駐パスがあり、接続状態の場合
            //if (opcPath != null && opcPath.isConnected()) {
                // 非常駐パスの切断
            //    opcPath.close();
            //}
            //CWK2-0072PT2 削除終了

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("非常駐パスのCS間通信で、タイムアウトが発生しました。");
            }

            // CS間通信で、タイムアウトが発生した場合の異常
            throw new ClientTimeoutException(e);
        } catch (ComwareCommunicationClientException e) {
            //CWK2-0072PT2 削除開始
            // 非常駐パスがあり、接続状態の場合
            //if (opcPath != null && opcPath.isConnected()) {
                // 非常駐パスの切断
            //    opcPath.close();
            //}
            //CWK2-0072PT2 削除終了

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("非常駐パスのCS間通信で、クライアント側で異常が発生しました。");
            }

            // CS間通信のクライアント側で異常
            throw new ConnectException(e);
        } catch (ComwareAlreadyConnectedException e) {
            //CWK2-0072PT2 削除開始
            // 非常駐パスがあり、接続状態の場合
            //if (opcPath != null && opcPath.isConnected()) {
                // 非常駐パスの切断
            //    opcPath.close();
            //}
            //CWK2-0072PT2 削除終了

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("非常駐パスのCS間通信で、既に接続されている異常が発生しました。");
            }

            // CS間通信で、既に接続されている異常
            throw new ConnectException(e);
        } catch (ComwareCommunicationManagerException e) {
            //CWK2-0072PT2 削除開始
            // 非常駐パスがあり、接続状態の場合
            //if (opcPath != null && opcPath.isConnected()) {
                // 非常駐パスの切断
            //    opcPath.close();
            //}
            //CWK2-0072PT2 削除終了

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("非常駐パスのCS間通信で、サーバ側で異常が発生しました。");
            }

            // CS間通信のサーバ側で異常
            throw new ConnectException(e);
        //CWK2-0072PT2 修正開始
        //}
        } finally {
            if ((opcPath != null) && opcPath.isConnected()) {
                opcPath.setResponseTime(temporaryPathTimeOut);

                if (MHH.isDebug()) {
                    MHH.debug("非常駐パスを切断します。"
                            + "(タイムアウト時間：" + opcPath.getResponseTime() + "秒)");
                }

                //CWK2-0067PT2 修正開始
                //opcPath.close();
                try {
                    opcPath.close();
                } catch (NullPointerException npEx) {
                    // N111 変更開始
                    //// Raspberry内部での排他制御の関係で稀にNPEがスローされるが
                    //// ソケットは正常にクローズされているので無視して構わない
                    // パス残存事象のRaspberry内の解析のため、NullPointerException発生時にWARNログを出力
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                    logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
                    logHelper.setException(npEx);
                    logHelper.writeLog();
                    // N111 変更終了
                }
                //CWK2-0067PT2 修正終了
            }
        }
        //CWK2-0072PT2 修正終了

    }

    /**
     * <p>[概 要] 配信サーバに非常駐パスを張り、応答電文を要求します。</p>
     * <p>[詳 細] 激甚状態による、電文の投げ替えは行わず、常に指定されたOPCに対して送信します。</p>
     * <p>[備 考] 同期処理です。</p>
     * @param  requestMessage 要求電文
     * @return サーバに要求した応答電文
     * @throws ConnectException       接続に失敗した場合
     * @throws ClientTimeoutException タイムアウトの場合
     */
    public ICsMessage sendReceiveByTempraryPathToPublishing(AbstractCsMessage requestMessage)
        throws ClientTimeoutException, ConnectException {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("非常駐パスを張り、配信サーバに応答電文を要求します。");
        }

        // 端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        // 非常駐パスを生成
        SocketCommunicationClient opcPath = null;
        // 受信通知データを生成
        INotificationData notificationData = null;
        // 送信先OPCIPアドレス
        String sendIpAddrss;

        // III-V1-5-1 修正開始
        // 東OPCに送信の場合
        // if (requestMessage.getOpcSbtCd() == OPC_DIVISION_EAST) {
        // 現用サイトフラグが運用中の場合
        if (osflg == OperatingSiteFlgConstants.GENYOU_SITE_OPERATING) {
        // III-V1-5-1 修正終了

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("東OPCパスで要求電文を送信します。");
            }

            // III-V1-5-1 削除開始
            // // 激甚業務規制管理を取得
            // SevereRegulationManager manager = SevereRegulationManager.getInstance();
            // // 要求電文の電文IDが激甚業務規制中の電文IDパターンの場合
            // if (manager.isRegulatedPattern(clientInfo.getEastOpcSvreFlag(), requestMessage.getMessageId())) {
            // 
            //     // 警告ログを出力
            //     WarningLogHelper warningLogHelper = new WarningLogHelper();
            //     warningLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
            //     warningLogHelper.setMessageId("CJ01011");
            //     warningLogHelper.setMessageValues(new String[]{requestMessage.getMessageId(),
            //                                                    String.valueOf(OPC_DIVISION_EAST),
            //                                                    String.valueOf(clientInfo.getEastOpcSvreFlag())});
            //     warningLogHelper.writeLog();
            // 
            //     throw new ConnectException("【ID:" + requestMessage.getMessageId() + "】 is regulated.",
            //                                ConnectExceptionKindCdConstants.SEVERE_REGULATED);
            // }
            // III-V1-5-1 削除終了

            // 東OPC配信サーバIPアドレスを設定
            sendIpAddrss = eastOpcPublishServerIpAddress;
        // 西OPCに送信の場合
        } else {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("西OPCパスで要求電文を送信します。");
            }

            // III-V1-5-1 削除開始
            // // 激甚業務規制管理を取得
            // SevereRegulationManager manager = SevereRegulationManager.getInstance();
            // // 要求電文の電文IDが激甚業務規制中の電文IDパターンの場合
            // if (manager.isRegulatedPattern(clientInfo.getWestOpcSvreFlag(), requestMessage.getMessageId())) {
            // 
            //     // 警告ログを出力
            //     WarningLogHelper warningLogHelper = new WarningLogHelper();
            //     warningLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
            //     warningLogHelper.setMessageId("CJ01011");
            //     warningLogHelper.setMessageValues(new String[]{requestMessage.getMessageId(),
            //                                                    String.valueOf(OPC_DIVISION_WEST),
            //                                                    String.valueOf(clientInfo.getWestOpcSvreFlag())});
            //     warningLogHelper.writeLog();
            // 
            //     throw new ConnectException("【ID:" + requestMessage.getMessageId() + "】 is regulated.",
            //                                ConnectExceptionKindCdConstants.SEVERE_REGULATED);
            // }
            // III-V1-5-1 削除終了

            // 西OPC配信サーバIPアドレスを設定
            sendIpAddrss = westOpcPublishServerIpAddress;
        }

        // 要求電文の共通ヘッダ項目を設定
        requestMessage.setClientId(clientInfo.getTermIpAddrss() + ClientUtil.getSequence());
        requestMessage.setUserId(clientInfo.getUserId());
        requestMessage.setPersonalUserId(clientInfo.getPersonalUserId());

        // 個人ユーザとして識別されているかどうかを判定
        if (ClientCommonInfo.getInstance().isPersonalized()) {
            requestMessage.setPersonalUserName(clientInfo.getPersonalUserName());
        } else {
            requestMessage.setPersonalUserName(clientInfo.getUserName());
        }

        requestMessage.setCompanyNm(clientInfo.getCompanyNm());
        requestMessage.setBusyoNm(clientInfo.getBusyoNm());
        requestMessage.setTermId(clientInfo.getTermId());
        requestMessage.setUserKbnCd(clientInfo.getUserKbnCd());
        requestMessage.setSenderIpAddress(clientInfo.getTermIpAddrss());
        //CWK2-0039SP 追加行
        requestMessage.setLogTraceKey(createLogTraceKey(clientInfo.getTermIpAddrss()));

        try {

            // 非常駐パスを生成(送信先OPCIPアドレス, 配信サーバポート番号)
            opcPath = new SocketCommunicationClient(sendIpAddrss, publishServerPort);
            // 非常駐パスのレスポンスタイムアウト時間を設定
            opcPath.setResponseTime(temporaryPathTimeOut);

            // デバック出力の場合
            if (MHH.isDebug()) {
                //CWK2-0072PT2 修正行
                //MHH.debug("非常駐パスに接続を開始します。");
                MHH.debug("非常駐パスに接続を開始します。"
                    + "(タイムアウト時間：" + opcPath.getResponseTime() + "秒)");
            }

            // 非常駐パスを接続(端末IPアドレス + 現在時間のミリ秒)
            opcPath.connect(requestMessage.getClientId());

            //CWK2-0072PT2 追加開始
            TemporaryPathTimeoutConfig timeoutConfig = TemporaryPathTimeoutConfig.getInstance();
            int responseTime = timeoutConfig.get(requestMessage.getMessageId());
            opcPath.setResponseTime(responseTime);
            //CWK2-0072PT2 追加終了

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("非常駐パスの接続に成功しました。");
                //CWK2-0072PT2 修正行
                //MHH.debug("【電文ID：" + requestMessage.getMessageId() + "】要求電文の送信を開始します。");
                MHH.debug("【電文ID：" + requestMessage.getMessageId() + "】要求電文の送信を開始します。"
                    + "(タイムアウト時間：" + opcPath.getResponseTime() + "秒)");
            }

            // サーバから取得した受信通知データを設定
            notificationData = opcPath.sendMessage(requestMessage);

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("【電文ID：" + requestMessage.getMessageId() + "】要求電文の送信に成功し、応答電文を取得しました。");
            }

            //CWK2-0072PT2 削除開始
            // 非常駐パスがあり、接続状態の場合
            //if (opcPath != null && opcPath.isConnected()) {
                // 非常駐パスの切断
            //    opcPath.close();
            //}
            //CWK2-0072PT2 削除終了

            // 受信通知データから取得したレスポンスデータを設定
            IResponse responce = notificationData.getResponse();

            // レスポンスデータより応答電文を取得
            ICsMessage responseMessage = (ICsMessage) responce.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // 応答電文を返す
            return responseMessage;
        } catch (ComwareCommunicationClientTimeoutException e) {
            //CWK2-0072PT2 削除開始
            // 非常駐パスがあり、接続状態の場合
            //if (opcPath != null && opcPath.isConnected()) {
                // 非常駐パスの切断
            //    opcPath.close();
            //}
            //CWK2-0072PT2 削除終了

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("配信サーバとの非常駐パスのCS間通信で、タイムアウトが発生しました。");
            }

            // CS間通信で、タイムアウトが発生した場合の異常
            throw new ClientTimeoutException(e);
        } catch (ComwareCommunicationClientException e) {
            //CWK2-0072PT2 削除開始
            // 非常駐パスがあり、接続状態の場合
            //if (opcPath != null && opcPath.isConnected()) {
                // 非常駐パスの切断
            //    opcPath.close();
            //}
            //CWK2-0072PT2 削除終了

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("配信サーバとの非常駐パスのCS間通信で、クライアント側で異常が発生しました。");
            }

            // CS間通信のクライアント側で異常
            throw new ConnectException(e);
        } catch (ComwareAlreadyConnectedException e) {
            //CWK2-0072PT2 削除開始
            // 非常駐パスがあり、接続状態の場合
            //if (opcPath != null && opcPath.isConnected()) {
                // 非常駐パスの切断
            //    opcPath.close();
            //}
            //CWK2-0072PT2 削除終了

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("配信サーバとの非常駐パスのCS間通信で、既に接続されている異常が発生しました。");
            }

            // CS間通信で、既に接続されている異常
            throw new ConnectException(e);
        } catch (ComwareCommunicationManagerException e) {
            //CWK2-0072PT2 削除開始
            // 非常駐パスがあり、接続状態の場合
            //if (opcPath != null && opcPath.isConnected()) {
                // 非常駐パスの切断
            //    opcPath.close();
            //}
            //CWK2-0072PT2 削除終了

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("配信サーバとの非常駐パスのCS間通信で、サーバ側で異常が発生しました。");
            }

            // CS間通信のサーバ側で異常
            throw new ConnectException(e);
        //CWK2-0072PT2 修正開始
        //}
        } finally {
            if ((opcPath != null) && opcPath.isConnected()) {
                opcPath.setResponseTime(temporaryPathTimeOut);

                if (MHH.isDebug()) {
                    MHH.debug("非常駐パスを切断します。"
                            + "(タイムアウト時間：" + opcPath.getResponseTime() + "秒)");
                }

                //CWK2-0067PT2 修正開始
                //opcPath.close();
                try {
                    opcPath.close();
                } catch (NullPointerException npEx) {
                    // N111 変更開始
                    //// Raspberry内部での排他制御の関係で稀にNPEがスローされるが
                    //// ソケットは正常にクローズされているので無視して構わない
                    // パス残存事象のRaspberry内の解析のため、NullPointerException発生時にWARNログを出力
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                    logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
                    logHelper.setException(npEx);
                    logHelper.writeLog();
                    // N111 変更終了
                }
                //CWK2-0067PT2 修正終了
            }
        }
        //CWK2-0072PT2 修正終了

    }

    /**
     * <p>[概 要] 常駐パスの再接続を行うスレッドを開始します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param connDivision 接続区分
     */
    public void startOpcPathReconnector(int connDivision) {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("常駐パスの再接続を行うスレッドを開始します。");
        }

        // 接続区分を判定
        if (connDivision == OPC_DIVISION_EAST) {
            // 東OPCパスをプライベートロック
            synchronized (eastOpcPathLock) {
                // 東OPCパスの再接続を行うスレッドが開始されていない場合
                if (eastOpcPathReconnector == null || !eastOpcPathReconnector.isReconnecting()) {
                    if (eastOpcPathReconnector != null) {
                        // 東OPCパスの再接続を行うスレッドを中断
                        eastOpcPathReconnector.interruption();
                    }
                    // 東OPCパスの再接続を行うスレッドを開始
                    eastOpcPathReconnector = new EastOpcPathReconnector();
                    eastOpcPathReconnector.reconnect();
                }
            }
        } else {
            // 西OPCパスをプライベートロック
            synchronized (westOpcPathLock) {
                // 西OPCパスの再接続を行うスレッドが開始されていない場合
                if (westOpcPathReconnector == null || !westOpcPathReconnector.isReconnecting()) {
                    if (westOpcPathReconnector != null) {
                        // 西OPCパスの再接続を行うスレッドを中断
                        westOpcPathReconnector.interruption();
                    }
                    // 西OPCパスの再接続を行うスレッドを開始
                    westOpcPathReconnector = new WestOpcPathReconnector();
                    westOpcPathReconnector.reconnect();
                }
            }
        }
    }

    /**
     * <p>[概 要] 常駐パスの接続状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathDivision 常駐パス確認区分
     * @return 接続されていれば true、そうでなければ false
     */
    public boolean isConnected(int pathDivision) {

        if (pathDivision == OPC_DIVISION_EAST) {
            // 東OPCパスをプライベートロック
            synchronized (eastOpcPathLock) {
                // 東OPCパスの接続状態を判定
                if (eastOpcPath != null && eastOpcPath.isConnected()) {
                    return true;
                }
                return false;
            }
        } else {
            // 西OPCパスをプライベートロック
            synchronized (westOpcPathLock) {
                // 西OPCパスの接続状態を判定
                if (westOpcPath != null && westOpcPath.isConnected()) {
                    return true;
                }
                return false;
            }
        }
    }

    /**
     * <p>[概 要] ログトレースキーを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termIpAddress 端末 IP アドレス
     * @return ログトレースキー
     */
    private String createLogTraceKey(String termIpAddress) {

        StringBuffer sb = new StringBuffer();

        sb.append("TM-");
        sb.append(termIpAddress);
        sb.append('-');
        sb.append(System.currentTimeMillis());

        return new String(sb);

    }

    /**
     * <p>[概 要] 無通信状態となった東 OPC 常駐パスを切断します。</p>
     * <p>[詳 細] 東 OPC 常駐パスを切断し、常駐パス切断リスナ経由で
     *            常駐パス再接続処理を実行します。</p>
     * <p>[備 考] 東 OPC 常駐パスがすでに切断されている、または再接続中だった場合は
     *            何もせずに false を返します。</p>
     * <p>[履 歴] CWK2-0162SI4 対応により追加。</p>
     * @return 東 OPC 常駐パスを切断した場合は true、そうでなければ false
     */
    boolean closeInactiveEastOpcPath() {

        synchronized (eastOpcPathLock) {
            // 東 OPC 常駐パスの再接続中であれば何もしない
            if ((eastOpcPathReconnector != null) && eastOpcPathReconnector.isReconnecting()) {
                return false;
            }

            // すでに東 OPC 常駐パスが切断されている場合は何もしない
            if ((eastOpcPath == null) || !eastOpcPath.isConnected()) {
                return false;
            }

            // 東 OPC 常駐パスをクローズする
            //CWK2-0067PT2 修正開始
            //eastOpcPath.close();
            try {
                eastOpcPath.close();
            } catch (NullPointerException npEx) {
                // N111 変更開始
                //// Raspberry内部での排他制御の関係で稀にNPEがスローされるが
                //// ソケットは正常にクローズされているので無視して構わない
                // パス残存事象のRaspberry内の解析のため、NullPointerException発生時にWARNログを出力
                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
                logHelper.setException(npEx);
                logHelper.writeLog();
                // N111 変更終了
            }
            //CWK2-0067PT2 修正終了
        }

        return true;

    }

    /**
     * <p>[概 要] 無通信状態となった西 OPC 常駐パスを切断します。</p>
     * <p>[詳 細] 西 OPC 常駐パスを切断し、常駐パス切断リスナ経由で
     *            常駐パス再接続処理を実行します。</p>
     * <p>[備 考] 西 OPC 常駐パスがすでに切断されている、または再接続中だった場合は
     *            何もせずに false を返します。</p>
     * <p>[履 歴] CWK2-0162SI4 対応により追加。</p>
     * @return 西 OPC 常駐パスを切断した場合は true、そうでなければ false
     */
    boolean closeInactiveWestOpcPath() {

        synchronized (westOpcPathLock) {
            // 西 OPC 常駐パスの再接続中であれば何もしない
            if ((westOpcPathReconnector != null) && westOpcPathReconnector.isReconnecting()) {
                return false;
            }

            // すでに西 OPC 常駐パスが切断されている場合は何もしない
            if ((westOpcPath == null) || !westOpcPath.isConnected()) {
                return false;
            }

            // 西 OPC 常駐パスをクローズする
            //CWK2-0067PT2 修正開始
            //westOpcPath.close();
            try {
                westOpcPath.close();
            } catch (NullPointerException npEx) {
                // N111 変更開始
                //// Raspberry内部での排他制御の関係で稀にNPEがスローされるが
                //// ソケットは正常にクローズされているので無視して構わない
                // パス残存事象のRaspberry内の解析のため、NullPointerException発生時にWARNログを出力
                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
                logHelper.setException(npEx);
                logHelper.writeLog();
                // N111 変更終了
            }
            //CWK2-0067PT2 修正終了
        }

        return true;

    }

    /**
     * <p>[概 要] 非常駐パス接続要求時のレスポンスタイムアウト時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0072PT2 対応により追加。</p>
     * @return 非常駐パス接続要求時のレスポンスタイムアウト時間
     */
    int getTemporaryPathTimeout() {
        return temporaryPathTimeOut;
    }

    /**
     * <p>[概 要] 東 OPC 常駐パスにおける直近の電文受信時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応により追加。</p>
     * @return 東 OPC 常駐パスにおける直近の電文受信時間
     */
    long getEastLastMsgArrivalTime() {
        synchronized (eastOpcPathLock) {
            return eastLastMsgArrivalTime;
        }
    }

    /**
     * <p>[概 要] 東 OPC 常駐パスにおける直近の電文受信時間を現在の時間に更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応により追加。</p>
     * @return 現在の時間
     */
    private long updateEastLastMsgArrivalTime() {
        synchronized (eastOpcPathLock) {
            eastLastMsgArrivalTime = System.currentTimeMillis();
            return eastLastMsgArrivalTime;
        }
    }

    /**
     * <p>[概 要] 西 OPC 常駐パスにおける直近の電文受信時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応により追加。</p>
     * @return 西 OPC 常駐パスにおける直近の電文受信時間
     */
    long getWestLastMsgArrivalTime() {
        synchronized (westOpcPathLock) {
            return westLastMsgArrivalTime;
        }
    }

    /**
     * <p>[概 要] 西 OPC 常駐パスにおける直近の電文受信時間を現在の時間に更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応により追加。</p>
     * @return 現在の時間
     */
    private long updateWestLastMsgArrivalTime() {
        synchronized (westOpcPathLock) {
            westLastMsgArrivalTime = System.currentTimeMillis();
            return westLastMsgArrivalTime;
        }
    }

    /**
     * <p>[詳 細] 常駐パスの CS 間切断通知を受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.11 $</p>
     * @author 西村 正英
     */
    private final class CsDisconnectListener implements ICsDisconnectListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: CommunicationClient.java,v 1.11 2017/06/15 08:20:24 t.tagashira Exp $";

        /**
         * 接続区分です。
         */
        private int connDivision;


        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newConnDivision 接続区分
         */
        private CsDisconnectListener(int newConnDivision) {
            this.connDivision = newConnDivision;
        }


        /**
         * <p>[概 要] 常駐パスの CS 間切断通知イベントが発生すると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param disconnectEvent CS 間の切断時に通知されるイベント
         */
        public void csDisconnected(DisconnectEvent disconnectEvent) {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("常駐パスの CS 間切断通知を検出しました。");
            }

            //CWK2-0162SI4 追加開始
            StationedPathInactivityMonitor monitor = StationedPathInactivityMonitor.getInstance();

            if (connDivision == OPC_DIVISION_EAST) {
                monitor.stopEastOpcPathMonitoring();
            } else {
                monitor.stopWestOpcPathMonitoring();
            }
            //CWK2-0162SI4 追加終了

            // 端末基盤で使用する常駐パスの切断時に通知されるイベントを生成
            BaseStationedPathDisconnectEvent event = new BaseStationedPathDisconnectEvent();
            // 東西OPC切断CDに接続区分を設定
            event.setOpcDisconnectCd(connDivision);
            // 常駐パスの切断通知リスナーを生成
            IStationedPathDisconnectListener listener;

            // 常駐パスの切断通知リスナーのリストサイズ
            int maxSize = disconnectListenerList.size();
            for (int i = 0; i < maxSize; i++) {
                // 取得した常駐パスの切断通知リスナーを設定
                listener = (IStationedPathDisconnectListener) disconnectListenerList.get(i);
                // 常駐パスの切断通知
                listener.stationedPathDisconnected(event);
            }

            // 常駐パスの再接続を行うスレッドを開始
            startOpcPathReconnector(connDivision);

        }
    }

    /**
     * <p>[概 要] 常駐パスから受信通知を受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.11 $</p>
     * @author 西村 正英
     */
    private class NotificationDataListener implements INotificationDataListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: CommunicationClient.java,v 1.11 2017/06/15 08:20:24 t.tagashira Exp $";

        //CWK2-0162SI4 追加開始
        /**
         * 接続区分です。
         */
        private final int connDivision;
        //CWK2-0162SI4 追加終了

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] CWK2-0162SI4 対応により追加。</p>
         * @param newConnDivision 接続区分
         */
        private NotificationDataListener(int newConnDivision) {
            this.connDivision = newConnDivision;
        }

        /**
         * <p>[概 要] 常駐パスから受信通知が発生すると呼び出されます。</p>
         * <p>[詳 細] 受信通知データのメッセージ ID に該当する業務ディスパッチャーに、
         *            受信通知データを渡します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param notificationData 受信通知データ
         */
        public void notificationDataArrived(INotificationData notificationData) {

            //CWK2-0037S後 追加開始
            long lastMsgArrivalTime = 0L;

            if (connDivision == OPC_DIVISION_EAST) {
                lastMsgArrivalTime = updateEastLastMsgArrivalTime();
            } else {
                lastMsgArrivalTime = updateWestLastMsgArrivalTime();
            }
            //CWK2-0037S後 追加終了

            // 受信通知データを判定
            if (notificationData != null) {
                // 受信通知データよりメッセージを取得
                ICsMessage csMessage = (ICsMessage) notificationData.getMessage();

                // メッセージを判定
                if (csMessage != null) {
                    //CWK2-0162SI4 追加開始
                    StationedPathInactivityMonitor monitor = StationedPathInactivityMonitor.getInstance();

                    if (connDivision == OPC_DIVISION_EAST) {
                        //CWK2-0037S後 修正行
                        //monitor.resetEastOpcPathMonitoring();
                        monitor.resetEastOpcPathMonitoring(lastMsgArrivalTime);
                    } else {
                        //CWK2-0037S後 修正行
                        //monitor.resetWestOpcPathMonitoring();
                        monitor.resetWestOpcPathMonitoring(lastMsgArrivalTime);
                    }
                    //CWK2-0162SI4 追加終了

                    for (int i = 0; i < dispatchPattern.size(); i++) {
                        DispatchPatternBeen been = (DispatchPatternBeen) dispatchPattern.get(i);
                        List list = been.getPatternList();
                        int size = list.size();
                        // パターンリストのサイズだけループする
                        for (int j = 0; j < size; j++) {
                            Pattern p = (Pattern)list.get(j);
                            Matcher m = p.matcher(csMessage.getMessageId());

                            if (m.matches()) {
                                // ディスパッチャーに受信通知データを譲渡
                                been.getDispatcher().dispatch(csMessage);
                                break;
                            }
                        }
                    }
                //CWK2-0037S後 追加開始
                } else {
                    writeExceptionLog("C/S間電文がnull (NotificationDataListener.notificationDataArrived)");
                //CWK2-0037S後 追加終了
                }
            //CWK2-0037S後 追加開始
            } else {
                writeExceptionLog("受信通知データがnull (NotificationDataListener.notificationDataArrived)");
            //CWK2-0037S後 追加終了
            }

        }

        /**
         * <p>[概 要] 例外発生時の警告ログを出力します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応により追加。</p>
         * @param cause 例外発生箇所
         */
        private void writeExceptionLog(String cause) {

            String s = (connDivision == OPC_DIVISION_EAST) ? "東" : "西";
            String[] msgValues = new String[] {s, cause};

            WarningLogHelper logHelper = new WarningLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
            logHelper.setMessageId("CJ01016");
            logHelper.setMessageValues(msgValues);
            logHelper.writeLog();

        }

    }

    /**
     * <p>[概 要] 成功するまで東 OPC パスの再接続を行うスレッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更。</p>
     * <p>[履 歴] 2013/04/05 故障管理ID:0001852 対応。</p>
     * <p>Copyright(c) 2005, 2013 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.11 $</p>
     * @author 西村 正英
     * @author 2012/03/08 林 範そく II-V1-5-2 変更
     * @author 2013/04/05 林 範そく 故障管理ID:0001852 故障対応
     */
    private final class EastOpcPathReconnector extends Thread {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: CommunicationClient.java,v 1.11 2017/06/15 08:20:24 t.tagashira Exp $";

        /**
         * 常駐パスの再接続通知のプライベートロックです。
         */
        private final Object stationedPathReconnectedLock = new Object();

        /**
         * 再接続中フラグです。
         */
        private boolean reconnectingFlag = true;

        /**
         * 再接続中断フラグです。
         */
        private boolean interruptionFlag = false;

        // 故障管理ID:0001852 追加開始
        /**
         * 配信サーバ端末要求処理同時実行数制限による再接続失敗時のダイアログです。
         */
        private BaseDialog dialog = null;
        // 故障管理ID:0001852 追加終了

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private EastOpcPathReconnector() {
        }

        /**
         * <p>[概 要] 東 OPC パスの接続状態を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 接続されていれば true、そうでなければ false
         */
        private boolean isConnected() {

            // 東OPCパスをプライベートロック
            synchronized (eastOpcPathLock) {

                // 東OPCパスの接続状態を判定
                if (eastOpcPath != null && eastOpcPath.isConnected()) {

                    return true;
                }
                return false;
            }
        }

        /**
         * <p>[概 要] 成功するまで東 OPC パスの再接続を行うスレッドを開始します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void reconnect() {

            start();
        }

        /**
         * <p>[概 要] 成功するまで東 OPC パスの再接続を行うスレッドを中断します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void interruption() {

            // 常駐パスの再接続通知をプライベートロック
            synchronized (stationedPathReconnectedLock) {

                // デバック出力の場合
                if (MHH.isDebug()) {

                    MHH.debug("東OPCパスの再接続を行うスレッドを中断します。");
                }
                // 再接続中断フラグを設定
                this.interruptionFlag = true;
                super.interrupt();
                closeEastOpcPath(true);
            }
        }

        /**
         * <p>[概 要] 東 OPC パスが再接続中かどうかを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 再接続中であれば true、そうでなければ false
         */
        public boolean isReconnecting() {

            return reconnectingFlag;
        }

        /**
         * <p>[概 要] スレッド処理を実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void run() {

            // 東OPCパスが接続されていない場合
            while (!isConnected()) {

                // 再接続中断フラグを判定
                if (interruptionFlag) {

                    // 情報ログを出力
                    InformationLogHelper informationLogHelper = new InformationLogHelper();
                    informationLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
                    informationLogHelper.setMessageId("CJ01012");
                    informationLogHelper.setMessageValues(new String[]{"東"});
                    informationLogHelper.writeLog();
                    break;
                }


                // 端末共通情報を取得
                ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
                // 東OPC激甚フラグが｢切替・引渡中｣以外の場合
                if (clientInfo.getEastOpcSvreFlag() != GekijinFlgConstants.CHANGE_DELIVERY) {

                    try {

                        // デバック出力の場合
                        if (MHH.isDebug()) {

                            MHH.debug("東OPCパスの再接続を開始します。");
                        }

                        // 東OPCパスを接続
                        connectEastOpcPath();

                        // II-V1-5-2 変更開始
                        //// 東OPC激甚フラグを取得
                        //getEastOpcSvreFlag();
                        try {
                            // 東OPC激甚フラグを取得
                            getEastOpcSvreFlag();

                        } catch (SevereDestructionException sdEx) {
                            // 配信サーバの端末要求処理同時実行数制限により、
                            // 激甚フラグ取得に失敗した場合の処理です。
                            // 故障管理ID:0001852 変更開始
                            //StartUpErrorFrame.showFrame(
                            //            FUNCTION_NAME,
                            //            TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID);
                            //throw new ConnectException(GEKIJIN_FLAG_FAILED_MESSAGE);
                            throw new ConnectException(TERM_RECONNECT_REQUEST_FAIL);
                            // 故障管理ID:0001852 変更終了
                        }
                        // II-V1-5-2 変更終了

                        // 再接続中フラグを設定
                        reconnectingFlag = false;

                        // デバック出力の場合
                        if (MHH.isDebug()) {

                            MHH.debug("東OPCパスの再接続に成功しました。");
                        }

                        // 常駐パスの再接続通知をプライベートロック
                        synchronized (stationedPathReconnectedLock) {

                            // 再接続中断フラグを判定
                            if (interruptionFlag) {

                                // 情報ログを出力
                                InformationLogHelper informationLogHelper = new InformationLogHelper();
                                informationLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
                                informationLogHelper.setMessageId("CJ01013");
                                informationLogHelper.setMessageValues(new String[]{"東"});
                                informationLogHelper.writeLog();
                                break;
                            }

                            // デバック出力の場合
                            if (MHH.isDebug()) {

                                MHH.debug("東OPCパスの再接続通知リスナーに再接続通知を開始。");
                            }

                            // 端末基盤で使用する常駐パスの再接続時に通知されるイベントを生成
                            BaseStationedPathReconnectEvent event = new BaseStationedPathReconnectEvent();
                            // 東西OPC再接続CDを東に設定
                            event.setOpcReconnectCd(IStationedPathReconnectEvent.RECONNECT_EAST);
                            // 常駐パスの再接続通知リスナーを生成
                            IStationedPathReconnectListener listener;

                            // 常駐パスの再接続通知リスナーのリストサイズ
                            int maxSize = reconnectListenerList.size();
                            for (int i = 0; i < maxSize; i++) {

                                // 取得した常駐パスの再接続通知リスナーを設定
                                listener = (IStationedPathReconnectListener) reconnectListenerList.get(i);
                                // 常駐パスの再接続通知
                                listener.stationedPathReconnected(event);
                            }

                            // デバック出力の場合
                            if (MHH.isDebug()) {

                                MHH.debug("東OPCパスの再接続通知リスナーに再接続通知が完了。");
                            }
                        }

                        //CWK2-0162SI4 追加開始
                        StationedPathInactivityMonitor monitor = StationedPathInactivityMonitor.getInstance();
                        //CWK2-0037S後 修正行
                        //monitor.resetEastOpcPathMonitoring();
                        monitor.resetEastOpcPathMonitoring(updateEastLastMsgArrivalTime());
                        //CWK2-0162SI4 追加終了

                        // 故障管理ID:0001852 追加開始
                        if (dialog != null) {
                        // 配信サーバ同時実行数制限によるダイアログ表示中の場合
                            try {
                                SwingUtilities.invokeAndWait(new Runnable() {
                                    public void run() {
                                        // ダイアログを終了
                                        dialog.closeDialog();
                                    }
                                });
                            } catch (InterruptedException e) {
                                // 対応する必要はありません
                            } catch (InvocationTargetException e) {
                                // 対応する必要はありません
                            }
                            if (MHH.isDebug()) {
                                MHH.debug("東OPCの再接続に成功した為、"
                                        + "ダイアログを消去しました。");
                            }
                        }
                        // 故障管理ID:0001852 追加終了

                        break;
                    } catch (ConnectException e) {

                        // 故障管理ID:0001852 追加開始
                        if (TERM_RECONNECT_REQUEST_FAIL.equals(e.getMessage())) {
                            // 配信サーバ同時実行数制限による再接続失敗の場合
                            if (dialog == null) {
                                // ダイアログを生成
                                dialog = BaseDialog.createDialog(
                                                null,
                                                FUNCTION_NAME,
                                                null,
                                                DialogConstants.BUTTON_KIND_NOTHING,
                                                DialogConstants.MESSAGE_KIND_INFORMATION,
                                                "CB00005",
                                                new String[] {"東OPC"});

                                if (MHH.isDebug()) {
                                    MHH.debug("配信サーバ同時実行数制限により、"
                                            + "東OPCの再接続に失敗しました。");
                                }

                                try {
                                    SwingUtilities.invokeAndWait(new Runnable() {
                                        public void run() {
                                            // ダイアログを表示
                                            dialog.showDialog();
                                        }
                                    });
                                } catch (InterruptedException ite) {
                                    // 対応する必要はありません
                                } catch (InvocationTargetException ive) {
                                    // 対応する必要はありません
                                }
                            }
                        }
                        // 故障管理ID:0001852 追加終了

                        // 東OPCパスを切断
                        closeEastOpcPath(true);

                        // デバック出力の場合
                        if (MHH.isDebug()) {

                            MHH.debug("東OPCパスの再接続に失敗しました。10秒後に再接続を再開します。");
                        }

                        try {

                            // パス切断直後の再接続は実現が困難な為、
                            // 一定時間のディレイを設けています。
                            Thread.sleep(10000);
                        } catch (InterruptedException ie) {

                            // 何も行わない
                        }
                        continue;
                    }
                } else {

                    // デバック出力の場合
                    if (MHH.isDebug()) {

                        MHH.debug("東OPC激甚フラグが切替・引渡中｢3｣の為、東OPCパスの再接続を行うスレッドを終了します。");
                    }
                    break;
                }
            }
            // 再接続中フラグを設定
            reconnectingFlag = false;
        }
    }

    /**
     * <p>[概 要] 成功するまで西 OPC パスの再接続を行うスレッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更。</p>
     * <p>[履 歴] 2013/04/05 故障管理ID:0001852 対応。</p>
     * <p>Copyright(c) 2005, 2013 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.11 $</p>
     * @author 西村 正英
     * @author 2012/03/08 林 範そく II-V1-5-2 変更
     * @author 2013/04/05 林 範そく 故障管理ID:0001852 故障対応
     */
    private final class WestOpcPathReconnector extends Thread {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: CommunicationClient.java,v 1.11 2017/06/15 08:20:24 t.tagashira Exp $";

        /**
         * 常駐パスの再接続通知のプライベートロックです。
         */
        private final Object stationedPathReconnectedLock = new Object();

        /**
         * 再接続中フラグです。
         */
        private boolean reconnectingFlag = true;

        /**
         * 再接続中断フラグです。
         */
        private boolean interruptionFlag = false;

        // 故障管理ID:0001852 追加開始
        /**
         * 配信サーバ端末要求処理同時実行数制限による再接続失敗時のダイアログです。
         */
        private BaseDialog dialog = null;
        // 故障管理ID:0001852 追加終了

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private WestOpcPathReconnector() {
        }

        /**
         * <p>[概 要] 西 OPC パスの接続状態を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 接続されていれば true、そうでなければ false
         */
        private boolean isConnected() {

            // 西OPCパスをプライベートロック
            synchronized (westOpcPathLock) {

                // 西OPCパスの接続状態を判定
                if (westOpcPath != null && westOpcPath.isConnected()) {

                    return true;
                }
                return false;
            }
        }

        /**
         * <p>[概 要] 成功するまで西 OPC パスの再接続を行うスレッドを開始します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void reconnect() {

            start();
        }

        /**
         * <p>[概 要] 成功するまで西 OPC パスの再接続を行うスレッドを中断します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void interruption() {

            // 常駐パスの再接続通知をプライベートロック
            synchronized (stationedPathReconnectedLock) {

                // デバック出力の場合
                if (MHH.isDebug()) {

                    MHH.debug("西OPCパスの再接続を行うスレッドを中断します。");
                }
                // 再接続中断フラグを設定
                this.interruptionFlag = true;
                super.interrupt();
                closeWestOpcPath(true);
            }
        }

        /**
         * <p>[概 要] 西 OPC パスが再接続中かどうかを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 再接続中であれば true、そうでなければ false
         */
        public boolean isReconnecting() {

            return reconnectingFlag;
        }

        /**
         * <p>[概 要] スレッド処理を実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void run() {

            // 西OPCパスが接続されていない場合
            while (!isConnected()) {

                // 再接続中断フラグを判定
                if (interruptionFlag) {

                    // 情報ログを出力
                    InformationLogHelper informationLogHelper = new InformationLogHelper();
                    informationLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
                    informationLogHelper.setMessageId("CJ01012");
                    informationLogHelper.setMessageValues(new String[]{"西"});
                    informationLogHelper.writeLog();
                    break;
                }

                // 端末共通情報を取得
                ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
                // 西OPC激甚フラグが｢切替・引渡中｣以外の場合
                if (clientInfo.getWestOpcSvreFlag() != GekijinFlgConstants.CHANGE_DELIVERY) {

                    try {

                        // デバック出力の場合
                        if (MHH.isDebug()) {

                            MHH.debug("西OPCパスの再接続を開始します。");
                        }

                        // 西OPCパスを接続
                        connectWestOpcPath();

                        // II-V1-5-2 変更開始
                        //// 西OPC激甚フラグを取得
                        //getWestOpcSvreFlag();
                        try {
                            // 西OPC激甚フラグを取得
                            getWestOpcSvreFlag();

                        } catch (SevereDestructionException sdEx) {
                            // 配信サーバの端末要求処理同時実行数制限により、
                            // 激甚フラグ取得に失敗した場合の処理です。
                            // 故障管理ID:0001852 変更開始
                            //StartUpErrorFrame.showFrame(
                            //            FUNCTION_NAME,
                            //            TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID);
                            //throw new ConnectException(GEKIJIN_FLAG_FAILED_MESSAGE);
                            throw new ConnectException(TERM_RECONNECT_REQUEST_FAIL);
                            // 故障管理ID:0001852 変更終了
                        }
                        // II-V1-5-2 変更終了

                        // 再接続中フラグを設定
                        reconnectingFlag = false;

                        // デバック出力の場合
                        if (MHH.isDebug()) {

                            MHH.debug("西OPCパスの再接続に成功しました。");
                        }

                        // 常駐パスの再接続通知をプライベートロック
                        synchronized (stationedPathReconnectedLock) {

                            // 再接続中断フラグを判定
                            if (interruptionFlag) {

                                // 情報ログを出力
                                InformationLogHelper informationLogHelper = new InformationLogHelper();
                                informationLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
                                informationLogHelper.setMessageId("CJ01013");
                                informationLogHelper.setMessageValues(new String[]{"西"});
                                informationLogHelper.writeLog();
                                break;
                            }

                            // デバック出力の場合
                            if (MHH.isDebug()) {

                                MHH.debug("西OPCパスの再接続通知リスナーに再接続通知を開始。");
                            }

                            // 端末基盤で使用する常駐パスの再接続時に通知されるイベントを生成
                            BaseStationedPathReconnectEvent event = new BaseStationedPathReconnectEvent();
                            // 東西OPC再接続CDを西に設定
                            event.setOpcReconnectCd(IStationedPathReconnectEvent.RECONNECT_WEST);
                            // 常駐パスの再接続通知リスナーを生成
                            IStationedPathReconnectListener listener;

                            // 常駐パスの再接続通知リスナーのリストサイズ
                            int maxSize = reconnectListenerList.size();
                            for (int i = 0; i < maxSize; i++) {

                                // 取得した常駐パスの再接続通知リスナーを設定
                                listener = (IStationedPathReconnectListener) reconnectListenerList.get(i);
                                // 常駐パスの再接続通知
                                listener.stationedPathReconnected(event);
                            }

                            // デバック出力の場合
                            if (MHH.isDebug()) {

                                MHH.debug("西OPCパスの再接続通知リスナーに再接続通知が完了。");
                            }
                        }

                        //CWK2-0162SI4 追加開始
                        StationedPathInactivityMonitor monitor = StationedPathInactivityMonitor.getInstance();
                        //CWK2-0037S後 修正行
                        //monitor.resetWestOpcPathMonitoring();
                        monitor.resetWestOpcPathMonitoring(updateWestLastMsgArrivalTime());
                        //CWK2-0162SI4 追加終了

                        // 故障管理ID:0001852 追加開始
                        if (dialog != null) {
                        // 配信サーバ同時実行数制限によるダイアログ表示中の場合
                            try {
                                SwingUtilities.invokeAndWait(new Runnable() {
                                    public void run() {
                                        // ダイアログを消去
                                        dialog.closeDialog();
                                    }
                                });
                            } catch (InterruptedException e) {
                                // 対応する必要はありません
                            } catch (InvocationTargetException e) {
                                // 対応する必要はありません
                            }
                            if (MHH.isDebug()) {
                                MHH.debug("西OPCの再接続に成功した為、"
                                        + "ダイアログを消去しました。");
                            }
                        }
                        // 故障管理ID:0001852 追加終了

                        break;
                    } catch (ConnectException e) {

                        // 故障管理ID:0001852 追加開始
                        if (TERM_RECONNECT_REQUEST_FAIL.equals(e.getMessage())) {
                            // 配信サーバ同時実行数制限による再接続失敗の場合
                            if (dialog == null) {
                                // ダイアログを生成
                                dialog = BaseDialog.createDialog(
                                                null,
                                                FUNCTION_NAME,
                                                null,
                                                DialogConstants.BUTTON_KIND_NOTHING,
                                                DialogConstants.MESSAGE_KIND_INFORMATION,
                                                "CB00005",
                                                new String[] {"西OPC"});

                                if (MHH.isDebug()) {
                                    MHH.debug("配信サーバ同時実行数制限により、"
                                            + "西OPCの再接続に失敗しました。");
                                }

                                try {
                                    SwingUtilities.invokeAndWait(new Runnable() {
                                        public void run() {
                                            // ダイアログを表示
                                            dialog.showDialog();
                                        }
                                    });
                                } catch (InterruptedException ite) {
                                    // 対応する必要はありません
                                } catch (InvocationTargetException ive) {
                                    // 対応する必要はありません
                                }
                            }
                        }
                        // 故障管理ID:0001852 追加終了

                        // 西OPCパスを切断
                        closeWestOpcPath(true);

                        // デバック出力の場合
                        if (MHH.isDebug()) {

                            MHH.debug("西OPCパスの再接続に失敗しました。10秒後に再接続を再開します。");
                        }

                        try {

                            // パス切断直後の再接続は実現が困難な為、
                            // 一定時間のディレイを設けています。
                            Thread.sleep(10000);
                        } catch (InterruptedException ie) {

                            // 何も行わない
                        }
                        continue;
                    }
                } else {

                    // デバック出力の場合
                    if (MHH.isDebug()) {

                        MHH.debug("西OPC激甚フラグが切替・引渡中｢3｣の為、西OPCパスの再接続を行うスレッドを終了します。");
                    }
                    break;
                }
            }
            // 再接続中フラグを設定
            reconnectingFlag = false;
        }
    }

    // III-V1-5-1 追加開始
    /**
     * <p>[概 要] 運用中サイトフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運用中サイトフラグ
     */
    public int getOsflg() {
        return this.osflg;
    }
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] ディスパッチパターンを表現します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.11 $</p>
     * @author 西村 正英
     */
    private static final class DispatchPatternBeen {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: CommunicationClient.java,v 1.11 2017/06/15 08:20:24 t.tagashira Exp $";

        /**
         * ディスパッチャーです。
         */
        private ICsMessageDispatcher dispatcher;

        /**
         * パターンリストです。
         */
        private List patternList;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
         * @param newDispatcher  ディスパッチャー
         * @param newPatternList パターンリスト
         */
        private DispatchPatternBeen(ICsMessageDispatcher newDispatcher, List newPatternList) {
            this.dispatcher = newDispatcher;
            this.patternList = newPatternList;
        }

        /**
         * <p>[概 要] ディスパッチャーを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ディスパッチャー
         */
        public ICsMessageDispatcher getDispatcher() {
            return this.dispatcher;
        }

        /**
         * <p>[概 要] パターンリストを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return パターンリスト
         */
        public List getPatternList() {
            return this.patternList;
        }
    }
}

/*
 * $Log: CommunicationClient.java,v $
 * Revision 1.11  2017/06/15 08:20:24  t.tagashira
 * バグ修正
 * 東常駐パス接続時にエラーが発生した場合、西常駐パスを利用して東西OPC識別コードを取得するはずが、東へメッセージ送信を行おうとしてしまっていた箇所を西へ送信されるように修正
 *
 */