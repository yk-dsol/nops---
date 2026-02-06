package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] データ反映区分CDの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/12 CWK2-0034 MA 対応。
 *            2007/06/19 故障管理ID:0000241 対応</p>
 *            2010/04/09 故障管理ID:0000550 対応。</p>
 * <p>Copyright(c) 2005, 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梅崎 聡
 * @author 2006/09/12 津崎 真一 CWK2-0034 MA 対応
 * @author 2007/06/19 大久保 彰 故障管理ID:0000241 対応</p>
 * @author 2010/04/09 方 頴慧 故障管理ID:0000550 修正
 */
public final class DataSakbnCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakbnCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルの追加を表します。
     */
    public static final int ADD_BILL = 101;

    /**
     * 発生中警報更新(ビル用)を表します。
     */
    public static final int UPD_UDGENALARM_BILL = 102;

    /**
     * SIRUの削除を表します。
     */
    public static final int DEL_SIRU = 103;

    /**
     * 発生中警報更新(SIRU用)を表します。
     */
    public static final int UPD_UDGENALARM_SIRU = 104;

    /**
     * SIRUの追加を表します。
     */
    public static final int ADD_SIRU = 105;

    /**
     * エンジン設置(ビル階層)を表します。
     */
    public static final int SET_ENGINE_BILLTREE = 106;

    /**
     * 警報削除を表します。
     */
    public static final int DEL_ALARM = 201;

    /**
     * 時間しきい値警報削除を表します。
     */
    public static final int DEL_TIMETHRHLDALARM = 202;

    /**
     * 発生中警報更新(地気用)を表します。
     */
    public static final int UPD_UDGENALARM_CHIKI = 203;

    /**
     * エンジン追加を表します。
     */
    public static final int ADD_ENGINE = 204;

    /**
     * 監視装置の削除を表します。
     */
    public static final int DEL_MONITOREQUIP = 205;

    /**
     * 発生中警報更新(監視装置用)を表します。
     */
    public static final int UPD_UDGENALARM_MONITOREQUIP = 206;

    /**
     * 監視装置の追加を表します。
     */
    public static final int ADD_MONITOREQUIP = 207;

    /**
     * 情報転送装置ユニットの追加を表します。
     */
    public static final int ADD_INFOTRANSEQUIPUNIT = 208;

    /**
     * 発生中警報更新(情報転送装置ユニット用)を表します。
     */
    public static final int UPD_UDGENALARM_INFOTRANSEQUIPUNIT = 209;

    /**
     * 情報転送装置の追加を表します。
     */
    public static final int ADD_INFOTRANSEQUIP = 210;

    /**
     * 発生中警報更新(情報転送装置用)を表します。
     */
    public static final int UPD_UDGENALARM_INFOTRANSEQUIP = 211;

    /**
     * センタ接続装置の追加を表します。
     */
    public static final int ADD_CENTERCONNECTEQUIP = 212;

    /**
     * 発生中警報更新(センタ接続装置用)を表します。
     */
    public static final int UPD_UDGENALARM_CENTERCONNECTEQUIP = 213;

    /**
     * 簡易RE収容の削除を表します。
     */
    public static final int DEL_BKUPRERECEPT = 214;

    /**
     * 簡易RE収容の追加を表します。
     */
    public static final int ADD_BKUPRERECEPT = 215;

    /**
     * 情報転送装置の削除を表します。
     */
    public static final int DEL_INFOTRANSEQUIP = 216;

// CWK2-0034MA 削除開始
    ///**
    // * 停電マスクフラグ更新を表します。
    // */
    //public static final int UPD_POWERFAILMASKFLAG = 217;
// CWK2-0034MA 削除終了

// CWK2-0034MA 追加開始
    /**
     * 時間しきい値逸脱警報の追加を表します。
     */
    public static final int ADD_TIMETHRHLDALARM = 217;
// CWK2-0034MA 追加終了

    /**
     * センタ接続装置の削除を表します。
     */
    public static final int DEL_CENTERCONNECTEQUIP = 218;

    /**
     * 情報転送装置ユニットの削除を表します。
     */
    public static final int DEL_INFOTRANSEQUIPUNIT = 219;

    // 故障管理ID:0000241 追加開始
    /**
     * SNMP装置の削除を表します。
     */
    public static final int DEL_SNMPEQUIP = 305;

    /**
     * SNMP装置の追加を表します。
     */
    public static final int ADD_SNMPEQUIP = 307;
    // 故障管理ID:0000241 追加終了

    // 故障管理ID:0000550 追加開始
    /**
     * ビルの削除を表します。
     */
    public static final int DEL_BILL = 107;
    // 故障管理ID:0000550 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private DataSakbnCdConstants() {
    }

}

/*
 * $Log: DataSakbnCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
