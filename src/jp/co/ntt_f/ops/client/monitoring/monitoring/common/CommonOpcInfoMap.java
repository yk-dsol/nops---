package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.OpcSbtDivGet;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] ブロック支店ＣＤに対する東西ＯＰＣ識別マップの共通化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 */
public final class CommonOpcInfoMap {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommonOpcInfoMap.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static CommonOpcInfoMap thisInstance = new CommonOpcInfoMap();

    /**
     * ブロック支店ＣＤに対する東西ＯＰＣ識別ＣＤを格納するマップです。
     */
    private Map opcInfoMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private CommonOpcInfoMap() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static CommonOpcInfoMap getInstance() {
        return thisInstance;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤをキーに東西ＯＰＣ識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 設定されたブロック支店ＣＤが警報キャシュに存在しない場合は
     *            論理nullを返します。</p>
     * @param sitenCd ブロック支店ＣＤ
     * @return 東西ＯＰＣ識別ＣＤ
     */
    public int getOpssbtCd(int sitenCd) {

        // 東西ＯＰＣ識別ＣＤを取得
        Integer integer = (Integer) opcInfoMap.get(new Integer(sitenCd));

        // 警報キャシュに存在しない場合
        if (integer == null) {

            // int型の論理null値を返す
            return NullValueConstants.INT_NULL;
        }

        // 取得した東西ＯＰＣ識別ＣＤを返す
        return integer.intValue();
    }

    /**
     * <p>[概 要] ブロック支店ＣＤに対する東西ＯＰＣ識別ＣＤを格納するマップを設定します。</p>
     * <p>[詳 細] 警報キャッシュの参照処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void readOpcInfo() {

        // 東西ＯＰＣ識別マップを格納するリスト
        List opcInfoList = null;

        // 警報キャッシュの参照処理のオブジェクトを生成
        OpcInfoMapCacheReader reader = new OpcInfoMapCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();

        try {

            // 警報キャッシュの参照処理を実行
            opcInfoList = (List) manager.readCache(reader, null);

            // 警報キャッシュより取得した東西ＯＰＣ識別マップを格納するリストがnullでない場合
            if (opcInfoList != null) {

                // 東西ＯＰＣ識別ＣＤを格納するマップを設定
                this.opcInfoMap = (Map) opcInfoList.get(0);
            }
        } catch (AlarmCacheException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(OpcSbtDivGet.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId("LZ00104");
            logHelper.setException(e);
            logHelper.writeLog();
        }
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("opcInfoMap = {");
        sb.append(opcInfoMap);
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: CommonOpcInfoMap.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */