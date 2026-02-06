package jp.co.ntt_f.ops.mediation.base.services.eis.mure;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>[概 要] MURE/IMRE 共通情報をキャッシュします。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>MURE/IMRE 接続時に生成された MURE/IMRE 共通情報をキャッシュします。</li>
 * <li>キャッシュの参照については MURE/IMRE の IP アドレス、またはセンタ接続装置 ID を
 *     キーとして指定します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class MureCommonInfoHolder {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureCommonInfoHolder.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static MureCommonInfoHolder instance = new MureCommonInfoHolder();

    /**
     * MURE/IMRE の IP アドレスと MURE/IMRE 共通情報との関連付けを格納するマップ
     * (IP アドレス検索用マップ) です。
     */
    private final Map ipAddressMap = new HashMap();

    /**
     * センタ接続装置 ID と MURE/IMRE 共通情報との関連付けを格納するマップ
     * (センタ接続装置 ID 検索用マップ) です。
     */
    private final Map centerDivIdMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス化を禁止します。</p>
     */
    private MureCommonInfoHolder() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static MureCommonInfoHolder getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] MURE/IMRE の IP アドレスをキーとして MURE/IMRE 共通情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] MURE/IMRE 共通情報が存在しない場合は null を返します。</p>
     * @param ipAddress MURE/IMRE の IP アドレス
     * @return MURE/IMRE 共通情報
     */
    public synchronized MureCommonInfo get(String ipAddress) {

        // IP アドレス検索用マップから MURE/IMRE 共通情報を取得する
        return (MureCommonInfo)ipAddressMap.get(ipAddress);

    }

    /**
     * <p>[概 要] センタ接続装置 ID をキーとして MURE/IMRE 共通情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] MURE/IMRE 共通情報が存在しない場合は null を返します。</p>
     * @param centerDivId センタ接続装置 ID
     * @return MURE/IMRE 共通情報
     */
    public synchronized MureCommonInfo getByCenterDivId(String centerDivId) {

        // センタ接続装置 ID 検索用マップから MURE/IMRE 共通情報を取得する
        return (MureCommonInfo)centerDivIdMap.get(centerDivId);

    }

    /**
     * <p>[概 要] MURE/IMRE 共通情報をキャッシュします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 同じ IP アドレスを格納した MURE/IMRE 共通情報がすでにキャッシュ
     *            されている場合は今回指定された MURE/IMRE 共通情報で上書きします。
     *            その場合、古い MURE/IMRE 共通情報を戻り値として返します。</p>
     * @param mureInfo MURE/IMRE 共通情報
     * @return これまでキャッシュされていた MURE/IMRE 共通情報
     */
    public synchronized MureCommonInfo put(
        MureCommonInfo mureInfo
    ) {

        // MURE/IMRE の IP アドレスと MURE/IMRE 共通情報との関連付けを
        // IP アドレス検索用マップに設定する
        MureCommonInfo oldMureInfo
            = (MureCommonInfo)ipAddressMap.put(mureInfo.getIpAddress(), mureInfo);

        // 以前に MURE/IMRE 共通情報をキャッシュしたときに、センタ接続装置 ID と
        // MURE/IMRE 共通情報との関連付けをセンタ接続装置 ID 検索用マップに
        // 設定している場合は、いったん前回設定した関連付けを削除する
        if ((oldMureInfo != null) && oldMureInfo.isManaged()) {
            centerDivIdMap.remove(oldMureInfo.getCenterDivId());
        }

        // MURE/IMRE が管理対象である場合は、センタ接続装置 ID と MURE/IMRE
        // 共通情報との関連付けをセンタ接続装置 ID 検索用マップに設定する
        if (mureInfo.isManaged()) {
            centerDivIdMap.put(mureInfo.getCenterDivId(), mureInfo);
        }

        return oldMureInfo;

    }

    /**
     * <p>[概 要] MURE/IMRE 共通情報をキャッシュから削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress MURE/IMRE の IP アドレス
     * @return これまでキャッシュされていた MURE/IMRE 共通情報
     */
    public synchronized MureCommonInfo remove(String ipAddress) {

        // MURE/IMRE の IP アドレスと MURE/IMRE 共通情報との関連付けを削除する
        MureCommonInfo oldMureInfo = (MureCommonInfo)ipAddressMap.remove(ipAddress);

        // MURE/IMRE が管理対象である場合は、センタ接続装置 ID と MURE/IMRE
        // 共通情報との関連付けも削除する
        if ((oldMureInfo != null) && oldMureInfo.isManaged()) {
            centerDivIdMap.remove(oldMureInfo.getCenterDivId());
        }

        return oldMureInfo;

    }

}

/*
 * $Log: MureCommonInfoHolder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
