package jp.co.ntt_f.ops.publishing.common.services.station;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
// CWIII-0524SI 追加行
import java.util.HashSet;
// CWK2-0203SI4 追加行
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
// III-V1-5-1 追加行
import java.util.regex.Pattern;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0047FC2 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWIII-0524SI 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.AlarmPublisherBC;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
//III-V1-5-1 追加行
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 端末配信機能格納クラスです。</p>
 * <p>[詳 細] 監視状態にある端末配信機能、ユーザ区分CD、機能番号、IPアドレスを、
 *            クライアントIDをキーとして格納します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2006/05/03 CWK2-0203SI4 対応。<br>
 *                       CWK2-0047FC2 対応。<br>
 *            2017/06/06 III-V1-5-1 変更<br>
 *            2017/12/13 CWIII-0524SI 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 大藪 有理
 * @author 2006/05/03 西田 淳 CWK2-0203SI4 バグ修正
 * @author 2006/08/11 上間 祐芳 CWK2-0047FC2 バグ修正
 * @author 2017/06/06 田頭 翼 III-V1-5-1 変更
 * @author 2017/12/13 飯島 健一 CWIII-0524SI 対応
 */
public final class AlarmPublisherManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 確認機能の機能番号です。
     */
    private static final int CONFIRM_NO = 102;

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = PublishingFunctionNameConstants.PUBLISHER_MANAGER;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmPublisherManager.class);

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final AlarmPublisherManager instance = new AlarmPublisherManager();

    /**
     * 端末配信機能格納マップです。
     */
    private Map publisherMap = Collections.synchronizedMap(new HashMap());

    /**
     * ユーザ区分CD格納マップです。
     */
    private Map userkbnMap = Collections.synchronizedMap(new HashMap());

    /**
     * 機能番号格納マップです。
     */
    private Map functionNoMap = Collections.synchronizedMap(new HashMap());

    /**
     * IPアドレス格納マップです。
     */
    private Map ipAddressMap = Collections.synchronizedMap(new HashMap());

// CWK2-0203 SI4 追加開始
    /**
     * 電文送信異常フラグです。
     */
    private Map msgSendTrblFlg = Collections.synchronizedMap(new HashMap());
// CWK2-0203 SI4 追加終了

    // III-V1-5-1 追加開始
    /**
     * 東西OPC識別コードです。
     */
    private Map opcSbtCdMap = Collections.synchronizedMap(new HashMap());

    /**
     * クライアントIDの正規表現のパターンです。
     */
    private final Pattern termIDPattern =
            Pattern.compile("[0-9]{3}\\.[0-9]{3}\\.[0-9]{3}\\.[0-9]{3}");
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private AlarmPublisherManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static AlarmPublisherManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 新規接続の場合、端末配信機能オブジェクト、ユーザ区分CD、機能番号を追加します。
     *            同時に新規接続、再接続の区別無く、通信異常送信済みフラグを初期化します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId    クライアントID
     * @param ipAddress   IPアドレス
     * @param userkbnCd   ユーザ区分CD
     * @param publisher   端末配信機能オブジェクト
     * @param functionNo  機能番号
     * @param opcSbtCd    東西OPC識別コード
     */
    public void addAlarmPublisher
        // III-V1-5-1 修正開始
        // (String clientId, String ipAddress, int userkbnCd, AlarmPublisherBC publisher, int[] functionNo) {
          (String clientId, String ipAddress, int userkbnCd, AlarmPublisherBC publisher, int[] functionNo, int opcSbtCd) {
        // III-V1-5-1 修正終了

        if (!containsKey(clientId)) {
            publisherMap.put(clientId, publisher);
            userkbnMap.put(clientId, new Integer(userkbnCd));
            ipAddressMap.put(clientId, ipAddress);
            // III-V1-5-1 追加行
            opcSbtCdMap.put(clientId, new Integer(opcSbtCd));
            List functionNoList = new ArrayList();

            if (functionNo != null) {
                for (int i = 0; i < functionNo.length; i++) {
                    functionNoList.add(new Integer(functionNo[i]));
                }
            }

            functionNoMap.put(clientId, functionNoList);

            if (MHH.isDebug()) {
                MHH.debug("端末" + clientId + "が端末配信管理機能に登録されました。");
            }

        }
// CWK2-0203 SI4 追加開始
        putMsgSendTrblFlg(clientId, false);
        if (MHH.isDebug()) {
            MHH.debug(clientId + ":" + false + "の電文送信異常フラグを追加または更新しました。");
            putDebugCommTrblSentFlg();
        }
// CWK2-0203 SI4 追加終了
    }

    // III-V1-5-1 追加開始
    /**
     * <p>[概 要] IPアドレスをクライアントIDの形式に変換して返します。</p>
     * <p>[詳 細] ipaddressが既にクライアントIDと同形式の場合、そのまま返します。</p>
     * <p>[備 考] 特になし。</p>
     * <p>[履 歴] 2017/06/09 III-V1-5-1 追加。</p>
     * @param ipaddress - IPアドレス
     * @return クライアントID
     */
    private String zeroFillIpaddress(String ipaddress) {
        // ipaddressが既にクライアントIDと同形式の場合、そのまま返します。
        if (termIDPattern.matcher(ipaddress).matches()) {
            return ipaddress;
        }
        // ipaddressをクライアントIDの形式に変換して返します。
        return PublishingUtil.getZeroFillIpaddress(ipaddress);
    }
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] 端末配信機能を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/09 III-V1-5-1 修正。</p>
     * @param clientId  クライアントID、IPアドレス
     * @return 端末配信機能オブジェクト
     */
    public AlarmPublisherBC getAlarmPublisher(String clientId) {
        synchronized (publisherMap) {
            // III-V1-5-1 修正行
            //return (AlarmPublisherBC)publisherMap.get(clientId);
            return (AlarmPublisherBC) publisherMap.get(zeroFillIpaddress(clientId));
        }
    }

    /**
     * <p>[概 要] ユーザ区分CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/09 III-V1-5-1 修正。</p>
     * @param clientId  クライアントID、IPアドレス
     * @return ユーザ区分CD
     */
    public int getUserkbnCd(String clientId) {
        synchronized (userkbnMap) {
            //CWK2-0047FC2 修正開始
//            return ((Integer)userkbnMap.get(clientId)).intValue();
            // III-V1-5-1 修正行
            //Integer userkbn = (Integer)userkbnMap.get(clientId);
            Integer userkbn = (Integer) userkbnMap.get(zeroFillIpaddress(clientId));
            if (userkbn == null) {
                return NullValueConstants.INT_NULL;
            }
            return userkbn.intValue();
            //CWK2-0047FC2 修正終了
        }
    }

    /**
     * <p>[概 要] IPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId  クライアントID
     * @return IPアドレス
     */
    public String getIpAddress(String clientId) {
        synchronized (ipAddressMap) {
            return ((String)ipAddressMap.get(clientId));
        }
    }

    /**
     * <p>[概 要] 確認機能有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/09 III-V1-5-1 修正。</p>
     * @param clientId  クライアントID、IPアドレス
     * @return 確認機能が使用可能な場合はtrue、そうでない場合はfalse
     */
    public boolean isConfirmTerm(String clientId) {
        synchronized (functionNoMap) {
            // III-V1-5-1 修正行
            //functionNoList = (List)functionNoMap.get(clientId);
            List functionNoList = (List) functionNoMap.get(zeroFillIpaddress(clientId));
            //CWK2-0047FC2 追加開始
            if (functionNoList == null) {
                return false;
            }
            //CWK2-0047FC2 追加終了
            return functionNoList.contains(new Integer(CONFIRM_NO));
        }
    }

    /**
     * <p>[概 要] 接続されている全ての端末の端末配信機能を取得します。</p>
     * <p>[詳 細] 端末配信機能格納マップの値のコレクションビューを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末配信機能のコレクションビュー
     */
    public Collection getAllPublisher() {
        synchronized (publisherMap) {
            return publisherMap.values();
        }
    }

    /**
     * <p>[概 要] 指定された東西OPC区分の全ての接続されている端末のクライアントIDを取得します。</p>
     * <p>[詳 細] 端末配信機能格納マップのキーのセットビューを返します。
     *           引数の東西OPC区分と同じ東西OPC区分が設定されている全ての端末と全ての全国端末のクライアントIDを返します。
     *           引数の東西OPC区分が0の場合、全ての端末のクライアントIDを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/12 CWIII-0524SI 対応。</p>
     * @param opckbn 東西OPC区分
     * @return クライアントIDのセットビュー
     */
    // CWIII-0524SI 修正開始
    //public Set keySet() {
    //    synchronized (publisherMap) {
    //        return publisherMap.keySet();
    //    }
    //}
    public Set keySet(int opckbn) {
        Set termIdSet = new HashSet();
        synchronized (publisherMap) {
            if (opckbn == OpsSbtCdConstants.OTHERS) {
                return publisherMap.keySet();
            }

            Iterator it = publisherMap.keySet().iterator();
            while (it.hasNext()) {
                String termId = it.next().toString();
                int mapOpcSbtCd = getOpcSbtCd(termId);
                if (mapOpcSbtCd == opckbn || mapOpcSbtCd == OpsSbtCdConstants.OTHERS) {
                    termIdSet.add(termId);
                }
            }

            return termIdSet;
        }
    }
    // CWIII-0524SI 修正終了

    /**
     * <p>[概 要] 指定されたキーの端末配信機能が登録されているかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/09 III-V1-5-1 修正。</p>
     * @param clientId  クライアントID、IPアドレス
     * @return 端末配信機能登録されている場合はtrue、そうでない場合はfalse
     */
    public boolean containsKey(String clientId) {
        synchronized (publisherMap) {
            // III-V1-5-1 修正行
            //return publisherMap.containsKey(clientId);
            return publisherMap.containsKey(zeroFillIpaddress(clientId));
        }
    }

    /**
     * <p>[概 要] 電文送信異常フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0203 SI4対応により追加。</p>
     * <p>[履 歴] 2017/06/09 III-V1-5-1 修正。</p>
     * @param clientId  クライアントID、IPアドレス
     * @return 電文送信異常フラグ。フラグがnullの場合もtrue(通信異常発生済み)としてかえす。
     */
    public boolean getMsgSendTrblFlg(String clientId) {
        synchronized (msgSendTrblFlg) {
            // III-V1-5-1 修正行
            //Boolean flg = (Boolean)msgSendTrblFlg.get(clientId);
            Boolean flg = (Boolean) msgSendTrblFlg.get(zeroFillIpaddress(clientId));
            return flg == null || flg.booleanValue();
        }
    }

    /**
     * <p>[概 要] 電文送信異常フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0203 SI4対応により追加。</p>
     * @param clientId  クライアントID
     * @param flg  電文送信異常
     */
    public void putMsgSendTrblFlg(String clientId, boolean flg) {
        synchronized (msgSendTrblFlg) {
            msgSendTrblFlg.put(clientId, new Boolean(flg));
            if (MHH.isDebug()) {
                MHH.debug(clientId + "の電文送信異常フラグ: [" + flg + "]");
            }
        }
    }

    // III-V1-5-1 追加開始
    /**
     * <p>[概 要] 東西OPC識別コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/09 III-V1-5-1 追加。</p>
     * @param clientId  クライアントID
     * @param opcSbtCd  東西OPC識別コード
     */
    public void setOpcSbtCd(String clientId,int opcSbtCd) {
        opcSbtCdMap.remove(clientId);
        opcSbtCdMap.put(clientId, new Integer(opcSbtCd));
    }

    /**
     * <p>[概 要] 東西OPC識別コードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/09 III-V1-5-1 追加。</p>
     * @param clientId  クライアントID、IPアドレス
     * @return 東西OPC識別コード
     */
    public int getOpcSbtCd(String clientId) {
        synchronized (opcSbtCdMap) {
            Integer opcSbtCd = (Integer)opcSbtCdMap.get(zeroFillIpaddress(clientId));
            if (opcSbtCd == null) {
                return NullValueConstants.INT_NULL;
            }
            return opcSbtCd.intValue();
        }
    }
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] 指定されたクライアントIDをキーとして全マップの値を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId  クライアントID
     */
    public void removeAlarmPublisher(String clientId) {
        publisherMap.remove(clientId);
        userkbnMap.remove(clientId);
        functionNoMap.remove(clientId);
        ipAddressMap.remove(clientId);
// CWK2-0203 SI4 追加行
        msgSendTrblFlg.remove(clientId);
        // III-V1-5-1 追加開始
        // 東西OPC識別コードクリア
        opcSbtCdMap.remove(clientId);
        // III-V1-5-1 追加終了
        if (MHH.isDebug()) {
            MHH.debug("端末" + clientId + "が端末配信管理機能から削除されました。");
// CWK2-0203 SI4 追加行
            putDebugCommTrblSentFlg();
        }
    }


    /**
     * <p>[概 要] 全マップをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void allClear() {
        publisherMap.clear();
        userkbnMap.clear();
        functionNoMap.clear();
        ipAddressMap.clear();
// CWK2-0203 SI4 追加開始
        // 送信異常済みフラグクリア
        msgSendTrblFlg.clear();
        // III-V1-5-1 追加開始
        // 東西OPC識別コードクリア
        opcSbtCdMap.clear();
        // III-V1-5-1 追加終了
        if (MHH.isDebug()) {
            putDebugCommTrblSentFlg();
        }
// CWK2-0203 SI4 追加終了
    }

    /**
     * <p>[概 要] 電文送信異常フラグをデバッグログとして出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ログレベルがデバッグであるかどうかは呼び元で判断してください。。</p>
     * <p>[履 歴] CWK2-0203 SI4対応により追加。</p>
     */
    private void putDebugCommTrblSentFlg() {
        MHH.debug("[開始]電文送信異常フラグ");
        for (Iterator ite = msgSendTrblFlg.keySet().iterator(); ite.hasNext();) {
            Object key = ite.next();
            MHH.debug(key + ":" + msgSendTrblFlg.get(key));
        }
        MHH.debug("[終了]電文送信異常フラグ");
    }
}

/*
 * $Log$
 */
