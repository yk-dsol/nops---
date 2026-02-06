package jp.co.ntt_f.ops.snmp.base;

import jp.co.ntt_f.ops.base.services.eis.stationedpath.client.AbstractStationedPathManager;
import jp.co.ntt_f.ops.mediation.base.services.eis.measurement.MeasurementStationedPathManager;

/**
 * <p>[概 要] SNMP 装置に対応する計測情報収集サーバ常駐パスのクライアント ID を
 *            管理します。</p>
 * <p>[詳 細] SNMP 装置の IP アドレスと計測情報収集サーバ常駐パスのクライアント
 *            ID とのマッピングを管理します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class MeasurementClientIdHolder extends AbstractClientIdHolder {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasurementClientIdHolder.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final MeasurementClientIdHolder instance = new MeasurementClientIdHolder();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MeasurementClientIdHolder() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static MeasurementClientIdHolder getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 常駐パス管理クラスのインスタンスを返します。</p>
     * <p>[詳 細] 監視サーバ常駐パス管理クラスのインスタンスを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 常駐パス管理クラスのインスタンス
     */
    protected AbstractStationedPathManager getStationedPathManager() {
        return MeasurementStationedPathManager.getInstance();
    }

}

/*
 * $Log: MeasurementClientIdHolder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
